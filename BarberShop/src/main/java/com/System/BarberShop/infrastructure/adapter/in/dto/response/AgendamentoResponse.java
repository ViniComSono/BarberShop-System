package com.System.BarberShop.infrastructure.adapter.in.dto.response;
import com.System.BarberShop.domain.enums.AgendamentoStatus;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
public class AgendamentoResponse {
    private UUID agendamentoId;
    private UUID funcionarioId;
    private UUID clienteId;
    private List<AgendamentoServicoResponse> itensId;
    private LocalDateTime dataHoraInicio;
    private LocalDateTime dataHoraFim;
    private AgendamentoStatus status;
    private BigDecimal valorTotal;
}
