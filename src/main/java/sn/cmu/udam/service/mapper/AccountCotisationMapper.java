package sn.cmu.udam.service.mapper;

import org.mapstruct.*;
import sn.cmu.udam.domain.*;
import sn.cmu.udam.service.dto.AccountCotisationDTO;

/**
 * Mapper for the entity {@link AccountCotisation} and its DTO {@link AccountCotisationDTO}.
 */
@Mapper(componentModel = "spring", uses = { TypeAccountCotisationMapper.class, AdhesionMapper.class })
public interface AccountCotisationMapper extends EntityMapper<AccountCotisationDTO, AccountCotisation> {
    @Mapping(target = "typeAccountCotisation", source = "typeAccountCotisation")
    @Mapping(target = "adhesion", source = "adhesion")
    AccountCotisationDTO toDto(AccountCotisation s);
}
