package sn.cmu.udam.service.mapper;

import org.mapstruct.*;
import sn.cmu.udam.domain.*;
import sn.cmu.udam.service.dto.TransfertDTO;

/**
 * Mapper for the entity {@link Transfert} and its DTO {@link TransfertDTO}.
 */
@Mapper(componentModel = "spring", uses = { BeneficiaireMapper.class, GroupeMapper.class })
public interface TransfertMapper extends EntityMapper<TransfertDTO, Transfert> {
    @Mapping(target = "beneficiaire", source = "beneficiaire")
    @Mapping(target = "groupe", source = "groupe")
    TransfertDTO toDto(Transfert s);
}
