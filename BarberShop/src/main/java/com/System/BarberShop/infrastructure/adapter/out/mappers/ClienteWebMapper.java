package com.System.BarberShop.infrastructure.adapter.out.mappers;
import com.System.BarberShop.domain.model.Cliente;
import com.System.BarberShop.infrastructure.adapter.in.dto.request.ClienteRequest;
import com.System.BarberShop.infrastructure.adapter.in.dto.request.ClienteUpdate;
import com.System.BarberShop.infrastructure.adapter.in.dto.response.ClienteResponse;
import com.System.BarberShop.infrastructure.adapter.in.dto.response.ClienteResponseSummary;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.Mapping;
import org.mapstruct.NullValuePropertyMappingStrategy;
import java.util.List;

@Mapper(componentModel = "spring", uses = AgendamentoWebMapper.class)
public interface ClienteWebMapper {
    @Mapping(target = "clienteId", ignore = true)
    @Mapping(target = "agendamentoList", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Cliente requestToEntity(ClienteRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "clienteId", ignore = true)
    @Mapping(target = "agendamentoList", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntity(ClienteUpdate request, @MappingTarget Cliente entity);

    ClienteResponse entityToResponse(Cliente entity);
    List<ClienteResponse> entityListToResponse(List<Cliente> entities);

    ClienteResponseSummary entityToResponseSummary(Cliente entity);
    List<ClienteResponseSummary> entityListToResponseSummary(List<Cliente> entities);
}
