package sn.cmu.udam.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import sn.cmu.udam.domain.ForfaitPrestation;
import sn.cmu.udam.service.dto.ForfaitPrestationDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-28T16:47:53+0000",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.42.50.v20250729-0351, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class ForfaitPrestationMapperImpl implements ForfaitPrestationMapper {

    @Autowired
    private ForfaitMapper forfaitMapper;

    @Override
    public ForfaitPrestation toEntity(ForfaitPrestationDTO dto) {
        if ( dto == null ) {
            return null;
        }

        ForfaitPrestation forfaitPrestation = new ForfaitPrestation();

        forfaitPrestation.id( dto.getId() );
        forfaitPrestation.setDateCreation( dto.getDateCreation() );
        forfaitPrestation.setDateSuppression( dto.getDateSuppression() );
        forfaitPrestation.setEtat( dto.getEtat() );
        forfaitPrestation.setForfait( forfaitMapper.toEntity( dto.getForfait() ) );
        forfaitPrestation.setPrestationId( dto.getPrestationId() );

        return forfaitPrestation;
    }

    @Override
    public List<ForfaitPrestation> toEntity(List<ForfaitPrestationDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<ForfaitPrestation> list = new ArrayList<ForfaitPrestation>( dtoList.size() );
        for ( ForfaitPrestationDTO forfaitPrestationDTO : dtoList ) {
            list.add( toEntity( forfaitPrestationDTO ) );
        }

        return list;
    }

    @Override
    public List<ForfaitPrestationDTO> toDto(List<ForfaitPrestation> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<ForfaitPrestationDTO> list = new ArrayList<ForfaitPrestationDTO>( entityList.size() );
        for ( ForfaitPrestation forfaitPrestation : entityList ) {
            list.add( toDto( forfaitPrestation ) );
        }

        return list;
    }

    @Override
    public void partialUpdate(ForfaitPrestation entity, ForfaitPrestationDTO dto) {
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
        if ( dto.getForfait() != null ) {
            entity.setForfait( forfaitMapper.toEntity( dto.getForfait() ) );
        }
        if ( dto.getPrestationId() != null ) {
            entity.setPrestationId( dto.getPrestationId() );
        }
    }

    @Override
    public ForfaitPrestationDTO toDto(ForfaitPrestation s) {
        if ( s == null ) {
            return null;
        }

        ForfaitPrestationDTO forfaitPrestationDTO = new ForfaitPrestationDTO();

        forfaitPrestationDTO.setForfait( forfaitMapper.toDto( s.getForfait() ) );
        forfaitPrestationDTO.setId( s.getId() );
        forfaitPrestationDTO.setDateCreation( s.getDateCreation() );
        forfaitPrestationDTO.setDateSuppression( s.getDateSuppression() );
        forfaitPrestationDTO.setEtat( s.getEtat() );
        forfaitPrestationDTO.setPrestationId( s.getPrestationId() );

        return forfaitPrestationDTO;
    }

    @Override
    public ForfaitPrestationDTO toDtoId(ForfaitPrestation forfaitPrestation) {
        if ( forfaitPrestation == null ) {
            return null;
        }

        ForfaitPrestationDTO forfaitPrestationDTO = new ForfaitPrestationDTO();

        forfaitPrestationDTO.setId( forfaitPrestation.getId() );

        return forfaitPrestationDTO;
    }
}
