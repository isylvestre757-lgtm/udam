package sn.cmu.udam.service.mapper;

import org.mapstruct.*;
import sn.cmu.udam.domain.*;
import sn.cmu.udam.service.dto.PrestataireSoinDTO;

/**
 * Mapper for the entity {@link PrestataireSoin} and its DTO {@link PrestataireSoinDTO}.
 */
@Mapper(componentModel = "spring", uses = { ProfilPrestataireMapper.class })
public interface PrestataireSoinMapper extends EntityMapper<PrestataireSoinDTO, PrestataireSoin> {
    @Mapping(target = "profilPrestatire", source = "profilPrestatire", qualifiedByName = "id")
    PrestataireSoinDTO toDto(PrestataireSoin s);

    @Named("id")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    PrestataireSoinDTO toDtoId(PrestataireSoin prestataireSoin);
}
