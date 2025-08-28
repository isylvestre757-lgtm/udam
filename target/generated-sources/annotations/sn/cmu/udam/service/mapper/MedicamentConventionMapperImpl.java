package sn.cmu.udam.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import sn.cmu.udam.domain.MedicamentConvention;
import sn.cmu.udam.service.dto.MedicamentConventionDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-28T16:47:54+0000",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.42.50.v20250729-0351, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class MedicamentConventionMapperImpl implements MedicamentConventionMapper {

    @Autowired
    private ConventionMapper conventionMapper;

    @Override
    public MedicamentConvention toEntity(MedicamentConventionDTO dto) {
        if ( dto == null ) {
            return null;
        }

        MedicamentConvention medicamentConvention = new MedicamentConvention();

        medicamentConvention.setId( dto.getId() );
        medicamentConvention.setConvention( conventionMapper.toEntity( dto.getConvention() ) );
        medicamentConvention.setDateCreation( dto.getDateCreation() );
        medicamentConvention.setDateSuppression( dto.getDateSuppression() );
        medicamentConvention.setEtat( dto.getEtat() );
        medicamentConvention.setUserInsertId( dto.getUserInsertId() );
        medicamentConvention.setForfaitMedicamentId( dto.getForfaitMedicamentId() );

        return medicamentConvention;
    }

    @Override
    public List<MedicamentConvention> toEntity(List<MedicamentConventionDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<MedicamentConvention> list = new ArrayList<MedicamentConvention>( dtoList.size() );
        for ( MedicamentConventionDTO medicamentConventionDTO : dtoList ) {
            list.add( toEntity( medicamentConventionDTO ) );
        }

        return list;
    }

    @Override
    public List<MedicamentConventionDTO> toDto(List<MedicamentConvention> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<MedicamentConventionDTO> list = new ArrayList<MedicamentConventionDTO>( entityList.size() );
        for ( MedicamentConvention medicamentConvention : entityList ) {
            list.add( toDto( medicamentConvention ) );
        }

        return list;
    }

    @Override
    public void partialUpdate(MedicamentConvention entity, MedicamentConventionDTO dto) {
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
        if ( dto.getForfaitMedicamentId() != null ) {
            entity.setForfaitMedicamentId( dto.getForfaitMedicamentId() );
        }
    }

    @Override
    public MedicamentConventionDTO toDto(MedicamentConvention medicamentConvention) {
        if ( medicamentConvention == null ) {
            return null;
        }

        MedicamentConventionDTO medicamentConventionDTO = new MedicamentConventionDTO();

        medicamentConventionDTO.setConvention( conventionMapper.toDto( medicamentConvention.getConvention() ) );
        medicamentConventionDTO.setForfaitMedicamentId( medicamentConvention.getForfaitMedicamentId() );
        medicamentConventionDTO.setId( medicamentConvention.getId() );
        medicamentConventionDTO.setDateCreation( medicamentConvention.getDateCreation() );
        medicamentConventionDTO.setDateSuppression( medicamentConvention.getDateSuppression() );
        medicamentConventionDTO.setEtat( medicamentConvention.getEtat() );
        medicamentConventionDTO.setUserInsertId( medicamentConvention.getUserInsertId() );

        return medicamentConventionDTO;
    }

    @Override
    public MedicamentConventionDTO toDtoId(MedicamentConventionDTO medicamentConvention) {
        if ( medicamentConvention == null ) {
            return null;
        }

        MedicamentConventionDTO medicamentConventionDTO = new MedicamentConventionDTO();

        medicamentConventionDTO.setId( medicamentConvention.getId() );

        return medicamentConventionDTO;
    }
}
