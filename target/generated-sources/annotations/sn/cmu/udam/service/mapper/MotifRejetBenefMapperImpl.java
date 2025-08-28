package sn.cmu.udam.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import sn.cmu.udam.domain.MotifRejetBenef;
import sn.cmu.udam.service.dto.MotifRejetBenefDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-28T16:47:54+0000",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.42.50.v20250729-0351, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class MotifRejetBenefMapperImpl implements MotifRejetBenefMapper {

    @Override
    public MotifRejetBenef toEntity(MotifRejetBenefDTO dto) {
        if ( dto == null ) {
            return null;
        }

        MotifRejetBenef motifRejetBenef = new MotifRejetBenef();

        motifRejetBenef.setId( dto.getId() );
        motifRejetBenef.setCode( dto.getCode() );
        motifRejetBenef.setLibelle( dto.getLibelle() );

        return motifRejetBenef;
    }

    @Override
    public MotifRejetBenefDTO toDto(MotifRejetBenef entity) {
        if ( entity == null ) {
            return null;
        }

        MotifRejetBenefDTO motifRejetBenefDTO = new MotifRejetBenefDTO();

        motifRejetBenefDTO.setId( entity.getId() );
        motifRejetBenefDTO.setCode( entity.getCode() );
        motifRejetBenefDTO.setLibelle( entity.getLibelle() );

        return motifRejetBenefDTO;
    }

    @Override
    public List<MotifRejetBenef> toEntity(List<MotifRejetBenefDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<MotifRejetBenef> list = new ArrayList<MotifRejetBenef>( dtoList.size() );
        for ( MotifRejetBenefDTO motifRejetBenefDTO : dtoList ) {
            list.add( toEntity( motifRejetBenefDTO ) );
        }

        return list;
    }

    @Override
    public List<MotifRejetBenefDTO> toDto(List<MotifRejetBenef> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<MotifRejetBenefDTO> list = new ArrayList<MotifRejetBenefDTO>( entityList.size() );
        for ( MotifRejetBenef motifRejetBenef : entityList ) {
            list.add( toDto( motifRejetBenef ) );
        }

        return list;
    }

    @Override
    public void partialUpdate(MotifRejetBenef entity, MotifRejetBenefDTO dto) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getId() != null ) {
            entity.setId( dto.getId() );
        }
        if ( dto.getCode() != null ) {
            entity.setCode( dto.getCode() );
        }
        if ( dto.getLibelle() != null ) {
            entity.setLibelle( dto.getLibelle() );
        }
    }
}
