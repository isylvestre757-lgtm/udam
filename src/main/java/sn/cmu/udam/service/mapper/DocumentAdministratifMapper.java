package sn.cmu.udam.service.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import sn.cmu.udam.domain.DocumentAdministratif;
import sn.cmu.udam.service.dto.DocumentAdministratifDTO;

/**
 * Mapper for the entity {@link DocumentAdministratif} and its DTO {@link DocumentAdministratifDTO}.
 */
@Mapper(componentModel = "spring", uses = { ConventionMapper.class })
public interface DocumentAdministratifMapper extends EntityMapper<DocumentAdministratifDTO, DocumentAdministratif> {
  //  @Mapping(target = "proprietaireId", source = "proprietaireId", qualifiedByName = "proprietaire_id")
    DocumentAdministratifDTO toDto(DocumentAdministratif s);
}
