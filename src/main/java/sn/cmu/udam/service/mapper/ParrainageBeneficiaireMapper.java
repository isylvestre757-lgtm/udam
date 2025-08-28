package sn.cmu.udam.service.mapper;

import sn.cmu.udam.domain.*;
import sn.cmu.udam.service.dto.ParrainageBeneficiaireDTO;

import org.mapstruct.*;

/**
 * Mapper for the entity ParrainageBeneficiaire and its DTO ParrainageBeneficiaireDTO.
 */
@Mapper(componentModel = "spring", uses = {ParrainageMapper.class, BeneficiaireSunuMapper.class})
public interface ParrainageBeneficiaireMapper extends EntityMapper<ParrainageBeneficiaireDTO, ParrainageBeneficiaire> {

    @Mapping(source = "parrainage", target = "parrainage")
    @Mapping(source = "beneficiaireSunu", target = "beneficiaireSunu")
    ParrainageBeneficiaireDTO toDto(ParrainageBeneficiaire parrainageBeneficiaire);

    @Mapping(source = "parrainage", target = "parrainage")
    @Mapping(source = "beneficiaireSunu", target = "beneficiaireSunu")
    ParrainageBeneficiaire toEntity(ParrainageBeneficiaireDTO parrainageBeneficiaireDTO);

    default ParrainageBeneficiaire fromId(Long id) {
        if (id == null) {
            return null;
        }
        ParrainageBeneficiaire parrainageBeneficiaire = new ParrainageBeneficiaire();
        parrainageBeneficiaire.setId(id);
        return parrainageBeneficiaire;
    }
}
