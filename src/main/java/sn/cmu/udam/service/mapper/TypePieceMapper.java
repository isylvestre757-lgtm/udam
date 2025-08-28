package sn.cmu.udam.service.mapper;

import org.mapstruct.*;
import sn.cmu.udam.domain.*;
import sn.cmu.udam.service.dto.TypePieceDTO;

/**
 * Mapper for the entity {@link TypePiece} and its DTO {@link TypePieceDTO}.
 */
@Mapper(componentModel = "spring", uses = {})
public interface TypePieceMapper extends EntityMapper<TypePieceDTO, TypePiece> {
    @Named("id")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    TypePieceDTO toDtoId(TypePiece typePiece);
}
