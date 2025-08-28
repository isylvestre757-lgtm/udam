package sn.cmu.udam.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import sn.cmu.udam.domain.DetailConvention;
import sn.cmu.udam.service.dto.DetailConventionDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-28T16:47:53+0000",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.42.50.v20250729-0351, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class DetailConventionMapperImpl implements DetailConventionMapper {

    @Autowired
    private ConventionMapper conventionMapper;

    @Override
    public DetailConvention toEntity(DetailConventionDTO dto) {
        if ( dto == null ) {
            return null;
        }

        DetailConvention detailConvention = new DetailConvention();

        detailConvention.id( dto.getId() );
        detailConvention.setConvention( conventionMapper.toEntity( dto.getConvention() ) );

        return detailConvention;
    }

    @Override
    public List<DetailConvention> toEntity(List<DetailConventionDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<DetailConvention> list = new ArrayList<DetailConvention>( dtoList.size() );
        for ( DetailConventionDTO detailConventionDTO : dtoList ) {
            list.add( toEntity( detailConventionDTO ) );
        }

        return list;
    }

    @Override
    public List<DetailConventionDTO> toDto(List<DetailConvention> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<DetailConventionDTO> list = new ArrayList<DetailConventionDTO>( entityList.size() );
        for ( DetailConvention detailConvention : entityList ) {
            list.add( toDto( detailConvention ) );
        }

        return list;
    }

    @Override
    public void partialUpdate(DetailConvention entity, DetailConventionDTO dto) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getId() != null ) {
            entity.id( dto.getId() );
        }
        if ( dto.getConvention() != null ) {
            entity.setConvention( conventionMapper.toEntity( dto.getConvention() ) );
        }
    }

    @Override
    public DetailConventionDTO toDto(DetailConvention s) {
        if ( s == null ) {
            return null;
        }

        DetailConventionDTO detailConventionDTO = new DetailConventionDTO();

        detailConventionDTO.setConvention( conventionMapper.toDtoId( s.getConvention() ) );
        detailConventionDTO.setId( s.getId() );

        return detailConventionDTO;
    }
}
