package com.System.BarberShop.infrastructure.adapter.in.dto.response;
import lombok.Getter;
import lombok.Setter;
import java.util.UUID;

@Getter
@Setter
public class FuncionarioResponse {
    private UUID funcionarioId;
    private String nome;
    private String telefone;
    private String email;
    private boolean activeStatus;
}
