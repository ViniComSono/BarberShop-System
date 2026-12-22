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
public class ClienteUpdate {
    @NotNull
    private UUID clienteId;
    private String clienteNome;
    private String clienteTelefone;
    @Email
    private String clienteEmail;
    private Boolean activeStatus;
}
