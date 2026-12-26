package com.System.BarberShop.infrastructure.adapter.in.dto.request;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;

@Builder
@Getter
@Setter
public class ServicoRequest {
    @NotBlank
    private String servicoNome;
    @NotNull
    private BigDecimal preco;

    private String descricao;
    @NotNull
    private Integer duracao;
    @NotNull
    private Boolean activeStatus;
}
