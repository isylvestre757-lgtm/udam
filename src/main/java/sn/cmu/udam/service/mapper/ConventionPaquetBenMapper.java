package sn.cmu.udam.service.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import sn.cmu.udam.domain.ConventionPaquetBen;
import sn.cmu.udam.service.dto.ConventionPaquetBenDTO;


/**
 * Mapper for the entity {@link ConventionPaquetBen} and its DTO {@link ConventionPaquetBenDTO}.
 */
@Mapper(componentModel = "spring", uses = { ConventionMapper.class })
public interface ConventionPaquetBenMapper extends EntityMapper<ConventionPaquetBenDTO, ConventionPaquetBen> {
    @Mapping(target = "convention", source = "convention")
    ConventionPaquetBenDTO toDto(ConventionPaquetBen s);

    @Named("id")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    ConventionPaquetBenDTO toDtoId(ConventionPaquetBen conventionPaquetBen);
}
