package sn.cmu.udam.repository;

import sn.cmu.udam.domain.BeneficiaireSunu;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


/**
 * Spring Data  repository for the BeneficiaireSunu entity.
 */
@SuppressWarnings("unused")
@Repository
public interface BeneficiaireSunuRepository extends JpaRepository<BeneficiaireSunu, Long> {

	@Query(value="SELECT pb.beneficiaireSunu FROM ParrainageBeneficiaire pb WHERE pb.parrainage.id=:parrainageId ")
	Page<BeneficiaireSunu> getAllBeneficiaireByParainage(@Param("parrainageId") Long parrainageId,Pageable pageable);
}
