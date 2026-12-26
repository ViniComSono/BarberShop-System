package com.System.BarberShop.domain.model;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
@Entity
@Table(name = "servico")
@EntityListeners(AuditingEntityListener.class)
public class Servico {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "servico_id", unique = true, nullable = false)
    private UUID servicoId;

    @Column(unique = true, nullable = false)
    private String servicoNome;

    @Column(nullable = false)
    private BigDecimal preco;

    private String descricao;

    @Column(nullable = false)
    private int duracao;

    @OneToMany(mappedBy = "servico", cascade = CascadeType.PERSIST)
    @Builder.Default
    List<AgendamentoServico> agendamentoServico = new ArrayList<>();

    @Column(nullable = false)
    private Boolean activeStatus;

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}
