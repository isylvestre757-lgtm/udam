package sn.cmu.udam.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import sn.cmu.udam.domain.TarificationForfaitaire;
import sn.cmu.udam.service.dto.TarificationForfaitaireDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-28T16:47:55+0000",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.42.50.v20250729-0351, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class TarificationForfaitaireMapperImpl implements TarificationForfaitaireMapper {

    @Override
    public TarificationForfaitaire toEntity(TarificationForfaitaireDTO dto) {
        if ( dto == null ) {
            return null;
        }

        TarificationForfaitaire tarificationForfaitaire = new TarificationForfaitaire();

        tarificationForfaitaire.id( dto.getId() );
        tarificationForfaitaire.setStructureId( dto.getStructureId() );
        tarificationForfaitaire.setUserInsertId( dto.getUserInsertId() );
        tarificationForfaitaire.setUserUpdateId( dto.getUserUpdateId() );
        tarificationForfaitaire.setDateInsert( dto.getDateInsert() );
        tarificationForfaitaire.setDateUpdate( dto.getDateUpdate() );

        return tarificationForfaitaire;
    }

    @Override
    public TarificationForfaitaireDTO toDto(TarificationForfaitaire entity) {
        if ( entity == null ) {
            return null;
        }

        TarificationForfaitaireDTO tarificationForfaitaireDTO = new TarificationForfaitaireDTO();

        tarificationForfaitaireDTO.setId( entity.getId() );
        tarificationForfaitaireDTO.setStructureId( entity.getStructureId() );
        tarificationForfaitaireDTO.setUserInsertId( entity.getUserInsertId() );
        tarificationForfaitaireDTO.setUserUpdateId( entity.getUserUpdateId() );
        tarificationForfaitaireDTO.setDateInsert( entity.getDateInsert() );
        tarificationForfaitaireDTO.setDateUpdate( entity.getDateUpdate() );

        return tarificationForfaitaireDTO;
    }

    @Override
    public List<TarificationForfaitaire> toEntity(List<TarificationForfaitaireDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<TarificationForfaitaire> list = new ArrayList<TarificationForfaitaire>( dtoList.size() );
        for ( TarificationForfaitaireDTO tarificationForfaitaireDTO : dtoList ) {
            list.add( toEntity( tarificationForfaitaireDTO ) );
        }

        return list;
    }

    @Override
    public List<TarificationForfaitaireDTO> toDto(List<TarificationForfaitaire> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<TarificationForfaitaireDTO> list = new ArrayList<TarificationForfaitaireDTO>( entityList.size() );
        for ( TarificationForfaitaire tarificationForfaitaire : entityList ) {
            list.add( toDto( tarificationForfaitaire ) );
        }

        return list;
    }

    @Override
    public void partialUpdate(TarificationForfaitaire entity, TarificationForfaitaireDTO dto) {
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
}
