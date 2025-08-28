package sn.cmu.udam.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import sn.cmu.udam.domain.TypeBeneficiairePaquetSoin;
import sn.cmu.udam.domain.TypeBeneficiairePaquetSoin;

import java.util.List;

/**
 * Spring Data SQL repository for the TypeBeneficiairePaquetSoin entity.
 */
@SuppressWarnings("unused")
@Repository
public interface TypeBeneficiairePaquetSoinRepository extends JpaRepository<TypeBeneficiairePaquetSoin, Long> {
    @Query("SELECT tbps FROM TypeBeneficiairePaquetSoin tbps WHERE tbps.typeBeneficiaire.id= ?1 and tbps.etat = 1")
    public List<TypeBeneficiairePaquetSoin> getPaquetSoinByTypeBeneficiaire(Long typeBeneficiaireId);


    @Query("SELECT tbps FROM TypeBeneficiairePaquetSoin tbps WHERE tbps.typeBeneficiaire.id= ?1")
    public List<TypeBeneficiairePaquetSoin> getPaquetSoinsupByTypeBeneficiaire(Long typeBeneficiaireId);


    @Query("SELECT tbps FROM TypeBeneficiairePaquetSoin tbps WHERE tbps.typeBeneficiaire.id= ?1 and tbps.etat = 1")
    public Page<TypeBeneficiairePaquetSoin> getPaquetSointByTypeBeneficiaireDetails(Long typeBeneficiaireId, Pageable pageable);


    @Query("SELECT tbps FROM TypeBeneficiairePaquetSoin tbps WHERE tbps.paquetId= ?1 and tbps.etat = 1")
    public List<TypeBeneficiairePaquetSoin> getTypeBeneficiairePaquetSoinByPaquet(Long paquetId);


    @Query("SELECT tbps FROM TypeBeneficiairePaquetSoin tbps WHERE tbps.typeBeneficiaire.structureId= ?1 and tbps.etat = 1")
    public Page<TypeBeneficiairePaquetSoin> getServiceOffertByStructure(Long structureId, Pageable pageable);

   /* @Query(
        "SELECT DISTINCT tbps FROM TypeBeneficiairePaquetSoin tbps JOIN ServiceOffertConvention soc ON (soc.TypeBeneficiairePaquetSoinId.id = tbps.id) JOIN Convention c ON (c.id = soc.convention.id) WHERE c.prestataireId= ?1 and c.structureId = ?2"
    )
    public List<TypeBeneficiairePaquetSoin> getServiceIDPaquetSoin(Long prestataireID, Long structureID);*/

    //@Query("SELECT new sn.cmu.udam.service.dto.ServicesByTypeBeneficiaireDto(pstb.paquetId, psso.serviceId, psso.plafondActe, psso.tauxCouverture) FROM TypeBeneficiairePaquetSoin pstb JOIN PaquetSoinServiceOffert as psso on (psso.paquetSoin.id = pstb.paquetId) WHERE pstb.typeBeneficiaire.id = ?1")
   // public List<ServicesByTypeBeneficiaireDto> getServicesByTypeBeneficiaire(Long typeBeneficiaireId);
}

