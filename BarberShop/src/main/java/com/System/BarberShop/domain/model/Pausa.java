package com.System.BarberShop.domain.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
@Entity
@Table(name = "pausa")
@EntityListeners(AuditingEntityListener.class)
public class Pausa {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "pausa_id", nullable = false)
    private UUID pausaId;

    @Size(max = 200, message = "O limite máximo de caracteres é 200")
    private String motivo;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "funcionario_id", nullable = false)
    private Funcionario funcionario;

    @Column(nullable = false)
    private Boolean recorrente;

    @Column(nullable = false)
    private Boolean status;

    @Column(name = "hora_inicio")
    private LocalDateTime horaInicio;

    @Column(name = "hora_fim")
    private LocalDateTime horaFim;

    @Column(name = "hora_inicio_recorrente")
    private LocalTime horaInicioRecorrente;

    @Column(name = "hora_fim_recorrente")
    private LocalTime horaFimRecorrente;

    @ElementCollection(targetClass = DayOfWeek.class)
    @CollectionTable(name = "pausa_dias_recorrentes", joinColumns = @JoinColumn(name = "pausa_id"))
    @Enumerated(EnumType.STRING)
    @Column(name = "dia_semana", nullable = false)
    private List<DayOfWeek> diasRecorrentes;

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public void validarRegrasRecorrencia(){
        if (this.recorrente) {
            if (Objects.isNull(this.horaInicioRecorrente))
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Uma pausa recorrente não pode ser salva sem um horário de início definido");
            if (Objects.isNull(this.horaFimRecorrente))
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Uma pausa recorrente não pode ser salva sem um horário de fim definido");
            if (this.getHoraFimRecorrente().isBefore(this.getHoraInicioRecorrente()) || this.getHoraFimRecorrente().equals(this.getHoraInicioRecorrente()))
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "O horário de fim deve ser posterior ao horário de início");
            if (Objects.isNull(this.diasRecorrentes) || this.diasRecorrentes.isEmpty())
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Uma pausa recorrente não pode ser salva sem definir os dias que ela irá atuar");
        }else {
            if (Objects.isNull(this.horaInicio))
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Uma pausa única não pode ser salva sem um horário de início definido");
            if (Objects.isNull(this.horaFim))
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Uma pausa única não pode ser salva sem um horário de fim definido");
            if (this.horaFim.isBefore(this.horaInicio) || this.horaFim.equals(this.getHoraInicio()))
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "O horário de fim deve ser posterior ao horário de início");
        }
    }

    public void validarStatus() {
        if (this.recorrente) {
            if (this.getHoraFimRecorrente().isBefore(LocalTime.now()))
                this.setStatus(false);
        } else {
            if (this.getHoraFim().isBefore(LocalDateTime.now()))
                this.setStatus(false);
        }
    }
}

