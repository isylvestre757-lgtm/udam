package sn.cmu.udam.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import sn.cmu.udam.domain.PaquetSoin;
import sn.cmu.udam.service.dto.PaquetSoinDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-28T16:47:54+0000",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.42.50.v20250729-0351, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class PaquetSoinMapperImpl implements PaquetSoinMapper {

    @Override
    public PaquetSoin toEntity(PaquetSoinDTO dto) {
        if ( dto == null ) {
            return null;
        }

        PaquetSoin paquetSoin = new PaquetSoin();

        paquetSoin.id( dto.getId() );
        paquetSoin.typeStructureId( dto.getTypeStructureId() );
        paquetSoin.setStructureId( dto.getStructureId() );
        paquetSoin.setUserInsertId( dto.getUserInsertId() );
        paquetSoin.setUserUpdateId( dto.getUserUpdateId() );
        paquetSoin.setDateInsert( dto.getDateInsert() );
        paquetSoin.setDateUpdate( dto.getDateUpdate() );
        paquetSoin.setLibelle( dto.getLibelle() );
        paquetSoin.setCode( dto.getCode() );
        paquetSoin.setEtat( dto.getEtat() );
        paquetSoin.setTaux( dto.getTaux() );

        return paquetSoin;
    }

    @Override
    public PaquetSoinDTO toDto(PaquetSoin entity) {
        if ( entity == null ) {
            return null;
        }

        PaquetSoinDTO paquetSoinDTO = new PaquetSoinDTO();

        paquetSoinDTO.setId( entity.getId() );
        paquetSoinDTO.setTypeStructureId( entity.getTypeStructureId() );
        paquetSoinDTO.setStructureId( entity.getStructureId() );
        paquetSoinDTO.setUserInsertId( entity.getUserInsertId() );
        paquetSoinDTO.setUserUpdateId( entity.getUserUpdateId() );
        paquetSoinDTO.setDateInsert( entity.getDateInsert() );
        paquetSoinDTO.setDateUpdate( entity.getDateUpdate() );
        paquetSoinDTO.setTaux( entity.getTaux() );
        paquetSoinDTO.setLibelle( entity.getLibelle() );
        paquetSoinDTO.setCode( entity.getCode() );
        paquetSoinDTO.setEtat( entity.getEtat() );

        return paquetSoinDTO;
    }

    @Override
    public List<PaquetSoin> toEntity(List<PaquetSoinDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<PaquetSoin> list = new ArrayList<PaquetSoin>( dtoList.size() );
        for ( PaquetSoinDTO paquetSoinDTO : dtoList ) {
            list.add( toEntity( paquetSoinDTO ) );
        }

        return list;
    }

    @Override
    public List<PaquetSoinDTO> toDto(List<PaquetSoin> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<PaquetSoinDTO> list = new ArrayList<PaquetSoinDTO>( entityList.size() );
        for ( PaquetSoin paquetSoin : entityList ) {
            list.add( toDto( paquetSoin ) );
        }

        return list;
    }

    @Override
    public void partialUpdate(PaquetSoin entity, PaquetSoinDTO dto) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getId() != null ) {
            entity.id( dto.getId() );
        }
        if ( dto.getTypeStructureId() != null ) {
            entity.typeStructureId( dto.getTypeStructureId() );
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
        if ( dto.getLibelle() != null ) {
            entity.setLibelle( dto.getLibelle() );
        }
        if ( dto.getCode() != null ) {
            entity.setCode( dto.getCode() );
        }
        if ( dto.getEtat() != null ) {
            entity.setEtat( dto.getEtat() );
        }
        if ( dto.getTaux() != null ) {
            entity.setTaux( dto.getTaux() );
        }
    }
}
