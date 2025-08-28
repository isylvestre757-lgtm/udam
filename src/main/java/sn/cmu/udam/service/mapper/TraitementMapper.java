package sn.cmu.udam.service.mapper;

import org.mapstruct.*;
import sn.cmu.udam.domain.*;
import sn.cmu.udam.service.dto.TraitementDTO;

/**
 * Mapper for the entity {@link Traitement} and its DTO {@link TraitementDTO}.
 */
@Mapper(componentModel = "spring", uses = { TypeTraitementMapper.class })
public interface TraitementMapper extends EntityMapper<TraitementDTO, Traitement> {
    @Mapping(target = "typeTraitement", source = "typeTraitement", qualifiedByName = "id")
    TraitementDTO toDto(Traitement s);

    @Named("id")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    TraitementDTO toDtoId(Traitement traitement);
}
