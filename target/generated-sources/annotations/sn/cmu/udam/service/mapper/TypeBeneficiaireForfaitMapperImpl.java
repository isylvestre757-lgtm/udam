package sn.cmu.udam.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import sn.cmu.udam.domain.TypeBeneficiaireForfait;
import sn.cmu.udam.service.dto.TypeBeneficiaireForfaitDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-28T16:47:54+0000",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.42.50.v20250729-0351, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class TypeBeneficiaireForfaitMapperImpl implements TypeBeneficiaireForfaitMapper {

    @Autowired
    private TypeBeneficiaireMapper typeBeneficiaireMapper;

    @Override
    public TypeBeneficiaireForfait toEntity(TypeBeneficiaireForfaitDTO dto) {
        if ( dto == null ) {
            return null;
        }

        TypeBeneficiaireForfait typeBeneficiaireForfait = new TypeBeneficiaireForfait();

        typeBeneficiaireForfait.id( dto.getId() );
        typeBeneficiaireForfait.setDateCreation( dto.getDateCreation() );
        typeBeneficiaireForfait.setDateSuppression( dto.getDateSuppression() );
        typeBeneficiaireForfait.setEtat( dto.getEtat() );
        typeBeneficiaireForfait.setTypeBeneficiaire( typeBeneficiaireMapper.toEntity( dto.getTypeBeneficiaire() ) );
        typeBeneficiaireForfait.setForfaitId( dto.getForfaitId() );

        return typeBeneficiaireForfait;
    }

    @Override
    public List<TypeBeneficiaireForfait> toEntity(List<TypeBeneficiaireForfaitDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<TypeBeneficiaireForfait> list = new ArrayList<TypeBeneficiaireForfait>( dtoList.size() );
        for ( TypeBeneficiaireForfaitDTO typeBeneficiaireForfaitDTO : dtoList ) {
            list.add( toEntity( typeBeneficiaireForfaitDTO ) );
        }

        return list;
    }

    @Override
    public List<TypeBeneficiaireForfaitDTO> toDto(List<TypeBeneficiaireForfait> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<TypeBeneficiaireForfaitDTO> list = new ArrayList<TypeBeneficiaireForfaitDTO>( entityList.size() );
        for ( TypeBeneficiaireForfait typeBeneficiaireForfait : entityList ) {
            list.add( toDto( typeBeneficiaireForfait ) );
        }

        return list;
    }

    @Override
    public void partialUpdate(TypeBeneficiaireForfait entity, TypeBeneficiaireForfaitDTO dto) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getId() != null ) {
            entity.id( dto.getId() );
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
        if ( dto.getTypeBeneficiaire() != null ) {
            entity.setTypeBeneficiaire( typeBeneficiaireMapper.toEntity( dto.getTypeBeneficiaire() ) );
        }
        if ( dto.getForfaitId() != null ) {
            entity.setForfaitId( dto.getForfaitId() );
        }
    }

    @Override
    public TypeBeneficiaireForfaitDTO toDto(TypeBeneficiaireForfait s) {
        if ( s == null ) {
            return null;
        }

        TypeBeneficiaireForfaitDTO typeBeneficiaireForfaitDTO = new TypeBeneficiaireForfaitDTO();

        typeBeneficiaireForfaitDTO.setTypeBeneficiaire( typeBeneficiaireMapper.toDto( s.getTypeBeneficiaire() ) );
        typeBeneficiaireForfaitDTO.setId( s.getId() );
        typeBeneficiaireForfaitDTO.setDateCreation( s.getDateCreation() );
        typeBeneficiaireForfaitDTO.setDateSuppression( s.getDateSuppression() );
        typeBeneficiaireForfaitDTO.setEtat( s.getEtat() );
        typeBeneficiaireForfaitDTO.setForfaitId( s.getForfaitId() );

        return typeBeneficiaireForfaitDTO;
    }

    @Override
    public TypeBeneficiaireForfaitDTO toDtoId(TypeBeneficiaireForfait forfaitForfait) {
        if ( forfaitForfait == null ) {
            return null;
        }

        TypeBeneficiaireForfaitDTO typeBeneficiaireForfaitDTO = new TypeBeneficiaireForfaitDTO();

        typeBeneficiaireForfaitDTO.setId( forfaitForfait.getId() );

        return typeBeneficiaireForfaitDTO;
    }
}
