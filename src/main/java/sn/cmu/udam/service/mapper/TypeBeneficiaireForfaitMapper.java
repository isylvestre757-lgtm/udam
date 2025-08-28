package sn.cmu.udam.service.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import sn.cmu.udam.domain.TypeBeneficiaireForfait;
import sn.cmu.udam.service.dto.TypeBeneficiaireForfaitDTO;

/**
 * Mapper for the entity {@link TypeBeneficiaireForfait} and its DTO {@link TypeBeneficiaireForfaitDTO}.
 */
@Mapper(componentModel = "spring", uses = { TypeBeneficiaireMapper.class })
public interface TypeBeneficiaireForfaitMapper extends EntityMapper<TypeBeneficiaireForfaitDTO, TypeBeneficiaireForfait> {
    @Mapping(target = "typeBeneficiaire", source = "typeBeneficiaire")
    TypeBeneficiaireForfaitDTO toDto(TypeBeneficiaireForfait s);

    @Named("id")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    TypeBeneficiaireForfaitDTO toDtoId(TypeBeneficiaireForfait forfaitForfait);
}
