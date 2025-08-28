package sn.cmu.udam.service.mapper;

import org.mapstruct.*;
import sn.cmu.udam.domain.*;
import sn.cmu.udam.service.dto.ForfaitDTO;

/**
 * Mapper for the entity {@link Forfait} and its DTO {@link ForfaitDTO}.
 */
@Mapper(componentModel = "spring", uses = {})
public interface ForfaitMapper extends EntityMapper<ForfaitDTO, Forfait> {
    default Forfait fromId(Long id) {
        if (id == null) {
            return null;
        }
        Forfait forfait = new Forfait();
        forfait.setId(id);
        return forfait;
    }
}
