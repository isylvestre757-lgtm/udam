package sn.cmu.udam.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import sn.cmu.udam.domain.AccountCotisation;
import sn.cmu.udam.service.dto.AccountCotisationDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-28T16:47:55+0000",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.42.50.v20250729-0351, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class AccountCotisationMapperImpl implements AccountCotisationMapper {

    @Autowired
    private TypeAccountCotisationMapper typeAccountCotisationMapper;
    @Autowired
    private AdhesionMapper adhesionMapper;

    @Override
    public AccountCotisation toEntity(AccountCotisationDTO dto) {
        if ( dto == null ) {
            return null;
        }

        AccountCotisation accountCotisation = new AccountCotisation();

        accountCotisation.id( dto.getId() );
        accountCotisation.setMontant( dto.getMontant() );
        accountCotisation.setDateEnregistrement( dto.getDateEnregistrement() );
        accountCotisation.setExerciceId( dto.getExerciceId() );
        accountCotisation.setEtat( dto.getEtat() );
        accountCotisation.setTypeAccountCotisation( typeAccountCotisationMapper.toEntity( dto.getTypeAccountCotisation() ) );
        accountCotisation.setAdhesion( adhesionMapper.toEntity( dto.getAdhesion() ) );

        return accountCotisation;
    }

    @Override
    public List<AccountCotisation> toEntity(List<AccountCotisationDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<AccountCotisation> list = new ArrayList<AccountCotisation>( dtoList.size() );
        for ( AccountCotisationDTO accountCotisationDTO : dtoList ) {
            list.add( toEntity( accountCotisationDTO ) );
        }

        return list;
    }

    @Override
    public List<AccountCotisationDTO> toDto(List<AccountCotisation> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<AccountCotisationDTO> list = new ArrayList<AccountCotisationDTO>( entityList.size() );
        for ( AccountCotisation accountCotisation : entityList ) {
            list.add( toDto( accountCotisation ) );
        }

        return list;
    }

    @Override
    public void partialUpdate(AccountCotisation entity, AccountCotisationDTO dto) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getId() != null ) {
            entity.id( dto.getId() );
        }
        if ( dto.getMontant() != null ) {
            entity.setMontant( dto.getMontant() );
        }
        if ( dto.getDateEnregistrement() != null ) {
            entity.setDateEnregistrement( dto.getDateEnregistrement() );
        }
        if ( dto.getExerciceId() != null ) {
            entity.setExerciceId( dto.getExerciceId() );
        }
        if ( dto.getEtat() != null ) {
            entity.setEtat( dto.getEtat() );
        }
        if ( dto.getTypeAccountCotisation() != null ) {
            entity.setTypeAccountCotisation( typeAccountCotisationMapper.toEntity( dto.getTypeAccountCotisation() ) );
        }
        if ( dto.getAdhesion() != null ) {
            entity.setAdhesion( adhesionMapper.toEntity( dto.getAdhesion() ) );
        }
    }

    @Override
    public AccountCotisationDTO toDto(AccountCotisation s) {
        if ( s == null ) {
            return null;
        }

        AccountCotisationDTO accountCotisationDTO = new AccountCotisationDTO();

        accountCotisationDTO.setTypeAccountCotisation( typeAccountCotisationMapper.toDto( s.getTypeAccountCotisation() ) );
        accountCotisationDTO.setAdhesion( adhesionMapper.toDto( s.getAdhesion() ) );
        accountCotisationDTO.setId( s.getId() );
        accountCotisationDTO.setMontant( s.getMontant() );
        accountCotisationDTO.setDateEnregistrement( s.getDateEnregistrement() );
        accountCotisationDTO.setExerciceId( s.getExerciceId() );
        accountCotisationDTO.setEtat( s.getEtat() );

        return accountCotisationDTO;
    }
}
