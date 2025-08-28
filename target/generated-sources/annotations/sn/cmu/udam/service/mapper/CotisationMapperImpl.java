package sn.cmu.udam.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import sn.cmu.udam.domain.Cotisation;
import sn.cmu.udam.domain.Option;
import sn.cmu.udam.domain.TypeCotisation;
import sn.cmu.udam.service.dto.CotisationDTO;
import sn.cmu.udam.service.dto.OptionDTO;
import sn.cmu.udam.service.dto.TypeCotisationDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-28T16:47:52+0000",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.42.50.v20250729-0351, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class CotisationMapperImpl implements CotisationMapper {

    @Autowired
    private TypeBeneficiaireMapper typeBeneficiaireMapper;
    @Autowired
    private BeneficiaireMapper beneficiaireMapper;
    @Autowired
    private IntervalleMapper intervalleMapper;
    @Autowired
    private AdhesionMapper adhesionMapper;

    @Override
    public Cotisation toEntity(CotisationDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Cotisation cotisation = new Cotisation();

        cotisation.id( dto.getId() );
        cotisation.setMontant( dto.getMontant() );
        cotisation.setDateDebut( dto.getDateDebut() );
        cotisation.setDateFin( dto.getDateFin() );
        cotisation.setDateCotisation( dto.getDateCotisation() );
        cotisation.setStructureId( dto.getStructureId() );
        cotisation.setUserInsertId( dto.getUserInsertId() );
        cotisation.setUserUpdateId( dto.getUserUpdateId() );
        cotisation.setDateInsert( dto.getDateInsert() );
        cotisation.setDateUpdate( dto.getDateUpdate() );
        cotisation.setEcritureComptable( dto.getEcritureComptable() );
        cotisation.setEstPaye( dto.getEstPaye() );
        cotisation.setNbreJours( dto.getNbreJours() );
        cotisation.setDelaiObservation( dto.getDelaiObservation() );
        cotisation.setRenouvellement( dto.getRenouvellement() );
        cotisation.setTypeBeneficiaire( typeBeneficiaireMapper.toEntity( dto.getTypeBeneficiaire() ) );
        cotisation.setTypeCotisation( typeCotisationDTOToTypeCotisation( dto.getTypeCotisation() ) );
        cotisation.setBeneficiaire( beneficiaireMapper.toEntity( dto.getBeneficiaire() ) );
        cotisation.setAdhesion( adhesionMapper.toEntity( dto.getAdhesion() ) );

        return cotisation;
    }

    @Override
    public List<Cotisation> toEntity(List<CotisationDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<Cotisation> list = new ArrayList<Cotisation>( dtoList.size() );
        for ( CotisationDTO cotisationDTO : dtoList ) {
            list.add( toEntity( cotisationDTO ) );
        }

        return list;
    }

    @Override
    public List<CotisationDTO> toDto(List<Cotisation> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<CotisationDTO> list = new ArrayList<CotisationDTO>( entityList.size() );
        for ( Cotisation cotisation : entityList ) {
            list.add( toDto( cotisation ) );
        }

        return list;
    }

    @Override
    public void partialUpdate(Cotisation entity, CotisationDTO dto) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getId() != null ) {
            entity.id( dto.getId() );
        }
        if ( dto.getMontant() != null ) {
            entity.setMontant( dto.getMontant() );
        }
        if ( dto.getDateDebut() != null ) {
            entity.setDateDebut( dto.getDateDebut() );
        }
        if ( dto.getDateFin() != null ) {
            entity.setDateFin( dto.getDateFin() );
        }
        if ( dto.getDateCotisation() != null ) {
            entity.setDateCotisation( dto.getDateCotisation() );
        }
        if ( dto.getStructureId() != null ) {
            entity.setStructureId( dto.getStructureId() );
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
        if ( dto.getEcritureComptable() != null ) {
            entity.setEcritureComptable( dto.getEcritureComptable() );
        }
        if ( dto.getEstPaye() != null ) {
            entity.setEstPaye( dto.getEstPaye() );
        }
        if ( dto.getNbreJours() != null ) {
            entity.setNbreJours( dto.getNbreJours() );
        }
        if ( dto.getDelaiObservation() != null ) {
            entity.setDelaiObservation( dto.getDelaiObservation() );
        }
        if ( dto.getRenouvellement() != null ) {
            entity.setRenouvellement( dto.getRenouvellement() );
        }
        if ( dto.getTypeBeneficiaire() != null ) {
            entity.setTypeBeneficiaire( typeBeneficiaireMapper.toEntity( dto.getTypeBeneficiaire() ) );
        }
        if ( dto.getTypeCotisation() != null ) {
            if ( entity.getTypeCotisation() == null ) {
                entity.setTypeCotisation( new TypeCotisation() );
            }
            typeCotisationDTOToTypeCotisation1( dto.getTypeCotisation(), entity.getTypeCotisation() );
        }
        if ( dto.getBeneficiaire() != null ) {
            entity.setBeneficiaire( beneficiaireMapper.toEntity( dto.getBeneficiaire() ) );
        }
        if ( dto.getAdhesion() != null ) {
            entity.setAdhesion( adhesionMapper.toEntity( dto.getAdhesion() ) );
        }
    }

    @Override
    public CotisationDTO toDto(Cotisation s) {
        if ( s == null ) {
            return null;
        }

        CotisationDTO cotisationDTO = new CotisationDTO();

        cotisationDTO.setTypeBeneficiaire( typeBeneficiaireMapper.toDto( s.getTypeBeneficiaire() ) );
        cotisationDTO.setBeneficiaire( beneficiaireMapper.toDto( s.getBeneficiaire() ) );
        cotisationDTO.setAdhesion( adhesionMapper.toDto( s.getAdhesion() ) );
        cotisationDTO.setId( s.getId() );
        cotisationDTO.setMontant( s.getMontant() );
        cotisationDTO.setStructureId( s.getStructureId() );
        cotisationDTO.setUserInsertId( s.getUserInsertId() );
        cotisationDTO.setUserUpdateId( s.getUserUpdateId() );
        cotisationDTO.setDateInsert( s.getDateInsert() );
        cotisationDTO.setDateUpdate( s.getDateUpdate() );
        cotisationDTO.setDateDebut( s.getDateDebut() );
        cotisationDTO.setDateFin( s.getDateFin() );
        cotisationDTO.setDateCotisation( s.getDateCotisation() );
        cotisationDTO.setEcritureComptable( s.getEcritureComptable() );
        cotisationDTO.setEstPaye( s.getEstPaye() );
        cotisationDTO.setNbreJours( s.getNbreJours() );
        cotisationDTO.setDelaiObservation( s.getDelaiObservation() );
        cotisationDTO.setRenouvellement( s.getRenouvellement() );
        cotisationDTO.setTypeCotisation( typeCotisationToTypeCotisationDTO( s.getTypeCotisation() ) );

        return cotisationDTO;
    }

    @Override
    public CotisationDTO toDtoId(Cotisation cotisation) {
        if ( cotisation == null ) {
            return null;
        }

        CotisationDTO cotisationDTO = new CotisationDTO();

        cotisationDTO.setId( cotisation.getId() );

        return cotisationDTO;
    }

    protected Option optionDTOToOption(OptionDTO optionDTO) {
        if ( optionDTO == null ) {
            return null;
        }

        Option option = new Option();

        option.id( optionDTO.getId() );
        option.setLibelle( optionDTO.getLibelle() );
        option.setDelaiObservation( optionDTO.getDelaiObservation() );
        option.setStructureId( optionDTO.getStructureId() );
        option.setUserInsertId( optionDTO.getUserInsertId() );
        option.setUserUpdateId( optionDTO.getUserUpdateId() );
        option.setDateInsert( optionDTO.getDateInsert() );
        option.setDateUpdate( optionDTO.getDateUpdate() );

        return option;
    }

    protected TypeCotisation typeCotisationDTOToTypeCotisation(TypeCotisationDTO typeCotisationDTO) {
        if ( typeCotisationDTO == null ) {
            return null;
        }

        TypeCotisation typeCotisation = new TypeCotisation();

        typeCotisation.id( typeCotisationDTO.getId() );
        typeCotisation.setCode( typeCotisationDTO.getCode() );
        typeCotisation.setNbreJours( typeCotisationDTO.getNbreJours() );
        typeCotisation.setDelaiObservation( typeCotisationDTO.getDelaiObservation() );
        typeCotisation.setStructureId( typeCotisationDTO.getStructureId() );
        typeCotisation.setUserInsertId( typeCotisationDTO.getUserInsertId() );
        typeCotisation.setUserUpdateId( typeCotisationDTO.getUserUpdateId() );
        typeCotisation.setDateInsert( typeCotisationDTO.getDateInsert() );
        typeCotisation.setDateUpdate( typeCotisationDTO.getDateUpdate() );
        typeCotisation.setIntervalle( intervalleMapper.toEntity( typeCotisationDTO.getIntervalle() ) );
        typeCotisation.setOption( optionDTOToOption( typeCotisationDTO.getOption() ) );

        return typeCotisation;
    }

    protected void optionDTOToOption1(OptionDTO optionDTO, Option mappingTarget) {
        if ( optionDTO == null ) {
            return;
        }

        if ( optionDTO.getId() != null ) {
            mappingTarget.id( optionDTO.getId() );
        }
        if ( optionDTO.getLibelle() != null ) {
            mappingTarget.setLibelle( optionDTO.getLibelle() );
        }
        if ( optionDTO.getDelaiObservation() != null ) {
            mappingTarget.setDelaiObservation( optionDTO.getDelaiObservation() );
        }
        if ( optionDTO.getStructureId() != null ) {
            mappingTarget.setStructureId( optionDTO.getStructureId() );
        }
        if ( optionDTO.getUserInsertId() != null ) {
            mappingTarget.setUserInsertId( optionDTO.getUserInsertId() );
        }
        if ( optionDTO.getUserUpdateId() != null ) {
            mappingTarget.setUserUpdateId( optionDTO.getUserUpdateId() );
        }
        if ( optionDTO.getDateInsert() != null ) {
            mappingTarget.setDateInsert( optionDTO.getDateInsert() );
        }
        if ( optionDTO.getDateUpdate() != null ) {
            mappingTarget.setDateUpdate( optionDTO.getDateUpdate() );
        }
    }

    protected void typeCotisationDTOToTypeCotisation1(TypeCotisationDTO typeCotisationDTO, TypeCotisation mappingTarget) {
        if ( typeCotisationDTO == null ) {
            return;
        }

        if ( typeCotisationDTO.getId() != null ) {
            mappingTarget.id( typeCotisationDTO.getId() );
        }
        if ( typeCotisationDTO.getCode() != null ) {
            mappingTarget.setCode( typeCotisationDTO.getCode() );
        }
        if ( typeCotisationDTO.getNbreJours() != null ) {
            mappingTarget.setNbreJours( typeCotisationDTO.getNbreJours() );
        }
        if ( typeCotisationDTO.getDelaiObservation() != null ) {
            mappingTarget.setDelaiObservation( typeCotisationDTO.getDelaiObservation() );
        }
        if ( typeCotisationDTO.getStructureId() != null ) {
            mappingTarget.setStructureId( typeCotisationDTO.getStructureId() );
        }
        if ( typeCotisationDTO.getUserInsertId() != null ) {
            mappingTarget.setUserInsertId( typeCotisationDTO.getUserInsertId() );
        }
        if ( typeCotisationDTO.getUserUpdateId() != null ) {
            mappingTarget.setUserUpdateId( typeCotisationDTO.getUserUpdateId() );
        }
        if ( typeCotisationDTO.getDateInsert() != null ) {
            mappingTarget.setDateInsert( typeCotisationDTO.getDateInsert() );
        }
        if ( typeCotisationDTO.getDateUpdate() != null ) {
            mappingTarget.setDateUpdate( typeCotisationDTO.getDateUpdate() );
        }
        if ( typeCotisationDTO.getIntervalle() != null ) {
            mappingTarget.setIntervalle( intervalleMapper.toEntity( typeCotisationDTO.getIntervalle() ) );
        }
        if ( typeCotisationDTO.getOption() != null ) {
            if ( mappingTarget.getOption() == null ) {
                mappingTarget.setOption( new Option() );
            }
            optionDTOToOption1( typeCotisationDTO.getOption(), mappingTarget.getOption() );
        }
    }

    protected OptionDTO optionToOptionDTO(Option option) {
        if ( option == null ) {
            return null;
        }

        OptionDTO optionDTO = new OptionDTO();

        optionDTO.setId( option.getId() );
        optionDTO.setLibelle( option.getLibelle() );
        optionDTO.setDelaiObservation( option.getDelaiObservation() );
        optionDTO.setStructureId( option.getStructureId() );
        optionDTO.setUserInsertId( option.getUserInsertId() );
        optionDTO.setUserUpdateId( option.getUserUpdateId() );
        optionDTO.setDateInsert( option.getDateInsert() );
        optionDTO.setDateUpdate( option.getDateUpdate() );

        return optionDTO;
    }

    protected TypeCotisationDTO typeCotisationToTypeCotisationDTO(TypeCotisation typeCotisation) {
        if ( typeCotisation == null ) {
            return null;
        }

        TypeCotisationDTO typeCotisationDTO = new TypeCotisationDTO();

        typeCotisationDTO.setId( typeCotisation.getId() );
        typeCotisationDTO.setCode( typeCotisation.getCode() );
        typeCotisationDTO.setNbreJours( typeCotisation.getNbreJours() );
        typeCotisationDTO.setDelaiObservation( typeCotisation.getDelaiObservation() );
        typeCotisationDTO.setStructureId( typeCotisation.getStructureId() );
        typeCotisationDTO.setUserInsertId( typeCotisation.getUserInsertId() );
        typeCotisationDTO.setUserUpdateId( typeCotisation.getUserUpdateId() );
        typeCotisationDTO.setDateInsert( typeCotisation.getDateInsert() );
        typeCotisationDTO.setDateUpdate( typeCotisation.getDateUpdate() );
        typeCotisationDTO.setIntervalle( intervalleMapper.toDto( typeCotisation.getIntervalle() ) );
        typeCotisationDTO.setOption( optionToOptionDTO( typeCotisation.getOption() ) );

        return typeCotisationDTO;
    }
}
