package com.System.BarberShop.infrastructure.adapter.in.dto.request;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.util.UUID;

@Builder
@Getter
@Setter
public class ServicoUpdate {
    @NotNull
    private UUID servicoId;
    private String servicoNome;
    private BigDecimal preco;
    private String descricao;
    private Integer duracao;
    private Boolean activeStatus;
}
