package sn.cmu.udam.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import sn.cmu.udam.domain.TypeTraitement;
import sn.cmu.udam.service.dto.TypeTraitementDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-28T16:47:55+0000",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.42.50.v20250729-0351, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class TypeTraitementMapperImpl implements TypeTraitementMapper {

    @Override
    public TypeTraitement toEntity(TypeTraitementDTO dto) {
        if ( dto == null ) {
            return null;
        }

        TypeTraitement typeTraitement = new TypeTraitement();

        typeTraitement.id( dto.getId() );

        return typeTraitement;
    }

    @Override
    public TypeTraitementDTO toDto(TypeTraitement entity) {
        if ( entity == null ) {
            return null;
        }

        TypeTraitementDTO typeTraitementDTO = new TypeTraitementDTO();

        typeTraitementDTO.setId( entity.getId() );

        return typeTraitementDTO;
    }

    @Override
    public List<TypeTraitement> toEntity(List<TypeTraitementDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<TypeTraitement> list = new ArrayList<TypeTraitement>( dtoList.size() );
        for ( TypeTraitementDTO typeTraitementDTO : dtoList ) {
            list.add( toEntity( typeTraitementDTO ) );
        }

        return list;
    }

    @Override
    public List<TypeTraitementDTO> toDto(List<TypeTraitement> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<TypeTraitementDTO> list = new ArrayList<TypeTraitementDTO>( entityList.size() );
        for ( TypeTraitement typeTraitement : entityList ) {
            list.add( toDto( typeTraitement ) );
        }

        return list;
    }

    @Override
    public void partialUpdate(TypeTraitement entity, TypeTraitementDTO dto) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getId() != null ) {
            entity.id( dto.getId() );
        }
    }

    @Override
    public TypeTraitementDTO toDtoId(TypeTraitement typeTraitement) {
        if ( typeTraitement == null ) {
            return null;
        }

        TypeTraitementDTO typeTraitementDTO = new TypeTraitementDTO();

        typeTraitementDTO.setId( typeTraitement.getId() );

        return typeTraitementDTO;
    }
}
