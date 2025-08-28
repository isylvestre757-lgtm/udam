package sn.cmu.udam.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import sn.cmu.udam.domain.PaquetSoin;
import sn.cmu.udam.domain.PaquetSoinUnitePrestation;

/**
 * Spring Data SQL repository for the PaquetSoinUnitePrestation entity.
 */
@SuppressWarnings("unused")
@Repository
public interface PaquetSoinUnitePrestationRepository extends JpaRepository<PaquetSoinUnitePrestation, Long> {
    @Query("SELECT psso FROM PaquetSoinUnitePrestation psso WHERE psso.paquetSoin.id= ?1 and psso.etat = 1")
    public List<PaquetSoinUnitePrestation> getUnitePrestationByPaquetSoin(Long paquetSoinId);


    @Query("SELECT psso FROM PaquetSoinUnitePrestation psso WHERE psso.id= ?1 and psso.etat = 1")
    public List<PaquetSoinUnitePrestation> getPaquetSoinUnitePrestationById(Long id);


    @Query("SELECT psso FROM PaquetSoinUnitePrestation psso WHERE psso.paquetSoin.id= ?1")
    public List<PaquetSoinUnitePrestation> getUnitePrestationsupByPaquetSoin(Long paquetSoinId);

    @Query("SELECT psso FROM PaquetSoinUnitePrestation psso WHERE psso.paquetSoin.id= ?1 and psso.etat = 1")
    public Page<PaquetSoinUnitePrestation> getUnitePrestationByPaquetSoinDetails(Long paquetSoinId, Pageable pageable);

    @Query("SELECT psso FROM PaquetSoinUnitePrestation psso WHERE psso.paquetSoin.typeStructureId= ?1 and psso.etat = 1")
    public Page<PaquetSoinUnitePrestation> getUnitePrestationByTypeStructure(Long typeStructureId, Pageable pageable);

    @Query("SELECT psso FROM PaquetSoinUnitePrestation psso WHERE psso.id IN ?1 ")
    public List<PaquetSoinUnitePrestation> getPaquetSoinServiceByIds(List<Long> paquetSoinUnitePrestationIds);


    @Query("SELECT psso FROM PaquetSoinUnitePrestation psso WHERE psso.paquetSoin.id IN ?1 ")
    public List<PaquetSoinUnitePrestation> getPaquetSoinUnitePrestationByPaquetIds(List<Long> paquetBenIds);

   // Pour la version offline
   @Query("SELECT psup.uniteId FROM PaquetSoinUnitePrestation psup WHERE psup.paquetSoin.structureId= ?1")
   public List<Long> getUnitePrestationsupByStructure(Long structureId);
}
