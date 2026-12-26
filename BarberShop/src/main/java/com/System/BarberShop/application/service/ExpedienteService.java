package com.System.BarberShop.application.service;
import com.System.BarberShop.domain.model.Expediente;
import com.System.BarberShop.domain.model.Funcionario;
import com.System.BarberShop.infrastructure.adapter.in.dto.request.ExpedienteRequest;
import com.System.BarberShop.infrastructure.adapter.in.dto.response.ExpedienteResponseSummary;
import com.System.BarberShop.infrastructure.adapter.out.mappers.ExpedienteWebMapper;
import com.System.BarberShop.infrastructure.adapter.out.persistence.ExpedienteRepository;
import com.System.BarberShop.infrastructure.adapter.out.persistence.FuncionarioRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@NoArgsConstructor
@AllArgsConstructor
@Service
public class ExpedienteService {
    ExpedienteRepository repository;
    FuncionarioRepository funcionarioRepository;
    ExpedienteWebMapper mapper;

    ExpedienteResponseSummary createExpediente(ExpedienteRequest request){
        Funcionario funcionario = funcionarioRepository.findById(request.getFuncionarioId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Este Id não corresponde a nenhum funcionário cadastrado"));
        boolean verification = funcionario.getExpedienteList().stream()
                .anyMatch(e -> e.getDiaSemana().equals(request.getDiaSemana())
                        && e.getHoraInicio().isBefore(request.getHoraFim())
                        && e.getHoraFim().isAfter(request.getHoraInicio()));
        if(verification)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Você não pode cadastrar um expediente que dê conflito de horários para o mesmo funcionário");
        Expediente expediente = mapper.requestToEntity(request);
        expediente.setFuncionario(funcionario);
        return mapper.entityToResponse(repository.save(expediente));
    }
}
