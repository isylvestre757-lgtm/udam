package sn.cmu.udam.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import sn.cmu.udam.domain.ConventionPaquetBen;
import sn.cmu.udam.service.dto.ConventionPaquetBenDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-28T16:47:53+0000",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.42.50.v20250729-0351, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class ConventionPaquetBenMapperImpl implements ConventionPaquetBenMapper {

    @Autowired
    private ConventionMapper conventionMapper;

    @Override
    public ConventionPaquetBen toEntity(ConventionPaquetBenDTO dto) {
        if ( dto == null ) {
            return null;
        }

        ConventionPaquetBen conventionPaquetBen = new ConventionPaquetBen();

        conventionPaquetBen.id( dto.getId() );
        conventionPaquetBen.setIdTB( dto.getIdTB() );
        conventionPaquetBen.setDateCreation( dto.getDateCreation() );
        conventionPaquetBen.setDateSuppression( dto.getDateSuppression() );
        conventionPaquetBen.setEtat( dto.getEtat() );
        conventionPaquetBen.setConvention( conventionMapper.toEntity( dto.getConvention() ) );
        conventionPaquetBen.setPaquetBenId( dto.getPaquetBenId() );

        return conventionPaquetBen;
    }

    @Override
    public List<ConventionPaquetBen> toEntity(List<ConventionPaquetBenDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<ConventionPaquetBen> list = new ArrayList<ConventionPaquetBen>( dtoList.size() );
        for ( ConventionPaquetBenDTO conventionPaquetBenDTO : dtoList ) {
            list.add( toEntity( conventionPaquetBenDTO ) );
        }

        return list;
    }

    @Override
    public List<ConventionPaquetBenDTO> toDto(List<ConventionPaquetBen> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<ConventionPaquetBenDTO> list = new ArrayList<ConventionPaquetBenDTO>( entityList.size() );
        for ( ConventionPaquetBen conventionPaquetBen : entityList ) {
            list.add( toDto( conventionPaquetBen ) );
        }

        return list;
    }

    @Override
    public void partialUpdate(ConventionPaquetBen entity, ConventionPaquetBenDTO dto) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getId() != null ) {
            entity.id( dto.getId() );
        }
        if ( dto.getIdTB() != null ) {
            entity.setIdTB( dto.getIdTB() );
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
        if ( dto.getConvention() != null ) {
            entity.setConvention( conventionMapper.toEntity( dto.getConvention() ) );
        }
        if ( dto.getPaquetBenId() != null ) {
            entity.setPaquetBenId( dto.getPaquetBenId() );
        }
    }

    @Override
    public ConventionPaquetBenDTO toDto(ConventionPaquetBen s) {
        if ( s == null ) {
            return null;
        }

        ConventionPaquetBenDTO conventionPaquetBenDTO = new ConventionPaquetBenDTO();

        conventionPaquetBenDTO.setConvention( conventionMapper.toDto( s.getConvention() ) );
        conventionPaquetBenDTO.setIdTB( s.getIdTB() );
        conventionPaquetBenDTO.setId( s.getId() );
        conventionPaquetBenDTO.setDateCreation( s.getDateCreation() );
        conventionPaquetBenDTO.setDateSuppression( s.getDateSuppression() );
        conventionPaquetBenDTO.setEtat( s.getEtat() );
        conventionPaquetBenDTO.setPaquetBenId( s.getPaquetBenId() );

        return conventionPaquetBenDTO;
    }

    @Override
    public ConventionPaquetBenDTO toDtoId(ConventionPaquetBen conventionPaquetBen) {
        if ( conventionPaquetBen == null ) {
            return null;
        }

        ConventionPaquetBenDTO conventionPaquetBenDTO = new ConventionPaquetBenDTO();

        conventionPaquetBenDTO.setId( conventionPaquetBen.getId() );

        return conventionPaquetBenDTO;
    }
}
