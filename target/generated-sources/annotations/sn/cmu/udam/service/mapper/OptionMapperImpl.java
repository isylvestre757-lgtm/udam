package sn.cmu.udam.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import sn.cmu.udam.domain.Option;
import sn.cmu.udam.service.dto.OptionDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-28T16:47:53+0000",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.42.50.v20250729-0351, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class OptionMapperImpl implements OptionMapper {

    @Override
    public Option toEntity(OptionDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Option option = new Option();

        option.id( dto.getId() );
        option.setLibelle( dto.getLibelle() );
        option.setDelaiObservation( dto.getDelaiObservation() );
        option.setStructureId( dto.getStructureId() );
        option.setUserInsertId( dto.getUserInsertId() );
        option.setUserUpdateId( dto.getUserUpdateId() );
        option.setDateInsert( dto.getDateInsert() );
        option.setDateUpdate( dto.getDateUpdate() );

        return option;
    }

    @Override
    public OptionDTO toDto(Option entity) {
        if ( entity == null ) {
            return null;
        }

        OptionDTO optionDTO = new OptionDTO();

        optionDTO.setId( entity.getId() );
        optionDTO.setLibelle( entity.getLibelle() );
        optionDTO.setDelaiObservation( entity.getDelaiObservation() );
        optionDTO.setStructureId( entity.getStructureId() );
        optionDTO.setUserInsertId( entity.getUserInsertId() );
        optionDTO.setUserUpdateId( entity.getUserUpdateId() );
        optionDTO.setDateInsert( entity.getDateInsert() );
        optionDTO.setDateUpdate( entity.getDateUpdate() );

        return optionDTO;
    }

    @Override
    public List<Option> toEntity(List<OptionDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<Option> list = new ArrayList<Option>( dtoList.size() );
        for ( OptionDTO optionDTO : dtoList ) {
            list.add( toEntity( optionDTO ) );
        }

        return list;
    }

    @Override
    public List<OptionDTO> toDto(List<Option> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<OptionDTO> list = new ArrayList<OptionDTO>( entityList.size() );
        for ( Option option : entityList ) {
            list.add( toDto( option ) );
        }

        return list;
    }

    @Override
    public void partialUpdate(Option entity, OptionDTO dto) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getId() != null ) {
            entity.id( dto.getId() );
        }
        if ( dto.getLibelle() != null ) {
            entity.setLibelle( dto.getLibelle() );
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
    }

    @Override
    public OptionDTO toDtoId(Option option) {
        if ( option == null ) {
            return null;
        }

        OptionDTO optionDTO = new OptionDTO();

        optionDTO.setId( option.getId() );

        return optionDTO;
    }
}
