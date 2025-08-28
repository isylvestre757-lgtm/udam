package sn.cmu.udam.service.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import sn.cmu.udam.domain.MedicamentConvention;
import sn.cmu.udam.service.dto.MedicamentConventionDTO;

/**
 * Mapper for the entity MedicamentConvention and its DTO MedicamentConventionDTO.
 */
@Mapper(componentModel = "spring", uses = {ConventionMapper.class})
public interface MedicamentConventionMapper extends EntityMapper<MedicamentConventionDTO, MedicamentConvention> {

    @Mapping(source = "convention", target = "convention")
    @Mapping(source = "forfaitMedicamentId", target = "forfaitMedicamentId")
    MedicamentConventionDTO toDto(MedicamentConvention medicamentConvention);

    @Named("id")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    MedicamentConventionDTO toDtoId(MedicamentConventionDTO medicamentConvention);

  /*  default MedicamentConvention fromId(Long id) {
        if (id == null) {
            return null;
        }
        MedicamentConvention medicamentConvention = new MedicamentConvention();
        medicamentConvention.setId(id);
        return medicamentConvention;
    }*/
}
