package sn.cmu.udam.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import sn.cmu.udam.domain.ConventionForfait;
import sn.cmu.udam.service.dto.ConventionForfaitDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-28T16:47:54+0000",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.42.50.v20250729-0351, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class ConventionForfaitMapperImpl implements ConventionForfaitMapper {

    @Autowired
    private ConventionMapper conventionMapper;

    @Override
    public ConventionForfait toEntity(ConventionForfaitDTO dto) {
        if ( dto == null ) {
            return null;
        }

        ConventionForfait conventionForfait = new ConventionForfait();

        conventionForfait.id( dto.getId() );
        conventionForfait.setDateCreation( dto.getDateCreation() );
        conventionForfait.setDateSuppression( dto.getDateSuppression() );
        conventionForfait.setEtat( dto.getEtat() );
        conventionForfait.setConvention( conventionMapper.toEntity( dto.getConvention() ) );
        conventionForfait.setForfaitId( dto.getForfaitId() );

        return conventionForfait;
    }

    @Override
    public List<ConventionForfait> toEntity(List<ConventionForfaitDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<ConventionForfait> list = new ArrayList<ConventionForfait>( dtoList.size() );
        for ( ConventionForfaitDTO conventionForfaitDTO : dtoList ) {
            list.add( toEntity( conventionForfaitDTO ) );
        }

        return list;
    }

    @Override
    public List<ConventionForfaitDTO> toDto(List<ConventionForfait> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<ConventionForfaitDTO> list = new ArrayList<ConventionForfaitDTO>( entityList.size() );
        for ( ConventionForfait conventionForfait : entityList ) {
            list.add( toDto( conventionForfait ) );
        }

        return list;
    }

    @Override
    public void partialUpdate(ConventionForfait entity, ConventionForfaitDTO dto) {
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
        if ( dto.getConvention() != null ) {
            entity.setConvention( conventionMapper.toEntity( dto.getConvention() ) );
        }
        if ( dto.getForfaitId() != null ) {
            entity.setForfaitId( dto.getForfaitId() );
        }
    }

    @Override
    public ConventionForfaitDTO toDto(ConventionForfait s) {
        if ( s == null ) {
            return null;
        }

        ConventionForfaitDTO conventionForfaitDTO = new ConventionForfaitDTO();

        conventionForfaitDTO.setConvention( conventionMapper.toDto( s.getConvention() ) );
        conventionForfaitDTO.setId( s.getId() );
        conventionForfaitDTO.setDateCreation( s.getDateCreation() );
        conventionForfaitDTO.setDateSuppression( s.getDateSuppression() );
        conventionForfaitDTO.setEtat( s.getEtat() );
        conventionForfaitDTO.setForfaitId( s.getForfaitId() );

        return conventionForfaitDTO;
    }

    @Override
    public ConventionForfaitDTO toDtoId(ConventionForfait conventionForfait) {
        if ( conventionForfait == null ) {
            return null;
        }

        ConventionForfaitDTO conventionForfaitDTO = new ConventionForfaitDTO();

        conventionForfaitDTO.setId( conventionForfait.getId() );

        return conventionForfaitDTO;
    }
}
