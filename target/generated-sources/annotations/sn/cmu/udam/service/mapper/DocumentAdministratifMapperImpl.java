package sn.cmu.udam.service.mapper;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import sn.cmu.udam.domain.DocumentAdministratif;
import sn.cmu.udam.service.dto.DocumentAdministratifDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-28T16:47:54+0000",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.42.50.v20250729-0351, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class DocumentAdministratifMapperImpl implements DocumentAdministratifMapper {

    @Override
    public DocumentAdministratif toEntity(DocumentAdministratifDTO dto) {
        if ( dto == null ) {
            return null;
        }

        DocumentAdministratif documentAdministratif = new DocumentAdministratif();

        documentAdministratif.id( dto.getId() );
        documentAdministratif.setDateCreation( dto.getDateCreation() );
        documentAdministratif.setDateSuppression( dto.getDateSuppression() );
        documentAdministratif.setProprietaireId( dto.getProprietaireId() );
        documentAdministratif.setNomDocument( dto.getNomDocument() );
        documentAdministratif.setTypeEntite( dto.getTypeEntite() );
        documentAdministratif.setTypeDocument( dto.getTypeDocument() );
        byte[] fichier = dto.getFichier();
        if ( fichier != null ) {
            documentAdministratif.setFichier( Arrays.copyOf( fichier, fichier.length ) );
        }
        documentAdministratif.setFichierContentType( dto.getFichierContentType() );
        documentAdministratif.setEtatDocument( dto.getEtatDocument() );
        documentAdministratif.setIdUserInsertDocument( dto.getIdUserInsertDocument() );
        documentAdministratif.setIdUserDeleteDocument( dto.getIdUserDeleteDocument() );

        return documentAdministratif;
    }

    @Override
    public List<DocumentAdministratif> toEntity(List<DocumentAdministratifDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<DocumentAdministratif> list = new ArrayList<DocumentAdministratif>( dtoList.size() );
        for ( DocumentAdministratifDTO documentAdministratifDTO : dtoList ) {
            list.add( toEntity( documentAdministratifDTO ) );
        }

        return list;
    }

    @Override
    public List<DocumentAdministratifDTO> toDto(List<DocumentAdministratif> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<DocumentAdministratifDTO> list = new ArrayList<DocumentAdministratifDTO>( entityList.size() );
        for ( DocumentAdministratif documentAdministratif : entityList ) {
            list.add( toDto( documentAdministratif ) );
        }

        return list;
    }

    @Override
    public void partialUpdate(DocumentAdministratif entity, DocumentAdministratifDTO dto) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getId() != null ) {
            entity.id( dto.getId() );
        }
        if ( dto.getDateCreation() != null ) {
            entity.setDateCreation( dto.getDateCreation() );
        }
        if ( dto.getDateSuppression() != null ) {
            entity.setDateSuppression( dto.getDateSuppression() );
        }
        if ( dto.getProprietaireId() != null ) {
            entity.setProprietaireId( dto.getProprietaireId() );
        }
        if ( dto.getNomDocument() != null ) {
            entity.setNomDocument( dto.getNomDocument() );
        }
        if ( dto.getTypeEntite() != null ) {
            entity.setTypeEntite( dto.getTypeEntite() );
        }
        if ( dto.getTypeDocument() != null ) {
            entity.setTypeDocument( dto.getTypeDocument() );
        }
        byte[] fichier = dto.getFichier();
        if ( fichier != null ) {
            entity.setFichier( Arrays.copyOf( fichier, fichier.length ) );
        }
        if ( dto.getFichierContentType() != null ) {
            entity.setFichierContentType( dto.getFichierContentType() );
        }
        if ( dto.getEtatDocument() != null ) {
            entity.setEtatDocument( dto.getEtatDocument() );
        }
        if ( dto.getIdUserInsertDocument() != null ) {
            entity.setIdUserInsertDocument( dto.getIdUserInsertDocument() );
        }
        if ( dto.getIdUserDeleteDocument() != null ) {
            entity.setIdUserDeleteDocument( dto.getIdUserDeleteDocument() );
        }
    }

    @Override
    public DocumentAdministratifDTO toDto(DocumentAdministratif s) {
        if ( s == null ) {
            return null;
        }

        DocumentAdministratifDTO documentAdministratifDTO = new DocumentAdministratifDTO();

        documentAdministratifDTO.setId( s.getId() );
        documentAdministratifDTO.setDateCreation( s.getDateCreation() );
        documentAdministratifDTO.setDateSuppression( s.getDateSuppression() );
        documentAdministratifDTO.setProprietaireId( s.getProprietaireId() );
        documentAdministratifDTO.setNomDocument( s.getNomDocument() );
        documentAdministratifDTO.setTypeEntite( s.getTypeEntite() );
        documentAdministratifDTO.setTypeDocument( s.getTypeDocument() );
        byte[] fichier = s.getFichier();
        if ( fichier != null ) {
            documentAdministratifDTO.setFichier( Arrays.copyOf( fichier, fichier.length ) );
        }
        documentAdministratifDTO.setFichierContentType( s.getFichierContentType() );
        documentAdministratifDTO.setEtatDocument( s.getEtatDocument() );
        documentAdministratifDTO.setIdUserInsertDocument( s.getIdUserInsertDocument() );
        documentAdministratifDTO.setIdUserDeleteDocument( s.getIdUserDeleteDocument() );

        return documentAdministratifDTO;
    }
}
