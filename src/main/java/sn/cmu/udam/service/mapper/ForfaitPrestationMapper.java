package sn.cmu.udam.service.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import sn.cmu.udam.domain.ForfaitPrestation;
import sn.cmu.udam.service.dto.ForfaitPrestationDTO;

/**
 * Mapper for the entity {@link ForfaitPrestation} and its DTO {@link ForfaitPrestationDTO}.
 */
@Mapper(componentModel = "spring", uses = { ForfaitMapper.class })
public interface ForfaitPrestationMapper extends EntityMapper<ForfaitPrestationDTO, ForfaitPrestation> {
    @Mapping(target = "forfait", source = "forfait")
    ForfaitPrestationDTO toDto(ForfaitPrestation s);

    @Named("id")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    ForfaitPrestationDTO toDtoId(ForfaitPrestation forfaitPrestation);
}
