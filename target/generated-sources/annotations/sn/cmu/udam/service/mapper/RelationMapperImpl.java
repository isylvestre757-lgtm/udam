package sn.cmu.udam.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import sn.cmu.udam.domain.Relation;
import sn.cmu.udam.service.dto.RelationDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-28T16:47:55+0000",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.42.50.v20250729-0351, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class RelationMapperImpl implements RelationMapper {

    @Override
    public Relation toEntity(RelationDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Relation relation = new Relation();

        relation.id( dto.getId() );
        relation.setCode( dto.getCode() );
        relation.setLibelle( dto.getLibelle() );
        relation.setUserInsertId( dto.getUserInsertId() );
        relation.setUserUpdateId( dto.getUserUpdateId() );
        relation.setDateInsert( dto.getDateInsert() );
        relation.setDateUpdate( dto.getDateUpdate() );

        return relation;
    }

    @Override
    public List<Relation> toEntity(List<RelationDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<Relation> list = new ArrayList<Relation>( dtoList.size() );
        for ( RelationDTO relationDTO : dtoList ) {
            list.add( toEntity( relationDTO ) );
        }

        return list;
    }

    @Override
    public List<RelationDTO> toDto(List<Relation> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<RelationDTO> list = new ArrayList<RelationDTO>( entityList.size() );
        for ( Relation relation : entityList ) {
            list.add( toDto( relation ) );
        }

        return list;
    }

    @Override
    public void partialUpdate(Relation entity, RelationDTO dto) {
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
    public RelationDTO toDto(Relation s) {
        if ( s == null ) {
            return null;
        }

        RelationDTO relationDTO = new RelationDTO();

        relationDTO.setId( s.getId() );
        relationDTO.setCode( s.getCode() );
        relationDTO.setLibelle( s.getLibelle() );
        relationDTO.setUserInsertId( s.getUserInsertId() );
        relationDTO.setUserUpdateId( s.getUserUpdateId() );
        relationDTO.setDateInsert( s.getDateInsert() );
        relationDTO.setDateUpdate( s.getDateUpdate() );

        return relationDTO;
    }
}
