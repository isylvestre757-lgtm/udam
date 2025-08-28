package sn.cmu.udam.service.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import sn.cmu.udam.domain.ForfaitMedicament;
import sn.cmu.udam.service.dto.ForfaitMedicamentDTO;

/**
 * Mapper for the entity {@link ForfaitMedicament} and its DTO {@link ForfaitMedicamentDTO}.
 */
@Mapper(componentModel = "spring", uses = { ForfaitMapper.class })
public interface ForfaitMedicamentMapper extends EntityMapper<ForfaitMedicamentDTO, ForfaitMedicament> {
    @Mapping(target = "forfait", source = "forfait")
    ForfaitMedicamentDTO toDto(ForfaitMedicament s);

    @Named("id")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    ForfaitMedicamentDTO toDtoId(ForfaitMedicament forfaitMedicament);
}
