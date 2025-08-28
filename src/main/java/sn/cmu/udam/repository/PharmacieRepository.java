package sn.cmu.udam.repository;

import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;
import sn.cmu.udam.domain.Pharmacie;

/**
 * Spring Data SQL repository for the Pharmacie entity.
 */
@SuppressWarnings("unused")
@Repository
public interface PharmacieRepository extends JpaRepository<Pharmacie, Long> {}
