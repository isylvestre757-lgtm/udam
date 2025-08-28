package sn.cmu.udam.service.mapper;

import sn.cmu.udam.domain.*;
import sn.cmu.udam.service.dto.MotifRejetBenefDTO;

import org.mapstruct.*;

/**
 * Mapper for the entity MotifRejetBenef and its DTO MotifRejetBenefDTO.
 */
@Mapper(componentModel = "spring", uses = {})
public interface MotifRejetBenefMapper extends EntityMapper<MotifRejetBenefDTO, MotifRejetBenef> {



    default MotifRejetBenef fromId(Long id) {
        if (id == null) {
            return null;
        }
        MotifRejetBenef motifRejetBenef = new MotifRejetBenef();
        motifRejetBenef.setId(id);
        return motifRejetBenef;
    }
}
