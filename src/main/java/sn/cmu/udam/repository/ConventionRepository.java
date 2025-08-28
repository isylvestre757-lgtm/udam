package sn.cmu.udam.repository;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import sn.cmu.udam.domain.Convention;
import sn.cmu.udam.domain.PaquetSoin;
import sn.cmu.udam.service.dto.ConventionDTO;

/**
 * Spring Data SQL repository for the Convention entity.
 */
@SuppressWarnings("unused")
@Repository
public interface ConventionRepository extends JpaRepository<Convention, Long> {
    @Query(
        "SELECT conv FROM Convention conv WHERE conv.structureAssureurId = ?1 and  (?2 = '' or conv.denomination like %?2% or conv.caution like %?2%) "
    )
    public Page<Convention> findByMotCles(Long structureAssureurId, String motCles, Pageable pageable);

    @Query("SELECT conv FROM Convention conv WHERE conv.etat = 1  and conv.structurePrestataireId= ?1")
    public List<Convention> findByPrestataire(Long prestataireId);

    @Query("SELECT conv FROM Convention conv WHERE  conv.structurePrestataireId= ?1")
    public List<Convention> findAllByPrestataire(Long prestataireId);

    @Query("SELECT conv FROM Convention conv WHERE  conv.structureAssureurId= ?1")
    public List<Convention> findAllByAssureur(Long assureurId);

    @Query("SELECT c FROM Convention c WHERE  c.structureAssureurId=:assureurId")
    public Page<Convention> findConventionsByAssureur(@Param("assureurId") Long assureurId, Pageable pageable);

    @Query(
        "SELECT conv FROM Convention conv WHERE  conv.structurePrestataireId= ?1 and conv.etat = 1 GROUP BY  conv.structurePrestataireId , conv.structureAssureurId"
    )
    public List<Convention> findConventionsByPrestataire(Long prestataireId);

    @Query(
        "SELECT conv FROM Convention conv WHERE  conv.structurePrestataireId= ?1  GROUP BY  conv.structurePrestataireId , conv.structureAssureurId"
    )
    public List<Convention> findConventionsByPrestataireAll(Long prestataireId);

    @Query(
        "SELECT conv FROM Convention conv WHERE  conv.structurePrestataireId= ?1 and conv.structureAssureurId= ?2 and conv.etat = 1 GROUP BY  conv.structurePrestataireId"
    )
    public Optional<Convention> findConventionInitiativeGratuiteByPrestataire(Long prestataireId, Long assureurInitiativeGratuiteId);

    @Query("SELECT c FROM Convention c WHERE  c.structurePrestataireId=:prestataireId")
    public Page<Convention> findConventionsPrestataireAsureurs(@Param("prestataireId") Long prestataireId, Pageable pageable);

    // Requete pour déterminer la différence entre la date de fin et la date du jour
    // SELECT DATEDIFF(NOW(), Date_debut) AS "Nombre jours passés" FROM echan;
    /*
     * @Query("SELECT conv FROM Convention conv WHERE DATEDIFF(conv.dateFinPeriode,now())<30 and conv.structureAssureurId= ?1"
     * )
     * public List<Convention> findconvtermine(Long structureId);
     */

    @Query("SELECT conv FROM Convention conv WHERE conv.structureAssureurId = ?1 and DATEDIFF(conv.dateFinPeriode,now())<90 and DATEDIFF(conv.dateFinPeriode,now())>0 ")
    public Page<Convention> findconvtermine(Long structureAssureurId, Pageable pageable);

    @Query("SELECT conv FROM Convention conv WHERE upper(conv.typeFacturation) like '%FORFAITAIRE%'  and conv.structureAssureurId= ?1")
    public List<Convention> fofraitConvention(Long structureId);

    @Query("SELECT conv FROM Convention conv WHERE upper(conv.typeFacturation) not like '%FORFAITAIRE%'  and conv.structureAssureurId= ?1")
    public List<Convention> acteConvention(Long structureId);

    @Query("SELECT c.structurePrestataireId FROM Convention c WHERE  c.structureAssureurId=?1")
    public List<Long> findIdPrestataireByConvention(Long prestataireId);

    @Query("SELECT DISTINCT conv.structureAssureurId FROM Convention conv WHERE  conv.structurePrestataireId= ?1 and conv.etat=true")
    public List<Long> findAllIdByAssureur(Long prestataireId);

    @Query(
    value = "SELECT COUNT(DISTINCT conv.id) FROM Convention conv WHERE conv.structureAssureurId = ?1 AND (?2 IS NULL OR ?3 IS NULL OR conv.dateInsert BETWEEN ?2 AND ?3) AND upper(conv.typeFacturation) not like '%FORFAITAIRE%'")
    public Long nbConvActe(Long structureId, Instant dateDebut, Instant dateFin);

    @Query(
        value = "SELECT COUNT(DISTINCT conv.id) FROM Convention conv WHERE conv.structureAssureurId = ?1 AND (?2 IS NULL OR ?3 IS NULL OR conv.dateInsert BETWEEN ?2 AND ?3) AND upper(conv.typeFacturation) like '%FORFAITAIRE%'")
    public Long nbConvForfait(Long structureId, Instant dateDebut, Instant dateFin);

}
