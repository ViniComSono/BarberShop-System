package com.System.BarberShop.infrastructure.adapter.out.mappers;
import com.System.BarberShop.domain.model.Pausa;
import com.System.BarberShop.infrastructure.adapter.in.dto.request.PausaRecorrenteRequest;
import com.System.BarberShop.infrastructure.adapter.in.dto.request.PausaRecorrenteUpdate;
import com.System.BarberShop.infrastructure.adapter.in.dto.request.PausaRequest;
import com.System.BarberShop.infrastructure.adapter.in.dto.request.PausaUpdate;
import com.System.BarberShop.infrastructure.adapter.in.dto.response.PausaResponseSummary;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.Mapping;
import org.mapstruct.NullValuePropertyMappingStrategy;
import java.util.List;

@Mapper(componentModel = "spring")
public interface PausaWebMapper {
    @Mapping(target = "pausaId", ignore = true)
    @Mapping(target = "funcionario", ignore = true)
    @Mapping(target = "horaInicioRecorrente", ignore = true)
    @Mapping(target = "horaFimRecorrente", ignore = true)
    @Mapping(target = "diasRecorrentes", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "recorrente", constant = "false")
    Pausa requestToEntity(PausaRequest request);

    @Mapping(target = "pausaId", ignore = true)
    @Mapping(target = "funcionario", ignore = true)
    @Mapping(target = "horaInicio", ignore = true)
    @Mapping(target = "horaFim", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "recorrente", constant = "true")
    Pausa requestToEntity(PausaRecorrenteRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "pausaId", ignore = true)
    @Mapping(target = "funcionario", ignore = true)
    @Mapping(target = "horaInicioRecorrente", ignore = true)
    @Mapping(target = "horaFimRecorrente", ignore = true)
    @Mapping(target = "diasRecorrentes", ignore = true)
    @Mapping(target = "recorrente", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntity(PausaUpdate request, @MappingTarget Pausa entity);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "pausaId", ignore = true)
    @Mapping(target = "funcionario", ignore = true)
    @Mapping(target = "horaInicio", ignore = true)
    @Mapping(target = "horaFim", ignore = true)
    @Mapping(target = "recorrente", constant = "true")
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntity(PausaRecorrenteUpdate request, @MappingTarget Pausa entity);

    @Mapping(source = "funcionario.funcionarioId", target = "funcionarioId")
    PausaResponseSummary entityToResponse(Pausa pausa);
    List<PausaResponseSummary> entityListToResponse(List<Pausa> pausas);
}
