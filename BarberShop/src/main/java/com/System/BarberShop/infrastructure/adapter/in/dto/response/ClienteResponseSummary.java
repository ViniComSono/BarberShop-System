package com.System.BarberShop.infrastructure.adapter.in.dto.response;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
public class ClienteResponseSummary {
    private UUID clienteId;
    private String clienteNome;
    private String clienteTelefone;
    private String clienteEmail;
    private boolean activeStatus;

    //List<Agendamento> agendamentoList;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
