package sn.cmu.udam.repository;

import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;
import sn.cmu.udam.domain.Historique;
import java.util.*;

/**
 * Spring Data SQL repository for the Historique entity.
 */
@SuppressWarnings("unused")
@Repository
public interface HistoriqueRepository extends JpaRepository<Historique, Long> {

@Query("SELECT histo FROM Historique as histo WHERE  histo.beneficiaireId = ?1")
public List<Historique> findHistoriqueByBeneficiaireId(Long beneficiaireId);
}
