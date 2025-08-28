package sn.cmu.udam.service.mapper;
import org.mapstruct.*;
import sn.cmu.udam.domain.*;
import sn.cmu.udam.service.dto.BeneficiaireDTO;
import sn.cmu.udam.service.dto.TypeBeneficiaireDTO;

/**
 * Mapper for the entity {@link Beneficiaire} and its DTO {@link BeneficiaireDTO}.
 */
@Mapper(componentModel = "spring", uses = { TypeBeneficiaireMapper.class,RelationMapper.class,AdhesionMapper.class,TitulaireMapper.class })
public interface BeneficiaireMapper extends EntityMapper<BeneficiaireDTO, Beneficiaire> {
    @Mapping(target = "typeBeneficiaire", source = "typeBeneficiaire")
    //@Mapping(target = "cotisation", source = "cotisation")
    @Mapping(target = "relation", source = "relation")
    @Mapping(target = "adhesion", source = "adhesion")
    @Mapping(target = "titulaire", source = "titulaire")



    BeneficiaireDTO toDto(Beneficiaire s);
    @Named("id")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    BeneficiaireDTO toDtoId(Beneficiaire beneficiaire);

}
