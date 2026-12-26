package com.System.BarberShop.application.service;
import com.System.BarberShop.domain.enums.AgendamentoStatus;
import com.System.BarberShop.domain.model.Cliente;
import com.System.BarberShop.infrastructure.adapter.in.dto.request.ClienteRequest;
import com.System.BarberShop.infrastructure.adapter.in.dto.request.ClienteUpdate;
import com.System.BarberShop.infrastructure.adapter.in.dto.response.ClienteResponse;
import com.System.BarberShop.infrastructure.adapter.out.mappers.ClienteWebMapper;
import com.System.BarberShop.infrastructure.adapter.out.persistence.ClienteRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Service
public class ClienteService {
    private ClienteRepository repository;
    private ClienteWebMapper mapper;

    private ClienteResponse createCliente(ClienteRequest request){
        if(repository.existsByEmailIgnoreCase(request.getEmail()))
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Já existe um usuário com este E-mail cadastrado");
        if(repository.existsByTelefone(request.getTelefone()))
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Já existe um usuário com este Telefone cadastrado");
        Cliente newCliente = mapper.requestToEntity(request);
        return mapper.entityToResponse(repository.save(newCliente));
    }

    private ClienteResponse updateCliente(ClienteUpdate update){
        Cliente cliente = repository.findById(update.getClienteId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Este Id não corresponde a nenhum usuário cadastrado"));
        if(repository.existsByTelefoneAndClienteIdNot( update.getTelefone(), update.getClienteId()))
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Já existe um usuário com este Telefone cadastrado");
        if(repository.existsByEmailIgnoreCaseAndClienteIdNot(update.getEmail(), update.getClienteId()))
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Já existe um usuário com este E-mail cadastrado");

        if(cliente.getActiveStatus() != update.getActiveStatus())
            inactiveOrActiveCliente(update.getClienteId());

        mapper.updateEntity(update, cliente);
        return mapper.entityToResponse(repository.save(cliente));
    }

    @Transactional
    private void inactiveOrActiveCliente(UUID clienteId){
        Cliente cliente = repository.findById(clienteId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Este Id não corresponde a nenhum usuário cadastrado"));
        if(cliente.getActiveStatus()) {
            boolean verification = cliente.getAgendamentoList().stream()
                    .anyMatch(a -> a.getStatus() == AgendamentoStatus.CONFIRMADO ||
                            a.getStatus() == AgendamentoStatus.AGUARDANDO_PAGAMENTO ||
                            a.getStatus() == AgendamentoStatus.EM_ATENDIMENTO);

            if(verification){
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST, "Não é possível inativar um cliente com agendamentos confirmados, aguardando pagamento ou em atendimento.");
            }

            cliente.getAgendamentoList().stream()
                    .filter(a -> a.getStatus() == AgendamentoStatus.PENDENTE)
                    .forEach(a -> a.setStatus(AgendamentoStatus.CANCELADO_CLIENTE));
            cliente.setActiveStatus(false);
        }else{
            cliente.setActiveStatus(true);
        }
        repository.save(cliente);
    }
}
