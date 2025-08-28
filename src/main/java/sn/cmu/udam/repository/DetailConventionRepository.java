package sn.cmu.udam.repository;

import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;
import sn.cmu.udam.domain.DetailConvention;

/**
 * Spring Data SQL repository for the DetailConvention entity.
 */
@SuppressWarnings("unused")
@Repository
public interface DetailConventionRepository extends JpaRepository<DetailConvention, Long> {}
