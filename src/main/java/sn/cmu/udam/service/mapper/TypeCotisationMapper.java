package sn.cmu.udam.service.mapper;

import org.mapstruct.*;
import sn.cmu.udam.domain.*;
import sn.cmu.udam.service.dto.TypeCotisationDTO;

/**
 * Mapper for the entity {@link TypeCotisation} and its DTO {@link TypeCotisationDTO}.
 */
@Mapper(componentModel = "spring", uses = {})
public interface TypeCotisationMapper extends EntityMapper<TypeCotisationDTO, TypeCotisation> {
    @Named("id")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    TypeCotisationDTO toDtoId(TypeCotisation typeCotisation);
}
