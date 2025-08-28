package sn.cmu.udam.service.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import sn.cmu.udam.domain.ConventionForfait;
import sn.cmu.udam.service.dto.ConventionForfaitDTO;


/**
 * Mapper for the entity {@link ConventionForfait} and its DTO {@link ConventionForfaitDTO}.
 */
@Mapper(componentModel = "spring", uses = { ConventionMapper.class })
public interface ConventionForfaitMapper extends EntityMapper<ConventionForfaitDTO, ConventionForfait> {
    @Mapping(target = "convention", source = "convention")
    ConventionForfaitDTO toDto(ConventionForfait s);

    @Named("id")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    ConventionForfaitDTO toDtoId(ConventionForfait conventionForfait);
}
