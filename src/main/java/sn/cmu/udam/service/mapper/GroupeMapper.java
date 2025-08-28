package sn.cmu.udam.service.mapper;

import org.mapstruct.*;
import sn.cmu.udam.domain.*;
import sn.cmu.udam.service.dto.GroupeDTO;

/**
 * Mapper for the entity {@link Groupe} and its DTO {@link GroupeDTO}.
 */
@Mapper(componentModel = "spring", uses = { TypeGroupeMapper.class, TypeBeneficiaireMapper.class })

public interface GroupeMapper extends EntityMapper<GroupeDTO, Groupe> {
    @Mapping(target = "typeBeneficiaire", source = "typeBeneficiaire")
    @Mapping(target = "typeGroupe", source = "typeGroupe")

    GroupeDTO toDto(Groupe s);
   /* //Mapping entre Groupe et Beneficiaire
    GroupeDTO toDtoId1(Groupe s1);*/

    @Named("id")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    GroupeDTO toDtoId(Groupe groupe);

    @Named("denomination")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "denomination", source = "denomination")
    @Mapping(target = "typeGroupe", source = "typeGroupe")

    GroupeDTO toDtoDenomination(Groupe groupe);
}
