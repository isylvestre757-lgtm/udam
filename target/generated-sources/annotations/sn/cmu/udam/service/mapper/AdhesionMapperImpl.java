package sn.cmu.udam.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import sn.cmu.udam.domain.Adhesion;
import sn.cmu.udam.domain.enumeration.Sexe;
import sn.cmu.udam.service.dto.AdhesionDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-28T16:47:54+0000",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.42.50.v20250729-0351, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class AdhesionMapperImpl implements AdhesionMapper {

    @Autowired
    private GroupeMapper groupeMapper;
    @Autowired
    private RelationMapper relationMapper;
    @Autowired
    private TypeBeneficiaireMapper typeBeneficiaireMapper;
    @Autowired
    private TypeGroupeMapper typeGroupeMapper;

    @Override
    public List<Adhesion> toEntity(List<AdhesionDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<Adhesion> list = new ArrayList<Adhesion>( dtoList.size() );
        for ( AdhesionDTO adhesionDTO : dtoList ) {
            list.add( toEntity( adhesionDTO ) );
        }

        return list;
    }

    @Override
    public List<AdhesionDTO> toDto(List<Adhesion> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<AdhesionDTO> list = new ArrayList<AdhesionDTO>( entityList.size() );
        for ( Adhesion adhesion : entityList ) {
            list.add( toDto( adhesion ) );
        }

        return list;
    }

    @Override
    public void partialUpdate(Adhesion entity, AdhesionDTO dto) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getNumeroRNU() != null ) {
            entity.setNumeroRNU( dto.getNumeroRNU() );
        }
        if ( dto.getId() != null ) {
            entity.id( dto.getId() );
        }
        if ( dto.getDateAdhesion() != null ) {
            entity.setDateAdhesion( dto.getDateAdhesion() );
        }
        if ( dto.getNbrMembreInsert() != null ) {
            entity.setNbrMembreInsert( dto.getNbrMembreInsert() );
        }
        if ( dto.getNbrAdherent() != null ) {
            entity.setNbrAdherent( dto.getNbrAdherent() );
        }
        if ( dto.getPrenom() != null ) {
            entity.setPrenom( dto.getPrenom() );
        }
        if ( dto.getNom() != null ) {
            entity.setNom( dto.getNom() );
        }
        if ( dto.getSexe() != null ) {
            entity.setSexe( dto.getSexe().name() );
        }
        if ( dto.getDateNaissance() != null ) {
            entity.setDateNaissance( dto.getDateNaissance() );
        }
        if ( dto.getLieuNaissance() != null ) {
            entity.setLieuNaissance( dto.getLieuNaissance() );
        }
        if ( dto.getTypePiece() != null ) {
            entity.setTypePiece( dto.getTypePiece() );
        }
        if ( dto.getNumeroPiece() != null ) {
            entity.setNumeroPiece( dto.getNumeroPiece() );
        }
        if ( dto.getEmail() != null ) {
            entity.setEmail( dto.getEmail() );
        }
        if ( dto.getTelephone() != null ) {
            entity.setTelephone( dto.getTelephone() );
        }
        if ( dto.getAdresse() != null ) {
            entity.setAdresse( dto.getAdresse() );
        }
        if ( dto.getEcritureComptable() != null ) {
            entity.setEcritureComptable( dto.getEcritureComptable() );
        }
        if ( dto.getEstPaye() != null ) {
            entity.setEstPaye( dto.getEstPaye() );
        }
        if ( dto.getNbrMembre() != null ) {
            entity.setNbrMembre( dto.getNbrMembre() );
        }
        if ( dto.getStructureId() != null ) {
            entity.setStructureId( dto.getStructureId() );
        }
        if ( dto.getUserInsertId() != null ) {
            entity.setUserInsertId( dto.getUserInsertId() );
        }
        if ( dto.getUserUpdateId() != null ) {
            entity.setUserUpdateId( dto.getUserUpdateId() );
        }
        if ( dto.getDateInsert() != null ) {
            entity.setDateInsert( dto.getDateInsert() );
        }
        if ( dto.getDateUpdate() != null ) {
            entity.setDateUpdate( dto.getDateUpdate() );
        }
        if ( dto.getCodeRegion() != null ) {
            entity.setCodeRegion( dto.getCodeRegion() );
        }
        if ( dto.getGroupe() != null ) {
            entity.setGroupe( groupeMapper.toEntity( dto.getGroupe() ) );
        }
        if ( dto.getDateDebutc() != null ) {
            entity.setDateDebutc( dto.getDateDebutc() );
        }
        if ( dto.getDateFinc() != null ) {
            entity.setDateFinc( dto.getDateFinc() );
        }
        if ( dto.getRelation() != null ) {
            entity.setRelation( relationMapper.toEntity( dto.getRelation() ) );
        }
        if ( dto.getDenomination() != null ) {
            entity.setDenomination( dto.getDenomination() );
        }
        if ( dto.getTypeBeneficiaire() != null ) {
            entity.setTypeBeneficiaire( typeBeneficiaireMapper.toEntity( dto.getTypeBeneficiaire() ) );
        }
        if ( dto.getTypeGroupe() != null ) {
            entity.setTypeGroupe( typeGroupeMapper.toEntity( dto.getTypeGroupe() ) );
        }
        if ( dto.getMontantAcompte() != null ) {
            entity.setMontantAcompte( dto.getMontantAcompte() );
        }
        if ( dto.getAdhesionType() != null ) {
            entity.setAdhesionType( dto.getAdhesionType() );
        }
        if ( dto.getReference() != null ) {
            entity.setReference( dto.getReference() );
        }
        if ( dto.getIdOffLine() != null ) {
            entity.setIdOffLine( dto.getIdOffLine() );
        }
        if ( dto.getIdRegion() != null ) {
            entity.setIdRegion( dto.getIdRegion() );
        }
        if ( dto.getIdDepartement() != null ) {
            entity.setIdDepartement( dto.getIdDepartement() );
        }
    }

    @Override
    public AdhesionDTO toDto(Adhesion s) {
        if ( s == null ) {
            return null;
        }

        AdhesionDTO adhesionDTO = new AdhesionDTO();

        adhesionDTO.setGroupe( groupeMapper.toDto( s.getGroupe() ) );
        adhesionDTO.setTypeGroupe( typeGroupeMapper.toDto( s.getTypeGroupe() ) );
        adhesionDTO.setTypeBeneficiaire( typeBeneficiaireMapper.toDto( s.getTypeBeneficiaire() ) );
        adhesionDTO.setRelation( relationMapper.toDto( s.getRelation() ) );
        adhesionDTO.setId( s.getId() );
        adhesionDTO.setDateAdhesion( s.getDateAdhesion() );
        adhesionDTO.setNbrMembre( s.getNbrMembre() );
        adhesionDTO.setNbrMembreInsert( s.getNbrMembreInsert() );
        adhesionDTO.setNbrAdherent( s.getNbrAdherent() );
        adhesionDTO.setPrenom( s.getPrenom() );
        adhesionDTO.setNom( s.getNom() );
        adhesionDTO.setAdresse( s.getAdresse() );
        if ( s.getSexe() != null ) {
            adhesionDTO.setSexe( Enum.valueOf( Sexe.class, s.getSexe() ) );
        }
        adhesionDTO.setEmail( s.getEmail() );
        adhesionDTO.setTelephone( s.getTelephone() );
        adhesionDTO.setLieuNaissance( s.getLieuNaissance() );
        adhesionDTO.setDateNaissance( s.getDateNaissance() );
        adhesionDTO.setTypePiece( s.getTypePiece() );
        adhesionDTO.setNumeroPiece( s.getNumeroPiece() );
        adhesionDTO.setDenomination( s.getDenomination() );
        adhesionDTO.setMontantAcompte( s.getMontantAcompte() );
        adhesionDTO.setEstPaye( s.getEstPaye() );
        adhesionDTO.setEcritureComptable( s.getEcritureComptable() );
        adhesionDTO.setStructureId( s.getStructureId() );
        adhesionDTO.setUserInsertId( s.getUserInsertId() );
        adhesionDTO.setUserUpdateId( s.getUserUpdateId() );
        adhesionDTO.setDateInsert( s.getDateInsert() );
        adhesionDTO.setDateUpdate( s.getDateUpdate() );
        adhesionDTO.setCodeRegion( s.getCodeRegion() );
        adhesionDTO.setDateDebutc( s.getDateDebutc() );
        adhesionDTO.setDateFinc( s.getDateFinc() );
        adhesionDTO.setNumeroRNU( s.getNumeroRNU() );
        adhesionDTO.setAdhesionType( s.getAdhesionType() );
        adhesionDTO.setReference( s.getReference() );
        adhesionDTO.setIdOffLine( s.getIdOffLine() );
        adhesionDTO.setIdRegion( s.getIdRegion() );
        adhesionDTO.setIdDepartement( s.getIdDepartement() );

        return adhesionDTO;
    }

    @Override
    public Adhesion toEntity(AdhesionDTO adhesionDTO) {
        if ( adhesionDTO == null ) {
            return null;
        }

        Adhesion adhesion = new Adhesion();

        adhesion.setNumeroRNU( adhesionDTO.getNumeroRNU() );
        adhesion.id( adhesionDTO.getId() );
        adhesion.setDateAdhesion( adhesionDTO.getDateAdhesion() );
        adhesion.setNbrMembreInsert( adhesionDTO.getNbrMembreInsert() );
        adhesion.setNbrAdherent( adhesionDTO.getNbrAdherent() );
        adhesion.setPrenom( adhesionDTO.getPrenom() );
        adhesion.setNom( adhesionDTO.getNom() );
        if ( adhesionDTO.getSexe() != null ) {
            adhesion.setSexe( adhesionDTO.getSexe().name() );
        }
        adhesion.setDateNaissance( adhesionDTO.getDateNaissance() );
        adhesion.setLieuNaissance( adhesionDTO.getLieuNaissance() );
        adhesion.setTypePiece( adhesionDTO.getTypePiece() );
        adhesion.setNumeroPiece( adhesionDTO.getNumeroPiece() );
        adhesion.setEmail( adhesionDTO.getEmail() );
        adhesion.setTelephone( adhesionDTO.getTelephone() );
        adhesion.setAdresse( adhesionDTO.getAdresse() );
        adhesion.setEcritureComptable( adhesionDTO.getEcritureComptable() );
        adhesion.setEstPaye( adhesionDTO.getEstPaye() );
        adhesion.setNbrMembre( adhesionDTO.getNbrMembre() );
        adhesion.setStructureId( adhesionDTO.getStructureId() );
        adhesion.setUserInsertId( adhesionDTO.getUserInsertId() );
        adhesion.setUserUpdateId( adhesionDTO.getUserUpdateId() );
        adhesion.setDateInsert( adhesionDTO.getDateInsert() );
        adhesion.setDateUpdate( adhesionDTO.getDateUpdate() );
        adhesion.setCodeRegion( adhesionDTO.getCodeRegion() );
        adhesion.setGroupe( groupeMapper.toEntity( adhesionDTO.getGroupe() ) );
        adhesion.setDateDebutc( adhesionDTO.getDateDebutc() );
        adhesion.setDateFinc( adhesionDTO.getDateFinc() );
        adhesion.setRelation( relationMapper.toEntity( adhesionDTO.getRelation() ) );
        adhesion.setDenomination( adhesionDTO.getDenomination() );
        adhesion.setTypeBeneficiaire( typeBeneficiaireMapper.toEntity( adhesionDTO.getTypeBeneficiaire() ) );
        adhesion.setTypeGroupe( typeGroupeMapper.toEntity( adhesionDTO.getTypeGroupe() ) );
        adhesion.setMontantAcompte( adhesionDTO.getMontantAcompte() );
        adhesion.setAdhesionType( adhesionDTO.getAdhesionType() );
        adhesion.setReference( adhesionDTO.getReference() );
        adhesion.setIdOffLine( adhesionDTO.getIdOffLine() );
        adhesion.setIdRegion( adhesionDTO.getIdRegion() );
        adhesion.setIdDepartement( adhesionDTO.getIdDepartement() );

        return adhesion;
    }
}
