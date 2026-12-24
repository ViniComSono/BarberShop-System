package com.System.BarberShop.infrastructure.adapter.out.mappers;

import com.System.BarberShop.domain.model.Funcionario;
import com.System.BarberShop.infrastructure.adapter.in.dto.request.FuncionarioRequest;
import com.System.BarberShop.infrastructure.adapter.in.dto.request.FuncionarioUpdate;
import com.System.BarberShop.infrastructure.adapter.in.dto.response.FuncionarioResponse;
import com.System.BarberShop.infrastructure.adapter.in.dto.response.FuncionarioResponseSummary;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import java.util.List;

@Mapper(
        componentModel = "spring",
        uses = {AgendamentoWebMapper.class, ExpedienteWebMapper.class, PausaWebMapper.class}
)
public interface FuncionarioWebMapper {
    @Mapping(target = "funcionarioId", ignore = true)
    @Mapping(target = "agendamentoList", ignore = true)
    @Mapping(target = "expedienteList", ignore = true)
    @Mapping(target = "pausaList", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Funcionario requestToEntity(FuncionarioRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "funcionarioId", ignore = true)
    @Mapping(target = "agendamentoList", ignore = true)
    @Mapping(target = "expedienteList", ignore = true)
    @Mapping(target = "pausaList", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntity(FuncionarioUpdate request, @MappingTarget Funcionario entity);

    FuncionarioResponse entityToResponse(Funcionario entity);
    List<FuncionarioResponse> entityListToResponse(List<Funcionario> entities);
    FuncionarioResponseSummary entityToResponseSummary(Funcionario entity);
    List<FuncionarioResponseSummary> entityListToResponseSummary(List<Funcionario> entities);
}
