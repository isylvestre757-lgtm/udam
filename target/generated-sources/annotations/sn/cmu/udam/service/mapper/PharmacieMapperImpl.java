package sn.cmu.udam.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import sn.cmu.udam.domain.Pharmacie;
import sn.cmu.udam.service.dto.PharmacieDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-28T16:47:53+0000",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.42.50.v20250729-0351, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class PharmacieMapperImpl implements PharmacieMapper {

    @Override
    public Pharmacie toEntity(PharmacieDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Pharmacie pharmacie = new Pharmacie();

        pharmacie.id( dto.getId() );
        pharmacie.setDenomination( dto.getDenomination() );
        pharmacie.setAdresse( dto.getAdresse() );
        pharmacie.setTelephone( dto.getTelephone() );
        pharmacie.setUserInsertId( dto.getUserInsertId() );
        pharmacie.setUserUpdateId( dto.getUserUpdateId() );
        pharmacie.setDateInsert( dto.getDateInsert() );
        pharmacie.setDateUpdate( dto.getDateUpdate() );

        return pharmacie;
    }

    @Override
    public PharmacieDTO toDto(Pharmacie entity) {
        if ( entity == null ) {
            return null;
        }

        PharmacieDTO pharmacieDTO = new PharmacieDTO();

        pharmacieDTO.setId( entity.getId() );
        pharmacieDTO.setDenomination( entity.getDenomination() );
        pharmacieDTO.setAdresse( entity.getAdresse() );
        pharmacieDTO.setTelephone( entity.getTelephone() );
        pharmacieDTO.setUserInsertId( entity.getUserInsertId() );
        pharmacieDTO.setUserUpdateId( entity.getUserUpdateId() );
        pharmacieDTO.setDateInsert( entity.getDateInsert() );
        pharmacieDTO.setDateUpdate( entity.getDateUpdate() );

        return pharmacieDTO;
    }

    @Override
    public List<Pharmacie> toEntity(List<PharmacieDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<Pharmacie> list = new ArrayList<Pharmacie>( dtoList.size() );
        for ( PharmacieDTO pharmacieDTO : dtoList ) {
            list.add( toEntity( pharmacieDTO ) );
        }

        return list;
    }

    @Override
    public List<PharmacieDTO> toDto(List<Pharmacie> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<PharmacieDTO> list = new ArrayList<PharmacieDTO>( entityList.size() );
        for ( Pharmacie pharmacie : entityList ) {
            list.add( toDto( pharmacie ) );
        }

        return list;
    }

    @Override
    public void partialUpdate(Pharmacie entity, PharmacieDTO dto) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getId() != null ) {
            entity.id( dto.getId() );
        }
        if ( dto.getDenomination() != null ) {
            entity.setDenomination( dto.getDenomination() );
        }
        if ( dto.getAdresse() != null ) {
            entity.setAdresse( dto.getAdresse() );
        }
        if ( dto.getTelephone() != null ) {
            entity.setTelephone( dto.getTelephone() );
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
    public PharmacieDTO toDtoId(Pharmacie pharmacie) {
        if ( pharmacie == null ) {
            return null;
        }

        PharmacieDTO pharmacieDTO = new PharmacieDTO();

        pharmacieDTO.setId( pharmacie.getId() );

        return pharmacieDTO;
    }
}
