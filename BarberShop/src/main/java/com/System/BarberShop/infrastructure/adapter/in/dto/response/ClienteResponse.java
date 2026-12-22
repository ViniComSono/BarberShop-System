package com.System.BarberShop.infrastructure.adapter.in.dto.response;
import lombok.Getter;
import lombok.Setter;
import java.util.UUID;

@Getter
@Setter
public class ClienteResponse {
    private UUID clienteId;
    private String clienteNome;
    private String clienteTelefone;
    private String clienteEmail;
    private boolean activeStatus;
}
