package sn.cmu.udam.service.mapper;

import org.mapstruct.Mapper;
import sn.cmu.udam.domain.PrestationExclueConvention;
import sn.cmu.udam.domain.Relation;
import sn.cmu.udam.service.dto.PrestationExclueConventionDTO;

@Mapper(componentModel = "spring", uses = {})
public interface PrestationExclueConventionMapper extends EntityMapper<PrestationExclueConventionDTO, PrestationExclueConvention> {

PrestationExclueConventionDTO toDto(PrestationExclueConvention s);
}
