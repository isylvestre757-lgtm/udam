package sn.cmu.udam.repository;

import sn.cmu.udam.domain.BeneficiaireRejet;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import org.springframework.data.repository.query.Param;

/**
 * Spring Data  repository for the BeneficiaireRejet entity.
 */
@SuppressWarnings("unused")
@Repository
public interface BeneficiaireRejetRepository extends JpaRepository<BeneficiaireRejet, Long> {

    @Query(value = "SELECT fgr FROM BeneficiaireRejet fgr WHERE fgr.beneficiaire.id=:id" )
    Optional<BeneficiaireRejet> findBybeneficiaireId(@Param("id") Long id);
}
