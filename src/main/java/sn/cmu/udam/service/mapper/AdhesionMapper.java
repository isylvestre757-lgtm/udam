package sn.cmu.udam.service.mapper;

import org.mapstruct.*;
import sn.cmu.udam.domain.*;
import sn.cmu.udam.service.dto.AdhesionDTO;

/**
 * Mapper for the entity {@link Adhesion} and its DTO {@link AdhesionDTO}.
 */
@Mapper(componentModel = "spring", uses = {GroupeMapper.class, RelationMapper.class, TypeBeneficiaireMapper.class, TypeGroupeMapper.class})
public interface AdhesionMapper extends EntityMapper<AdhesionDTO, Adhesion> {

    @Mapping(target = "groupe", source = "groupe")
   // @Mapping(target = "cotisation", source = "cotisation")
    @Mapping(target = "typeGroupe", source = "typeGroupe")
    @Mapping(target = "typeBeneficiaire", source = "typeBeneficiaire")
    @Mapping(target = "relation", source = "relation")

    AdhesionDTO toDto(Adhesion s);

    Adhesion toEntity(AdhesionDTO adhesionDTO);
}
