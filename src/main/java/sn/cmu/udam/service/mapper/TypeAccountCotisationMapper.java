package sn.cmu.udam.service.mapper;

import sn.cmu.udam.domain.*;
import sn.cmu.udam.service.dto.TypeAccountCotisationDTO;

import org.mapstruct.*;

/**
 * Mapper for the entity TypeAccountCotisation and its DTO TypeAccountCotisationDTO.
 */
@Mapper(componentModel = "spring", uses = {})
public interface TypeAccountCotisationMapper extends EntityMapper<TypeAccountCotisationDTO, TypeAccountCotisation> {



    default TypeAccountCotisation fromId(Long id) {
        if (id == null) {
            return null;
        }
        TypeAccountCotisation typeAccountCotisation = new TypeAccountCotisation();
        typeAccountCotisation.setId(id);
        return typeAccountCotisation;
    }
}
