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
public class PausasRequest {
    @Size(max = 200, message = "O limite máximo de caracteres é 200")
    private String motivo;
    @NotNull
    private Boolean status;
    @NotNull
    private UUID funcionarioId;
    @NotNull
    private LocalDateTime horaInicio;
    @NotNull
    private LocalDateTime horaFim;
}
