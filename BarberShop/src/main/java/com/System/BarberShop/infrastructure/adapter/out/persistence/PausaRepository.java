package com.System.BarberShop.infrastructure.adapter.out.persistence;
import com.System.BarberShop.domain.model.Pausa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

@Repository
public interface PausaRepository extends JpaRepository<Pausa, UUID> {

    List<Pausa> findByFuncionarioFuncionarioId(UUID funcionarioId);
    List<Pausa> findByFuncionarioFuncionarioIdAndStatusTrue(UUID funcionarioId);
    List<Pausa> findByFuncionarioFuncionarioIdAndRecorrente(UUID funcionarioId, Boolean recorrente);
    List<Pausa> findByStatus(Boolean status);

    List<Pausa> findByMotivoContainingIgnoreCase(String motivo);
    List<Pausa> findByFuncionarioFuncionarioIdAndMotivoContainingIgnoreCase(UUID funcionarioId, String motivo);

    // Para pausas únicas (não recorrentes)
    List<Pausa> findByFuncionarioFuncionarioIdAndStatusTrueAndRecorrenteFalseAndHoraInicioBetween(
            UUID funcionarioId, LocalDateTime de, LocalDateTime ate);

    // Para pausas recorrentes em um dia da semana específico (ex: todas as pausas de segunda-feira)
    @Query("SELECT p FROM Pausa p " +
            "JOIN p.diasRecorrentes d " +
            "WHERE p.funcionario.funcionarioId = :funcionarioId " +
            "AND p.status = true " +
            "AND p.recorrente = true " +
            "AND d = :diaSemana")
    List<Pausa> buscarPausasRecorrentesDoDia(
            @Param("funcionarioId") UUID funcionarioId,
            @Param("diaSemana") DayOfWeek diaSemana);

    //Conflito de horário
    @Query("SELECT CASE WHEN COUNT(p) > 0 THEN true ELSE false END " +
            "FROM Pausa p " +
            "WHERE p.funcionario.funcionarioId = :funcionarioId " +
            "AND p.status = true " +
            "AND p.recorrente = false " +
            "AND p.horaInicio < :fim " +
            "AND p.horaFim > :inicio")
    boolean existsConflitoPausaUnica(
            @Param("funcionarioId") UUID funcionarioId,
            @Param("inicio") LocalDateTime inicio,
            @Param("fim") LocalDateTime fim);

    @Query("SELECT CASE WHEN COUNT(p) > 0 THEN true ELSE false END " +
            "FROM Pausa p " +
            "JOIN p.diasRecorrentes d " +
            "WHERE p.funcionario.funcionarioId = :funcionarioId " +
            "AND p.status = true " +
            "AND p.recorrente = true " +
            "AND d = :diaSemana " +
            "AND p.horaInicioRecorrente < :fim " +
            "AND p.horaFimRecorrente > :inicio")
    boolean existsConflitoPausaRecorrente(
            @Param("funcionarioId") UUID funcionarioId,
            @Param("diaSemana") DayOfWeek diaSemana,
            @Param("inicio") LocalTime inicio,
            @Param("fim") LocalTime fim);
}
