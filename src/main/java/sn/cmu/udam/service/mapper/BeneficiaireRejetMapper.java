package sn.cmu.udam.service.mapper;

import sn.cmu.udam.domain.*;
import sn.cmu.udam.service.dto.BeneficiaireRejetDTO;

import org.mapstruct.*;

/**
 * Mapper for the entity beneficiaireRejet and its DTO beneficiaireRejetDTO.
 */
@Mapper(componentModel = "spring", uses = {BeneficiaireMapper.class, MotifRejetBenefMapper.class})
public interface BeneficiaireRejetMapper extends EntityMapper<BeneficiaireRejetDTO, BeneficiaireRejet> {

    @Mapping(source = "beneficiaire", target = "beneficiaire")
    @Mapping(source = "motifRejetBenef", target = "motifRejetBenef")
    BeneficiaireRejetDTO toDto(BeneficiaireRejet beneficiaireRejet);

    @Mapping(source = "beneficiaire", target = "beneficiaire")
    @Mapping(source = "motifRejetBenef", target = "motifRejetBenef")
    BeneficiaireRejet toEntity(BeneficiaireRejetDTO beneficiaireRejetDTO);

    default BeneficiaireRejet fromId(Long id) {
        if (id == null) {
            return null;
        }
        BeneficiaireRejet beneficiaireRejet = new BeneficiaireRejet();
        beneficiaireRejet.setId(id);
        return beneficiaireRejet;
    }
}
