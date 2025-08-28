package sn.cmu.udam.repository;

import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;
import sn.cmu.udam.domain.TypeCotisation;
import java.util.*;

/**
 * Spring Data SQL repository for the TypeCotisation entity.
 */
@SuppressWarnings("unused")
@Repository
public interface TypeCotisationRepository extends JpaRepository<TypeCotisation, Long> {

@Query("SELECT tc FROM TypeCotisation tc ")
public List<TypeCotisation> nbreTCotisations();

    @Query("SELECT tc FROM TypeCotisation tc where tc.code like %?1% ")
    public Optional<TypeCotisation> findByCode(String code);
}
