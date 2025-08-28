package sn.cmu.udam.service.mapper;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import sn.cmu.udam.domain.TypeBeneficiaire;
import sn.cmu.udam.service.dto.TypeBeneficiaireDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-28T16:47:53+0000",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.42.50.v20250729-0351, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class TypeBeneficiaireMapperImpl implements TypeBeneficiaireMapper {

    @Autowired
    private PaquetSoinMapper paquetSoinMapper;

    @Override
    public TypeBeneficiaire toEntity(TypeBeneficiaireDTO dto) {
        if ( dto == null ) {
            return null;
        }

        TypeBeneficiaire typeBeneficiaire = new TypeBeneficiaire();

        typeBeneficiaire.id( dto.getId() );
        typeBeneficiaire.setEtat( dto.getEtat() );
        typeBeneficiaire.setMontantCotisation( dto.getMontantCotisation() );
        typeBeneficiaire.setMontantDroitAdhesion( dto.getMontantDroitAdhesion() );
        typeBeneficiaire.setPeriodeObservation( dto.getPeriodeObservation() );
        typeBeneficiaire.setCategorieTB( dto.getCategorieTB() );
        typeBeneficiaire.setCode( dto.getCode() );
        typeBeneficiaire.setCategorieTBId( dto.getCategorieTBId() );
        typeBeneficiaire.setEstGratuit( dto.getEstGratuit() );
        typeBeneficiaire.setEstFe( dto.getEstFe() );
        typeBeneficiaire.setGenre( dto.getGenre() );
        typeBeneficiaire.setLibelle( dto.getLibelle() );
        typeBeneficiaire.setStructureId( dto.getStructureId() );
        typeBeneficiaire.setTypeStructureId( dto.getTypeStructureId() );
        typeBeneficiaire.setUserInsertId( dto.getUserInsertId() );
        typeBeneficiaire.setUserUpdateId( dto.getUserUpdateId() );
        typeBeneficiaire.setDateInsert( dto.getDateInsert() );
        typeBeneficiaire.setDateUpdate( dto.getDateUpdate() );
        byte[] photo = dto.getPhoto();
        if ( photo != null ) {
            typeBeneficiaire.setPhoto( Arrays.copyOf( photo, photo.length ) );
        }
        typeBeneficiaire.setPhotoContentType( dto.getPhotoContentType() );
        typeBeneficiaire.setPaquetSoin( paquetSoinMapper.toEntity( dto.getPaquetSoin() ) );

        return typeBeneficiaire;
    }

    @Override
    public TypeBeneficiaireDTO toDto(TypeBeneficiaire entity) {
        if ( entity == null ) {
            return null;
        }

        TypeBeneficiaireDTO typeBeneficiaireDTO = new TypeBeneficiaireDTO();

        typeBeneficiaireDTO.setId( entity.getId() );
        typeBeneficiaireDTO.setCode( entity.getCode() );
        typeBeneficiaireDTO.setEstGratuit( entity.getEstGratuit() );
        typeBeneficiaireDTO.setCategorieTB( entity.getCategorieTB() );
        typeBeneficiaireDTO.setEstFe( entity.getEstFe() );
        typeBeneficiaireDTO.setGenre( entity.getGenre() );
        typeBeneficiaireDTO.setLibelle( entity.getLibelle() );
        typeBeneficiaireDTO.setEtat( entity.getEtat() );
        typeBeneficiaireDTO.setStructureId( entity.getStructureId() );
        typeBeneficiaireDTO.setCategorieTBId( entity.getCategorieTBId() );
        typeBeneficiaireDTO.setTypeStructureId( entity.getTypeStructureId() );
        typeBeneficiaireDTO.setMontantCotisation( entity.getMontantCotisation() );
        typeBeneficiaireDTO.setMontantDroitAdhesion( entity.getMontantDroitAdhesion() );
        typeBeneficiaireDTO.setUserInsertId( entity.getUserInsertId() );
        typeBeneficiaireDTO.setUserUpdateId( entity.getUserUpdateId() );
        typeBeneficiaireDTO.setDateInsert( entity.getDateInsert() );
        typeBeneficiaireDTO.setDateUpdate( entity.getDateUpdate() );
        typeBeneficiaireDTO.setPeriodeObservation( entity.getPeriodeObservation() );
        byte[] photo = entity.getPhoto();
        if ( photo != null ) {
            typeBeneficiaireDTO.setPhoto( Arrays.copyOf( photo, photo.length ) );
        }
        typeBeneficiaireDTO.setPhotoContentType( entity.getPhotoContentType() );
        typeBeneficiaireDTO.setPaquetSoin( paquetSoinMapper.toDto( entity.getPaquetSoin() ) );

        return typeBeneficiaireDTO;
    }

    @Override
    public List<TypeBeneficiaire> toEntity(List<TypeBeneficiaireDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<TypeBeneficiaire> list = new ArrayList<TypeBeneficiaire>( dtoList.size() );
        for ( TypeBeneficiaireDTO typeBeneficiaireDTO : dtoList ) {
            list.add( toEntity( typeBeneficiaireDTO ) );
        }

        return list;
    }

    @Override
    public List<TypeBeneficiaireDTO> toDto(List<TypeBeneficiaire> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<TypeBeneficiaireDTO> list = new ArrayList<TypeBeneficiaireDTO>( entityList.size() );
        for ( TypeBeneficiaire typeBeneficiaire : entityList ) {
            list.add( toDto( typeBeneficiaire ) );
        }

        return list;
    }

    @Override
    public void partialUpdate(TypeBeneficiaire entity, TypeBeneficiaireDTO dto) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getId() != null ) {
            entity.id( dto.getId() );
        }
        if ( dto.getEtat() != null ) {
            entity.setEtat( dto.getEtat() );
        }
        if ( dto.getMontantCotisation() != null ) {
            entity.setMontantCotisation( dto.getMontantCotisation() );
        }
        if ( dto.getMontantDroitAdhesion() != null ) {
            entity.setMontantDroitAdhesion( dto.getMontantDroitAdhesion() );
        }
        if ( dto.getPeriodeObservation() != null ) {
            entity.setPeriodeObservation( dto.getPeriodeObservation() );
        }
        if ( dto.getCategorieTB() != null ) {
            entity.setCategorieTB( dto.getCategorieTB() );
        }
        if ( dto.getCode() != null ) {
            entity.setCode( dto.getCode() );
        }
        if ( dto.getCategorieTBId() != null ) {
            entity.setCategorieTBId( dto.getCategorieTBId() );
        }
        if ( dto.getEstGratuit() != null ) {
            entity.setEstGratuit( dto.getEstGratuit() );
        }
        if ( dto.getEstFe() != null ) {
            entity.setEstFe( dto.getEstFe() );
        }
        if ( dto.getGenre() != null ) {
            entity.setGenre( dto.getGenre() );
        }
        if ( dto.getLibelle() != null ) {
            entity.setLibelle( dto.getLibelle() );
        }
        if ( dto.getStructureId() != null ) {
            entity.setStructureId( dto.getStructureId() );
        }
        if ( dto.getTypeStructureId() != null ) {
            entity.setTypeStructureId( dto.getTypeStructureId() );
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
        byte[] photo = dto.getPhoto();
        if ( photo != null ) {
            entity.setPhoto( Arrays.copyOf( photo, photo.length ) );
        }
        if ( dto.getPhotoContentType() != null ) {
            entity.setPhotoContentType( dto.getPhotoContentType() );
        }
        if ( dto.getPaquetSoin() != null ) {
            entity.setPaquetSoin( paquetSoinMapper.toEntity( dto.getPaquetSoin() ) );
        }
    }

    @Override
    public TypeBeneficiaireDTO toDtoId(TypeBeneficiaire typeBeneficiaire) {
        if ( typeBeneficiaire == null ) {
            return null;
        }

        TypeBeneficiaireDTO typeBeneficiaireDTO = new TypeBeneficiaireDTO();

        typeBeneficiaireDTO.setId( typeBeneficiaire.getId() );
        typeBeneficiaireDTO.setPaquetSoin( paquetSoinMapper.toDto( typeBeneficiaire.getPaquetSoin() ) );

        return typeBeneficiaireDTO;
    }
}
