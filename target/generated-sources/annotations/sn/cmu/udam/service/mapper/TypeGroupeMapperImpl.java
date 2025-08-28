package sn.cmu.udam.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import sn.cmu.udam.domain.TypeGroupe;
import sn.cmu.udam.service.dto.TypeGroupeDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-28T16:47:54+0000",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.42.50.v20250729-0351, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class TypeGroupeMapperImpl implements TypeGroupeMapper {

    @Override
    public TypeGroupe toEntity(TypeGroupeDTO dto) {
        if ( dto == null ) {
            return null;
        }

        TypeGroupe typeGroupe = new TypeGroupe();

        typeGroupe.id( dto.getId() );
        typeGroupe.setCode( dto.getCode() );
        typeGroupe.setLibelle( dto.getLibelle() );
        typeGroupe.setDroitAdhesion( dto.getDroitAdhesion() );
        typeGroupe.setUserInsertId( dto.getUserInsertId() );
        typeGroupe.setUserUpdateId( dto.getUserUpdateId() );
        typeGroupe.setDateInsert( dto.getDateInsert() );
        typeGroupe.setDateUpdate( dto.getDateUpdate() );
        typeGroupe.setStructureId( dto.getStructureId() );

        return typeGroupe;
    }

    @Override
    public TypeGroupeDTO toDto(TypeGroupe entity) {
        if ( entity == null ) {
            return null;
        }

        TypeGroupeDTO typeGroupeDTO = new TypeGroupeDTO();

        typeGroupeDTO.setId( entity.getId() );
        typeGroupeDTO.setCode( entity.getCode() );
        typeGroupeDTO.setLibelle( entity.getLibelle() );
        typeGroupeDTO.setDroitAdhesion( entity.getDroitAdhesion() );
        typeGroupeDTO.setUserInsertId( entity.getUserInsertId() );
        typeGroupeDTO.setUserUpdateId( entity.getUserUpdateId() );
        typeGroupeDTO.setDateInsert( entity.getDateInsert() );
        typeGroupeDTO.setDateUpdate( entity.getDateUpdate() );
        typeGroupeDTO.setStructureId( entity.getStructureId() );

        return typeGroupeDTO;
    }

    @Override
    public List<TypeGroupe> toEntity(List<TypeGroupeDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<TypeGroupe> list = new ArrayList<TypeGroupe>( dtoList.size() );
        for ( TypeGroupeDTO typeGroupeDTO : dtoList ) {
            list.add( toEntity( typeGroupeDTO ) );
        }

        return list;
    }

    @Override
    public List<TypeGroupeDTO> toDto(List<TypeGroupe> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<TypeGroupeDTO> list = new ArrayList<TypeGroupeDTO>( entityList.size() );
        for ( TypeGroupe typeGroupe : entityList ) {
            list.add( toDto( typeGroupe ) );
        }

        return list;
    }

    @Override
    public void partialUpdate(TypeGroupe entity, TypeGroupeDTO dto) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getId() != null ) {
            entity.id( dto.getId() );
        }
        if ( dto.getCode() != null ) {
            entity.setCode( dto.getCode() );
        }
        if ( dto.getLibelle() != null ) {
            entity.setLibelle( dto.getLibelle() );
        }
        if ( dto.getDroitAdhesion() != null ) {
            entity.setDroitAdhesion( dto.getDroitAdhesion() );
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
        if ( dto.getStructureId() != null ) {
            entity.setStructureId( dto.getStructureId() );
        }
    }

    @Override
    public TypeGroupeDTO toDtoId(TypeGroupe typeGroupe) {
        if ( typeGroupe == null ) {
            return null;
        }

        TypeGroupeDTO typeGroupeDTO = new TypeGroupeDTO();

        typeGroupeDTO.setId( typeGroupe.getId() );

        return typeGroupeDTO;
    }

    @Override
    public TypeGroupeDTO toDtoLibelle(TypeGroupe typeGroupe) {
        if ( typeGroupe == null ) {
            return null;
        }

        TypeGroupeDTO typeGroupeDTO = new TypeGroupeDTO();

        typeGroupeDTO.setId( typeGroupe.getId() );
        typeGroupeDTO.setLibelle( typeGroupe.getLibelle() );

        return typeGroupeDTO;
    }
}
