package sn.cmu.udam.service.mapper;

import org.mapstruct.*;
import sn.cmu.udam.domain.*;
import sn.cmu.udam.service.dto.TarificationForfaitaireDTO;

/**
 * Mapper for the entity {@link TarificationForfaitaire} and its DTO {@link TarificationForfaitaireDTO}.
 */
@Mapper(componentModel = "spring", uses = {})
public interface TarificationForfaitaireMapper extends EntityMapper<TarificationForfaitaireDTO, TarificationForfaitaire> {}
