package sn.cmu.udam.repository;

import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;
import sn.cmu.udam.domain.TypeTraitement;

/**
 * Spring Data SQL repository for the TypeTraitement entity.
 */
@SuppressWarnings("unused")
@Repository
public interface TypeTraitementRepository extends JpaRepository<TypeTraitement, Long> {}
