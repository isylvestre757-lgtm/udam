package sn.cmu.udam.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

import liquibase.pro.packaged.as;
import sn.cmu.udam.domain.PaquetSoin;
import sn.cmu.udam.service.dto.PaquetSoinTBDTO;

import java.util.List;
import java.util.Optional;

/**
 * Spring Data SQL repository for the PaquetSoin entity.
 */
@SuppressWarnings("unused")
@Repository
public interface PaquetSoinRepository extends JpaRepository<PaquetSoin, Long> {
    @Query(
        "SELECT paquetSoin FROM PaquetSoin as paquetSoin WHERE paquetSoin.structureId = ?1 and paquetSoin.etat = true and (?2 = '' or paquetSoin.code like %?2% or paquetSoin.libelle like %?2%) "
    )
    public Page<PaquetSoin> findByMotCles(
        Long structureId,
        String motCles,
        Pageable pageable
    );

    @Query("SELECT paquetSoin FROM PaquetSoin paquetSoin WHERE paquetSoin.etat = true  and paquetSoin.structureId = ?1 and paquetSoin.code= ?2")
    public Optional<PaquetSoin> findByCode(Long structureId, String code);

    @Query("SELECT paquetSoin FROM PaquetSoin paquetSoin WHERE paquetSoin.etat = true  and paquetSoin.structureId = ?1 and paquetSoin.libelle= ?2")
    public Optional<PaquetSoin> findByLibelle(Long structureId, String libelle);

    @Query("SELECT paquetSoin FROM PaquetSoin paquetSoin WHERE paquetSoin.etat = true  and paquetSoin.structureId = ?1 and paquetSoin.id <> ?2 and paquetSoin.code= ?3")
    public Optional<PaquetSoin> findByCodeBeforeUpdate(Long structureId, Long paquetSoinId, String code);

    @Query("SELECT paquetSoin FROM PaquetSoin paquetSoin WHERE paquetSoin.etat = true  and paquetSoin.structureId = ?1 and paquetSoin.id <> ?2 and paquetSoin.libelle= ?3")
    public Optional<PaquetSoin> findByLibelleBeforeUpdate(Long structureId, Long paquetSoinId, String libelle);

    @Query("SELECT paquetSoin FROM PaquetSoin paquetSoin WHERE paquetSoin.id IN ?1 ")
        public List<PaquetSoin> getPaquetSoinByIds(List<Long> paquetSoinIds);



    //TItulaire

    @Query("SELECT p FROM PaquetSoin p WHERE p.etat=1 and p.structureId =?1 ")
    Page<PaquetSoin> findPaquetSoinByTypeStructure(Long typeStructureId, Pageable pageable);

    @Query("SELECT p FROM PaquetSoin p WHERE p.etat=1 and p.structureId =?1 ")
    Page<PaquetSoin> findPaquetSoinByStructure(Long structureId, Pageable pageable);

    //@Query("SELECT t.id,p.id,p.libelle,p.taux FROM typeBeneficiaire t INNER JOIN PaquetSoin p ON (p.id = t.paquetSoinId)  WHERE t.etat=1 and t.structureId =?1 ")
   @Query(value = "SELECT new sn.cmu.udam.service.dto.PaquetSoinTBDTO(p.id,t.id,p.code,p.libelle , p.taux, t.libelle) FROM TypeBeneficiaire t INNER JOIN PaquetSoin p ON p.id = t.paquetSoin.id  WHERE t.etat=1 and t.structureId =?1 ")
   Page<PaquetSoinTBDTO> findPaquetSoinByStructureTB(Long structureId, Pageable pageable);

    @Query("SELECT p FROM PaquetSoin p WHERE p.etat=1 and p.structureId =?1 ")
    public List<PaquetSoin> findListPaquetSoinByTypeStructure(Long structureId);

    //Gestionnaire
  /*  @Query("SELECT ps FROM PaquetSoin ps WHERE ps.typetypeStructureId IN ?1")
    public Page<PaquetSoin> findAllByGestionnaire(Long[] idTypeStructures, Pageable pageable);

    @Query("SELECT ps FROM PaquetSoin ps WHERE ps.code=?1 AND ps.typetypeStructureId=?2")
    Optional<PaquetSoin> findOpPaquetSoinsByCode(String code, Long typetypeStructureId);

    @Query("SELECT ps FROM PaquetSoin ps WHERE  ps.libelle=?1 AND ps.typetypeStructureId=?2")
    Optional<PaquetSoin> findOpPaquetSoinsLibelle(String libelle, Long typetypeStructureId);*/


}
