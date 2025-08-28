package sn.cmu.udam.repository;

import sn.cmu.udam.domain.MotifRejetBenef;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;


/**
 * Spring Data  repository for the MotifRejetFacture entity.
 */
@SuppressWarnings("unused")
@Repository
public interface MotifRejetBenefRepository extends JpaRepository<MotifRejetBenef, Long> {

}
