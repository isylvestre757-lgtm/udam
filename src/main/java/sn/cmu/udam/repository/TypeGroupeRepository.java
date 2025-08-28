package sn.cmu.udam.repository;

import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;
import sn.cmu.udam.domain.TypeGroupe;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
/**
 * Spring Data SQL repository for the TypeGroupe entity.
 */
@SuppressWarnings("unused")
@Repository
public interface TypeGroupeRepository extends JpaRepository<TypeGroupe, Long> {
@Query(
    "SELECT typeGroupe FROM TypeGroupe as typeGroupe WHERE typeGroupe.structureId = ?1  and (?2 = '' or typeGroupe.code like %?2% or typeGroupe.libelle like %?2%) "
)
public Page<TypeGroupe> findByMotCles(
    Long structureId,
    String motCles,
    Pageable pageable
);
}
