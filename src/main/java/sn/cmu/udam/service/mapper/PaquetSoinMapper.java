package sn.cmu.udam.service.mapper;

import org.mapstruct.*;
import sn.cmu.udam.domain.*;
import sn.cmu.udam.service.dto.PaquetSoinDTO;

/**
 * Mapper for the entity {@link PaquetSoin} and its DTO {@link PaquetSoinDTO}.
 */
@Mapper(componentModel = "spring", uses = {})
public interface PaquetSoinMapper extends EntityMapper<PaquetSoinDTO, PaquetSoin> {
    default PaquetSoin fromId(Long id) {
        if (id == null) {
            return null;
        }
        PaquetSoin paquetSoin = new PaquetSoin();
        paquetSoin.setId(id);
        return paquetSoin;
    }
}
