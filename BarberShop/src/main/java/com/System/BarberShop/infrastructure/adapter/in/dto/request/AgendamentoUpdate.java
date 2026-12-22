package com.System.BarberShop.infrastructure.adapter.in.dto.request;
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
public class AgendamentoUpdate {
    @NotNull
    private UUID agendamentoId;
    private UUID funcionarioId;
    private UUID clienteId;
    private LocalDateTime dataHoraInicio;
    private List<UUID> servicosIds;
}
