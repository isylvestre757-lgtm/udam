package sn.cmu.udam.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import sn.cmu.udam.domain.BeneficiaireRejet;
import sn.cmu.udam.service.dto.BeneficiaireRejetDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-28T16:47:54+0000",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.42.50.v20250729-0351, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class BeneficiaireRejetMapperImpl implements BeneficiaireRejetMapper {

    @Autowired
    private BeneficiaireMapper beneficiaireMapper;
    @Autowired
    private MotifRejetBenefMapper motifRejetBenefMapper;

    @Override
    public List<BeneficiaireRejet> toEntity(List<BeneficiaireRejetDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<BeneficiaireRejet> list = new ArrayList<BeneficiaireRejet>( dtoList.size() );
        for ( BeneficiaireRejetDTO beneficiaireRejetDTO : dtoList ) {
            list.add( toEntity( beneficiaireRejetDTO ) );
        }

        return list;
    }

    @Override
    public List<BeneficiaireRejetDTO> toDto(List<BeneficiaireRejet> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<BeneficiaireRejetDTO> list = new ArrayList<BeneficiaireRejetDTO>( entityList.size() );
        for ( BeneficiaireRejet beneficiaireRejet : entityList ) {
            list.add( toDto( beneficiaireRejet ) );
        }

        return list;
    }

    @Override
    public void partialUpdate(BeneficiaireRejet entity, BeneficiaireRejetDTO dto) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getId() != null ) {
            entity.setId( dto.getId() );
        }
        if ( dto.getCommentaire() != null ) {
            entity.setCommentaire( dto.getCommentaire() );
        }
        if ( dto.getDateRejet() != null ) {
            entity.setDateRejet( dto.getDateRejet() );
        }
        if ( dto.getBeneficiaire() != null ) {
            entity.setBeneficiaire( beneficiaireMapper.toEntity( dto.getBeneficiaire() ) );
        }
        if ( dto.getMotifRejetBenef() != null ) {
            entity.setMotifRejetBenef( motifRejetBenefMapper.toEntity( dto.getMotifRejetBenef() ) );
        }
    }

    @Override
    public BeneficiaireRejetDTO toDto(BeneficiaireRejet beneficiaireRejet) {
        if ( beneficiaireRejet == null ) {
            return null;
        }

        BeneficiaireRejetDTO beneficiaireRejetDTO = new BeneficiaireRejetDTO();

        beneficiaireRejetDTO.setBeneficiaire( beneficiaireMapper.toDto( beneficiaireRejet.getBeneficiaire() ) );
        beneficiaireRejetDTO.setMotifRejetBenef( motifRejetBenefMapper.toDto( beneficiaireRejet.getMotifRejetBenef() ) );
        beneficiaireRejetDTO.setId( beneficiaireRejet.getId() );
        beneficiaireRejetDTO.setCommentaire( beneficiaireRejet.getCommentaire() );
        beneficiaireRejetDTO.setDateRejet( beneficiaireRejet.getDateRejet() );

        return beneficiaireRejetDTO;
    }

    @Override
    public BeneficiaireRejet toEntity(BeneficiaireRejetDTO beneficiaireRejetDTO) {
        if ( beneficiaireRejetDTO == null ) {
            return null;
        }

        BeneficiaireRejet beneficiaireRejet = new BeneficiaireRejet();

        beneficiaireRejet.setBeneficiaire( beneficiaireMapper.toEntity( beneficiaireRejetDTO.getBeneficiaire() ) );
        beneficiaireRejet.setMotifRejetBenef( motifRejetBenefMapper.toEntity( beneficiaireRejetDTO.getMotifRejetBenef() ) );
        beneficiaireRejet.setId( beneficiaireRejetDTO.getId() );
        beneficiaireRejet.setCommentaire( beneficiaireRejetDTO.getCommentaire() );
        beneficiaireRejet.setDateRejet( beneficiaireRejetDTO.getDateRejet() );

        return beneficiaireRejet;
    }
}
