package com.System.BarberShop.infrastructure.adapter.in.dto.response;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;
import lombok.Setter;
import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PausaResponseSummary {
    private UUID pausaId;
    private String motivo;
    private UUID funcionarioId;
    private Boolean recorrente;
    private Boolean status;
    private LocalDateTime horaInicio;
    private LocalDateTime horaFim;
    private LocalTime horaInicioRecorrente;
    private LocalTime horaFimRecorrente;
    private List<DayOfWeek> diasRecorrentes;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
