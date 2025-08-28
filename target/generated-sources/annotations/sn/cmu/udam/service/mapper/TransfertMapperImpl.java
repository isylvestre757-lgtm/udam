package sn.cmu.udam.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import sn.cmu.udam.domain.Transfert;
import sn.cmu.udam.service.dto.TransfertDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-28T16:47:54+0000",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.42.50.v20250729-0351, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class TransfertMapperImpl implements TransfertMapper {

    @Autowired
    private BeneficiaireMapper beneficiaireMapper;
    @Autowired
    private GroupeMapper groupeMapper;

    @Override
    public Transfert toEntity(TransfertDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Transfert transfert = new Transfert();

        transfert.id( dto.getId() );
        transfert.setMotif( dto.getMotif() );
        transfert.setStatut( dto.getStatut() );
        transfert.setDateTransfert( dto.getDateTransfert() );
        transfert.setUserInsertId( dto.getUserInsertId() );
        transfert.setUserUpdateId( dto.getUserUpdateId() );
        transfert.setDateInsert( dto.getDateInsert() );
        transfert.setDateUpdate( dto.getDateUpdate() );
        transfert.setBeneficiaire( beneficiaireMapper.toEntity( dto.getBeneficiaire() ) );
        transfert.setGroupe( groupeMapper.toEntity( dto.getGroupe() ) );

        return transfert;
    }

    @Override
    public List<Transfert> toEntity(List<TransfertDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<Transfert> list = new ArrayList<Transfert>( dtoList.size() );
        for ( TransfertDTO transfertDTO : dtoList ) {
            list.add( toEntity( transfertDTO ) );
        }

        return list;
    }

    @Override
    public List<TransfertDTO> toDto(List<Transfert> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<TransfertDTO> list = new ArrayList<TransfertDTO>( entityList.size() );
        for ( Transfert transfert : entityList ) {
            list.add( toDto( transfert ) );
        }

        return list;
    }

    @Override
    public void partialUpdate(Transfert entity, TransfertDTO dto) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getId() != null ) {
            entity.id( dto.getId() );
        }
        if ( dto.getMotif() != null ) {
            entity.setMotif( dto.getMotif() );
        }
        if ( dto.getStatut() != null ) {
            entity.setStatut( dto.getStatut() );
        }
        if ( dto.getDateTransfert() != null ) {
            entity.setDateTransfert( dto.getDateTransfert() );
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
        if ( dto.getBeneficiaire() != null ) {
            entity.setBeneficiaire( beneficiaireMapper.toEntity( dto.getBeneficiaire() ) );
        }
        if ( dto.getGroupe() != null ) {
            entity.setGroupe( groupeMapper.toEntity( dto.getGroupe() ) );
        }
    }

    @Override
    public TransfertDTO toDto(Transfert s) {
        if ( s == null ) {
            return null;
        }

        TransfertDTO transfertDTO = new TransfertDTO();

        transfertDTO.setBeneficiaire( beneficiaireMapper.toDto( s.getBeneficiaire() ) );
        transfertDTO.setGroupe( groupeMapper.toDto( s.getGroupe() ) );
        transfertDTO.setId( s.getId() );
        transfertDTO.setMotif( s.getMotif() );
        transfertDTO.setStatut( s.getStatut() );
        transfertDTO.setDateTransfert( s.getDateTransfert() );
        transfertDTO.setUserInsertId( s.getUserInsertId() );
        transfertDTO.setUserUpdateId( s.getUserUpdateId() );
        transfertDTO.setDateInsert( s.getDateInsert() );
        transfertDTO.setDateUpdate( s.getDateUpdate() );

        return transfertDTO;
    }
}
