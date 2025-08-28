package sn.cmu.udam.service.mapper;

import org.mapstruct.*;
import sn.cmu.udam.domain.*;
import sn.cmu.udam.service.dto.VisiteDTO;

/**
 * Mapper for the entity {@link Visite} and its DTO {@link VisiteDTO}.
 */
@Mapper(componentModel = "spring", uses = {})
public interface VisiteMapper extends EntityMapper<VisiteDTO, Visite> {
    @Named("id")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    VisiteDTO toDtoId(Visite visite);
}
