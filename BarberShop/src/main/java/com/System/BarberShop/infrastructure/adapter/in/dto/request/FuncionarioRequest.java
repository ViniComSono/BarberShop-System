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
    private String funcionarioNome;
    @NotBlank
    private String funcionarioTelefone;
    @Email
    @NotBlank
    private String funcionarioEmail;
    @NotNull
    private Boolean activeStatus;
}
