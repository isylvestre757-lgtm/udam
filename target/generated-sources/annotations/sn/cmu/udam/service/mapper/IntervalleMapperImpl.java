package sn.cmu.udam.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import sn.cmu.udam.domain.Intervalle;
import sn.cmu.udam.service.dto.IntervalleDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-28T16:47:55+0000",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.42.50.v20250729-0351, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class IntervalleMapperImpl implements IntervalleMapper {

    @Autowired
    private TypeCotisationMapper typeCotisationMapper;

    @Override
    public Intervalle toEntity(IntervalleDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Intervalle intervalle = new Intervalle();

        intervalle.id( dto.getId() );
        intervalle.setLibelle( dto.getLibelle() );
        intervalle.setNbrMembreMin( dto.getNbrMembreMin() );
        intervalle.setNbrMembreMax( dto.getNbrMembreMax() );
        intervalle.setPrixUnitraire( dto.getPrixUnitraire() );
        intervalle.setStructureId( dto.getStructureId() );
        intervalle.setTypeCotisation( typeCotisationMapper.toEntity( dto.getTypeCotisation() ) );
        intervalle.setUserInsertId( dto.getUserInsertId() );
        intervalle.setUserUpdateId( dto.getUserUpdateId() );
        intervalle.setDateInsert( dto.getDateInsert() );
        intervalle.setDateUpdate( dto.getDateUpdate() );

        return intervalle;
    }

    @Override
    public IntervalleDTO toDto(Intervalle entity) {
        if ( entity == null ) {
            return null;
        }

        IntervalleDTO intervalleDTO = new IntervalleDTO();

        intervalleDTO.setId( entity.getId() );
        intervalleDTO.setLibelle( entity.getLibelle() );
        intervalleDTO.setNbrMembreMin( entity.getNbrMembreMin() );
        intervalleDTO.setNbrMembreMax( entity.getNbrMembreMax() );
        intervalleDTO.setPrixUnitraire( entity.getPrixUnitraire() );
        intervalleDTO.setStructureId( entity.getStructureId() );
        intervalleDTO.setTypeCotisation( typeCotisationMapper.toDto( entity.getTypeCotisation() ) );
        intervalleDTO.setUserInsertId( entity.getUserInsertId() );
        intervalleDTO.setUserUpdateId( entity.getUserUpdateId() );
        intervalleDTO.setDateInsert( entity.getDateInsert() );
        intervalleDTO.setDateUpdate( entity.getDateUpdate() );

        return intervalleDTO;
    }

    @Override
    public List<Intervalle> toEntity(List<IntervalleDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<Intervalle> list = new ArrayList<Intervalle>( dtoList.size() );
        for ( IntervalleDTO intervalleDTO : dtoList ) {
            list.add( toEntity( intervalleDTO ) );
        }

        return list;
    }

    @Override
    public List<IntervalleDTO> toDto(List<Intervalle> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<IntervalleDTO> list = new ArrayList<IntervalleDTO>( entityList.size() );
        for ( Intervalle intervalle : entityList ) {
            list.add( toDto( intervalle ) );
        }

        return list;
    }

    @Override
    public void partialUpdate(Intervalle entity, IntervalleDTO dto) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getId() != null ) {
            entity.id( dto.getId() );
        }
        if ( dto.getLibelle() != null ) {
            entity.setLibelle( dto.getLibelle() );
        }
        if ( dto.getNbrMembreMin() != null ) {
            entity.setNbrMembreMin( dto.getNbrMembreMin() );
        }
        if ( dto.getNbrMembreMax() != null ) {
            entity.setNbrMembreMax( dto.getNbrMembreMax() );
        }
        if ( dto.getPrixUnitraire() != null ) {
            entity.setPrixUnitraire( dto.getPrixUnitraire() );
        }
        if ( dto.getStructureId() != null ) {
            entity.setStructureId( dto.getStructureId() );
        }
        if ( dto.getTypeCotisation() != null ) {
            entity.setTypeCotisation( typeCotisationMapper.toEntity( dto.getTypeCotisation() ) );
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
    public IntervalleDTO toDtoId(Intervalle intervalle) {
        if ( intervalle == null ) {
            return null;
        }

        IntervalleDTO intervalleDTO = new IntervalleDTO();

        intervalleDTO.setTypeCotisation( typeCotisationMapper.toDto( intervalle.getTypeCotisation() ) );
        intervalleDTO.setId( intervalle.getId() );

        return intervalleDTO;
    }
}
