package com.System.BarberShop.infrastructure.adapter.in.dto.response;
import lombok.Getter;
import lombok.Setter;
import java.util.UUID;

@Getter
@Setter
public class ClienteResponse {
    private UUID clienteId;
    private String nome;
    private String telefone;
    private String email;
    private boolean activeStatus;
}
