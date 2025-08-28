package sn.cmu.udam.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import sn.cmu.udam.domain.Titulaire;
import sn.cmu.udam.service.dto.TitulaireDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-28T16:47:55+0000",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.42.50.v20250729-0351, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class TitulaireMapperImpl implements TitulaireMapper {

    @Override
    public Titulaire toEntity(TitulaireDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Titulaire titulaire = new Titulaire();

        titulaire.id( dto.getId() );
        titulaire.setNom( dto.getNom() );
        titulaire.setPrenom( dto.getPrenom() );
        titulaire.setTelephone( dto.getTelephone() );
        titulaire.setAdresse( dto.getAdresse() );
        titulaire.setCode( dto.getCode() );

        return titulaire;
    }

    @Override
    public List<Titulaire> toEntity(List<TitulaireDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<Titulaire> list = new ArrayList<Titulaire>( dtoList.size() );
        for ( TitulaireDTO titulaireDTO : dtoList ) {
            list.add( toEntity( titulaireDTO ) );
        }

        return list;
    }

    @Override
    public List<TitulaireDTO> toDto(List<Titulaire> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<TitulaireDTO> list = new ArrayList<TitulaireDTO>( entityList.size() );
        for ( Titulaire titulaire : entityList ) {
            list.add( toDto( titulaire ) );
        }

        return list;
    }

    @Override
    public void partialUpdate(Titulaire entity, TitulaireDTO dto) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getId() != null ) {
            entity.id( dto.getId() );
        }
        if ( dto.getNom() != null ) {
            entity.setNom( dto.getNom() );
        }
        if ( dto.getPrenom() != null ) {
            entity.setPrenom( dto.getPrenom() );
        }
        if ( dto.getTelephone() != null ) {
            entity.setTelephone( dto.getTelephone() );
        }
        if ( dto.getAdresse() != null ) {
            entity.setAdresse( dto.getAdresse() );
        }
        if ( dto.getCode() != null ) {
            entity.setCode( dto.getCode() );
        }
    }

    @Override
    public TitulaireDTO toDto(Titulaire s) {
        if ( s == null ) {
            return null;
        }

        TitulaireDTO titulaireDTO = new TitulaireDTO();

        titulaireDTO.setId( s.getId() );
        titulaireDTO.setNom( s.getNom() );
        titulaireDTO.setPrenom( s.getPrenom() );
        titulaireDTO.setAdresse( s.getAdresse() );
        titulaireDTO.setTelephone( s.getTelephone() );
        titulaireDTO.setCode( s.getCode() );

        return titulaireDTO;
    }

    @Override
    public TitulaireDTO toDtoId(Titulaire titulaire) {
        if ( titulaire == null ) {
            return null;
        }

        TitulaireDTO titulaireDTO = new TitulaireDTO();

        titulaireDTO.setId( titulaire.getId() );

        return titulaireDTO;
    }
}
