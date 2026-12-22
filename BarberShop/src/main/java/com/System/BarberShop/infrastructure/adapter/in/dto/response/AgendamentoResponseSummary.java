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
public class AgendamentoResponseSummary {
    private UUID agendamentoId;
    private LocalDateTime dataHoraInicio;
    private LocalDateTime dataHoraFim;
    private AgendamentoStatus status;
    private BigDecimal valorTotal;
    private FuncionarioResponse funcionario;
    private ClienteResponse cliente;
    private List<AgendamentoServicoResponse> itens;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
