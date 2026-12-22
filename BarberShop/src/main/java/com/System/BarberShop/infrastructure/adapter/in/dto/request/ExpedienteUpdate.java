package com.System.BarberShop.infrastructure.adapter.in.dto.request;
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
public class ExpedienteUpdate {
    @NotNull
    private UUID expedienteId;
    private UUID funcionarioId;
    private DayOfWeek diaSemana;
    private LocalTime horaInicio;
    private LocalTime horaFim;
}
