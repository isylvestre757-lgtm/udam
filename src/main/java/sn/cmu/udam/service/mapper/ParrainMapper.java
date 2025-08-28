package sn.cmu.udam.service.mapper;

import sn.cmu.udam.domain.*;
import sn.cmu.udam.service.dto.ParrainDTO;

import org.mapstruct.*;

/**
 * Mapper for the entity Parrain and its DTO ParrainDTO.
 */
@Mapper(componentModel = "spring", uses = {})
public interface ParrainMapper extends EntityMapper<ParrainDTO, Parrain> {



    default Parrain fromId(Long id) {
        if (id == null) {
            return null;
        }
        Parrain parrain = new Parrain();
        parrain.setId(id);
        return parrain;
    }
}
