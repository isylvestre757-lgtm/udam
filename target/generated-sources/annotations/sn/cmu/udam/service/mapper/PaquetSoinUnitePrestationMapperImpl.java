package sn.cmu.udam.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import sn.cmu.udam.domain.PaquetSoinUnitePrestation;
import sn.cmu.udam.service.dto.PaquetSoinUnitePrestationDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-28T16:47:53+0000",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.42.50.v20250729-0351, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class PaquetSoinUnitePrestationMapperImpl implements PaquetSoinUnitePrestationMapper {

    @Autowired
    private PaquetSoinMapper paquetSoinMapper;

    @Override
    public PaquetSoinUnitePrestation toEntity(PaquetSoinUnitePrestationDTO dto) {
        if ( dto == null ) {
            return null;
        }

        PaquetSoinUnitePrestation paquetSoinUnitePrestation = new PaquetSoinUnitePrestation();

        paquetSoinUnitePrestation.id( dto.getId() );
        paquetSoinUnitePrestation.setDateCreation( dto.getDateCreation() );
        paquetSoinUnitePrestation.setDateSuppression( dto.getDateSuppression() );
        paquetSoinUnitePrestation.setEtat( dto.getEtat() );
        paquetSoinUnitePrestation.setDureePlafond( dto.getDureePlafond() );
        paquetSoinUnitePrestation.setPlafondActe( dto.getPlafondActe() );
        paquetSoinUnitePrestation.setPlafondParPeriode( dto.getPlafondParPeriode() );
        paquetSoinUnitePrestation.setTauxCouverture( dto.getTauxCouverture() );
        paquetSoinUnitePrestation.setUniteId( dto.getUniteId() );
        paquetSoinUnitePrestation.setPaquetSoin( paquetSoinMapper.toEntity( dto.getPaquetSoin() ) );

        return paquetSoinUnitePrestation;
    }

    @Override
    public List<PaquetSoinUnitePrestation> toEntity(List<PaquetSoinUnitePrestationDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<PaquetSoinUnitePrestation> list = new ArrayList<PaquetSoinUnitePrestation>( dtoList.size() );
        for ( PaquetSoinUnitePrestationDTO paquetSoinUnitePrestationDTO : dtoList ) {
            list.add( toEntity( paquetSoinUnitePrestationDTO ) );
        }

        return list;
    }

    @Override
    public List<PaquetSoinUnitePrestationDTO> toDto(List<PaquetSoinUnitePrestation> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<PaquetSoinUnitePrestationDTO> list = new ArrayList<PaquetSoinUnitePrestationDTO>( entityList.size() );
        for ( PaquetSoinUnitePrestation paquetSoinUnitePrestation : entityList ) {
            list.add( toDto( paquetSoinUnitePrestation ) );
        }

        return list;
    }

    @Override
    public void partialUpdate(PaquetSoinUnitePrestation entity, PaquetSoinUnitePrestationDTO dto) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getId() != null ) {
            entity.id( dto.getId() );
        }
        if ( dto.getDateCreation() != null ) {
            entity.setDateCreation( dto.getDateCreation() );
        }
        if ( dto.getDateSuppression() != null ) {
            entity.setDateSuppression( dto.getDateSuppression() );
        }
        if ( dto.getEtat() != null ) {
            entity.setEtat( dto.getEtat() );
        }
        if ( dto.getDureePlafond() != null ) {
            entity.setDureePlafond( dto.getDureePlafond() );
        }
        if ( dto.getPlafondActe() != null ) {
            entity.setPlafondActe( dto.getPlafondActe() );
        }
        if ( dto.getPlafondParPeriode() != null ) {
            entity.setPlafondParPeriode( dto.getPlafondParPeriode() );
        }
        if ( dto.getTauxCouverture() != null ) {
            entity.setTauxCouverture( dto.getTauxCouverture() );
        }
        if ( dto.getUniteId() != null ) {
            entity.setUniteId( dto.getUniteId() );
        }
        if ( dto.getPaquetSoin() != null ) {
            entity.setPaquetSoin( paquetSoinMapper.toEntity( dto.getPaquetSoin() ) );
        }
    }

    @Override
    public PaquetSoinUnitePrestationDTO toDto(PaquetSoinUnitePrestation s) {
        if ( s == null ) {
            return null;
        }

        PaquetSoinUnitePrestationDTO paquetSoinUnitePrestationDTO = new PaquetSoinUnitePrestationDTO();

        paquetSoinUnitePrestationDTO.setPaquetSoin( paquetSoinMapper.toDto( s.getPaquetSoin() ) );
        paquetSoinUnitePrestationDTO.setId( s.getId() );
        paquetSoinUnitePrestationDTO.setDateCreation( s.getDateCreation() );
        paquetSoinUnitePrestationDTO.setDateSuppression( s.getDateSuppression() );
        paquetSoinUnitePrestationDTO.setEtat( s.getEtat() );
        paquetSoinUnitePrestationDTO.setDureePlafond( s.getDureePlafond() );
        paquetSoinUnitePrestationDTO.setPlafondActe( s.getPlafondActe() );
        paquetSoinUnitePrestationDTO.setPlafondParPeriode( s.getPlafondParPeriode() );
        paquetSoinUnitePrestationDTO.setTauxCouverture( s.getTauxCouverture() );
        paquetSoinUnitePrestationDTO.setUniteId( s.getUniteId() );

        return paquetSoinUnitePrestationDTO;
    }

    @Override
    public PaquetSoinUnitePrestationDTO toDtoId(PaquetSoinUnitePrestation paquetSoinUnitePrestation) {
        if ( paquetSoinUnitePrestation == null ) {
            return null;
        }

        PaquetSoinUnitePrestationDTO paquetSoinUnitePrestationDTO = new PaquetSoinUnitePrestationDTO();

        paquetSoinUnitePrestationDTO.setId( paquetSoinUnitePrestation.getId() );

        return paquetSoinUnitePrestationDTO;
    }
}
