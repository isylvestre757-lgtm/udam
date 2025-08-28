package sn.cmu.udam.service.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import sn.cmu.udam.domain.TypeBeneficiairePaquetSoin;
import sn.cmu.udam.service.dto.TypeBeneficiairePaquetSoinsDTO;

/**
 * Mapper for the entity {@link TypeBeneficiairePaquetSoin} and its DTO {@link TypeBeneficiairePaquetSoinsDTO}.
 */
@Mapper(componentModel = "spring", uses = { TypeBeneficiaireMapper.class })
public interface TypeBeneficiairePaquetSoinMapper extends EntityMapper<TypeBeneficiairePaquetSoinsDTO, TypeBeneficiairePaquetSoin> {

    @Mapping(target = "typeBeneficiaire", source = "typeBeneficiaire")
    TypeBeneficiairePaquetSoinsDTO toDto(TypeBeneficiairePaquetSoin s);

    @Named("id")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    TypeBeneficiairePaquetSoinsDTO toDtoId(TypeBeneficiairePaquetSoin typeBeneficiairePaquetSoin);
}
