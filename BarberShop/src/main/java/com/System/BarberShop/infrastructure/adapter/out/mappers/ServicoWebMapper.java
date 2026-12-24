package com.System.BarberShop.infrastructure.adapter.out.mappers;
import com.System.BarberShop.domain.model.Servico;
import com.System.BarberShop.infrastructure.adapter.in.dto.request.ServicoRequest;
import com.System.BarberShop.infrastructure.adapter.in.dto.request.ServicoUpdate;
import com.System.BarberShop.infrastructure.adapter.in.dto.response.ServicoResponse;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import java.util.List;

@Mapper(componentModel = "spring")
public interface ServicoWebMapper{
    @Mapping(target = "servicoId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
     Servico requestToEntity(ServicoRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "servicoId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Servico updateToEntity(ServicoUpdate request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "servicoId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntity(ServicoUpdate request, @MappingTarget Servico entity);

    ServicoResponse entityToResponse(Servico entity);
    List<ServicoResponse> entityListToResponse(List<Servico> entity);
}
