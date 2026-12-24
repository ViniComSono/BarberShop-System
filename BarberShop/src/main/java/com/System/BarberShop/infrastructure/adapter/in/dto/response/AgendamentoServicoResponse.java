package com.System.BarberShop.infrastructure.adapter.in.dto.response;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Setter
@Getter
public class AgendamentoServicoResponse {
    private UUID id;
    private UUID agendamentoId;
    private UUID servicoId;
    private BigDecimal valorUnitario;
    private Integer duracaoMinutos;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
