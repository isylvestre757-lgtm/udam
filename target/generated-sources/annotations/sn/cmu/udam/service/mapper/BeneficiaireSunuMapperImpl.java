package sn.cmu.udam.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import sn.cmu.udam.domain.BeneficiaireSunu;
import sn.cmu.udam.service.dto.BeneficiaireSunuDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-28T16:47:53+0000",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.42.50.v20250729-0351, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class BeneficiaireSunuMapperImpl implements BeneficiaireSunuMapper {

    @Override
    public BeneficiaireSunu toEntity(BeneficiaireSunuDTO dto) {
        if ( dto == null ) {
            return null;
        }

        BeneficiaireSunu beneficiaireSunu = new BeneficiaireSunu();

        beneficiaireSunu.setId( dto.getId() );
        beneficiaireSunu.setPrenom( dto.getPrenom() );
        beneficiaireSunu.setNom( dto.getNom() );
        beneficiaireSunu.setTelephone( dto.getTelephone() );
        beneficiaireSunu.setOrdre( dto.getOrdre() );
        beneficiaireSunu.setCodeAssure( dto.getCodeAssure() );

        return beneficiaireSunu;
    }

    @Override
    public BeneficiaireSunuDTO toDto(BeneficiaireSunu entity) {
        if ( entity == null ) {
            return null;
        }

        BeneficiaireSunuDTO beneficiaireSunuDTO = new BeneficiaireSunuDTO();

        beneficiaireSunuDTO.setId( entity.getId() );
        beneficiaireSunuDTO.setPrenom( entity.getPrenom() );
        beneficiaireSunuDTO.setNom( entity.getNom() );
        beneficiaireSunuDTO.setTelephone( entity.getTelephone() );
        beneficiaireSunuDTO.setOrdre( entity.getOrdre() );
        beneficiaireSunuDTO.setCodeAssure( entity.getCodeAssure() );

        return beneficiaireSunuDTO;
    }

    @Override
    public List<BeneficiaireSunu> toEntity(List<BeneficiaireSunuDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<BeneficiaireSunu> list = new ArrayList<BeneficiaireSunu>( dtoList.size() );
        for ( BeneficiaireSunuDTO beneficiaireSunuDTO : dtoList ) {
            list.add( toEntity( beneficiaireSunuDTO ) );
        }

        return list;
    }

    @Override
    public List<BeneficiaireSunuDTO> toDto(List<BeneficiaireSunu> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<BeneficiaireSunuDTO> list = new ArrayList<BeneficiaireSunuDTO>( entityList.size() );
        for ( BeneficiaireSunu beneficiaireSunu : entityList ) {
            list.add( toDto( beneficiaireSunu ) );
        }

        return list;
    }

    @Override
    public void partialUpdate(BeneficiaireSunu entity, BeneficiaireSunuDTO dto) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getId() != null ) {
            entity.setId( dto.getId() );
        }
        if ( dto.getPrenom() != null ) {
            entity.setPrenom( dto.getPrenom() );
        }
        if ( dto.getNom() != null ) {
            entity.setNom( dto.getNom() );
        }
        if ( dto.getTelephone() != null ) {
            entity.setTelephone( dto.getTelephone() );
        }
        if ( dto.getOrdre() != null ) {
            entity.setOrdre( dto.getOrdre() );
        }
        if ( dto.getCodeAssure() != null ) {
            entity.setCodeAssure( dto.getCodeAssure() );
        }
    }
}
