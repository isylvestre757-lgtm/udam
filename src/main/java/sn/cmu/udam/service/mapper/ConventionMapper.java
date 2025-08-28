package sn.cmu.udam.service.mapper;

import org.mapstruct.*;
import sn.cmu.udam.domain.*;
import sn.cmu.udam.service.dto.ConventionDTO;

/**
 * Mapper for the entity {@link Convention} and its DTO {@link ConventionDTO}.
 */
@Mapper(componentModel = "spring", uses = {})
public interface ConventionMapper extends EntityMapper<ConventionDTO, Convention> {
    @Named("id")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    ConventionDTO toDtoId(Convention convention);

    default Convention fromId(Long id) {
        if (id == null) {
            return null;
        }
        Convention convention = new Convention();
        convention.setId(id);
        return convention;
    }

}
