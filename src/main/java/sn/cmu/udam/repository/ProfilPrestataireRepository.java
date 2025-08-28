package sn.cmu.udam.repository;

import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;
import sn.cmu.udam.domain.ProfilPrestataire;

/**
 * Spring Data SQL repository for the ProfilPrestataire entity.
 */
@SuppressWarnings("unused")
@Repository
public interface ProfilPrestataireRepository extends JpaRepository<ProfilPrestataire, Long> {}
