package sn.cmu.udam.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import sn.cmu.udam.domain.Traitement;
import sn.cmu.udam.service.dto.TraitementDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-28T16:47:54+0000",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.42.50.v20250729-0351, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class TraitementMapperImpl implements TraitementMapper {

    @Autowired
    private TypeTraitementMapper typeTraitementMapper;

    @Override
    public Traitement toEntity(TraitementDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Traitement traitement = new Traitement();

        traitement.id( dto.getId() );
        traitement.setStructureId( dto.getStructureId() );
        traitement.setUserInsertId( dto.getUserInsertId() );
        traitement.setUserUpdateId( dto.getUserUpdateId() );
        traitement.setDateInsert( dto.getDateInsert() );
        traitement.setDateUpdate( dto.getDateUpdate() );
        traitement.setTypeTraitement( typeTraitementMapper.toEntity( dto.getTypeTraitement() ) );

        return traitement;
    }

    @Override
    public List<Traitement> toEntity(List<TraitementDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<Traitement> list = new ArrayList<Traitement>( dtoList.size() );
        for ( TraitementDTO traitementDTO : dtoList ) {
            list.add( toEntity( traitementDTO ) );
        }

        return list;
    }

    @Override
    public List<TraitementDTO> toDto(List<Traitement> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<TraitementDTO> list = new ArrayList<TraitementDTO>( entityList.size() );
        for ( Traitement traitement : entityList ) {
            list.add( toDto( traitement ) );
        }

        return list;
    }

    @Override
    public void partialUpdate(Traitement entity, TraitementDTO dto) {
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
        if ( dto.getTypeTraitement() != null ) {
            entity.setTypeTraitement( typeTraitementMapper.toEntity( dto.getTypeTraitement() ) );
        }
    }

    @Override
    public TraitementDTO toDto(Traitement s) {
        if ( s == null ) {
            return null;
        }

        TraitementDTO traitementDTO = new TraitementDTO();

        traitementDTO.setTypeTraitement( typeTraitementMapper.toDtoId( s.getTypeTraitement() ) );
        traitementDTO.setId( s.getId() );
        traitementDTO.setStructureId( s.getStructureId() );
        traitementDTO.setUserInsertId( s.getUserInsertId() );
        traitementDTO.setUserUpdateId( s.getUserUpdateId() );
        traitementDTO.setDateInsert( s.getDateInsert() );
        traitementDTO.setDateUpdate( s.getDateUpdate() );

        return traitementDTO;
    }

    @Override
    public TraitementDTO toDtoId(Traitement traitement) {
        if ( traitement == null ) {
            return null;
        }

        TraitementDTO traitementDTO = new TraitementDTO();

        traitementDTO.setId( traitement.getId() );

        return traitementDTO;
    }
}
