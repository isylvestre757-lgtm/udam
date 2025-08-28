package sn.cmu.udam.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import sn.cmu.udam.domain.Parrainage;
import sn.cmu.udam.service.dto.ParrainageDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-28T16:47:54+0000",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.42.50.v20250729-0351, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class ParrainageMapperImpl implements ParrainageMapper {

    @Autowired
    private ParrainMapper parrainMapper;

    @Override
    public List<Parrainage> toEntity(List<ParrainageDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<Parrainage> list = new ArrayList<Parrainage>( dtoList.size() );
        for ( ParrainageDTO parrainageDTO : dtoList ) {
            list.add( toEntity( parrainageDTO ) );
        }

        return list;
    }

    @Override
    public List<ParrainageDTO> toDto(List<Parrainage> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<ParrainageDTO> list = new ArrayList<ParrainageDTO>( entityList.size() );
        for ( Parrainage parrainage : entityList ) {
            list.add( toDto( parrainage ) );
        }

        return list;
    }

    @Override
    public void partialUpdate(Parrainage entity, ParrainageDTO dto) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getTypeBeneficiaireId() != null ) {
            entity.setTypeBeneficiaireId( dto.getTypeBeneficiaireId() );
        }
        if ( dto.getTypeAdhesionId() != null ) {
            entity.setTypeAdhesionId( dto.getTypeAdhesionId() );
        }
        if ( dto.getPrenomContact() != null ) {
            entity.setPrenomContact( dto.getPrenomContact() );
        }
        if ( dto.getNomContact() != null ) {
            entity.setNomContact( dto.getNomContact() );
        }
        if ( dto.getTelephoneContact() != null ) {
            entity.setTelephoneContact( dto.getTelephoneContact() );
        }
        if ( dto.getAdresseContact() != null ) {
            entity.setAdresseContact( dto.getAdresseContact() );
        }
        if ( dto.getReference() != null ) {
            entity.setReference( dto.getReference() );
        }
        if ( dto.getId() != null ) {
            entity.setId( dto.getId() );
        }
        if ( dto.getMontantAdhesion() != null ) {
            entity.setMontantAdhesion( dto.getMontantAdhesion() );
        }
        if ( dto.getMontantCotisation() != null ) {
            entity.setMontantCotisation( dto.getMontantCotisation() );
        }
        if ( dto.getMoyenPaiement() != null ) {
            entity.setMoyenPaiement( dto.getMoyenPaiement() );
        }
        if ( dto.getNumeroTransaction() != null ) {
            entity.setNumeroTransaction( dto.getNumeroTransaction() );
        }
        if ( dto.getNombreBeneficiaire() != null ) {
            entity.setNombreBeneficiaire( dto.getNombreBeneficiaire() );
        }
        if ( dto.getDateParrainage() != null ) {
            entity.setDateParrainage( dto.getDateParrainage() );
        }
        if ( dto.getCodeMutuelle() != null ) {
            entity.setCodeMutuelle( dto.getCodeMutuelle() );
        }
        if ( dto.getEtatParrainage() != null ) {
            entity.setEtatParrainage( dto.getEtatParrainage() );
        }
        if ( dto.getParrain() != null ) {
            entity.setParrain( parrainMapper.toEntity( dto.getParrain() ) );
        }
        if ( dto.getIdRegion() != null ) {
            entity.setIdRegion( dto.getIdRegion() );
        }
        if ( dto.getIdDepartement() != null ) {
            entity.setIdDepartement( dto.getIdDepartement() );
        }
    }

    @Override
    public ParrainageDTO toDto(Parrainage parrainage) {
        if ( parrainage == null ) {
            return null;
        }

        ParrainageDTO parrainageDTO = new ParrainageDTO();

        parrainageDTO.setParrain( parrainMapper.toDto( parrainage.getParrain() ) );
        parrainageDTO.setId( parrainage.getId() );
        parrainageDTO.setTypeBeneficiaireId( parrainage.getTypeBeneficiaireId() );
        parrainageDTO.setTypeAdhesionId( parrainage.getTypeAdhesionId() );
        parrainageDTO.setPrenomContact( parrainage.getPrenomContact() );
        parrainageDTO.setNomContact( parrainage.getNomContact() );
        parrainageDTO.setTelephoneContact( parrainage.getTelephoneContact() );
        parrainageDTO.setAdresseContact( parrainage.getAdresseContact() );
        parrainageDTO.setReference( parrainage.getReference() );
        parrainageDTO.setMontantAdhesion( parrainage.getMontantAdhesion() );
        parrainageDTO.setMontantCotisation( parrainage.getMontantCotisation() );
        parrainageDTO.setMoyenPaiement( parrainage.getMoyenPaiement() );
        parrainageDTO.setNumeroTransaction( parrainage.getNumeroTransaction() );
        parrainageDTO.setNombreBeneficiaire( parrainage.getNombreBeneficiaire() );
        parrainageDTO.setDateParrainage( parrainage.getDateParrainage() );
        parrainageDTO.setCodeMutuelle( parrainage.getCodeMutuelle() );
        parrainageDTO.setEtatParrainage( parrainage.getEtatParrainage() );
        parrainageDTO.setIdRegion( parrainage.getIdRegion() );
        parrainageDTO.setIdDepartement( parrainage.getIdDepartement() );

        return parrainageDTO;
    }

    @Override
    public Parrainage toEntity(ParrainageDTO parrainageDTO) {
        if ( parrainageDTO == null ) {
            return null;
        }

        Parrainage parrainage = new Parrainage();

        parrainage.setParrain( parrainMapper.toEntity( parrainageDTO.getParrain() ) );
        parrainage.setTypeBeneficiaireId( parrainageDTO.getTypeBeneficiaireId() );
        parrainage.setTypeAdhesionId( parrainageDTO.getTypeAdhesionId() );
        parrainage.setPrenomContact( parrainageDTO.getPrenomContact() );
        parrainage.setNomContact( parrainageDTO.getNomContact() );
        parrainage.setTelephoneContact( parrainageDTO.getTelephoneContact() );
        parrainage.setAdresseContact( parrainageDTO.getAdresseContact() );
        parrainage.setReference( parrainageDTO.getReference() );
        parrainage.setId( parrainageDTO.getId() );
        parrainage.setMontantAdhesion( parrainageDTO.getMontantAdhesion() );
        parrainage.setMontantCotisation( parrainageDTO.getMontantCotisation() );
        parrainage.setMoyenPaiement( parrainageDTO.getMoyenPaiement() );
        parrainage.setNumeroTransaction( parrainageDTO.getNumeroTransaction() );
        parrainage.setNombreBeneficiaire( parrainageDTO.getNombreBeneficiaire() );
        parrainage.setDateParrainage( parrainageDTO.getDateParrainage() );
        parrainage.setCodeMutuelle( parrainageDTO.getCodeMutuelle() );
        parrainage.setEtatParrainage( parrainageDTO.getEtatParrainage() );
        parrainage.setIdRegion( parrainageDTO.getIdRegion() );
        parrainage.setIdDepartement( parrainageDTO.getIdDepartement() );

        return parrainage;
    }
}
