package com.System.BarberShop.infrastructure.adapter.in.dto.request;
import com.System.BarberShop.domain.model.Funcionario;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.UUID;

@Builder
@Getter
@Setter
public class ExpedienteRequest {
    @NotNull
    private UUID expedienteId;
    @NotNull
    private UUID funcionarioId;
    @NotBlank
    private DayOfWeek diaSemana;
    @NotNull
    private LocalTime horaInicio;
    @NotNull
    private LocalTime horaFim;
}
