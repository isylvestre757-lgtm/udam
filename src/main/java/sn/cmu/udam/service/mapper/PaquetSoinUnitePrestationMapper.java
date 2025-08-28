package sn.cmu.udam.service.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import sn.cmu.udam.domain.PaquetSoinUnitePrestation;
import sn.cmu.udam.service.dto.PaquetSoinUnitePrestationDTO;

/**
 * Mapper for the entity {@link PaquetSoinUnitePrestation} and its DTO {@link PaquetSoinUnitePrestationDTO}.
 */
@Mapper(componentModel = "spring", uses = { PaquetSoinMapper.class })
public interface PaquetSoinUnitePrestationMapper extends EntityMapper<PaquetSoinUnitePrestationDTO, PaquetSoinUnitePrestation> {
    @Mapping(target = "paquetSoin", source = "paquetSoin")
    PaquetSoinUnitePrestationDTO toDto(PaquetSoinUnitePrestation s);

    @Named("id")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    PaquetSoinUnitePrestationDTO toDtoId(PaquetSoinUnitePrestation paquetSoinUnitePrestation);
}
