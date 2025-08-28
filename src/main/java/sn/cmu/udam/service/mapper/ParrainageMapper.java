package sn.cmu.udam.service.mapper;

import sn.cmu.udam.domain.*;
import sn.cmu.udam.service.dto.ParrainageDTO;

import org.mapstruct.*;

/**
 * Mapper for the entity Parrainage and its DTO ParrainageDTO.
 */
@Mapper(componentModel = "spring", uses = {ParrainMapper.class})
public interface ParrainageMapper extends EntityMapper<ParrainageDTO, Parrainage> {

    @Mapping(source = "parrain", target = "parrain")
    ParrainageDTO toDto(Parrainage parrainage);

    @Mapping(source = "parrain", target = "parrain")
    Parrainage toEntity(ParrainageDTO parrainageDTO);

    default Parrainage fromId(Long id) {
        if (id == null) {
            return null;
        }
        Parrainage parrainage = new Parrainage();
        parrainage.setId(id);
        return parrainage;
    }
}
