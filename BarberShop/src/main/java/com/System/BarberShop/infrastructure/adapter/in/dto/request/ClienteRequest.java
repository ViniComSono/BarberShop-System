package com.System.BarberShop.infrastructure.adapter.in.dto.request;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@Getter
@Setter
public class ClienteRequest {
    @NotBlank
    private String clienteNome;
    @NotBlank
    private String clienteTelefone;
    @Email
    @NotBlank
    private String clienteEmail;
    @NotNull
    private boolean activeStatus;
}
