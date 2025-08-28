package sn.cmu.udam.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import sn.cmu.udam.domain.Parrain;
import sn.cmu.udam.service.dto.ParrainDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-28T16:47:53+0000",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.42.50.v20250729-0351, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class ParrainMapperImpl implements ParrainMapper {

    @Override
    public Parrain toEntity(ParrainDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Parrain parrain = new Parrain();

        parrain.setId( dto.getId() );
        parrain.setCode( dto.getCode() );
        parrain.setPrenom( dto.getPrenom() );
        parrain.setNom( dto.getNom() );
        parrain.setTypePersonne( dto.getTypePersonne() );
        parrain.setTelephone( dto.getTelephone() );
        parrain.setFormeJuridique( dto.getFormeJuridique() );
        parrain.setSecteurActivite( dto.getSecteurActivite() );
        parrain.setEmail( dto.getEmail() );
        parrain.setAdresse( dto.getAdresse() );
        parrain.setDateInscription( dto.getDateInscription() );

        return parrain;
    }

    @Override
    public ParrainDTO toDto(Parrain entity) {
        if ( entity == null ) {
            return null;
        }

        ParrainDTO parrainDTO = new ParrainDTO();

        parrainDTO.setId( entity.getId() );
        parrainDTO.setCode( entity.getCode() );
        parrainDTO.setPrenom( entity.getPrenom() );
        parrainDTO.setNom( entity.getNom() );
        parrainDTO.setTypePersonne( entity.getTypePersonne() );
        parrainDTO.setTelephone( entity.getTelephone() );
        parrainDTO.setFormeJuridique( entity.getFormeJuridique() );
        parrainDTO.setSecteurActivite( entity.getSecteurActivite() );
        parrainDTO.setEmail( entity.getEmail() );
        parrainDTO.setAdresse( entity.getAdresse() );
        parrainDTO.setDateInscription( entity.getDateInscription() );

        return parrainDTO;
    }

    @Override
    public List<Parrain> toEntity(List<ParrainDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<Parrain> list = new ArrayList<Parrain>( dtoList.size() );
        for ( ParrainDTO parrainDTO : dtoList ) {
            list.add( toEntity( parrainDTO ) );
        }

        return list;
    }

    @Override
    public List<ParrainDTO> toDto(List<Parrain> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<ParrainDTO> list = new ArrayList<ParrainDTO>( entityList.size() );
        for ( Parrain parrain : entityList ) {
            list.add( toDto( parrain ) );
        }

        return list;
    }

    @Override
    public void partialUpdate(Parrain entity, ParrainDTO dto) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getId() != null ) {
            entity.setId( dto.getId() );
        }
        if ( dto.getCode() != null ) {
            entity.setCode( dto.getCode() );
        }
        if ( dto.getPrenom() != null ) {
            entity.setPrenom( dto.getPrenom() );
        }
        if ( dto.getNom() != null ) {
            entity.setNom( dto.getNom() );
        }
        if ( dto.getTypePersonne() != null ) {
            entity.setTypePersonne( dto.getTypePersonne() );
        }
        if ( dto.getTelephone() != null ) {
            entity.setTelephone( dto.getTelephone() );
        }
        if ( dto.getFormeJuridique() != null ) {
            entity.setFormeJuridique( dto.getFormeJuridique() );
        }
        if ( dto.getSecteurActivite() != null ) {
            entity.setSecteurActivite( dto.getSecteurActivite() );
        }
        if ( dto.getEmail() != null ) {
            entity.setEmail( dto.getEmail() );
        }
        if ( dto.getAdresse() != null ) {
            entity.setAdresse( dto.getAdresse() );
        }
        if ( dto.getDateInscription() != null ) {
            entity.setDateInscription( dto.getDateInscription() );
        }
    }
}
