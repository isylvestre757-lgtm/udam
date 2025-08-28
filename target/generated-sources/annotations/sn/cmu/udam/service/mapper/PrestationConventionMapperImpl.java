package sn.cmu.udam.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import sn.cmu.udam.domain.PrestationConvention;
import sn.cmu.udam.service.dto.PrestationConventionDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-28T16:47:54+0000",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.42.50.v20250729-0351, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class PrestationConventionMapperImpl implements PrestationConventionMapper {

    @Autowired
    private ConventionMapper conventionMapper;

    @Override
    public PrestationConvention toEntity(PrestationConventionDTO dto) {
        if ( dto == null ) {
            return null;
        }

        PrestationConvention prestationConvention = new PrestationConvention();

        prestationConvention.setId( dto.getId() );
        prestationConvention.setConvention( conventionMapper.toEntity( dto.getConvention() ) );
        prestationConvention.setDateCreation( dto.getDateCreation() );
        prestationConvention.setDateSuppression( dto.getDateSuppression() );
        prestationConvention.setEtat( dto.getEtat() );
        prestationConvention.setUserInsertId( dto.getUserInsertId() );
        prestationConvention.setForfaitPrestationId( dto.getForfaitPrestationId() );

        return prestationConvention;
    }

    @Override
    public List<PrestationConvention> toEntity(List<PrestationConventionDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<PrestationConvention> list = new ArrayList<PrestationConvention>( dtoList.size() );
        for ( PrestationConventionDTO prestationConventionDTO : dtoList ) {
            list.add( toEntity( prestationConventionDTO ) );
        }

        return list;
    }

    @Override
    public List<PrestationConventionDTO> toDto(List<PrestationConvention> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<PrestationConventionDTO> list = new ArrayList<PrestationConventionDTO>( entityList.size() );
        for ( PrestationConvention prestationConvention : entityList ) {
            list.add( toDto( prestationConvention ) );
        }

        return list;
    }

    @Override
    public void partialUpdate(PrestationConvention entity, PrestationConventionDTO dto) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getId() != null ) {
            entity.setId( dto.getId() );
        }
        if ( dto.getConvention() != null ) {
            entity.setConvention( conventionMapper.toEntity( dto.getConvention() ) );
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
        if ( dto.getUserInsertId() != null ) {
            entity.setUserInsertId( dto.getUserInsertId() );
        }
        if ( dto.getForfaitPrestationId() != null ) {
            entity.setForfaitPrestationId( dto.getForfaitPrestationId() );
        }
    }

    @Override
    public PrestationConventionDTO toDto(PrestationConvention prestationConvention) {
        if ( prestationConvention == null ) {
            return null;
        }

        PrestationConventionDTO prestationConventionDTO = new PrestationConventionDTO();

        prestationConventionDTO.setConvention( conventionMapper.toDto( prestationConvention.getConvention() ) );
        prestationConventionDTO.setForfaitPrestationId( prestationConvention.getForfaitPrestationId() );
        prestationConventionDTO.setId( prestationConvention.getId() );
        prestationConventionDTO.setDateCreation( prestationConvention.getDateCreation() );
        prestationConventionDTO.setDateSuppression( prestationConvention.getDateSuppression() );
        prestationConventionDTO.setEtat( prestationConvention.getEtat() );
        prestationConventionDTO.setUserInsertId( prestationConvention.getUserInsertId() );

        return prestationConventionDTO;
    }

    @Override
    public PrestationConventionDTO toDtoId(PrestationConventionDTO prestationConvention) {
        if ( prestationConvention == null ) {
            return null;
        }

        PrestationConventionDTO prestationConventionDTO = new PrestationConventionDTO();

        prestationConventionDTO.setId( prestationConvention.getId() );

        return prestationConventionDTO;
    }
}
