package sn.cmu.udam.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import sn.cmu.udam.domain.MedicamentConvention;

import java.util.List;


/**
 * Spring Data  repository for the MedicamentConvention entity.
 */
@Repository
public interface MedicamentConventionRepository extends JpaRepository<MedicamentConvention, Long> {
    @Query("SELECT mc FROM MedicamentConvention mc WHERE mc.convention.id= ?1 and mc.etat = 1")
    public List<MedicamentConvention> getMedicamentByConventions(Long conventionId);

    @Query("SELECT mc FROM MedicamentConvention mc WHERE mc.convention.id= ?1")
    public List<MedicamentConvention> getMedicamentsupByConventions(Long conventionId);

    @Query("SELECT mc FROM MedicamentConvention mc INNER JOIN ForfaitMedicament fm ON mc.forfaitMedicamentId=fm.id  WHERE mc.convention.id= ?1 and mc.etat = 1")
   public List<MedicamentConvention> getForfaitMedicamentByConvention(Long conventionId);



    @Query("SELECT mc FROM MedicamentConvention mc WHERE mc.convention.id= ?1 and mc.etat = 1")
    public Page<MedicamentConvention> getMedicamentByConventionDetails(Long conventionId, Pageable pageable);

    @Query("SELECT mc FROM MedicamentConvention mc WHERE mc.forfaitMedicamentId= ?1 and mc.etat = 1")
    public List<MedicamentConvention> getMedicamentConventionByforfaitMedicament(Long forfaitMedicamentId);



}



