package sn.cmu.udam.repository;

import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;
import sn.cmu.udam.domain.TarificationForfaitaire;

/**
 * Spring Data SQL repository for the TarificationForfaitaire entity.
 */
@SuppressWarnings("unused")
@Repository
public interface TarificationForfaitaireRepository extends JpaRepository<TarificationForfaitaire, Long> {}
