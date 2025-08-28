package sn.cmu.udam.service.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import sn.cmu.udam.domain.PrestationConvention;
import sn.cmu.udam.service.dto.PrestationConventionDTO;

/**
 * Mapper for the entity PrestationConvention and its DTO PrestationConventionDTO.
 */
@Mapper(componentModel = "spring", uses = {ConventionMapper.class})
public interface PrestationConventionMapper extends EntityMapper<PrestationConventionDTO, PrestationConvention> {

    @Mapping(source = "convention", target = "convention")
    @Mapping(source = "forfaitPrestationId", target = "forfaitPrestationId")
    PrestationConventionDTO toDto(PrestationConvention prestationConvention);

    @Named("id")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    PrestationConventionDTO toDtoId(PrestationConventionDTO prestationConvention);

  /*  default PrestationConvention fromId(Long id) {
        if (id == null) {
            return null;
        }
        PrestationConvention prestationConvention = new PrestationConvention();
        prestationConvention.setId(id);
        return prestationConvention;
    }*/
}
