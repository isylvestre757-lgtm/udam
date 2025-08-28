package sn.cmu.udam.repository;

import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;
import sn.cmu.udam.domain.DetailVisite;

/**
 * Spring Data SQL repository for the DetailVisite entity.
 */
@SuppressWarnings("unused")
@Repository
public interface DetailVisiteRepository extends JpaRepository<DetailVisite, Long> {}
