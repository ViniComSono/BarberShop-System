package com.System.BarberShop.infrastructure.adapter.in.dto.request;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

@Builder
@Getter
@Setter
public class PausaRecorrenteRequest {
    @Size(max = 200, message = "O limite máximo de caracteres é 200")
    private String motivo;
    @NotNull
    private UUID funcionarioId;
    @NotNull
    private Boolean status;
    @NotNull
    private LocalTime horaInicioRecorrente;
    @NotNull
    private LocalTime horaFimRecorrente;
    @NotEmpty
    private List<DayOfWeek> diasRecorrentes;
}
