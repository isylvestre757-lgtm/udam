package sn.cmu.udam.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import sn.cmu.udam.domain.Visite;
import sn.cmu.udam.service.dto.VisiteDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-28T16:47:54+0000",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.42.50.v20250729-0351, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class VisiteMapperImpl implements VisiteMapper {

    @Override
    public Visite toEntity(VisiteDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Visite visite = new Visite();

        visite.id( dto.getId() );
        visite.setStructureId( dto.getStructureId() );
        visite.setUserInsertId( dto.getUserInsertId() );
        visite.setUserUpdateId( dto.getUserUpdateId() );
        visite.setDateInsert( dto.getDateInsert() );
        visite.setDateUpdate( dto.getDateUpdate() );

        return visite;
    }

    @Override
    public VisiteDTO toDto(Visite entity) {
        if ( entity == null ) {
            return null;
        }

        VisiteDTO visiteDTO = new VisiteDTO();

        visiteDTO.setId( entity.getId() );
        visiteDTO.setStructureId( entity.getStructureId() );
        visiteDTO.setUserInsertId( entity.getUserInsertId() );
        visiteDTO.setUserUpdateId( entity.getUserUpdateId() );
        visiteDTO.setDateInsert( entity.getDateInsert() );
        visiteDTO.setDateUpdate( entity.getDateUpdate() );

        return visiteDTO;
    }

    @Override
    public List<Visite> toEntity(List<VisiteDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<Visite> list = new ArrayList<Visite>( dtoList.size() );
        for ( VisiteDTO visiteDTO : dtoList ) {
            list.add( toEntity( visiteDTO ) );
        }

        return list;
    }

    @Override
    public List<VisiteDTO> toDto(List<Visite> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<VisiteDTO> list = new ArrayList<VisiteDTO>( entityList.size() );
        for ( Visite visite : entityList ) {
            list.add( toDto( visite ) );
        }

        return list;
    }

    @Override
    public void partialUpdate(Visite entity, VisiteDTO dto) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getId() != null ) {
            entity.id( dto.getId() );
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
    public VisiteDTO toDtoId(Visite visite) {
        if ( visite == null ) {
            return null;
        }

        VisiteDTO visiteDTO = new VisiteDTO();

        visiteDTO.setId( visite.getId() );

        return visiteDTO;
    }
}
