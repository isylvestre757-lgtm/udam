package sn.cmu.udam.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import sn.cmu.udam.domain.PrestataireSoin;
import sn.cmu.udam.service.dto.PrestataireSoinDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-28T16:47:55+0000",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.42.50.v20250729-0351, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class PrestataireSoinMapperImpl implements PrestataireSoinMapper {

    @Autowired
    private ProfilPrestataireMapper profilPrestataireMapper;

    @Override
    public PrestataireSoin toEntity(PrestataireSoinDTO dto) {
        if ( dto == null ) {
            return null;
        }

        PrestataireSoin prestataireSoin = new PrestataireSoin();

        prestataireSoin.id( dto.getId() );
        prestataireSoin.setNom( dto.getNom() );
        prestataireSoin.setPrenom( dto.getPrenom() );
        prestataireSoin.setEmail( dto.getEmail() );
        prestataireSoin.setTelephone( dto.getTelephone() );
        prestataireSoin.setAdresse( dto.getAdresse() );
        prestataireSoin.setStructureId( dto.getStructureId() );
        prestataireSoin.setUserInsertId( dto.getUserInsertId() );
        prestataireSoin.setUserUpdateId( dto.getUserUpdateId() );
        prestataireSoin.setDateInsert( dto.getDateInsert() );
        prestataireSoin.setDateUpdate( dto.getDateUpdate() );
        prestataireSoin.setProfilPrestatire( profilPrestataireMapper.toEntity( dto.getProfilPrestatire() ) );

        return prestataireSoin;
    }

    @Override
    public List<PrestataireSoin> toEntity(List<PrestataireSoinDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<PrestataireSoin> list = new ArrayList<PrestataireSoin>( dtoList.size() );
        for ( PrestataireSoinDTO prestataireSoinDTO : dtoList ) {
            list.add( toEntity( prestataireSoinDTO ) );
        }

        return list;
    }

    @Override
    public List<PrestataireSoinDTO> toDto(List<PrestataireSoin> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<PrestataireSoinDTO> list = new ArrayList<PrestataireSoinDTO>( entityList.size() );
        for ( PrestataireSoin prestataireSoin : entityList ) {
            list.add( toDto( prestataireSoin ) );
        }

        return list;
    }

    @Override
    public void partialUpdate(PrestataireSoin entity, PrestataireSoinDTO dto) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getId() != null ) {
            entity.id( dto.getId() );
        }
        if ( dto.getNom() != null ) {
            entity.setNom( dto.getNom() );
        }
        if ( dto.getPrenom() != null ) {
            entity.setPrenom( dto.getPrenom() );
        }
        if ( dto.getEmail() != null ) {
            entity.setEmail( dto.getEmail() );
        }
        if ( dto.getTelephone() != null ) {
            entity.setTelephone( dto.getTelephone() );
        }
        if ( dto.getAdresse() != null ) {
            entity.setAdresse( dto.getAdresse() );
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
        if ( dto.getProfilPrestatire() != null ) {
            entity.setProfilPrestatire( profilPrestataireMapper.toEntity( dto.getProfilPrestatire() ) );
        }
    }

    @Override
    public PrestataireSoinDTO toDto(PrestataireSoin s) {
        if ( s == null ) {
            return null;
        }

        PrestataireSoinDTO prestataireSoinDTO = new PrestataireSoinDTO();

        prestataireSoinDTO.setProfilPrestatire( profilPrestataireMapper.toDtoId( s.getProfilPrestatire() ) );
        prestataireSoinDTO.setId( s.getId() );
        prestataireSoinDTO.setNom( s.getNom() );
        prestataireSoinDTO.setPrenom( s.getPrenom() );
        prestataireSoinDTO.setEmail( s.getEmail() );
        prestataireSoinDTO.setTelephone( s.getTelephone() );
        prestataireSoinDTO.setAdresse( s.getAdresse() );
        prestataireSoinDTO.setStructureId( s.getStructureId() );
        prestataireSoinDTO.setUserInsertId( s.getUserInsertId() );
        prestataireSoinDTO.setUserUpdateId( s.getUserUpdateId() );
        prestataireSoinDTO.setDateInsert( s.getDateInsert() );
        prestataireSoinDTO.setDateUpdate( s.getDateUpdate() );

        return prestataireSoinDTO;
    }

    @Override
    public PrestataireSoinDTO toDtoId(PrestataireSoin prestataireSoin) {
        if ( prestataireSoin == null ) {
            return null;
        }

        PrestataireSoinDTO prestataireSoinDTO = new PrestataireSoinDTO();

        prestataireSoinDTO.setId( prestataireSoin.getId() );

        return prestataireSoinDTO;
    }
}
