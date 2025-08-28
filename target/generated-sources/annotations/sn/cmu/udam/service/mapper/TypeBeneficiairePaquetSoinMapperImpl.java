package sn.cmu.udam.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import sn.cmu.udam.domain.TypeBeneficiairePaquetSoin;
import sn.cmu.udam.service.dto.TypeBeneficiairePaquetSoinsDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-28T16:47:53+0000",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.42.50.v20250729-0351, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class TypeBeneficiairePaquetSoinMapperImpl implements TypeBeneficiairePaquetSoinMapper {

    @Autowired
    private TypeBeneficiaireMapper typeBeneficiaireMapper;

    @Override
    public TypeBeneficiairePaquetSoin toEntity(TypeBeneficiairePaquetSoinsDTO dto) {
        if ( dto == null ) {
            return null;
        }

        TypeBeneficiairePaquetSoin typeBeneficiairePaquetSoin = new TypeBeneficiairePaquetSoin();

        typeBeneficiairePaquetSoin.setId( dto.getId() );
        typeBeneficiairePaquetSoin.setDateCreation( dto.getDateCreation() );
        typeBeneficiairePaquetSoin.setDateSuppression( dto.getDateSuppression() );
        typeBeneficiairePaquetSoin.setEtat( dto.getEtat() );
        typeBeneficiairePaquetSoin.setUserInsertId( dto.getUserInsertId() );
        typeBeneficiairePaquetSoin.setPaquetId( dto.getPaquetId() );
        typeBeneficiairePaquetSoin.setTypeBeneficiaire( typeBeneficiaireMapper.toEntity( dto.getTypeBeneficiaire() ) );

        return typeBeneficiairePaquetSoin;
    }

    @Override
    public List<TypeBeneficiairePaquetSoin> toEntity(List<TypeBeneficiairePaquetSoinsDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<TypeBeneficiairePaquetSoin> list = new ArrayList<TypeBeneficiairePaquetSoin>( dtoList.size() );
        for ( TypeBeneficiairePaquetSoinsDTO typeBeneficiairePaquetSoinsDTO : dtoList ) {
            list.add( toEntity( typeBeneficiairePaquetSoinsDTO ) );
        }

        return list;
    }

    @Override
    public List<TypeBeneficiairePaquetSoinsDTO> toDto(List<TypeBeneficiairePaquetSoin> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<TypeBeneficiairePaquetSoinsDTO> list = new ArrayList<TypeBeneficiairePaquetSoinsDTO>( entityList.size() );
        for ( TypeBeneficiairePaquetSoin typeBeneficiairePaquetSoin : entityList ) {
            list.add( toDto( typeBeneficiairePaquetSoin ) );
        }

        return list;
    }

    @Override
    public void partialUpdate(TypeBeneficiairePaquetSoin entity, TypeBeneficiairePaquetSoinsDTO dto) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getId() != null ) {
            entity.setId( dto.getId() );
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
        if ( dto.getPaquetId() != null ) {
            entity.setPaquetId( dto.getPaquetId() );
        }
        if ( dto.getTypeBeneficiaire() != null ) {
            entity.setTypeBeneficiaire( typeBeneficiaireMapper.toEntity( dto.getTypeBeneficiaire() ) );
        }
    }

    @Override
    public TypeBeneficiairePaquetSoinsDTO toDto(TypeBeneficiairePaquetSoin s) {
        if ( s == null ) {
            return null;
        }

        TypeBeneficiairePaquetSoinsDTO typeBeneficiairePaquetSoinsDTO = new TypeBeneficiairePaquetSoinsDTO();

        typeBeneficiairePaquetSoinsDTO.setTypeBeneficiaire( typeBeneficiaireMapper.toDto( s.getTypeBeneficiaire() ) );
        typeBeneficiairePaquetSoinsDTO.setId( s.getId() );
        typeBeneficiairePaquetSoinsDTO.setDateCreation( s.getDateCreation() );
        typeBeneficiairePaquetSoinsDTO.setDateSuppression( s.getDateSuppression() );
        typeBeneficiairePaquetSoinsDTO.setEtat( s.getEtat() );
        typeBeneficiairePaquetSoinsDTO.setUserInsertId( s.getUserInsertId() );
        typeBeneficiairePaquetSoinsDTO.setPaquetId( s.getPaquetId() );

        return typeBeneficiairePaquetSoinsDTO;
    }

    @Override
    public TypeBeneficiairePaquetSoinsDTO toDtoId(TypeBeneficiairePaquetSoin typeBeneficiairePaquetSoin) {
        if ( typeBeneficiairePaquetSoin == null ) {
            return null;
        }

        TypeBeneficiairePaquetSoinsDTO typeBeneficiairePaquetSoinsDTO = new TypeBeneficiairePaquetSoinsDTO();

        typeBeneficiairePaquetSoinsDTO.setId( typeBeneficiairePaquetSoin.getId() );

        return typeBeneficiairePaquetSoinsDTO;
    }
}
