package sn.cmu.udam.repository;

import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;
import sn.cmu.udam.domain.AccountCotisation;

/**
 * Spring Data SQL repository for the AccountCotisation entity.
 */
@SuppressWarnings("unused")
@Repository
public interface AccountCotisationRepository extends JpaRepository<AccountCotisation, Long> {

@Modifying
@Query("UPDATE AccountCotisation ac set ac.etat= 'ANNULER' WHERE ac.adhesion.id= ?1")
public void cancelAcompte(Long adhesionId);

}
