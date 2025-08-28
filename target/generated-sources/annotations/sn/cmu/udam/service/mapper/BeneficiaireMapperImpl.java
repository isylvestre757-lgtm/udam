package sn.cmu.udam.service.mapper;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import sn.cmu.udam.domain.Beneficiaire;
import sn.cmu.udam.service.dto.BeneficiaireDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-28T16:47:54+0000",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.42.50.v20250729-0351, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class BeneficiaireMapperImpl implements BeneficiaireMapper {

    @Autowired
    private TypeBeneficiaireMapper typeBeneficiaireMapper;
    @Autowired
    private RelationMapper relationMapper;
    @Autowired
    private AdhesionMapper adhesionMapper;
    @Autowired
    private TitulaireMapper titulaireMapper;

    @Override
    public Beneficiaire toEntity(BeneficiaireDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Beneficiaire beneficiaire = new Beneficiaire();

        beneficiaire.id( dto.getId() );
        beneficiaire.setCode( dto.getCode() );
        beneficiaire.setAdherent( dto.getAdherent() );
        beneficiaire.setNom( dto.getNom() );
        beneficiaire.setPrenom( dto.getPrenom() );
        beneficiaire.setAdresse( dto.getAdresse() );
        beneficiaire.setEnceinte( dto.getEnceinte() );
        beneficiaire.setAligner( dto.getAligner() );
        beneficiaire.setCreatewhithadhesion( dto.getCreatewhithadhesion() );
        beneficiaire.setDateNaissance( dto.getDateNaissance() );
        beneficiaire.setLieuNaissance( dto.getLieuNaissance() );
        beneficiaire.setTelephone( dto.getTelephone() );
        beneficiaire.setEmail( dto.getEmail() );
        beneficiaire.setAutreRelation( dto.getAutreRelation() );
        beneficiaire.setSexe( dto.getSexe() );
        beneficiaire.setEtat( dto.getEtat() );
        beneficiaire.setStatut( dto.getStatut() );
        byte[] photo = dto.getPhoto();
        if ( photo != null ) {
            beneficiaire.setPhoto( Arrays.copyOf( photo, photo.length ) );
        }
        beneficiaire.setPhotoContentType( dto.getPhotoContentType() );
        beneficiaire.setNumeroPiece( dto.getNumeroPiece() );
        beneficiaire.setActivitePrincipal( dto.getActivitePrincipal() );
        beneficiaire.setStructureId( dto.getStructureId() );
        beneficiaire.setUserInsertId( dto.getUserInsertId() );
        beneficiaire.setUserUpdateId( dto.getUserUpdateId() );
        beneficiaire.setDateInsert( dto.getDateInsert() );
        beneficiaire.setDateUpdate( dto.getDateUpdate() );
        beneficiaire.setTypeBeneficiaire( typeBeneficiaireMapper.toEntity( dto.getTypeBeneficiaire() ) );
        beneficiaire.setTypePiece( dto.getTypePiece() );
        beneficiaire.setTrancheAge( dto.getTrancheAge() );
        beneficiaire.setDateDebutc( dto.getDateDebutc() );
        beneficiaire.setDateFinc( dto.getDateFinc() );
        beneficiaire.setRelation( relationMapper.toEntity( dto.getRelation() ) );
        beneficiaire.setAdhesion( adhesionMapper.toEntity( dto.getAdhesion() ) );
        beneficiaire.setTitulaire( titulaireMapper.toEntity( dto.getTitulaire() ) );
        beneficiaire.setCommune( dto.getCommune() );
        beneficiaire.setNumRNU( dto.getNumRNU() );
        beneficiaire.setReference( dto.getReference() );
        beneficiaire.setIdOffLine( dto.getIdOffLine() );
        beneficiaire.setRegionId( dto.getRegionId() );
        beneficiaire.setDepartementId( dto.getDepartementId() );
        beneficiaire.setNumeroCsu( dto.getNumeroCsu() );

        return beneficiaire;
    }

    @Override
    public List<Beneficiaire> toEntity(List<BeneficiaireDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<Beneficiaire> list = new ArrayList<Beneficiaire>( dtoList.size() );
        for ( BeneficiaireDTO beneficiaireDTO : dtoList ) {
            list.add( toEntity( beneficiaireDTO ) );
        }

        return list;
    }

    @Override
    public List<BeneficiaireDTO> toDto(List<Beneficiaire> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<BeneficiaireDTO> list = new ArrayList<BeneficiaireDTO>( entityList.size() );
        for ( Beneficiaire beneficiaire : entityList ) {
            list.add( toDto( beneficiaire ) );
        }

        return list;
    }

    @Override
    public void partialUpdate(Beneficiaire entity, BeneficiaireDTO dto) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getId() != null ) {
            entity.id( dto.getId() );
        }
        if ( dto.getCode() != null ) {
            entity.setCode( dto.getCode() );
        }
        if ( dto.getAdherent() != null ) {
            entity.setAdherent( dto.getAdherent() );
        }
        if ( dto.getNom() != null ) {
            entity.setNom( dto.getNom() );
        }
        if ( dto.getPrenom() != null ) {
            entity.setPrenom( dto.getPrenom() );
        }
        if ( dto.getAdresse() != null ) {
            entity.setAdresse( dto.getAdresse() );
        }
        if ( dto.getEnceinte() != null ) {
            entity.setEnceinte( dto.getEnceinte() );
        }
        if ( dto.getAligner() != null ) {
            entity.setAligner( dto.getAligner() );
        }
        if ( dto.getCreatewhithadhesion() != null ) {
            entity.setCreatewhithadhesion( dto.getCreatewhithadhesion() );
        }
        if ( dto.getDateNaissance() != null ) {
            entity.setDateNaissance( dto.getDateNaissance() );
        }
        if ( dto.getLieuNaissance() != null ) {
            entity.setLieuNaissance( dto.getLieuNaissance() );
        }
        if ( dto.getTelephone() != null ) {
            entity.setTelephone( dto.getTelephone() );
        }
        if ( dto.getEmail() != null ) {
            entity.setEmail( dto.getEmail() );
        }
        if ( dto.getAutreRelation() != null ) {
            entity.setAutreRelation( dto.getAutreRelation() );
        }
        if ( dto.getSexe() != null ) {
            entity.setSexe( dto.getSexe() );
        }
        if ( dto.getEtat() != null ) {
            entity.setEtat( dto.getEtat() );
        }
        if ( dto.getStatut() != null ) {
            entity.setStatut( dto.getStatut() );
        }
        byte[] photo = dto.getPhoto();
        if ( photo != null ) {
            entity.setPhoto( Arrays.copyOf( photo, photo.length ) );
        }
        if ( dto.getPhotoContentType() != null ) {
            entity.setPhotoContentType( dto.getPhotoContentType() );
        }
        if ( dto.getNumeroPiece() != null ) {
            entity.setNumeroPiece( dto.getNumeroPiece() );
        }
        if ( dto.getActivitePrincipal() != null ) {
            entity.setActivitePrincipal( dto.getActivitePrincipal() );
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
        if ( dto.getTypeBeneficiaire() != null ) {
            entity.setTypeBeneficiaire( typeBeneficiaireMapper.toEntity( dto.getTypeBeneficiaire() ) );
        }
        if ( dto.getTypePiece() != null ) {
            entity.setTypePiece( dto.getTypePiece() );
        }
        if ( dto.getTrancheAge() != null ) {
            entity.setTrancheAge( dto.getTrancheAge() );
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
        if ( dto.getAdhesion() != null ) {
            entity.setAdhesion( adhesionMapper.toEntity( dto.getAdhesion() ) );
        }
        if ( dto.getTitulaire() != null ) {
            entity.setTitulaire( titulaireMapper.toEntity( dto.getTitulaire() ) );
        }
        if ( dto.getCommune() != null ) {
            entity.setCommune( dto.getCommune() );
        }
        if ( dto.getNumRNU() != null ) {
            entity.setNumRNU( dto.getNumRNU() );
        }
        if ( dto.getReference() != null ) {
            entity.setReference( dto.getReference() );
        }
        if ( dto.getIdOffLine() != null ) {
            entity.setIdOffLine( dto.getIdOffLine() );
        }
        if ( dto.getRegionId() != null ) {
            entity.setRegionId( dto.getRegionId() );
        }
        if ( dto.getDepartementId() != null ) {
            entity.setDepartementId( dto.getDepartementId() );
        }
        if ( dto.getNumeroCsu() != null ) {
            entity.setNumeroCsu( dto.getNumeroCsu() );
        }
    }

    @Override
    public BeneficiaireDTO toDto(Beneficiaire s) {
        if ( s == null ) {
            return null;
        }

        BeneficiaireDTO beneficiaireDTO = new BeneficiaireDTO();

        beneficiaireDTO.setTypeBeneficiaire( typeBeneficiaireMapper.toDto( s.getTypeBeneficiaire() ) );
        beneficiaireDTO.setRelation( relationMapper.toDto( s.getRelation() ) );
        beneficiaireDTO.setAdhesion( adhesionMapper.toDto( s.getAdhesion() ) );
        beneficiaireDTO.setTitulaire( titulaireMapper.toDto( s.getTitulaire() ) );
        beneficiaireDTO.setId( s.getId() );
        beneficiaireDTO.setRegionId( s.getRegionId() );
        beneficiaireDTO.setDepartementId( s.getDepartementId() );
        beneficiaireDTO.setAdherent( s.getAdherent() );
        beneficiaireDTO.setCode( s.getCode() );
        beneficiaireDTO.setNom( s.getNom() );
        beneficiaireDTO.setPrenom( s.getPrenom() );
        beneficiaireDTO.setAdresse( s.getAdresse() );
        beneficiaireDTO.setEnceinte( s.getEnceinte() );
        beneficiaireDTO.setDateNaissance( s.getDateNaissance() );
        beneficiaireDTO.setLieuNaissance( s.getLieuNaissance() );
        beneficiaireDTO.setTelephone( s.getTelephone() );
        beneficiaireDTO.setEmail( s.getEmail() );
        beneficiaireDTO.setAutreRelation( s.getAutreRelation() );
        beneficiaireDTO.setSexe( s.getSexe() );
        beneficiaireDTO.setEtat( s.getEtat() );
        beneficiaireDTO.setStatut( s.getStatut() );
        beneficiaireDTO.setAligner( s.getAligner() );
        beneficiaireDTO.setCreatewhithadhesion( s.getCreatewhithadhesion() );
        byte[] photo = s.getPhoto();
        if ( photo != null ) {
            beneficiaireDTO.setPhoto( Arrays.copyOf( photo, photo.length ) );
        }
        beneficiaireDTO.setPhotoContentType( s.getPhotoContentType() );
        beneficiaireDTO.setNumeroPiece( s.getNumeroPiece() );
        beneficiaireDTO.setActivitePrincipal( s.getActivitePrincipal() );
        beneficiaireDTO.setStructureId( s.getStructureId() );
        beneficiaireDTO.setUserInsertId( s.getUserInsertId() );
        beneficiaireDTO.setUserUpdateId( s.getUserUpdateId() );
        beneficiaireDTO.setDateInsert( s.getDateInsert() );
        beneficiaireDTO.setDateUpdate( s.getDateUpdate() );
        beneficiaireDTO.setTypePiece( s.getTypePiece() );
        beneficiaireDTO.setTrancheAge( s.getTrancheAge() );
        beneficiaireDTO.setDateDebutc( s.getDateDebutc() );
        beneficiaireDTO.setDateFinc( s.getDateFinc() );
        beneficiaireDTO.setCommune( s.getCommune() );
        beneficiaireDTO.setNumRNU( s.getNumRNU() );
        beneficiaireDTO.setReference( s.getReference() );
        beneficiaireDTO.setIdOffLine( s.getIdOffLine() );
        beneficiaireDTO.setNumeroCsu( s.getNumeroCsu() );

        return beneficiaireDTO;
    }

    @Override
    public BeneficiaireDTO toDtoId(Beneficiaire beneficiaire) {
        if ( beneficiaire == null ) {
            return null;
        }

        BeneficiaireDTO beneficiaireDTO = new BeneficiaireDTO();

        beneficiaireDTO.setId( beneficiaire.getId() );

        return beneficiaireDTO;
    }
}
