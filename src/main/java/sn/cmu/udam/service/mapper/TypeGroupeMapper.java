package sn.cmu.udam.service.mapper;

import org.mapstruct.*;
import sn.cmu.udam.domain.*;
import sn.cmu.udam.service.dto.TypeGroupeDTO;

/**
 * Mapper for the entity {@link TypeGroupe} and its DTO {@link TypeGroupeDTO}.
 */
@Mapper(componentModel = "spring", uses = {})
public interface TypeGroupeMapper extends EntityMapper<TypeGroupeDTO, TypeGroupe> {
    @Named("id")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    TypeGroupeDTO toDtoId(TypeGroupe typeGroupe);

    @Named("libelle")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "libelle", source = "libelle")
    TypeGroupeDTO toDtoLibelle(TypeGroupe typeGroupe);
}
