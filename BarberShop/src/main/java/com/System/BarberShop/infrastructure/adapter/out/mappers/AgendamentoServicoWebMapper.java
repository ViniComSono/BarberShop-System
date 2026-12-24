package com.System.BarberShop.infrastructure.adapter.out.mappers;
import com.System.BarberShop.domain.model.AgendamentoServico;
import com.System.BarberShop.infrastructure.adapter.in.dto.response.AgendamentoServicoResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import java.util.List;

@Mapper(componentModel = "spring")
public interface AgendamentoServicoWebMapper {

    @Mapping(source = "agendamento.agendamentoId", target = "agendamentoId")
    @Mapping(source = "servico.servicoId", target = "servicoId")
    AgendamentoServicoResponse entityToResponse(AgendamentoServico entity);
    List<AgendamentoServicoResponse> entityListToResponse(List<AgendamentoServico> entities);
}
