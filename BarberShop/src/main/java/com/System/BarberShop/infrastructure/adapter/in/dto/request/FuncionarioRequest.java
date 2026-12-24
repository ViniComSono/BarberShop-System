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
public class FuncionarioRequest {
    @NotBlank
    private String nome;
    @NotBlank
    private String telefone;
    @Email
    @NotBlank
    private String email;
    @NotNull
    private Boolean activeStatus;
}
