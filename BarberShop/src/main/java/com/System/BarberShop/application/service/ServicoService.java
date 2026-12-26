package com.System.BarberShop.application.service;
import com.System.BarberShop.domain.enums.AgendamentoStatus;
import com.System.BarberShop.domain.model.Servico;
import com.System.BarberShop.infrastructure.adapter.in.dto.request.ServicoRequest;
import com.System.BarberShop.infrastructure.adapter.in.dto.request.ServicoUpdate;
import com.System.BarberShop.infrastructure.adapter.in.dto.response.ServicoResponse;
import com.System.BarberShop.infrastructure.adapter.out.mappers.ServicoWebMapper;
import com.System.BarberShop.infrastructure.adapter.out.persistence.ServicoRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Service
public class ServicoService {
    ServicoRepository repository;
    ServicoWebMapper mapper;

    ServicoResponse createServico(ServicoRequest request){
        if(repository.existsByServicoNomeIgnoreCase(request.getServicoNome()))
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Já existe um servico com este nome cadastrado");

        Servico newServico = mapper.requestToEntity(request);
        return mapper.entityToResponse(repository.save(newServico));
    }

    ServicoResponse updateServico(ServicoUpdate update) {
        Servico servico = repository.findById(update.getServicoId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Este Id não corresponde a nenhum servico cadastrado"));
        if (repository.existsByServicoNomeIgnoreCaseAndServicoIdNot(update.getServicoNome(), update.getServicoId()))
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Já existe um servico com este nome cadastrado");

        if (servico.getActiveStatus() != update.getActiveStatus())
            inactiveOrActiveServico(update.getServicoId());
        mapper.updateEntity(update, servico);
        return mapper.entityToResponse(repository.save(servico));
    }

    void inactiveOrActiveServico(UUID servicoId){
        Servico servico = repository.findById(servicoId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Este Id não corresponde a nenhum servico cadastrado"));

        if(servico.getActiveStatus()){
            boolean verification = servico.getAgendamentoServico().stream().
                    anyMatch(a -> a.getAgendamento().getStatus() == AgendamentoStatus.CONFIRMADO ||
                            a.getAgendamento().getStatus() == AgendamentoStatus.AGUARDANDO_PAGAMENTO ||
                            a.getAgendamento().getStatus() == AgendamentoStatus.EM_ATENDIMENTO);
            if (verification)
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "Não é possível inativar um cliente com agendamentos confirmados, aguardando pagamento ou em atendimento.");
            else
                servico.setActiveStatus(false);
        }else{
            servico.setActiveStatus(true);
        }
        repository.save(servico);
    }
}
