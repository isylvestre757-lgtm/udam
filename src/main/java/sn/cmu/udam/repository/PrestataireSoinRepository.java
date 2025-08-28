package sn.cmu.udam.repository;

import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;
import sn.cmu.udam.domain.PrestataireSoin;

/**
 * Spring Data SQL repository for the PrestataireSoin entity.
 */
@SuppressWarnings("unused")
@Repository
public interface PrestataireSoinRepository extends JpaRepository<PrestataireSoin, Long> {}
