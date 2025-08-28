package sn.cmu.udam.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import sn.cmu.udam.domain.ForfaitMedicament;
import sn.cmu.udam.service.dto.ForfaitMedicamentDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-28T16:47:54+0000",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.42.50.v20250729-0351, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class ForfaitMedicamentMapperImpl implements ForfaitMedicamentMapper {

    @Autowired
    private ForfaitMapper forfaitMapper;

    @Override
    public ForfaitMedicament toEntity(ForfaitMedicamentDTO dto) {
        if ( dto == null ) {
            return null;
        }

        ForfaitMedicament forfaitMedicament = new ForfaitMedicament();

        forfaitMedicament.id( dto.getId() );
        forfaitMedicament.setDateCreation( dto.getDateCreation() );
        forfaitMedicament.setDateSuppression( dto.getDateSuppression() );
        forfaitMedicament.setEtat( dto.getEtat() );
        forfaitMedicament.setForfait( forfaitMapper.toEntity( dto.getForfait() ) );
        forfaitMedicament.setMedicamentId( dto.getMedicamentId() );

        return forfaitMedicament;
    }

    @Override
    public List<ForfaitMedicament> toEntity(List<ForfaitMedicamentDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<ForfaitMedicament> list = new ArrayList<ForfaitMedicament>( dtoList.size() );
        for ( ForfaitMedicamentDTO forfaitMedicamentDTO : dtoList ) {
            list.add( toEntity( forfaitMedicamentDTO ) );
        }

        return list;
    }

    @Override
    public List<ForfaitMedicamentDTO> toDto(List<ForfaitMedicament> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<ForfaitMedicamentDTO> list = new ArrayList<ForfaitMedicamentDTO>( entityList.size() );
        for ( ForfaitMedicament forfaitMedicament : entityList ) {
            list.add( toDto( forfaitMedicament ) );
        }

        return list;
    }

    @Override
    public void partialUpdate(ForfaitMedicament entity, ForfaitMedicamentDTO dto) {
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
        if ( dto.getMedicamentId() != null ) {
            entity.setMedicamentId( dto.getMedicamentId() );
        }
    }

    @Override
    public ForfaitMedicamentDTO toDto(ForfaitMedicament s) {
        if ( s == null ) {
            return null;
        }

        ForfaitMedicamentDTO forfaitMedicamentDTO = new ForfaitMedicamentDTO();

        forfaitMedicamentDTO.setForfait( forfaitMapper.toDto( s.getForfait() ) );
        forfaitMedicamentDTO.setId( s.getId() );
        forfaitMedicamentDTO.setDateCreation( s.getDateCreation() );
        forfaitMedicamentDTO.setDateSuppression( s.getDateSuppression() );
        forfaitMedicamentDTO.setEtat( s.getEtat() );
        forfaitMedicamentDTO.setMedicamentId( s.getMedicamentId() );

        return forfaitMedicamentDTO;
    }

    @Override
    public ForfaitMedicamentDTO toDtoId(ForfaitMedicament forfaitMedicament) {
        if ( forfaitMedicament == null ) {
            return null;
        }

        ForfaitMedicamentDTO forfaitMedicamentDTO = new ForfaitMedicamentDTO();

        forfaitMedicamentDTO.setId( forfaitMedicament.getId() );

        return forfaitMedicamentDTO;
    }
}
