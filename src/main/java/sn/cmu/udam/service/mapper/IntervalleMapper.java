package sn.cmu.udam.service.mapper;

import org.mapstruct.*;
import sn.cmu.udam.domain.*;
import sn.cmu.udam.service.dto.IntervalleDTO;

/**
 * Mapper for the entity {@link Intervalle} and its DTO {@link IntervalleDTO}.
 */
@Mapper(componentModel = "spring", uses = {TypeCotisationMapper.class})
public interface IntervalleMapper extends EntityMapper<IntervalleDTO, Intervalle> {
    @Mapping(target = "typeCotisation", source = "typeCotisation")
    @Named("id")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    IntervalleDTO toDtoId(Intervalle intervalle);
}
