package com.System.BarberShop.infrastructure.adapter.out.persistence;
import com.System.BarberShop.domain.enums.AgendamentoStatus;
import com.System.BarberShop.domain.model.Agendamento;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public interface AgendamentoRepository extends JpaRepository<Agendamento, UUID> {
    // - Conflitos em Agendamentos

    @Query("SELECT CASE WHEN COUNT(a) > 0 THEN true ELSE false END " +
            "FROM Agendamento a " +
            "WHERE a.funcionario.funcionarioId = :funcionarioId " +
            "AND a.dataHoraInicio < :fim " +
            "AND a.dataHoraFim > :inicio " +
            "AND a.status IN ('CONFIRMADO', 'EM_ATENDIMENTO', 'REAGENDADO', 'AGUARDANDO_PAGAMENTO')")
    boolean existsConflitoHorario(
            @Param("funcionarioId") UUID funcionarioId,
            @Param("inicio") LocalDateTime inicio,
            @Param("fim") LocalDateTime fim);

    @Query("SELECT CASE WHEN COUNT(a) > 0 THEN true ELSE false END " +
            "FROM Agendamento a " +
            "WHERE a.funcionario.funcionarioId = :funcionarioId " +
            "AND a.agendamentoId <> :agendamentoId " +
            "AND a.dataHoraInicio < :fim " +
            "AND a.dataHoraFim > :inicio " +
            "AND a.status IN ('CONFIRMADO', 'EM_ATENDIMENTO', 'REAGENDADO', 'AGUARDANDO_PAGAMENTO')")
    boolean existsConflitoHorarioNoUpdate(
            @Param("funcionarioId") UUID funcionarioId,
            @Param("agendamentoId") UUID agendamentoId,
            @Param("inicio") LocalDateTime inicio,
            @Param("fim") LocalDateTime fim);

    // - Agenda do funcionário / Barbearia

    @Query("SELECT a FROM Agendamento a " +
            "WHERE a.funcionario.funcionarioId = :funcionarioId " +
            "AND a.dataHoraInicio BETWEEN :de AND :ate " +
            "ORDER BY a.dataHoraInicio ASC")
    List<Agendamento> buscarAgendaDoFuncionarioDeAte(
            @Param("funcionarioId") UUID funcionarioId,
            @Param("de") LocalDateTime de,
            @Param("ate") LocalDateTime ate);

    @Query("SELECT a FROM Agendamento a " +
            "WHERE a.funcionario.funcionarioId = :funcionarioId " +
            "AND a.dataHoraInicio >= :inicio " +
            "AND a.dataHoraFim <= :fim " +
            "ORDER BY a.dataHoraInicio ASC")
    List<Agendamento> buscarAgendaDoFuncionarioPorExpediente(
            @Param("funcionarioId") UUID funcionarioId,
            @Param("inicio") LocalDateTime inicio,
            @Param("fim") LocalDateTime fim);

    @Query("SELECT a FROM Agendamento a " +
            "WHERE a.funcionario.funcionarioId = :funcionarioId " +
            "AND a.dataHoraInicio >= :inicio " +
            "AND a.dataHoraFim <= :fim " +
            "AND a.status = :status " +
            "ORDER BY a.dataHoraInicio ASC")
    List<Agendamento> buscarAgendaDoFuncionarioPorExpedienteEStatus(
            @Param("funcionarioId") UUID funcionarioId,
            @Param("inicio") LocalDateTime inicio,
            @Param("fim") LocalDateTime fim,
            @Param("status") AgendamentoStatus status);

    // Histórico e agendamentos do cliente

    List<Agendamento> findByClienteClienteIdOrderByDataHoraInicioDesc(UUID clienteId);
    Page<Agendamento> findByClienteClienteId(UUID clienteId, Pageable pageable);
    List<Agendamento> findByClienteClienteIdAndStatus(UUID clienteId, AgendamentoStatus status);

    List<Agendamento> findByStatus(AgendamentoStatus status);
    Page<Agendamento> findByStatus(AgendamentoStatus status, Pageable pageable);


    long countByStatusAndDataHoraInicioBetween(
            AgendamentoStatus status, LocalDateTime inicio, LocalDateTime fim);

    @Query("SELECT COALESCE(SUM(a.valorTotal), 0) FROM Agendamento a " +
            "WHERE a.status = :status " +
            "AND a.dataHoraInicio BETWEEN :inicio AND :fim")
    BigDecimal somarFaturamentoPorPeriodo(
            @Param("status") AgendamentoStatus status,
            @Param("inicio") LocalDateTime inicio,
            @Param("fim") LocalDateTime fim
    );
}