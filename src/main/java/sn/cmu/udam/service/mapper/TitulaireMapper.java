package sn.cmu.udam.service.mapper;

import org.mapstruct.*;
import sn.cmu.udam.domain.*;
import sn.cmu.udam.service.dto.TitulaireDTO;

/**
 * Mapper for the entity {@link Traitement} and its DTO {@link TraitementDTO}.
 */
@Mapper(componentModel = "spring", uses = {})
public interface TitulaireMapper extends EntityMapper<TitulaireDTO, Titulaire> {
TitulaireDTO toDto(Titulaire s);

@Named("id")
@BeanMapping(ignoreByDefault = true)
@Mapping(target = "id", source = "id")
TitulaireDTO toDtoId(Titulaire titulaire);
}
