package com.System.BarberShop.infrastructure.adapter.in.dto.request;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Builder
@Getter
@Setter
public class AgendamentoRequest {
    @NotNull
    private UUID funcionarioId;
    @NotNull
    private UUID clienteId;
    @NotNull
    private LocalDateTime dataHoraInicio;
    @NotEmpty
    private List<UUID> servicosIds;
}
