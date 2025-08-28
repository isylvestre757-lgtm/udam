package sn.cmu.udam.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import sn.cmu.udam.domain.Historique;
import sn.cmu.udam.service.dto.HistoriqueDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-28T16:47:54+0000",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.42.50.v20250729-0351, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class HistoriqueMapperImpl implements HistoriqueMapper {

    @Override
    public Historique toEntity(HistoriqueDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Historique historique = new Historique();

        historique.id( dto.getId() );
        historique.setBeneficiaire( dto.getBeneficiaire() );
        historique.setBeneficiaireId( dto.getBeneficiaireId() );
        historique.setDateAjout( dto.getDateAjout() );
        historique.setStructureId( dto.getStructureId() );
        historique.setGroupeAdhesion( dto.getGroupeAdhesion() );
        historique.setDateDebutC( dto.getDateDebutC() );
        historique.setDateFinC( dto.getDateFinC() );
        historique.setStatut( dto.getStatut() );

        return historique;
    }

    @Override
    public List<Historique> toEntity(List<HistoriqueDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<Historique> list = new ArrayList<Historique>( dtoList.size() );
        for ( HistoriqueDTO historiqueDTO : dtoList ) {
            list.add( toEntity( historiqueDTO ) );
        }

        return list;
    }

    @Override
    public List<HistoriqueDTO> toDto(List<Historique> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<HistoriqueDTO> list = new ArrayList<HistoriqueDTO>( entityList.size() );
        for ( Historique historique : entityList ) {
            list.add( toDto( historique ) );
        }

        return list;
    }

    @Override
    public void partialUpdate(Historique entity, HistoriqueDTO dto) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getId() != null ) {
            entity.id( dto.getId() );
        }
        if ( dto.getBeneficiaire() != null ) {
            entity.setBeneficiaire( dto.getBeneficiaire() );
        }
        if ( dto.getBeneficiaireId() != null ) {
            entity.setBeneficiaireId( dto.getBeneficiaireId() );
        }
        if ( dto.getDateAjout() != null ) {
            entity.setDateAjout( dto.getDateAjout() );
        }
        if ( dto.getStructureId() != null ) {
            entity.setStructureId( dto.getStructureId() );
        }
        if ( dto.getGroupeAdhesion() != null ) {
            entity.setGroupeAdhesion( dto.getGroupeAdhesion() );
        }
        if ( dto.getDateDebutC() != null ) {
            entity.setDateDebutC( dto.getDateDebutC() );
        }
        if ( dto.getDateFinC() != null ) {
            entity.setDateFinC( dto.getDateFinC() );
        }
        if ( dto.getStatut() != null ) {
            entity.setStatut( dto.getStatut() );
        }
    }

    @Override
    public HistoriqueDTO toDto(Historique s) {
        if ( s == null ) {
            return null;
        }

        HistoriqueDTO historiqueDTO = new HistoriqueDTO();

        historiqueDTO.setId( s.getId() );
        historiqueDTO.setBeneficiaire( s.getBeneficiaire() );
        historiqueDTO.setBeneficiaireId( s.getBeneficiaireId() );
        historiqueDTO.setDateAjout( s.getDateAjout() );
        historiqueDTO.setStructureId( s.getStructureId() );
        historiqueDTO.setGroupeAdhesion( s.getGroupeAdhesion() );
        historiqueDTO.setDateDebutC( s.getDateDebutC() );
        historiqueDTO.setDateFinC( s.getDateFinC() );
        historiqueDTO.setStatut( s.getStatut() );

        return historiqueDTO;
    }
}
