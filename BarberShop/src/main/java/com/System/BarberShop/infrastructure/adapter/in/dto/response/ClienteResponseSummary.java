package com.System.BarberShop.infrastructure.adapter.in.dto.response;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
public class ClienteResponseSummary {
    private UUID clienteId;
    private String nome;
    private String telefone;
    private String email;
    private boolean activeStatus;
    List<AgendamentoResponse> agendamentoList;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
