package sn.cmu.udam.service.mapper;

import org.mapstruct.*;
import sn.cmu.udam.domain.*;
import sn.cmu.udam.service.dto.HistoriqueDTO;

/**
 * Mapper for the entity {@link Historique} and its DTO {@link HistoriqueDTO}.
 */
@Mapper(componentModel = "spring", uses = {})
public interface HistoriqueMapper extends EntityMapper<HistoriqueDTO, Historique> {
    HistoriqueDTO toDto(Historique s);
}
