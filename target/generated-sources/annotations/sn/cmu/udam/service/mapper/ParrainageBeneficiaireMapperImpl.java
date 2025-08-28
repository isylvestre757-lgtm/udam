package sn.cmu.udam.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import sn.cmu.udam.domain.ParrainageBeneficiaire;
import sn.cmu.udam.service.dto.ParrainageBeneficiaireDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-28T16:47:55+0000",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.42.50.v20250729-0351, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class ParrainageBeneficiaireMapperImpl implements ParrainageBeneficiaireMapper {

    @Autowired
    private ParrainageMapper parrainageMapper;
    @Autowired
    private BeneficiaireSunuMapper beneficiaireSunuMapper;

    @Override
    public List<ParrainageBeneficiaire> toEntity(List<ParrainageBeneficiaireDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<ParrainageBeneficiaire> list = new ArrayList<ParrainageBeneficiaire>( dtoList.size() );
        for ( ParrainageBeneficiaireDTO parrainageBeneficiaireDTO : dtoList ) {
            list.add( toEntity( parrainageBeneficiaireDTO ) );
        }

        return list;
    }

    @Override
    public List<ParrainageBeneficiaireDTO> toDto(List<ParrainageBeneficiaire> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<ParrainageBeneficiaireDTO> list = new ArrayList<ParrainageBeneficiaireDTO>( entityList.size() );
        for ( ParrainageBeneficiaire parrainageBeneficiaire : entityList ) {
            list.add( toDto( parrainageBeneficiaire ) );
        }

        return list;
    }

    @Override
    public void partialUpdate(ParrainageBeneficiaire entity, ParrainageBeneficiaireDTO dto) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getId() != null ) {
            entity.setId( dto.getId() );
        }
        if ( dto.getEtatParrainageBeneficiaire() != null ) {
            entity.setEtatParrainageBeneficiaire( dto.getEtatParrainageBeneficiaire() );
        }
        if ( dto.getParrainage() != null ) {
            entity.setParrainage( parrainageMapper.toEntity( dto.getParrainage() ) );
        }
        if ( dto.getBeneficiaireSunu() != null ) {
            entity.setBeneficiaireSunu( beneficiaireSunuMapper.toEntity( dto.getBeneficiaireSunu() ) );
        }
    }

    @Override
    public ParrainageBeneficiaireDTO toDto(ParrainageBeneficiaire parrainageBeneficiaire) {
        if ( parrainageBeneficiaire == null ) {
            return null;
        }

        ParrainageBeneficiaireDTO parrainageBeneficiaireDTO = new ParrainageBeneficiaireDTO();

        parrainageBeneficiaireDTO.setParrainage( parrainageMapper.toDto( parrainageBeneficiaire.getParrainage() ) );
        parrainageBeneficiaireDTO.setBeneficiaireSunu( beneficiaireSunuMapper.toDto( parrainageBeneficiaire.getBeneficiaireSunu() ) );
        parrainageBeneficiaireDTO.setId( parrainageBeneficiaire.getId() );
        parrainageBeneficiaireDTO.setEtatParrainageBeneficiaire( parrainageBeneficiaire.getEtatParrainageBeneficiaire() );

        return parrainageBeneficiaireDTO;
    }

    @Override
    public ParrainageBeneficiaire toEntity(ParrainageBeneficiaireDTO parrainageBeneficiaireDTO) {
        if ( parrainageBeneficiaireDTO == null ) {
            return null;
        }

        ParrainageBeneficiaire parrainageBeneficiaire = new ParrainageBeneficiaire();

        parrainageBeneficiaire.setParrainage( parrainageMapper.toEntity( parrainageBeneficiaireDTO.getParrainage() ) );
        parrainageBeneficiaire.setBeneficiaireSunu( beneficiaireSunuMapper.toEntity( parrainageBeneficiaireDTO.getBeneficiaireSunu() ) );
        parrainageBeneficiaire.setId( parrainageBeneficiaireDTO.getId() );
        parrainageBeneficiaire.setEtatParrainageBeneficiaire( parrainageBeneficiaireDTO.getEtatParrainageBeneficiaire() );

        return parrainageBeneficiaire;
    }
}
