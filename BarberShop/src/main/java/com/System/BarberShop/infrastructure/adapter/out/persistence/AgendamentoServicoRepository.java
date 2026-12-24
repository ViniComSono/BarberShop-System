package com.System.BarberShop.infrastructure.adapter.out.persistence;
import com.System.BarberShop.domain.enums.AgendamentoStatus;
import com.System.BarberShop.domain.model.AgendamentoServico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public interface AgendamentoServicoRepository extends JpaRepository<AgendamentoServico, UUID> {
    List<AgendamentoServico> findByAgendamentoAgendamentoId(UUID agendamentoId);
    List<AgendamentoServico> findByServicoServicoId(UUID servicoId);
    boolean existsByAgendamentoAgendamentoIdAndServicoServicoId(UUID agendamentoId, UUID servicoId);

    @Query("SELECT a FROM AgendamentoServico a " +
            "WHERE :min >= a.valorUnitario " +
            "AND :max <= a.valorUnitario " +
            "ORDER BY a.valorUnitario Asc")
    List<AgendamentoServico> servidoAgendadoPorValor(
            @Param("min") BigDecimal valorMin,
            @Param("max") BigDecimal valorMax);

    @Query("SELECT a FROM AgendamentoServico a " +
            "WHERE a.agendamento.dataHoraInicio BETWEEN :inicio AND :fim")
    List<AgendamentoServico>  servidoAgendadoPorHorarioDeInicioFim(
            @Param("inicio") LocalDateTime inicio,
            @Param("fim") LocalDateTime fim);

    // Quanto um serviço específico já faturou no período (só agendamentos concluídos)
    @Query("SELECT COALESCE(SUM(i.valorUnitario), 0) FROM AgendamentoServico i " +
            "WHERE i.servico.servicoId = :servicoId " +
            "AND i.agendamento.status = :status " +
            "AND i.agendamento.dataHoraInicio BETWEEN :inicio AND :fim")
    BigDecimal faturamentoDoServicoAgendadoNoPeriodo(
            @Param("servicoId") UUID servicoId,
            @Param("status") AgendamentoStatus status,
            @Param("inicio") LocalDateTime inicio,
            @Param("fim") LocalDateTime fim);

    @Query("SELECT i.servico.servicoNome, COUNT(i) AS total " +
            "FROM AgendamentoServico i " +
            "GROUP BY i.servico.servicoNome " +
            "ORDER BY total DESC")
    List<Object[]> rankingServicosAgendadosMaisPedidos();

    // "Quem é o serviço mais pedido por um cliente específico?"
    @Query("SELECT i.servico.servicoNome, COUNT(i) AS vezes " +
            "FROM AgendamentoServico i " +
            "WHERE i.agendamento.cliente.clienteId = :clienteId " +
            "GROUP BY i.servico.servicoNome " +
            "ORDER BY vezes DESC")
    List<Object[]> servicosFavoritosDoCliente(@Param("clienteId") UUID clienteId);

    // "Quanto tempo total (em minutos) um barbeiro passou de tesoura na mão no período?"
    @Query("SELECT COALESCE(SUM(i.duracaoMinutos), 0) FROM AgendamentoServico i " +
            "WHERE i.agendamento.funcionario.funcionarioId = :funcionarioId " +
            "AND i.agendamento.status = :status " +
            "AND i.agendamento.dataHoraInicio BETWEEN :inicio AND :fim")
    Integer totalMinutosTrabalhadosPorFuncionario(
            @Param("funcionarioId") UUID funcionarioId,
            @Param("status") AgendamentoStatus status,
            @Param("inicio") LocalDateTime inicio,
            @Param("fim") LocalDateTime fim);
}