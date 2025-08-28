package sn.cmu.udam.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import sn.cmu.udam.domain.PrestationConvention;

import java.util.List;


/**
 * Spring Data  repository for the PrestationConvention entity.
 */
@Repository
public interface PrestationConventionRepository extends JpaRepository<PrestationConvention, Long> {
    @Query("SELECT pc FROM PrestationConvention pc WHERE pc.convention.id= ?1 and pc.etat = 1")
    public List<PrestationConvention> getPrestationByConventions(Long conventionId);

    @Query("SELECT pc FROM PrestationConvention pc WHERE pc.convention.id= ?1")
    public List<PrestationConvention> getPrestationsupByConventions(Long conventionId);

    @Query("SELECT pc FROM PrestationConvention pc INNER JOIN ForfaitPrestation fm ON pc.forfaitPrestationId=fm.id  WHERE pc.convention.id= ?1 and pc.etat = 1")
    public List<PrestationConvention> getForfaitPrestationByConvention(Long conventionId);



    @Query("SELECT pc FROM PrestationConvention pc WHERE pc.convention.id= ?1 and pc.etat = 1")
    public Page<PrestationConvention> getPrestationByConventionDetails(Long conventionId, Pageable pageable);

    @Query("SELECT pc FROM PrestationConvention pc WHERE pc.forfaitPrestationId= ?1 and pc.etat = 1")
    public List<PrestationConvention> getPrestationConventionByforfaitPrestation(Long forfaitPrestationId);



}



