package sn.cmu.udam.repository;

import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;
import sn.cmu.udam.domain.Cotisation;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.Optional;

/**
 * Spring Data SQL repository for the Cotisation entity.
 */
@SuppressWarnings("unused")
@Repository
public interface CotisationRepository extends JpaRepository<Cotisation, Long> {

    @Query("SELECT COUNT(cotisation) FROM Cotisation cotisation WHERE cotisation.structureId= ?1 ")
    public Double getNbreCotisation(Long structureId);

    @Query("SELECT cotisation FROM Cotisation cotisation " +
        "WHERE cotisation.structureId=?1 and  cotisation.dateDebut<= ?2 " +
        "and cotisation.dateFin>= ?2  and cotisation.adhesion.id=?3 and cotisation.estPaye=true")
    public Page<Cotisation> getCotisationValid(Long structureId, LocalDate today, Long adhesionId, Pageable pageable);

    @Query("SELECT cotisation FROM Cotisation cotisation " +
        "WHERE cotisation.structureId=?1 and  cotisation.dateDebut<= ?2 and cotisation.dateFin>= ?2" +
        "  and cotisation.adhesion.id=?3 and cotisation.estPaye=true and " +
        "upper(cotisation.beneficiaire.etat) like '%ACTIVE%'")
    public Page<Cotisation> getCotisationValidActif(Long structureId, LocalDate today, Long adhesionId, Pageable pageable);

    @Query("SELECT cotisation FROM Cotisation cotisation WHERE cotisation.structureId=?1 and  cotisation.dateDebut<= ?2 and cotisation.dateFin>= ?2 and cotisation.estPaye=true")
    public Page<Cotisation> getAllCotisationValid(Long structureId, LocalDate today, Pageable pageable);

    // @Query("SELECT cotisation FROM Cotisation cotisation WHERE
    // cotisation.structureId=?1 and cotisation.adhesion.id=?2 and
    // cotisation.beneficiaire.id=?3 and cotisation.estPaye=true ORDER BY
    // cotisation.id DESC LIMIT 0, 1")

    @Query("SELECT cotisation FROM Cotisation cotisation WHERE cotisation.structureId=?1 and cotisation.adhesion.id=?2 and cotisation.beneficiaire.id=?3 and cotisation.estPaye=true ORDER BY cotisation.id DESC")
    public Page<Cotisation> getLastCotisation(Long structureId, Long adhesionId, Long beneficiaireId,
            Pageable pageable);


    @Query("SELECT cotisation FROM Cotisation cotisation WHERE cotisation.structureId= ?1 ")
    public List<Cotisation> nbreCotisations(Long structureId);

    @Query("SELECT COUNT(DISTINCT co.beneficiaire.id) FROM  Beneficiaire ad INNER JOIN Cotisation co ON ( ad.id=co.beneficiaire.id) WHERE co.dateFin >= ?1 AND co.structureId = ?2 AND ad.structureId= ?2")
    public Long findTotalBenficiaireAjour(LocalDate dateJour,Long structureID);


    @Query("SELECT COUNT(DISTINCT co.beneficiaire.id) FROM  Beneficiaire ad INNER JOIN Cotisation co ON ( ad.id=co.beneficiaire.id) WHERE co.dateFin <= ?1 AND co.structureId = ?2 AND ad.structureId= ?2")
    public Long findTotalRenouvellement(LocalDate dateJour,Long structureID);

    
    @Query("SELECT cot FROM Cotisation cot WHERE cot.structureId= ?1 and cot.dateFin > ?2")
    public List<Cotisation> getMntCotisationsPercuesAvance(Long structureId, LocalDate  dateFinExercice);

    @Query("SELECT cot FROM Cotisation cot WHERE cot.structureId= ?1 and cot.dateDebut >= ?2 and cot.dateDebut <= ?3")
    public List<Cotisation> getMntCotisationsPercues(Long structureId, LocalDate  dateDebutExercice, LocalDate  dateFinExercice);

    @Query("SELECT cot FROM Cotisation cot WHERE cot.structureId= ?1 and cot.dateDebut >= ?2 and cot.dateDebut <= ?3 ORDER BY cot.beneficiaire.nom, cot.beneficiaire.prenom, cot.id DESC")
    public Page<Cotisation> getCotisationsPercues(Long structureId, LocalDate  dateDebutExercice, LocalDate  dateFinExercice, Pageable pageable);

}
