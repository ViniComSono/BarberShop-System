package com.System.BarberShop.infrastructure.adapter.in.dto.response;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
public class FuncionarioResponseSummary {
    private UUID funcionarioId;
    private String funcionarioNome;
    private String funcionarioTelefone;
    private String funcionarioEmail;
    private Boolean activeStatus;
    List<AgendamentoResponse> agendamentoList;
    List<ExpedienteResponseSummary> expedienteList;
    List<PausaResponseSummary> pausaList;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
