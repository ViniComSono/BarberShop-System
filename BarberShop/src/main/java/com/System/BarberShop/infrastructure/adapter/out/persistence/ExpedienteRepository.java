package com.System.BarberShop.infrastructure.adapter.out.persistence;

import com.System.BarberShop.domain.model.Expediente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ExpedienteRepository extends JpaRepository<Expediente, UUID> {
    List<Expediente> findByFuncionarioFuncionarioIdOrderByDiaSemanaAscHoraInicioAsc(UUID funcionarioId);
    List<Expediente> findByFuncionarioFuncionarioIdAndDiaSemanaOrderByHoraInicioAsc(UUID funcionarioId, DayOfWeek diaSemana);
    List<Expediente> findByDiaSemanaOrderByHoraInicioAsc(DayOfWeek diaSemana);

    Optional<Expediente> findByFuncionarioFuncionarioIdAndDiaSemana(UUID funcionarioId, DayOfWeek diaSemana);
    boolean existsByFuncionarioFuncionarioIdAndDiaSemana(UUID funcionarioId, DayOfWeek diaSemana);

    @Query("SELECT CASE WHEN COUNT(e) > 0 THEN true ELSE false END " +
            "FROM Expediente e " +
            "WHERE e.funcionario.funcionarioId = :funcionarioId " +
            "AND e.diaSemana = :diaSemana " +
            "AND e.horaInicio < :horaFim " +
            "AND e.horaFim > :horaInicio")
    boolean existsConflitoExpediente(
            @Param("funcionarioId") UUID funcionarioId,
            @Param("diaSemana") DayOfWeek diaSemana,
            @Param("horaInicio") LocalTime horaInicio,
            @Param("horaFim") LocalTime horaFim);

    @Query("SELECT CASE WHEN COUNT(e) > 0 THEN true ELSE false END " +
            "FROM Expediente e " +
            "WHERE e.funcionario.funcionarioId = :funcionarioId " +
            "AND e.expedienteId <> :expedienteId " +
            "AND e.diaSemana = :diaSemana " +
            "AND e.horaInicio < :horaFim " +
            "AND e.horaFim > :horaInicio")
    boolean existsConflitoExpedienteNoUpdate(
            @Param("funcionarioId") UUID funcionarioId,
            @Param("expedienteId") UUID expedienteId,
            @Param("diaSemana") DayOfWeek diaSemana,
            @Param("horaInicio") LocalTime horaInicio,
            @Param("horaFim") LocalTime horaFim);

    // Verifica se o horário do agendamento cabe inteiramente dentro de algum expediente do funcionário
    @Query("SELECT CASE WHEN COUNT(e) > 0 THEN true ELSE false END " +
            "FROM Expediente e " +
            "WHERE e.funcionario.funcionarioId = :funcionarioId " +
            "AND e.diaSemana = :diaSemana " +
            "AND e.horaInicio <= :horaInicio " +
            "AND e.horaFim >= :horaFim")
    boolean existsExpedienteQueComportaHorario(
            @Param("funcionarioId") UUID funcionarioId,
            @Param("diaSemana") DayOfWeek diaSemana,
            @Param("horaInicio") LocalTime horaInicio,
            @Param("horaFim") LocalTime horaFim);
}