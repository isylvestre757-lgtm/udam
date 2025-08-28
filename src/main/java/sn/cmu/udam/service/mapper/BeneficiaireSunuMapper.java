package sn.cmu.udam.service.mapper;

import sn.cmu.udam.domain.*;
import sn.cmu.udam.service.dto.BeneficiaireSunuDTO;

import org.mapstruct.*;

/**
 * Mapper for the entity BeneficiaireSunu and its DTO BeneficiaireSunuDTO.
 */
@Mapper(componentModel = "spring", uses = {})
public interface BeneficiaireSunuMapper extends EntityMapper<BeneficiaireSunuDTO, BeneficiaireSunu> {



    default BeneficiaireSunu fromId(Long id) {
        if (id == null) {
            return null;
        }
        BeneficiaireSunu beneficiaireSunu = new BeneficiaireSunu();
        beneficiaireSunu.setId(id);
        return beneficiaireSunu;
    }
}
