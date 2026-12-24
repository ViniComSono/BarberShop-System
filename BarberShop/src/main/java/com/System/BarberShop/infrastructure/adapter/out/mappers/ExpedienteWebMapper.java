package com.System.BarberShop.infrastructure.adapter.out.mappers;

import com.System.BarberShop.domain.model.Expediente;
import com.System.BarberShop.infrastructure.adapter.in.dto.request.ExpedienteRequest;
import com.System.BarberShop.infrastructure.adapter.in.dto.request.ExpedienteUpdate;
import com.System.BarberShop.infrastructure.adapter.in.dto.response.ExpedienteResponseSummary;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import java.util.List;

@Mapper(componentModel = "spring")
public interface ExpedienteWebMapper {
    @Mapping(target = "expedienteId", ignore = true)
    @Mapping(target = "funcionario", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Expediente requestToEntity(ExpedienteRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "expedienteId", ignore = true)
    @Mapping(target = "funcionario", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntity(ExpedienteUpdate request, @MappingTarget Expediente entity);

    @Mapping(source = "funcionario.funcionarioId", target = "funcionarioId")
    ExpedienteResponseSummary entityToResponse(Expediente entity);
    List<ExpedienteResponseSummary> entityListToResponse(List<Expediente> entities);
}
