package sn.cmu.udam.repository;

import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;
import sn.cmu.udam.domain.TypeAccountCotisation;

/**
 * Spring Data SQL repository for the TypeAccountCotisation entity.
 */
@SuppressWarnings("unused")
@Repository
public interface TypeAccountCotisationRepository extends JpaRepository<TypeAccountCotisation, Long> {}
