package sn.cmu.udam.service.mapper;

import org.mapstruct.*;
import sn.cmu.udam.domain.*;
import sn.cmu.udam.service.dto.TypeTraitementDTO;

/**
 * Mapper for the entity {@link TypeTraitement} and its DTO {@link TypeTraitementDTO}.
 */
@Mapper(componentModel = "spring", uses = {})
public interface TypeTraitementMapper extends EntityMapper<TypeTraitementDTO, TypeTraitement> {
    @Named("id")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    TypeTraitementDTO toDtoId(TypeTraitement typeTraitement);
}
