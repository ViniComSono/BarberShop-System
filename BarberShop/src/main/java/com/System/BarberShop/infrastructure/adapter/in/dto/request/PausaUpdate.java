package com.System.BarberShop.infrastructure.adapter.in.dto.request;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;
import java.util.UUID;

@Builder
@Getter
@Setter
public class PausaUpdate {
    @NotNull
    private UUID pausaId;
    @Size(max = 200, message = "O limite máximo de caracteres é 200")
    private String motivo;
    private Boolean status;
    private UUID funcionarioId;
    private LocalDateTime horaInicio;
    private LocalDateTime horaFim;
}
