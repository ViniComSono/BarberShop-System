package com.System.BarberShop.infrastructure.adapter.in.dto.request;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import java.util.UUID;

@Builder
@Getter
@Setter
public class FuncionarioUpdate {
    @NotNull
    private UUID funcionarioId;
    private String nome;
    private String telefone;
    @Email
    private String email;
    private boolean activeStatus;
}
