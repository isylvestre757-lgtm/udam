package sn.cmu.udam.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import sn.cmu.udam.domain.Convention;
import sn.cmu.udam.service.dto.ConventionDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-28T16:47:54+0000",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.42.50.v20250729-0351, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class ConventionMapperImpl implements ConventionMapper {

    @Override
    public Convention toEntity(ConventionDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Convention convention = new Convention();

        convention.id( dto.getId() );
        convention.setEtat( dto.getEtat() );
        convention.setUserInsertId( dto.getUserInsertId() );
        convention.setUserUpdateId( dto.getUserUpdateId() );
        convention.setDateInsert( dto.getDateInsert() );
        convention.setDateUpdate( dto.getDateUpdate() );
        convention.setStructureAssureurId( dto.getStructureAssureurId() );
        convention.setStructurePrestataireId( dto.getStructurePrestataireId() );
        convention.setDateDebutPeriode( dto.getDateDebutPeriode() );
        convention.setDateFinPeriode( dto.getDateFinPeriode() );
        convention.setCaution( dto.getCaution() );
        convention.setDenomination( dto.getDenomination() );
        convention.setTypeFacturation( dto.getTypeFacturation() );

        return convention;
    }

    @Override
    public ConventionDTO toDto(Convention entity) {
        if ( entity == null ) {
            return null;
        }

        ConventionDTO conventionDTO = new ConventionDTO();

        conventionDTO.setId( entity.getId() );
        conventionDTO.setEtat( entity.getEtat() );
        conventionDTO.setUserInsertId( entity.getUserInsertId() );
        conventionDTO.setUserUpdateId( entity.getUserUpdateId() );
        conventionDTO.setDateInsert( entity.getDateInsert() );
        conventionDTO.setDateUpdate( entity.getDateUpdate() );
        conventionDTO.setCaution( entity.getCaution() );
        conventionDTO.setDenomination( entity.getDenomination() );
        conventionDTO.setStructureAssureurId( entity.getStructureAssureurId() );
        conventionDTO.setStructurePrestataireId( entity.getStructurePrestataireId() );
        conventionDTO.setDateDebutPeriode( entity.getDateDebutPeriode() );
        conventionDTO.setDateFinPeriode( entity.getDateFinPeriode() );
        conventionDTO.setTypeFacturation( entity.getTypeFacturation() );

        return conventionDTO;
    }

    @Override
    public List<Convention> toEntity(List<ConventionDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<Convention> list = new ArrayList<Convention>( dtoList.size() );
        for ( ConventionDTO conventionDTO : dtoList ) {
            list.add( toEntity( conventionDTO ) );
        }

        return list;
    }

    @Override
    public List<ConventionDTO> toDto(List<Convention> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<ConventionDTO> list = new ArrayList<ConventionDTO>( entityList.size() );
        for ( Convention convention : entityList ) {
            list.add( toDto( convention ) );
        }

        return list;
    }

    @Override
    public void partialUpdate(Convention entity, ConventionDTO dto) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getId() != null ) {
            entity.id( dto.getId() );
        }
        entity.setEtat( dto.getEtat() );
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
        if ( dto.getStructureAssureurId() != null ) {
            entity.setStructureAssureurId( dto.getStructureAssureurId() );
        }
        if ( dto.getStructurePrestataireId() != null ) {
            entity.setStructurePrestataireId( dto.getStructurePrestataireId() );
        }
        if ( dto.getDateDebutPeriode() != null ) {
            entity.setDateDebutPeriode( dto.getDateDebutPeriode() );
        }
        if ( dto.getDateFinPeriode() != null ) {
            entity.setDateFinPeriode( dto.getDateFinPeriode() );
        }
        if ( dto.getCaution() != null ) {
            entity.setCaution( dto.getCaution() );
        }
        if ( dto.getDenomination() != null ) {
            entity.setDenomination( dto.getDenomination() );
        }
        if ( dto.getTypeFacturation() != null ) {
            entity.setTypeFacturation( dto.getTypeFacturation() );
        }
    }

    @Override
    public ConventionDTO toDtoId(Convention convention) {
        if ( convention == null ) {
            return null;
        }

        ConventionDTO conventionDTO = new ConventionDTO();

        conventionDTO.setId( convention.getId() );

        return conventionDTO;
    }
}
