package sn.cmu.udam.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import sn.cmu.udam.domain.DetailVisite;
import sn.cmu.udam.service.dto.DetailVisiteDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-28T16:47:54+0000",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.42.50.v20250729-0351, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class DetailVisiteMapperImpl implements DetailVisiteMapper {

    @Autowired
    private VisiteMapper visiteMapper;

    @Override
    public DetailVisite toEntity(DetailVisiteDTO dto) {
        if ( dto == null ) {
            return null;
        }

        DetailVisite detailVisite = new DetailVisite();

        detailVisite.id( dto.getId() );
        detailVisite.setVisite( visiteMapper.toEntity( dto.getVisite() ) );

        return detailVisite;
    }

    @Override
    public List<DetailVisite> toEntity(List<DetailVisiteDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<DetailVisite> list = new ArrayList<DetailVisite>( dtoList.size() );
        for ( DetailVisiteDTO detailVisiteDTO : dtoList ) {
            list.add( toEntity( detailVisiteDTO ) );
        }

        return list;
    }

    @Override
    public List<DetailVisiteDTO> toDto(List<DetailVisite> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<DetailVisiteDTO> list = new ArrayList<DetailVisiteDTO>( entityList.size() );
        for ( DetailVisite detailVisite : entityList ) {
            list.add( toDto( detailVisite ) );
        }

        return list;
    }

    @Override
    public void partialUpdate(DetailVisite entity, DetailVisiteDTO dto) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getId() != null ) {
            entity.id( dto.getId() );
        }
        if ( dto.getVisite() != null ) {
            entity.setVisite( visiteMapper.toEntity( dto.getVisite() ) );
        }
    }

    @Override
    public DetailVisiteDTO toDto(DetailVisite s) {
        if ( s == null ) {
            return null;
        }

        DetailVisiteDTO detailVisiteDTO = new DetailVisiteDTO();

        detailVisiteDTO.setVisite( visiteMapper.toDtoId( s.getVisite() ) );
        detailVisiteDTO.setId( s.getId() );

        return detailVisiteDTO;
    }
}
