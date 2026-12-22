package com.System.BarberShop.infrastructure.adapter.in.dto.response;
import lombok.Getter;
import lombok.Setter;
import java.util.UUID;

@Getter
@Setter
public class FuncionarioResponse {
    private UUID funcionarioId;
    private String funcionarioNome;
    private String funcionarioTelefone;
    private String funcionarioEmail;
    private boolean activeStatus;
}
