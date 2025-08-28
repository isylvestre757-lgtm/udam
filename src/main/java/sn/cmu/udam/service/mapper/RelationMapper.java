package sn.cmu.udam.service.mapper;

import org.mapstruct.*;
import sn.cmu.udam.domain.*;
import sn.cmu.udam.service.dto.RelationDTO;

/**
 * Mapper for the entity {@link Relation} and its DTO {@link RelationDTO}.
 */
@Mapper(componentModel = "spring", uses = {})
public interface RelationMapper extends EntityMapper<RelationDTO, Relation> {
    RelationDTO toDto(Relation s);
}
