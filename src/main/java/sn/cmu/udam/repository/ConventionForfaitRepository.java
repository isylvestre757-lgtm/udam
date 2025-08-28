package sn.cmu.udam.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import sn.cmu.udam.domain.ConventionForfait;

import java.util.List;

/**
 * Spring Data SQL repository for the conventionForfait entity.
 */
@SuppressWarnings("unused")
@Repository
public interface ConventionForfaitRepository extends JpaRepository<ConventionForfait, Long> {
@Query("SELECT convf FROM ConventionForfait convf WHERE convf.convention.id= ?1 and convf.etat = 1")
public List<ConventionForfait> getForfaitByConvention(Long conventionId);


@Query("SELECT tbfs FROM ConventionForfait tbfs WHERE tbfs.convention.id= ?1")
public List<ConventionForfait> getForfaitsupByConvention(Long conventionId);

@Query("SELECT tbfs FROM ConventionForfait tbfs WHERE tbfs.convention.id= ?1 and tbfs.etat = 1")
public Page<ConventionForfait> getForfaitByConventionDetails(Long conventionId, Pageable pageable);


@Query("SELECT tbfs FROM ConventionForfait tbfs WHERE tbfs.forfaitId= ?1 and tbfs.etat = 1")
public List<ConventionForfait> getConventionForfaitByForfait(Long forfaitId);


}

