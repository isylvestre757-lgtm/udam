package sn.cmu.udam.repository;

import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;
import sn.cmu.udam.domain.Groupe;
import sn.cmu.udam.domain.TypeGroupe;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.Optional;


/**
 * Spring Data SQL repository for the Groupe entity.
 */
@SuppressWarnings("unused")
@Repository
public interface GroupeRepository extends JpaRepository<Groupe, Long> {


@Query(
    "SELECT groupe FROM Groupe as groupe WHERE  (?1 = '' or groupe.denomination like %?1% or groupe.typeGroupe.libelle like %?1%) "
)
public Page<TypeGroupe> findByMotCles(
    String motCles,
    Pageable pageable
);


@Query(
    "SELECT groupe FROM Groupe as groupe WHERE groupe.structureId = ?1 and (groupe.denomination like %?2% or groupe.typeGroupe.libelle like %?2%) "
)public Page<Groupe> findGroupeByDenomination(Long structureId, String motCles, Pageable pageable);


}
