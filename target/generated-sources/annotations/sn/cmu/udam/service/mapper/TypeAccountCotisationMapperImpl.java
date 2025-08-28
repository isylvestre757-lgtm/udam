package sn.cmu.udam.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import sn.cmu.udam.domain.TypeAccountCotisation;
import sn.cmu.udam.service.dto.TypeAccountCotisationDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-28T16:47:55+0000",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.42.50.v20250729-0351, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class TypeAccountCotisationMapperImpl implements TypeAccountCotisationMapper {

    @Override
    public TypeAccountCotisation toEntity(TypeAccountCotisationDTO dto) {
        if ( dto == null ) {
            return null;
        }

        TypeAccountCotisation typeAccountCotisation = new TypeAccountCotisation();

        typeAccountCotisation.id( dto.getId() );
        typeAccountCotisation.setCode( dto.getCode() );
        typeAccountCotisation.setLibelle( dto.getLibelle() );

        return typeAccountCotisation;
    }

    @Override
    public TypeAccountCotisationDTO toDto(TypeAccountCotisation entity) {
        if ( entity == null ) {
            return null;
        }

        TypeAccountCotisationDTO typeAccountCotisationDTO = new TypeAccountCotisationDTO();

        typeAccountCotisationDTO.setId( entity.getId() );
        typeAccountCotisationDTO.setCode( entity.getCode() );
        typeAccountCotisationDTO.setLibelle( entity.getLibelle() );

        return typeAccountCotisationDTO;
    }

    @Override
    public List<TypeAccountCotisation> toEntity(List<TypeAccountCotisationDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<TypeAccountCotisation> list = new ArrayList<TypeAccountCotisation>( dtoList.size() );
        for ( TypeAccountCotisationDTO typeAccountCotisationDTO : dtoList ) {
            list.add( toEntity( typeAccountCotisationDTO ) );
        }

        return list;
    }

    @Override
    public List<TypeAccountCotisationDTO> toDto(List<TypeAccountCotisation> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<TypeAccountCotisationDTO> list = new ArrayList<TypeAccountCotisationDTO>( entityList.size() );
        for ( TypeAccountCotisation typeAccountCotisation : entityList ) {
            list.add( toDto( typeAccountCotisation ) );
        }

        return list;
    }

    @Override
    public void partialUpdate(TypeAccountCotisation entity, TypeAccountCotisationDTO dto) {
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
    }
}
