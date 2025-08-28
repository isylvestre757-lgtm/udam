package sn.cmu.udam.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import sn.cmu.udam.domain.TypePiece;
import sn.cmu.udam.service.dto.TypePieceDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-28T16:47:53+0000",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.42.50.v20250729-0351, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class TypePieceMapperImpl implements TypePieceMapper {

    @Override
    public TypePiece toEntity(TypePieceDTO dto) {
        if ( dto == null ) {
            return null;
        }

        TypePiece typePiece = new TypePiece();

        typePiece.id( dto.getId() );
        typePiece.setCode( dto.getCode() );
        typePiece.setLibelle( dto.getLibelle() );

        return typePiece;
    }

    @Override
    public TypePieceDTO toDto(TypePiece entity) {
        if ( entity == null ) {
            return null;
        }

        TypePieceDTO typePieceDTO = new TypePieceDTO();

        typePieceDTO.setId( entity.getId() );
        typePieceDTO.setCode( entity.getCode() );
        typePieceDTO.setLibelle( entity.getLibelle() );

        return typePieceDTO;
    }

    @Override
    public List<TypePiece> toEntity(List<TypePieceDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<TypePiece> list = new ArrayList<TypePiece>( dtoList.size() );
        for ( TypePieceDTO typePieceDTO : dtoList ) {
            list.add( toEntity( typePieceDTO ) );
        }

        return list;
    }

    @Override
    public List<TypePieceDTO> toDto(List<TypePiece> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<TypePieceDTO> list = new ArrayList<TypePieceDTO>( entityList.size() );
        for ( TypePiece typePiece : entityList ) {
            list.add( toDto( typePiece ) );
        }

        return list;
    }

    @Override
    public void partialUpdate(TypePiece entity, TypePieceDTO dto) {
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

    @Override
    public TypePieceDTO toDtoId(TypePiece typePiece) {
        if ( typePiece == null ) {
            return null;
        }

        TypePieceDTO typePieceDTO = new TypePieceDTO();

        typePieceDTO.setId( typePiece.getId() );

        return typePieceDTO;
    }
}
