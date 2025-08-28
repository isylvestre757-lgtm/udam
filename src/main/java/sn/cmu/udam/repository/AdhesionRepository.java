package sn.cmu.udam.repository;

import java.time.Instant;
import java.time.LocalDate;
import java.util.*;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import sn.cmu.udam.domain.Adhesion;
import sn.cmu.udam.domain.Beneficiaire;
import sn.cmu.udam.domain.enumeration.TypePiece;
import sn.cmu.udam.service.dto.AdherantApiDTO;
import sn.cmu.udam.service.dto.AdhesionBenefDto;
import sn.cmu.udam.service.dto.AdhesionCotisationDto;
import sn.cmu.udam.service.dto.AdhesionDTO;
import sn.cmu.udam.service.dto.BeneficiaireDTO;
import sn.cmu.udam.service.dto.CotisationDueDto;
import sn.cmu.udam.service.dto.GroupeDTO;
import sn.cmu.udam.service.dto.InfosAdhesionSoldeDto;
import sn.cmu.udam.service.dto.InfosAdhesionsCotisationDto;
import sn.cmu.udam.service.dto.InfosFactureIndividuelleDto;

/**
 * Spring Data SQL repository for the Adhesion entity.
 */
@SuppressWarnings("unused")
@Repository
public interface AdhesionRepository extends JpaRepository<Adhesion, Long> {
    @Query("SELECT adhesion FROM Adhesion as adhesion WHERE upper(adhesion.typeAdhesion) like '%FAMILLE%' and adhesion.id=:groupId ")
    public Page<Adhesion> findByMultiCriteres(Long groupeId, Pageable pageable);

    @Query(
        "SELECT adhesion FROM Adhesion as adhesion WHERE  adhesion.structureId = ?1 and (?2 = '' or adhesion.denomination like %?2%) and (?3 = '' or adhesion.dateAdhesion like %?3%)  "
    )
    public Page<Adhesion> findAdhesionByDenomination(Long structureId, String denomination, String dateAdhesion, Pageable pageable);


    @Query(
        "SELECT adhesion FROM Adhesion as adhesion WHERE   (?1 = '' or adhesion.denomination like %?1%) and (?2 = '' or adhesion.dateAdhesion like %?2%) and  adhesion.idRegion = ?3 "
    )
    public Page<Adhesion> findAdhesionByDenominationAndRegion( String denomination, String dateAdhesion,Long regionId,  Pageable pageable);


    @Query(value = "SELECT DISTINCT f FROM Adhesion f WHERE f.typeGroupe.code = 'FAMILLE'")
    public Page<Adhesion> findAllFamille(Pageable pageable);

    @Query(value = "SELECT DISTINCT g FROM Adhesion g WHERE g.typeGroupe.code = 'GROUPE'")
    public Page<Adhesion> findAllGroupe(Pageable pageable);

    @Query(value = "SELECT  f FROM Adhesion f WHERE  f.structureId = ?1 and upper( f.adhesionType) like '%FAMILLE%' ORDER BY f.id DESC")
    public Page<Adhesion> findAllFamilleByStructureId(Long structureId, Pageable pageable);

    @Query(value = "SELECT  g FROM Adhesion g WHERE  g.structureId = ?1 and  upper( g.adhesionType) like'%GROUPE%' ORDER BY g.id DESC")
    public Page<Adhesion> findAllGroupeByStructureId(Long structureId , Pageable pageable);

    @Query(value = "SELECT DISTINCT v FROM Adhesion v WHERE v.typeGroupe.code = 'VILLAGE'")
    public Page<Adhesion> findAllVillage(Pageable pageable);

    @Query(value = "SELECT ad FROM Adhesion ad WHERE ad.adhesionType = 'FAMILLE' and ad.structureId = ?1")
    public List<Adhesion> familleAdhesion(Long structureId);



    @Query(value = "SELECT ad FROM Adhesion ad WHERE ad.adhesionType = 'GROUPE'  and ad.structureId = ?1")
    public List<Adhesion> groupeAdhesion(Long structureId);


    @Query(value = "SELECT ad FROM Adhesion ad WHERE ad.idRegion = ?1 and ad.codeRegion like 'CSU'")
    public Page<Adhesion> getAdhesionByRegion(Long region, Pageable pageable);



    @Query(value = "SELECT ad FROM Adhesion ad WHERE ad.adhesionType = 'VILLAGE'  and ad.structureId = ?1")
    public List<Adhesion> villageAdhesion(Long structureId);


    @Query(value = "SELECT ad FROM Adhesion ad WHERE ad.structureId = ?1")
    public List<Adhesion> findAdhesionByStructureId(Long structureId);

    // @Query(value = "SELECT DISTINCT a FROM Adhesion a INNER JOIN Cotisation c ON
    // c.adhesion.id = a.id WHERE c.structureId=a.structureId AND c.structureId=?1
    // ")

    // @Query(value = "SELECT new
    // sn.cmu.udam.service.dto.AdhesionCotisationDto(a.id,c.dateDebut) FROM Adhesion
    // a INNER JOIN Cotisation c ON c.adhesion.id = a.id WHERE
    // c.structureId=a.structureId AND c.structureId=?1 ")

    // @Query(value = "SELECT DISTINCT new
    // sn.cmu.udam.service.dto.AdhesionCotisationDto(a.id,a.dateDebutc,a.dateFinc,c.id,c.dateDebut,c.dateFin)
    // FROM Adhesion a INNER JOIN Cotisation c ON c.adhesion.id = a.id WHERE
    // c.structureId=a.structureId AND c.structureId=?1 and c.dateDebut<= ?2 and
    // c.dateFin>= ?2")
    // public List<AdhesionCotisationDto> findAlladhesionCotise(Long structureId,
    // LocalDate today);

    /*
     * @Query(value =
     * "SELECT DISTINCT new sn.cmu.udam.service.dto.AdhesionCotisationDto(a.id,c.id,c.dateDebut,c.dateFin) FROM Adhesion a INNER JOIN Cotisation c ON c.adhesion.id = a.id WHERE c.structureId=a.structureId AND c.structureId=?1 and c.dateDebut<= ?2 and c.dateFin>= ?2"
     * )
     * public Page<AdhesionCotisationDto> findAlladhesionCotise(Long structureId,
     * LocalDate today, Pageable pageable);
     */
    Optional<Adhesion> findByGroupe(GroupeDTO groupe);
    // @Query("SELECT ad FROM Adhesion ad WHERE ad.assure.id=:personnePhysiqueId AND
    // ad.structureId=:structureId")

    /*
     * @Query("SELECT new sn.cmu.udam.service.dto.AdhesionBenefDto( b.id,a.id,) FROM Beneficiaire as b INNER JOIN Adhesion a ON a.id=b.adhesion.id WHERE b.id=?1 AND b.structureId=?2"
     * )
     * public Optional<AdhesionBenefDto>
     * findAdhesionByBeneficiaireAndStructure(@Param("benefId") Long benefId,
     *
     * @Param("structureId") Long structureId);
     */

    @Query(value = "SELECT ad FROM Adhesion ad WHERE ad.structureId = ?1")
    public List<Adhesion> adhesionSynchronisation(Long structureId);
    @Query(
        value = "SELECT COUNT(DISTINCT a.id) FROM Adhesion a " +
            "WHERE a.structureId = ?1 " +
            "AND (UPPER(a.adhesionType) = 'FAMILLE') " +
            "AND (?2 IS NULL OR ?3 IS NULL OR a.dateInsert BETWEEN ?2 AND ?3)"
    )

public Long nbAdhesionFamilleFiltre(Long structureId, Instant dateDebut, Instant dateFin);

@Query(
    value = "SELECT COUNT(DISTINCT a.id) FROM Adhesion a " +
        "WHERE a.structureId = ?1 " +
        "AND (UPPER(a.adhesionType) = 'GROUPE') " +
         "AND (?2 IS NULL OR ?3 IS NULL OR a.dateInsert BETWEEN ?2 AND ?3)"
)

public Long nbAdhesionGroupeFiltre(Long structureId, Instant dateDebut, Instant dateFin);

@Query(
    value = "SELECT COUNT(DISTINCT a.id) FROM Adhesion a " +
        "WHERE (UPPER(a.adhesionType) = 'GROUPE') " +
         "AND (?1 IS NULL OR ?2 IS NULL OR a.dateInsert BETWEEN ?1 AND ?2)"
)

public Long nbAdhesionFiltre(Instant dateDebut, Instant dateFin);








}
