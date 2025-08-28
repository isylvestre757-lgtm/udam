package sn.cmu.udam.repository;

import sn.cmu.udam.domain.ParrainageBeneficiaire;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


/**
 * Spring Data  repository for the ParrainageBeneficiaire entity.
 */
@SuppressWarnings("unused")
@Repository
public interface ParrainageBeneficiaireRepository extends JpaRepository<ParrainageBeneficiaire, Long> {

    @Query(value = "SELECT pb FROM ParrainageBeneficiaire pb INNER JOIN Parrainage pa ON pa.id=pb.parrainage.id WHERE pa.codeMutuelle =?1 ")
    Page<ParrainageBeneficiaire> findParrainBenefByStructure(String codeStructure, Pageable pageable);

    @Query(value = "SELECT pb FROM ParrainageBeneficiaire pb WHERE pb.parrainage.codeMutuelle =:codeStructure AND pb.beneficiaireSunu.id=:beneficiaireSunuId ")
    Optional<ParrainageBeneficiaire> findParrainageByBeneficiaireAndStructure(@Param("codeStructure") String codeStructure, @Param("beneficiaireSunuId") Long beneficiaireId);

    @Query(value = "SELECT COUNT(pb.beneficiaireSunu) FROM ParrainageBeneficiaire pb WHERE pb.parrainage.id=:parrainageId ")
    Integer countBeneficiaireSunuByParrainage(@Param("parrainageId") Long parrainageId);

}
