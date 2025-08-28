package sn.cmu.udam.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import sn.cmu.udam.domain.Forfait;
import sn.cmu.udam.service.dto.ForfaitDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-28T16:47:53+0000",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.42.50.v20250729-0351, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class ForfaitMapperImpl implements ForfaitMapper {

    @Override
    public Forfait toEntity(ForfaitDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Forfait forfait = new Forfait();

        forfait.id( dto.getId() );
        forfait.typeStructureId( dto.getTypeStructureId() );
        forfait.structureId( dto.getStructureId() );
        forfait.setUserInsertId( dto.getUserInsertId() );
        forfait.setUserUpdateId( dto.getUserUpdateId() );
        forfait.setDateInsert( dto.getDateInsert() );
        forfait.setDateUpdate( dto.getDateUpdate() );
        forfait.setLibelle( dto.getLibelle() );
        forfait.setCode( dto.getCode() );
        forfait.setEtat( dto.getEtat() );
        if ( dto.getTaux() != null ) {
            forfait.setTaux( dto.getTaux().doubleValue() );
        }
        forfait.setStatut( dto.getStatut() );
        forfait.setTicketModerateur( dto.getTicketModerateur() );
        forfait.setMontant( dto.getMontant() );
        forfait.setTiersPayant( dto.getTiersPayant() );

        return forfait;
    }

    @Override
    public ForfaitDTO toDto(Forfait entity) {
        if ( entity == null ) {
            return null;
        }

        ForfaitDTO forfaitDTO = new ForfaitDTO();

        forfaitDTO.setId( entity.getId() );
        forfaitDTO.setTypeStructureId( entity.getTypeStructureId() );
        forfaitDTO.setStructureId( entity.getStructureId() );
        forfaitDTO.setUserInsertId( entity.getUserInsertId() );
        forfaitDTO.setUserUpdateId( entity.getUserUpdateId() );
        forfaitDTO.setDateInsert( entity.getDateInsert() );
        forfaitDTO.setDateUpdate( entity.getDateUpdate() );
        forfaitDTO.setLibelle( entity.getLibelle() );
        forfaitDTO.setCode( entity.getCode() );
        forfaitDTO.setMontant( entity.getMontant() );
        forfaitDTO.setEtat( entity.getEtat() );
        forfaitDTO.setStatut( entity.getStatut() );
        forfaitDTO.setTicketModerateur( entity.getTicketModerateur() );
        forfaitDTO.setTiersPayant( entity.getTiersPayant() );
        if ( entity.getTaux() != null ) {
            forfaitDTO.setTaux( entity.getTaux().longValue() );
        }

        return forfaitDTO;
    }

    @Override
    public List<Forfait> toEntity(List<ForfaitDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<Forfait> list = new ArrayList<Forfait>( dtoList.size() );
        for ( ForfaitDTO forfaitDTO : dtoList ) {
            list.add( toEntity( forfaitDTO ) );
        }

        return list;
    }

    @Override
    public List<ForfaitDTO> toDto(List<Forfait> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<ForfaitDTO> list = new ArrayList<ForfaitDTO>( entityList.size() );
        for ( Forfait forfait : entityList ) {
            list.add( toDto( forfait ) );
        }

        return list;
    }

    @Override
    public void partialUpdate(Forfait entity, ForfaitDTO dto) {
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
            entity.structureId( dto.getStructureId() );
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
            entity.setTaux( dto.getTaux().doubleValue() );
        }
        if ( dto.getStatut() != null ) {
            entity.setStatut( dto.getStatut() );
        }
        if ( dto.getTicketModerateur() != null ) {
            entity.setTicketModerateur( dto.getTicketModerateur() );
        }
        if ( dto.getMontant() != null ) {
            entity.setMontant( dto.getMontant() );
        }
        if ( dto.getTiersPayant() != null ) {
            entity.setTiersPayant( dto.getTiersPayant() );
        }
    }
}
