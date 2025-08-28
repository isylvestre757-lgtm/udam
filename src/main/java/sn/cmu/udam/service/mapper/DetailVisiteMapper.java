package sn.cmu.udam.service.mapper;

import org.mapstruct.*;
import sn.cmu.udam.domain.*;
import sn.cmu.udam.service.dto.DetailVisiteDTO;

/**
 * Mapper for the entity {@link DetailVisite} and its DTO {@link DetailVisiteDTO}.
 */
@Mapper(componentModel = "spring", uses = { VisiteMapper.class })
public interface DetailVisiteMapper extends EntityMapper<DetailVisiteDTO, DetailVisite> {
    @Mapping(target = "visite", source = "visite", qualifiedByName = "id")
    DetailVisiteDTO toDto(DetailVisite s);
}
