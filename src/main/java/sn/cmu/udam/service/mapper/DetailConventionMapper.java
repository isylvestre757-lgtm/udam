package sn.cmu.udam.service.mapper;

import org.mapstruct.*;
import sn.cmu.udam.domain.*;
import sn.cmu.udam.service.dto.DetailConventionDTO;

/**
 * Mapper for the entity {@link DetailConvention} and its DTO {@link DetailConventionDTO}.
 */
@Mapper(componentModel = "spring", uses = { ConventionMapper.class })
public interface DetailConventionMapper extends EntityMapper<DetailConventionDTO, DetailConvention> {
    @Mapping(target = "convention", source = "convention", qualifiedByName = "id")
    DetailConventionDTO toDto(DetailConvention s);
}
