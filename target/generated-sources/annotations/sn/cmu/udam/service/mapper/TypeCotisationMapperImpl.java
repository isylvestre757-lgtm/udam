package sn.cmu.udam.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import sn.cmu.udam.domain.Intervalle;
import sn.cmu.udam.domain.Option;
import sn.cmu.udam.domain.TypeCotisation;
import sn.cmu.udam.service.dto.IntervalleDTO;
import sn.cmu.udam.service.dto.OptionDTO;
import sn.cmu.udam.service.dto.TypeCotisationDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-28T16:47:54+0000",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.42.50.v20250729-0351, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class TypeCotisationMapperImpl implements TypeCotisationMapper {

    @Override
    public TypeCotisation toEntity(TypeCotisationDTO dto) {
        if ( dto == null ) {
            return null;
        }

        TypeCotisation typeCotisation = new TypeCotisation();

        typeCotisation.id( dto.getId() );
        typeCotisation.setCode( dto.getCode() );
        typeCotisation.setNbreJours( dto.getNbreJours() );
        typeCotisation.setDelaiObservation( dto.getDelaiObservation() );
        typeCotisation.setStructureId( dto.getStructureId() );
        typeCotisation.setUserInsertId( dto.getUserInsertId() );
        typeCotisation.setUserUpdateId( dto.getUserUpdateId() );
        typeCotisation.setDateInsert( dto.getDateInsert() );
        typeCotisation.setDateUpdate( dto.getDateUpdate() );
        typeCotisation.setIntervalle( intervalleDTOToIntervalle( dto.getIntervalle() ) );
        typeCotisation.setOption( optionDTOToOption( dto.getOption() ) );

        return typeCotisation;
    }

    @Override
    public TypeCotisationDTO toDto(TypeCotisation entity) {
        if ( entity == null ) {
            return null;
        }

        TypeCotisationDTO typeCotisationDTO = new TypeCotisationDTO();

        typeCotisationDTO.setId( entity.getId() );
        typeCotisationDTO.setCode( entity.getCode() );
        typeCotisationDTO.setNbreJours( entity.getNbreJours() );
        typeCotisationDTO.setDelaiObservation( entity.getDelaiObservation() );
        typeCotisationDTO.setStructureId( entity.getStructureId() );
        typeCotisationDTO.setUserInsertId( entity.getUserInsertId() );
        typeCotisationDTO.setUserUpdateId( entity.getUserUpdateId() );
        typeCotisationDTO.setDateInsert( entity.getDateInsert() );
        typeCotisationDTO.setDateUpdate( entity.getDateUpdate() );
        typeCotisationDTO.setIntervalle( intervalleToIntervalleDTO( entity.getIntervalle() ) );
        typeCotisationDTO.setOption( optionToOptionDTO( entity.getOption() ) );

        return typeCotisationDTO;
    }

    @Override
    public List<TypeCotisation> toEntity(List<TypeCotisationDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<TypeCotisation> list = new ArrayList<TypeCotisation>( dtoList.size() );
        for ( TypeCotisationDTO typeCotisationDTO : dtoList ) {
            list.add( toEntity( typeCotisationDTO ) );
        }

        return list;
    }

    @Override
    public List<TypeCotisationDTO> toDto(List<TypeCotisation> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<TypeCotisationDTO> list = new ArrayList<TypeCotisationDTO>( entityList.size() );
        for ( TypeCotisation typeCotisation : entityList ) {
            list.add( toDto( typeCotisation ) );
        }

        return list;
    }

    @Override
    public void partialUpdate(TypeCotisation entity, TypeCotisationDTO dto) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getId() != null ) {
            entity.id( dto.getId() );
        }
        if ( dto.getCode() != null ) {
            entity.setCode( dto.getCode() );
        }
        if ( dto.getNbreJours() != null ) {
            entity.setNbreJours( dto.getNbreJours() );
        }
        if ( dto.getDelaiObservation() != null ) {
            entity.setDelaiObservation( dto.getDelaiObservation() );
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
        if ( dto.getIntervalle() != null ) {
            if ( entity.getIntervalle() == null ) {
                entity.setIntervalle( new Intervalle() );
            }
            intervalleDTOToIntervalle1( dto.getIntervalle(), entity.getIntervalle() );
        }
        if ( dto.getOption() != null ) {
            if ( entity.getOption() == null ) {
                entity.setOption( new Option() );
            }
            optionDTOToOption1( dto.getOption(), entity.getOption() );
        }
    }

    @Override
    public TypeCotisationDTO toDtoId(TypeCotisation typeCotisation) {
        if ( typeCotisation == null ) {
            return null;
        }

        TypeCotisationDTO typeCotisationDTO = new TypeCotisationDTO();

        typeCotisationDTO.setId( typeCotisation.getId() );

        return typeCotisationDTO;
    }

    protected Intervalle intervalleDTOToIntervalle(IntervalleDTO intervalleDTO) {
        if ( intervalleDTO == null ) {
            return null;
        }

        Intervalle intervalle = new Intervalle();

        intervalle.id( intervalleDTO.getId() );
        intervalle.setLibelle( intervalleDTO.getLibelle() );
        intervalle.setNbrMembreMin( intervalleDTO.getNbrMembreMin() );
        intervalle.setNbrMembreMax( intervalleDTO.getNbrMembreMax() );
        intervalle.setPrixUnitraire( intervalleDTO.getPrixUnitraire() );
        intervalle.setStructureId( intervalleDTO.getStructureId() );
        intervalle.setTypeCotisation( toEntity( intervalleDTO.getTypeCotisation() ) );
        intervalle.setUserInsertId( intervalleDTO.getUserInsertId() );
        intervalle.setUserUpdateId( intervalleDTO.getUserUpdateId() );
        intervalle.setDateInsert( intervalleDTO.getDateInsert() );
        intervalle.setDateUpdate( intervalleDTO.getDateUpdate() );

        return intervalle;
    }

    protected Option optionDTOToOption(OptionDTO optionDTO) {
        if ( optionDTO == null ) {
            return null;
        }

        Option option = new Option();

        option.id( optionDTO.getId() );
        option.setLibelle( optionDTO.getLibelle() );
        option.setDelaiObservation( optionDTO.getDelaiObservation() );
        option.setStructureId( optionDTO.getStructureId() );
        option.setUserInsertId( optionDTO.getUserInsertId() );
        option.setUserUpdateId( optionDTO.getUserUpdateId() );
        option.setDateInsert( optionDTO.getDateInsert() );
        option.setDateUpdate( optionDTO.getDateUpdate() );

        return option;
    }

    protected IntervalleDTO intervalleToIntervalleDTO(Intervalle intervalle) {
        if ( intervalle == null ) {
            return null;
        }

        IntervalleDTO intervalleDTO = new IntervalleDTO();

        intervalleDTO.setId( intervalle.getId() );
        intervalleDTO.setLibelle( intervalle.getLibelle() );
        intervalleDTO.setNbrMembreMin( intervalle.getNbrMembreMin() );
        intervalleDTO.setNbrMembreMax( intervalle.getNbrMembreMax() );
        intervalleDTO.setPrixUnitraire( intervalle.getPrixUnitraire() );
        intervalleDTO.setStructureId( intervalle.getStructureId() );
        intervalleDTO.setTypeCotisation( toDto( intervalle.getTypeCotisation() ) );
        intervalleDTO.setUserInsertId( intervalle.getUserInsertId() );
        intervalleDTO.setUserUpdateId( intervalle.getUserUpdateId() );
        intervalleDTO.setDateInsert( intervalle.getDateInsert() );
        intervalleDTO.setDateUpdate( intervalle.getDateUpdate() );

        return intervalleDTO;
    }

    protected OptionDTO optionToOptionDTO(Option option) {
        if ( option == null ) {
            return null;
        }

        OptionDTO optionDTO = new OptionDTO();

        optionDTO.setId( option.getId() );
        optionDTO.setLibelle( option.getLibelle() );
        optionDTO.setDelaiObservation( option.getDelaiObservation() );
        optionDTO.setStructureId( option.getStructureId() );
        optionDTO.setUserInsertId( option.getUserInsertId() );
        optionDTO.setUserUpdateId( option.getUserUpdateId() );
        optionDTO.setDateInsert( option.getDateInsert() );
        optionDTO.setDateUpdate( option.getDateUpdate() );

        return optionDTO;
    }

    protected void intervalleDTOToIntervalle1(IntervalleDTO intervalleDTO, Intervalle mappingTarget) {
        if ( intervalleDTO == null ) {
            return;
        }

        if ( intervalleDTO.getId() != null ) {
            mappingTarget.id( intervalleDTO.getId() );
        }
        if ( intervalleDTO.getLibelle() != null ) {
            mappingTarget.setLibelle( intervalleDTO.getLibelle() );
        }
        if ( intervalleDTO.getNbrMembreMin() != null ) {
            mappingTarget.setNbrMembreMin( intervalleDTO.getNbrMembreMin() );
        }
        if ( intervalleDTO.getNbrMembreMax() != null ) {
            mappingTarget.setNbrMembreMax( intervalleDTO.getNbrMembreMax() );
        }
        if ( intervalleDTO.getPrixUnitraire() != null ) {
            mappingTarget.setPrixUnitraire( intervalleDTO.getPrixUnitraire() );
        }
        if ( intervalleDTO.getStructureId() != null ) {
            mappingTarget.setStructureId( intervalleDTO.getStructureId() );
        }
        if ( intervalleDTO.getTypeCotisation() != null ) {
            mappingTarget.setTypeCotisation( toEntity( intervalleDTO.getTypeCotisation() ) );
        }
        if ( intervalleDTO.getUserInsertId() != null ) {
            mappingTarget.setUserInsertId( intervalleDTO.getUserInsertId() );
        }
        if ( intervalleDTO.getUserUpdateId() != null ) {
            mappingTarget.setUserUpdateId( intervalleDTO.getUserUpdateId() );
        }
        if ( intervalleDTO.getDateInsert() != null ) {
            mappingTarget.setDateInsert( intervalleDTO.getDateInsert() );
        }
        if ( intervalleDTO.getDateUpdate() != null ) {
            mappingTarget.setDateUpdate( intervalleDTO.getDateUpdate() );
        }
    }

    protected void optionDTOToOption1(OptionDTO optionDTO, Option mappingTarget) {
        if ( optionDTO == null ) {
            return;
        }

        if ( optionDTO.getId() != null ) {
            mappingTarget.id( optionDTO.getId() );
        }
        if ( optionDTO.getLibelle() != null ) {
            mappingTarget.setLibelle( optionDTO.getLibelle() );
        }
        if ( optionDTO.getDelaiObservation() != null ) {
            mappingTarget.setDelaiObservation( optionDTO.getDelaiObservation() );
        }
        if ( optionDTO.getStructureId() != null ) {
            mappingTarget.setStructureId( optionDTO.getStructureId() );
        }
        if ( optionDTO.getUserInsertId() != null ) {
            mappingTarget.setUserInsertId( optionDTO.getUserInsertId() );
        }
        if ( optionDTO.getUserUpdateId() != null ) {
            mappingTarget.setUserUpdateId( optionDTO.getUserUpdateId() );
        }
        if ( optionDTO.getDateInsert() != null ) {
            mappingTarget.setDateInsert( optionDTO.getDateInsert() );
        }
        if ( optionDTO.getDateUpdate() != null ) {
            mappingTarget.setDateUpdate( optionDTO.getDateUpdate() );
        }
    }
}
