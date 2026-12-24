package com.System.BarberShop.infrastructure.adapter.out.mappers;
import com.System.BarberShop.domain.model.Agendamento;
import com.System.BarberShop.infrastructure.adapter.in.dto.request.AgendamentoRequest;
import com.System.BarberShop.infrastructure.adapter.in.dto.request.AgendamentoUpdate;
import com.System.BarberShop.infrastructure.adapter.in.dto.response.AgendamentoResponse;
import com.System.BarberShop.infrastructure.adapter.in.dto.response.AgendamentoResponseSummary;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import java.util.List;

@Mapper(
        componentModel = "spring",
        uses = AgendamentoServicoWebMapper.class
)
public interface AgendamentoWebMapper {

    @Mapping(target = "agendamentoId", ignore = true)
    @Mapping(target = "funcionario", ignore = true)
    @Mapping(target = "cliente", ignore = true)
    @Mapping(target = "dataHoraFim", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "valorTotal", ignore = true)
    @Mapping(target = "itens", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Agendamento requestToEntity(AgendamentoRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "agendamentoId", ignore = true)
    @Mapping(target = "funcionario", ignore = true)
    @Mapping(target = "cliente", ignore = true)
    @Mapping(target = "dataHoraFim", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "valorTotal", ignore = true)
    @Mapping(target = "itens", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntity(AgendamentoUpdate request, @MappingTarget Agendamento entity);

    @Mapping(source = "funcionario.funcionarioId", target = "funcionarioId")
    @Mapping(source = "cliente.clienteId", target = "clienteId")
    @Mapping(source = "itens", target = "itensId")
    AgendamentoResponse entityToResponse(Agendamento entity);
    List<AgendamentoResponse> entityListToResponse(List<Agendamento> entities);

    @Mapping(source = "itens", target = "itens")
    AgendamentoResponseSummary entityToResponseSummary(Agendamento entity);
    List<AgendamentoResponseSummary> entityListToResponseSummary(List<Agendamento> entities);
}
