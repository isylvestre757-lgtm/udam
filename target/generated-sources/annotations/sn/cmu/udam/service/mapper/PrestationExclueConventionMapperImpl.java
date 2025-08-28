package sn.cmu.udam.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import sn.cmu.udam.domain.PrestationExclueConvention;
import sn.cmu.udam.service.dto.PrestationExclueConventionDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-28T16:47:55+0000",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.42.50.v20250729-0351, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class PrestationExclueConventionMapperImpl implements PrestationExclueConventionMapper {

    @Override
    public PrestationExclueConvention toEntity(PrestationExclueConventionDTO dto) {
        if ( dto == null ) {
            return null;
        }

        PrestationExclueConvention prestationExclueConvention = new PrestationExclueConvention();

        prestationExclueConvention.setId( dto.getId() );
        prestationExclueConvention.setConventionId( dto.getConventionId() );
        prestationExclueConvention.setPaquetId( dto.getPaquetId() );
        prestationExclueConvention.setPrestationId( dto.getPrestationId() );
        prestationExclueConvention.setUserInsertId( dto.getUserInsertId() );
        prestationExclueConvention.setUserUpdateId( dto.getUserUpdateId() );
        prestationExclueConvention.setDateInsert( dto.getDateInsert() );
        prestationExclueConvention.setDateUpdate( dto.getDateUpdate() );

        return prestationExclueConvention;
    }

    @Override
    public List<PrestationExclueConvention> toEntity(List<PrestationExclueConventionDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<PrestationExclueConvention> list = new ArrayList<PrestationExclueConvention>( dtoList.size() );
        for ( PrestationExclueConventionDTO prestationExclueConventionDTO : dtoList ) {
            list.add( toEntity( prestationExclueConventionDTO ) );
        }

        return list;
    }

    @Override
    public List<PrestationExclueConventionDTO> toDto(List<PrestationExclueConvention> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<PrestationExclueConventionDTO> list = new ArrayList<PrestationExclueConventionDTO>( entityList.size() );
        for ( PrestationExclueConvention prestationExclueConvention : entityList ) {
            list.add( toDto( prestationExclueConvention ) );
        }

        return list;
    }

    @Override
    public void partialUpdate(PrestationExclueConvention entity, PrestationExclueConventionDTO dto) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getId() != null ) {
            entity.setId( dto.getId() );
        }
        if ( dto.getConventionId() != null ) {
            entity.setConventionId( dto.getConventionId() );
        }
        if ( dto.getPaquetId() != null ) {
            entity.setPaquetId( dto.getPaquetId() );
        }
        if ( dto.getPrestationId() != null ) {
            entity.setPrestationId( dto.getPrestationId() );
        }
        if ( dto.getUserInsertId() != null ) {
            entity.setUserInsertId( dto.getUserInsertId() );
        }
        if ( dto.getUserUpdateId() != null ) {
            entity.setUserUpdateId( dto.getUserUpdateId() );
        }
        if ( dto.getDateInsert() != null ) {
            entity.setDateInsert( dto.getDateInsert() );
        }
        if ( dto.getDateUpdate() != null ) {
            entity.setDateUpdate( dto.getDateUpdate() );
        }
    }

    @Override
    public PrestationExclueConventionDTO toDto(PrestationExclueConvention s) {
        if ( s == null ) {
            return null;
        }

        PrestationExclueConventionDTO prestationExclueConventionDTO = new PrestationExclueConventionDTO();

        prestationExclueConventionDTO.setId( s.getId() );
        prestationExclueConventionDTO.setConventionId( s.getConventionId() );
        prestationExclueConventionDTO.setPaquetId( s.getPaquetId() );
        prestationExclueConventionDTO.setPrestationId( s.getPrestationId() );
        prestationExclueConventionDTO.setUserInsertId( s.getUserInsertId() );
        prestationExclueConventionDTO.setUserUpdateId( s.getUserUpdateId() );
        prestationExclueConventionDTO.setDateInsert( s.getDateInsert() );
        prestationExclueConventionDTO.setDateUpdate( s.getDateUpdate() );

        return prestationExclueConventionDTO;
    }
}
