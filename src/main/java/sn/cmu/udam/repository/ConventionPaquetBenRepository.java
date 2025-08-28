package sn.cmu.udam.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import sn.cmu.udam.domain.ConventionPaquetBen;

import java.util.List;

/**
 * Spring Data SQL repository for the ConventionPaquetBen entity.
 */
@SuppressWarnings("unused")
@Repository
public interface ConventionPaquetBenRepository extends JpaRepository<ConventionPaquetBen, Long> {
    @Query("SELECT tbfs FROM ConventionPaquetBen tbfs WHERE tbfs.convention.id= ?1 and tbfs.etat = 1")
    public List<ConventionPaquetBen> getPaquetBenByConvention(Long conventionId);


    @Query("SELECT tbfs FROM ConventionPaquetBen tbfs WHERE tbfs.convention.id= ?1")
    public List<ConventionPaquetBen> getPaquetBensupByConvention(Long conventionId);

    @Query("SELECT tbfs FROM ConventionPaquetBen tbfs WHERE tbfs.convention.id= ?1 and tbfs.etat = 1")
    public Page<ConventionPaquetBen> getPaquetBenByConventionDetails(Long conventionId, Pageable pageable);

    @Query("SELECT tbfs FROM ConventionPaquetBen tbfs WHERE tbfs.paquetBenId= ?1 and tbfs.etat = 1")
    public List<ConventionPaquetBen> getConventionPaquetBenByPaquetBen(Long paquetBenId);

   }

