package sn.cmu.udam.service.mapper;

import org.mapstruct.*;
import sn.cmu.udam.domain.*;
import sn.cmu.udam.service.dto.ProfilPrestataireDTO;

/**
 * Mapper for the entity {@link ProfilPrestataire} and its DTO {@link ProfilPrestataireDTO}.
 */
@Mapper(componentModel = "spring", uses = {})
public interface ProfilPrestataireMapper extends EntityMapper<ProfilPrestataireDTO, ProfilPrestataire> {
    @Named("id")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    ProfilPrestataireDTO toDtoId(ProfilPrestataire profilPrestataire);
}
