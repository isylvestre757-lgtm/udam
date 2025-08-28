package sn.cmu.udam.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import sn.cmu.udam.domain.Groupe;
import sn.cmu.udam.service.dto.GroupeDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-28T16:47:53+0000",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.42.50.v20250729-0351, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class GroupeMapperImpl implements GroupeMapper {

    @Autowired
    private TypeGroupeMapper typeGroupeMapper;
    @Autowired
    private TypeBeneficiaireMapper typeBeneficiaireMapper;

    @Override
    public Groupe toEntity(GroupeDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Groupe groupe = new Groupe();

        groupe.id( dto.getId() );
        groupe.setDescription( dto.getDescription() );
        groupe.setDenomination( dto.getDenomination() );
        groupe.setMontantAcompte( dto.getMontantAcompte() );
        groupe.setMontantAdhesion( dto.getMontantAdhesion() );
        groupe.setEtat( dto.getEtat() );
        groupe.setNbrMembre( dto.getNbrMembre() );
        groupe.setUserInsertId( dto.getUserInsertId() );
        groupe.setUserUpdateId( dto.getUserUpdateId() );
        groupe.setDateInsert( dto.getDateInsert() );
        groupe.setDateUpdate( dto.getDateUpdate() );
        groupe.setTypeGroupe( typeGroupeMapper.toEntity( dto.getTypeGroupe() ) );
        groupe.setStructureId( dto.getStructureId() );
        groupe.setTypeBeneficiaire( typeBeneficiaireMapper.toEntity( dto.getTypeBeneficiaire() ) );

        return groupe;
    }

    @Override
    public List<Groupe> toEntity(List<GroupeDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<Groupe> list = new ArrayList<Groupe>( dtoList.size() );
        for ( GroupeDTO groupeDTO : dtoList ) {
            list.add( toEntity( groupeDTO ) );
        }

        return list;
    }

    @Override
    public List<GroupeDTO> toDto(List<Groupe> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<GroupeDTO> list = new ArrayList<GroupeDTO>( entityList.size() );
        for ( Groupe groupe : entityList ) {
            list.add( toDto( groupe ) );
        }

        return list;
    }

    @Override
    public void partialUpdate(Groupe entity, GroupeDTO dto) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getId() != null ) {
            entity.id( dto.getId() );
        }
        if ( dto.getDescription() != null ) {
            entity.setDescription( dto.getDescription() );
        }
        if ( dto.getDenomination() != null ) {
            entity.setDenomination( dto.getDenomination() );
        }
        if ( dto.getMontantAcompte() != null ) {
            entity.setMontantAcompte( dto.getMontantAcompte() );
        }
        if ( dto.getMontantAdhesion() != null ) {
            entity.setMontantAdhesion( dto.getMontantAdhesion() );
        }
        if ( dto.getEtat() != null ) {
            entity.setEtat( dto.getEtat() );
        }
        if ( dto.getNbrMembre() != null ) {
            entity.setNbrMembre( dto.getNbrMembre() );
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
        if ( dto.getTypeGroupe() != null ) {
            entity.setTypeGroupe( typeGroupeMapper.toEntity( dto.getTypeGroupe() ) );
        }
        if ( dto.getStructureId() != null ) {
            entity.setStructureId( dto.getStructureId() );
        }
        if ( dto.getTypeBeneficiaire() != null ) {
            entity.setTypeBeneficiaire( typeBeneficiaireMapper.toEntity( dto.getTypeBeneficiaire() ) );
        }
    }

    @Override
    public GroupeDTO toDto(Groupe s) {
        if ( s == null ) {
            return null;
        }

        GroupeDTO groupeDTO = new GroupeDTO();

        groupeDTO.setTypeBeneficiaire( typeBeneficiaireMapper.toDto( s.getTypeBeneficiaire() ) );
        groupeDTO.setTypeGroupe( typeGroupeMapper.toDto( s.getTypeGroupe() ) );
        groupeDTO.setId( s.getId() );
        groupeDTO.setDescription( s.getDescription() );
        groupeDTO.setDenomination( s.getDenomination() );
        groupeDTO.setMontantAcompte( s.getMontantAcompte() );
        groupeDTO.setMontantAdhesion( s.getMontantAdhesion() );
        groupeDTO.setEtat( s.getEtat() );
        groupeDTO.setNbrMembre( s.getNbrMembre() );
        groupeDTO.setUserInsertId( s.getUserInsertId() );
        groupeDTO.setUserUpdateId( s.getUserUpdateId() );
        groupeDTO.setDateInsert( s.getDateInsert() );
        groupeDTO.setDateUpdate( s.getDateUpdate() );
        groupeDTO.setStructureId( s.getStructureId() );

        return groupeDTO;
    }

    @Override
    public GroupeDTO toDtoId(Groupe groupe) {
        if ( groupe == null ) {
            return null;
        }

        GroupeDTO groupeDTO = new GroupeDTO();

        groupeDTO.setId( groupe.getId() );

        return groupeDTO;
    }

    @Override
    public GroupeDTO toDtoDenomination(Groupe groupe) {
        if ( groupe == null ) {
            return null;
        }

        GroupeDTO groupeDTO = new GroupeDTO();

        groupeDTO.setId( groupe.getId() );
        groupeDTO.setDenomination( groupe.getDenomination() );
        groupeDTO.setTypeGroupe( typeGroupeMapper.toDto( groupe.getTypeGroupe() ) );

        return groupeDTO;
    }
}
