package sn.cmu.udam.service.mapper;

import org.mapstruct.*;
import sn.cmu.udam.domain.*;
import sn.cmu.udam.service.dto.TypeBeneficiaireDTO;

/**
 * Mapper for the entity {@link TypeBeneficiaire} and its DTO {@link TypeBeneficiaireDTO}.
 */
@Mapper(componentModel = "spring", uses = {PaquetSoinMapper.class})
public interface TypeBeneficiaireMapper extends EntityMapper<TypeBeneficiaireDTO, TypeBeneficiaire> {
    @Named("id")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "paquetSoin", source = "paquetSoin")
    TypeBeneficiaireDTO toDtoId(TypeBeneficiaire typeBeneficiaire);
}
