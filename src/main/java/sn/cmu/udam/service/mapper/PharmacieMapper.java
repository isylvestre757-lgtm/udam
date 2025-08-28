package sn.cmu.udam.service.mapper;

import org.mapstruct.*;
import sn.cmu.udam.domain.*;
import sn.cmu.udam.service.dto.PharmacieDTO;

/**
 * Mapper for the entity {@link Pharmacie} and its DTO {@link PharmacieDTO}.
 */
@Mapper(componentModel = "spring", uses = {})
public interface PharmacieMapper extends EntityMapper<PharmacieDTO, Pharmacie> {
    @Named("id")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    PharmacieDTO toDtoId(Pharmacie pharmacie);
}
