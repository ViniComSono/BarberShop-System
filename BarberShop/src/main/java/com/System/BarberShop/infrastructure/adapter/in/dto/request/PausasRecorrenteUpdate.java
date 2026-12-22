package com.System.BarberShop.infrastructure.adapter.in.dto.request;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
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
public class PausasRecorrenteUpdate {
    @NotNull
    private UUID pausasId;
    @Size(max = 200, message = "O limite máximo de caracteres é 200")
    private String motivo;
    private Boolean status;
    private LocalTime horaInicioRecorrente;
    private LocalTime horaFimRecorrente;
    private List<DayOfWeek> diasRecorrentes;
}
