package sn.cmu.udam.service.mapper;

import org.mapstruct.*;
import sn.cmu.udam.domain.*;
import sn.cmu.udam.service.dto.CotisationDTO;

/**
 * Mapper for the entity {@link Cotisation} and its DTO {@link CotisationDTO}.
 */
@Mapper(componentModel = "spring", uses = { TypeBeneficiaireMapper.class, BeneficiaireMapper.class,
        IntervalleMapper.class, AdhesionMapper.class })
public interface CotisationMapper extends EntityMapper<CotisationDTO, Cotisation> {
    @Mapping(target = "typeBeneficiaire", source = "typeBeneficiaire")
    @Mapping(target = "beneficiaire", source = "beneficiaire")
    @Mapping(target = "adhesion", source = "adhesion")

    CotisationDTO toDto(Cotisation s);

    @Named("id")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    CotisationDTO toDtoId(Cotisation cotisation);
}
