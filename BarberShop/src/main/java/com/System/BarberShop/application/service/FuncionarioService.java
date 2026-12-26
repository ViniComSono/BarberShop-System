package com.System.BarberShop.application.service;
import com.System.BarberShop.domain.enums.AgendamentoStatus;
import com.System.BarberShop.domain.model.Funcionario;
import com.System.BarberShop.infrastructure.adapter.in.dto.request.FuncionarioRequest;
import com.System.BarberShop.infrastructure.adapter.in.dto.request.FuncionarioUpdate;
import com.System.BarberShop.infrastructure.adapter.in.dto.response.FuncionarioResponse;
import com.System.BarberShop.infrastructure.adapter.out.mappers.FuncionarioWebMapper;
import com.System.BarberShop.infrastructure.adapter.out.persistence.FuncionarioRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Service
public class FuncionarioService {
    private FuncionarioRepository repository;
    private FuncionarioWebMapper mapper;

    private FuncionarioResponse createFuncionario(FuncionarioRequest request){
        if(repository.existsByEmailIgnoreCase(request.getEmail()))
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Já existe um funcionário com este E-mail cadastrado");
        if(repository.existsByTelefone(request.getTelefone()))
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Já existe um funcionário com este Telefone cadastrado");
        Funcionario newFuncionario = mapper.requestToEntity(request);
        return mapper.entityToResponse(repository.save(newFuncionario));
    }

    private FuncionarioResponse updateFuncionario(FuncionarioUpdate update){
        Funcionario funcionario =  repository.findById(update.getFuncionarioId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Este Id não corresponde a nenhum funcionário cadastrado"));
        if(repository.existsByEmailIgnoreCaseAndFuncionarioIdNot(update.getEmail(), update.getFuncionarioId()))
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Já existe um funcionário com este E-mail cadastrado");
        if(repository.existsByTelefoneAndFuncionarioIdNot(update.getTelefone(), update.getFuncionarioId()))
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Já existe um funcionário com este Telefone cadastrado");

        if(funcionario.getActiveStatus() != update.getActiveStatus())
            InactiveOrActiveFuncionario(update.getFuncionarioId());

        mapper.updateEntity(update, funcionario);
        return mapper.entityToResponse(repository.save(funcionario));
    }

    private void InactiveOrActiveFuncionario(UUID funcionarioId){
        Funcionario funcionario =  repository.findById(funcionarioId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Este Id não corresponde a nenhum funcionário cadastrado"));
        if(funcionario.getActiveStatus()){
            boolean verification = funcionario.getAgendamentoList().stream()
                    .anyMatch(a -> a.getStatus() == AgendamentoStatus.CONFIRMADO ||
                            a.getStatus() == AgendamentoStatus.AGUARDANDO_PAGAMENTO ||
                            a.getStatus() == AgendamentoStatus.EM_ATENDIMENTO);

            if(verification){
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST, "Não é possível inativar um cliente com agendamentos confirmados, aguardando pagamento ou em atendimento.");
            }

            funcionario.getAgendamentoList().stream()
                    .filter(a -> a.getStatus() == AgendamentoStatus.PENDENTE)
                    .forEach(a -> a.setStatus(AgendamentoStatus.CANCELADO_CLIENTE));
            funcionario.setActiveStatus(false);
        }else{
            funcionario.setActiveStatus(true);
        }
        repository.save(funcionario);
    }
}
