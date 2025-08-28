package sn.cmu.udam.repository;

import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;
import sn.cmu.udam.domain.Relation;
import java.util.*;

/**
 * Spring Data SQL repository for the Relation entity.
 */
@SuppressWarnings("unused")
@Repository
public interface RelationRepository extends JpaRepository<Relation, Long> {

Optional<Relation> findByCode(String code);
Optional<Relation> findByLibelle(String libelle);


@Query("SELECT relation FROM Relation relation")
List<Relation> nbreRelation();

}
