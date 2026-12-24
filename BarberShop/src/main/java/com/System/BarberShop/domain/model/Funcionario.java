package com.System.BarberShop.domain.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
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
@Table(name = "Funcionario")
@EntityListeners(AuditingEntityListener.class)
public class Funcionario {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "funcionario_id", unique = true, nullable = false)
    private UUID funcionarioId;

    @Column(name = "nome", nullable = false)
    private String nome;

    @Column(name = "telefone", unique = true, nullable = false)
    private String telefone;

    @Email
    @Column(name = "email", unique = true, nullable = false)
    private String email;

    @Column(name = "active_status", nullable = false)
    private boolean activeStatus;

    @OneToMany(mappedBy = "funcionario")
    @Builder.Default
    List<Agendamento> agendamentoList = new ArrayList<>();

    @OneToMany(mappedBy = "funcionario")
    @Builder.Default
    List<Expediente> expedienteList = new ArrayList<>();

    @OneToMany(mappedBy = "funcionario")
    @Builder.Default
    List<Pausa> pausaList = new ArrayList<>();

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}
