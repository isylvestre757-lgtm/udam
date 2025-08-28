package sn.cmu.udam.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import sn.cmu.udam.domain.ForfaitMedicament;
import sn.cmu.udam.domain.TypeBeneficiairePaquetSoin;
import sn.cmu.udam.service.dto.ForfaitMedicamentDTO;

import java.util.List;
import java.util.Optional;


/**
 * Spring Data  repository for the ForfaitMedicament entity.
 */
@Repository
public interface ForfaitMedicamentRepository extends JpaRepository<ForfaitMedicament, Long> {
    @Query("SELECT fm FROM ForfaitMedicament fm WHERE fm.forfait.id= ?1 and fm.etat = 1")
    public List<ForfaitMedicament> getMedicamentByForfait(Long forfaitId);

    @Query("SELECT fm FROM ForfaitMedicament fm WHERE fm.forfait.id= ?1")
    public List<ForfaitMedicament> getForfaitMedicamentsupByForfaits(Long forfaitId);

    @Query("SELECT fm FROM ForfaitMedicament fm WHERE fm.forfait.id= ?1 and fm.etat = 1")
    public Page<ForfaitMedicament> getMedicamentByForfaitDetails(Long forfaitId, Pageable pageable);

    @Query("SELECT fm FROM ForfaitMedicament fm WHERE fm.id= ?1 and fm.etat = 1")
    public List<ForfaitMedicament> getForfaitMedicamentById(Long id);


    @Query("SELECT fm FROM ForfaitMedicament fm WHERE fm.id IN ?1 ")
    public List<ForfaitMedicament> getForfaitMedicamentByIds(List<Long> forfaitMedicamentIds);

}



