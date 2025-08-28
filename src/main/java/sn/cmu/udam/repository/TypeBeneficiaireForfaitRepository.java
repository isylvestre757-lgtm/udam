package sn.cmu.udam.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import sn.cmu.udam.domain.TypeBeneficiaireForfait;
import sn.cmu.udam.service.dto.ServicesDuTypeBeneficiaireDTO;

import java.util.List;

/**
 * Spring Data SQL repository for the TypeBeneficiaireForfait entity.
 */
@SuppressWarnings("unused")
@Repository
public interface TypeBeneficiaireForfaitRepository extends JpaRepository<TypeBeneficiaireForfait, Long> {
    @Query("SELECT tbfs FROM TypeBeneficiaireForfait tbfs WHERE tbfs.typeBeneficiaire.id= ?1 and tbfs.etat = 1")
    public List<TypeBeneficiaireForfait> getForfaitByTypeBeneficiaire(Long typeBeneficiaireId);


    @Query("SELECT tbfs FROM TypeBeneficiaireForfait tbfs WHERE tbfs.typeBeneficiaire.id= ?1")
    public List<TypeBeneficiaireForfait> getForfaitsupByTypeBeneficiaire(Long typeBeneficiaireId);

    @Query("SELECT tbfs FROM TypeBeneficiaireForfait tbfs WHERE tbfs.typeBeneficiaire.id= ?1 and tbfs.etat = 1")
    public Page<TypeBeneficiaireForfait> getForfaittByTypeBeneficiaireDetails(Long typeBeneficiaireId, Pageable pageable);

  /*  @Query("SELECT f FROM TypeBeneficiaireForfait tbfs JOIN Forfait as f ON (tbfs.forfaitId = f.id) " +
        "  WHERE tbfs.typeBeneficiaire.id= ?1 and tbfs.etat = 1")
    public Page<TypeBeneficiaireForfait> getForfaittByTypeBeneficiaireDetails(Long typeBeneficiaireId, Pageable pageable);
*/
   /* SELECT tbfs.*,f.*
    FROM type_beneficiaire_forfait tbfs
    JOIN forfait f ON (tbfs.forfait_id = f.id)
    WHERE tbfs.type_beneficiaire_id= 4 and tbfs.etat = 1*/


    @Query("SELECT tbfs FROM TypeBeneficiaireForfait tbfs WHERE tbfs.forfaitId= ?1 and tbfs.etat = 1")
    public List<TypeBeneficiaireForfait> getTypeBeneficiaireForfaitByForfait(Long forfaitId);


    @Query("SELECT tbfs FROM TypeBeneficiaireForfait tbfs WHERE tbfs.typeBeneficiaire.structureId= ?1 and tbfs.etat = 1")
    public Page<TypeBeneficiaireForfait> getServiceOffertByStructure(Long structureId, Pageable pageable);

   /* @Query(
        "SELECT DISTINCT tbfs FROM TypeBeneficiaireForfait tbfs JOIN ServiceOffertConvention soc ON (soc.TypeBeneficiaireForfaitId.id = tbfs.id) JOIN Convention c ON (c.id = soc.convention.id) WHERE c.prestataireId= ?1 and c.structureId = ?2"
    )
    public List<TypeBeneficiaireForfait> getServiceIDForfait(Long prestataireID, Long structureID);*/

    @Query("SELECT new sn.cmu.udam.service.dto.ServicesDuTypeBeneficiaireDTO(tybf.forfaitId, fp.prestationId, fm.medicamentId, f.taux,f.montant,f.libelle,f.ticketModerateur,f.tiersPayant) FROM TypeBeneficiaireForfait tybf JOIN ForfaitPrestation as fp on (fp.forfait.id = tybf.forfaitId) JOIN ForfaitMedicament as fm on (fm.forfait.id = tybf.forfaitId) JOIN Forfait as f on (f.id = tybf.forfaitId) WHERE tybf.typeBeneficiaire.id = ?1")
    public List<ServicesDuTypeBeneficiaireDTO> getServicesDuTypeBeneficiaireDTO(Long typeBeneficiaireId);
}

