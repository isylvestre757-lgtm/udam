package sn.cmu.udam.repository;

import sn.cmu.udam.domain.Parrain;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;


/**
 * Spring Data  repository for the Parrain entity.
 */
@SuppressWarnings("unused")
@Repository
public interface ParrainRepository extends JpaRepository<Parrain, Long> {

}
