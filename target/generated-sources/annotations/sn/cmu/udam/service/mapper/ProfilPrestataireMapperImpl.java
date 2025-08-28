package sn.cmu.udam.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import sn.cmu.udam.domain.ProfilPrestataire;
import sn.cmu.udam.service.dto.ProfilPrestataireDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-28T16:47:53+0000",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.42.50.v20250729-0351, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class ProfilPrestataireMapperImpl implements ProfilPrestataireMapper {

    @Override
    public ProfilPrestataire toEntity(ProfilPrestataireDTO dto) {
        if ( dto == null ) {
            return null;
        }

        ProfilPrestataire profilPrestataire = new ProfilPrestataire();

        profilPrestataire.id( dto.getId() );
        profilPrestataire.setLibelle( dto.getLibelle() );
        profilPrestataire.setStructureId( dto.getStructureId() );
        profilPrestataire.setUserInsertId( dto.getUserInsertId() );
        profilPrestataire.setUserUpdateId( dto.getUserUpdateId() );
        profilPrestataire.setDateInsert( dto.getDateInsert() );
        profilPrestataire.setDateUpdate( dto.getDateUpdate() );

        return profilPrestataire;
    }

    @Override
    public ProfilPrestataireDTO toDto(ProfilPrestataire entity) {
        if ( entity == null ) {
            return null;
        }

        ProfilPrestataireDTO profilPrestataireDTO = new ProfilPrestataireDTO();

        profilPrestataireDTO.setId( entity.getId() );
        profilPrestataireDTO.setLibelle( entity.getLibelle() );
        profilPrestataireDTO.setStructureId( entity.getStructureId() );
        profilPrestataireDTO.setUserInsertId( entity.getUserInsertId() );
        profilPrestataireDTO.setUserUpdateId( entity.getUserUpdateId() );
        profilPrestataireDTO.setDateInsert( entity.getDateInsert() );
        profilPrestataireDTO.setDateUpdate( entity.getDateUpdate() );

        return profilPrestataireDTO;
    }

    @Override
    public List<ProfilPrestataire> toEntity(List<ProfilPrestataireDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<ProfilPrestataire> list = new ArrayList<ProfilPrestataire>( dtoList.size() );
        for ( ProfilPrestataireDTO profilPrestataireDTO : dtoList ) {
            list.add( toEntity( profilPrestataireDTO ) );
        }

        return list;
    }

    @Override
    public List<ProfilPrestataireDTO> toDto(List<ProfilPrestataire> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<ProfilPrestataireDTO> list = new ArrayList<ProfilPrestataireDTO>( entityList.size() );
        for ( ProfilPrestataire profilPrestataire : entityList ) {
            list.add( toDto( profilPrestataire ) );
        }

        return list;
    }

    @Override
    public void partialUpdate(ProfilPrestataire entity, ProfilPrestataireDTO dto) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getId() != null ) {
            entity.id( dto.getId() );
        }
        if ( dto.getLibelle() != null ) {
            entity.setLibelle( dto.getLibelle() );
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
    }

    @Override
    public ProfilPrestataireDTO toDtoId(ProfilPrestataire profilPrestataire) {
        if ( profilPrestataire == null ) {
            return null;
        }

        ProfilPrestataireDTO profilPrestataireDTO = new ProfilPrestataireDTO();

        profilPrestataireDTO.setId( profilPrestataire.getId() );

        return profilPrestataireDTO;
    }
}
