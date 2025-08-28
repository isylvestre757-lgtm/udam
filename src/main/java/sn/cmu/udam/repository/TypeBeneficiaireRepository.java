package sn.cmu.udam.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;
import sn.cmu.udam.domain.PaquetSoin;
import sn.cmu.udam.domain.TypeBeneficiaire;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

import sn.cmu.udam.service.dto.IdLibelleTypeBeneficiaireDto;
import sn.cmu.udam.service.dto.TypeBeneficiaireDTO;
import org.springframework.data.repository.query.Param;

/**
 * Spring Data SQL repository for the TypeBeneficiaire entity.
 */

@SuppressWarnings("unused")
@Repository
public interface TypeBeneficiaireRepository extends JpaRepository<TypeBeneficiaire, Long> {
    @Query("SELECT typeBeneficiaire FROM TypeBeneficiaire as typeBeneficiaire WHERE typeBeneficiaire.structureId = ?1 and typeBeneficiaire.etat = true  and (?2 = '' or typeBeneficiaire.code like %?2% or typeBeneficiaire.libelle like %?2%) ")
    public Page<TypeBeneficiaire> findByMotCles(
            Long structureId,
            String motCles,
            Pageable pageable);

    @Query("SELECT typeBeneficiaire FROM TypeBeneficiaire as typeBeneficiaire WHERE typeBeneficiaire.structureId = ?1 and typeBeneficiaire.etat = true  and typeBeneficiaire.paquetSoin.id = ?2 ")
    public List<TypeBeneficiaire> findByPaquetId(
        Long structureId, Long paquetId);

    @Query("SELECT typeBeneficiaire FROM TypeBeneficiaire as typeBeneficiaire WHERE typeBeneficiaire.structureId = ?1 and typeBeneficiaire.etat = true  and upper( typeBeneficiaire.libelle) like %?2% ")
    public Page<TypeBeneficiaire> findByLibelle(
        Long structureId,
        String motCles,
        Pageable pageable);

    @Query("SELECT typeBeneficiaire FROM TypeBeneficiaire typeBeneficiaire WHERE  typeBeneficiaire.etat = true and typeBeneficiaire.structureId = ?1 and typeBeneficiaire.code= ?2")
    public Optional<TypeBeneficiaire> findByCode(Long structureId, String code);

    @Query("SELECT distinct typeBeneficiaire FROM TypeBeneficiaire typeBeneficiaire WHERE typeBeneficiaire.etat = true and  typeBeneficiaire.structureId = ?1 and upper( typeBeneficiaire.libelle) like ?2 ")
    public Optional<TypeBeneficiaire> findByLibelle(Long structureId, String libelle);

    @Query("SELECT typeBeneficiaire FROM TypeBeneficiaire typeBeneficiaire WHERE typeBeneficiaire.etat = true and typeBeneficiaire.structureId = ?1 and typeBeneficiaire.id <> ?2 and typeBeneficiaire.code= ?3")
    public Optional<TypeBeneficiaire> findByCodeBeforeUpdate(Long structureId, Long typeBeneficiaireId, String code);

    @Query("SELECT typeBeneficiaire FROM TypeBeneficiaire typeBeneficiaire WHERE typeBeneficiaire.etat = true and typeBeneficiaire.structureId = ?1 and typeBeneficiaire.id <> ?2 and typeBeneficiaire.libelle= ?3")
    public Optional<TypeBeneficiaire> findByLibelleBeforeUpdate(Long structureId, Long typeBeneficiaireId,
            String libelle);


    @Query("SELECT typeBeneficiaire FROM TypeBeneficiaire typeBeneficiaire WHERE  typeBeneficiaire.etat = true and typeBeneficiaire.categorieTBId= ?1")
    public List<TypeBeneficiaire> findTypeBeneficiaireByIdCattb(Long idCattb);



    List<TypeBeneficiaire> findBystructureId(Long structureId);

    List<TypeBeneficiaire> findBytypeStructureId(Long typeStructureId);

    /*
     * Optional<TypeBeneficiaire> findByCode(String code);
     * Optional<TypeBeneficiaire> findByLibelle(String libelle);
     */

    @Query(value = "SELECT tb FROM TypeBeneficiaire tb WHERE tb.structureId=?1")
    Page<TypeBeneficiaire> getAllTypeBeneficiairesByStructure(Long structureId, Pageable pageable);

    @Query(value = "SELECT tb FROM TypeBeneficiaire tb WHERE tb.typeStructureId IN ?1")
    Page<TypeBeneficiaire> getAllTypeBeneficiairesByTypeStructures(List<Long> typeStructureIds, Pageable pageable);

    @Query(value = "SELECT tb FROM TypeBeneficiaire tb WHERE upper(tb.code)=?1 and tb.typeStructureId = ?2")
    List<TypeBeneficiaire> verifCodeByTypeStructureOnCreate(String code, Long typeStructureId);

    @Query(value = "SELECT tb FROM TypeBeneficiaire tb WHERE upper(tb.code) = ?1 and tb.typeStructureId = ?2 and tb.id <> ?3")
    List<TypeBeneficiaire> verifCodeByTypeStructureOnUpdate(String code, Long typeStructureId, Long typeBeneficiaireId);

    @Query(value = "SELECT tb FROM TypeBeneficiaire tb WHERE upper(tb.libelle)=?1 and tb.typeStructureId = ?2")
    List<TypeBeneficiaire> verifLibelleByTypeStructureOnCreate(String libelle, Long typeStructureId);

    @Query(value = "SELECT tb FROM TypeBeneficiaire tb WHERE upper(tb.libelle) = ?1 and tb.typeStructureId = ?2 and tb.id <> ?3")
    List<TypeBeneficiaire> verifLibelleByTypeStructureOnUpdate(String libelle, Long typeStructureId,
            Long typeBeneficiaireId);

    @Query(value = "SELECT tb FROM TypeBeneficiaire tb WHERE tb.typeStructureId=?1 ")
    List<TypeBeneficiaire> findInfosBytypeStructureId(Long typeStructureId);

    @Query(value = "SELECT tb FROM TypeBeneficiaire tb WHERE tb.typeStructureId=?1  GROUP BY tb.categorieTBId ")
    List<TypeBeneficiaire> findInfosBytypeStructureIdGroupByCategorie(Long typeStructureId);


    @Query(value = "SELECT tb FROM TypeBeneficiaire tb WHERE tb.structureId=?1")
    List<TypeBeneficiaire> getTypeBeneficiairesByStructureId(Long structureId);

    @Query(value = "SELECT tb FROM TypeBeneficiaire tb WHERE  tb.categorieTBId = ?1")
    List<TypeBeneficiaire> getTypeBeneficiairesByCategorieTBId(Long categorieTBId);


    @Query(value = "SELECT tb FROM TypeBeneficiaire tb WHERE tb.structureId=?1 and tb.categorieTBId = ?2")
    List<TypeBeneficiaire> getTypeBeneficiairesByCategorie(Long structureId,Long categorieTB);

   /* @Query(
    value = "SELECT COUNT(DISTINCT tb.id) FROM TypeBeneficiaire tb " +
        "WHERE tb.structureId = ?1 " +
         "AND (?2 IS NULL OR ?3 IS NULL OR tb.dateInsert BETWEEN ?2 AND ?3)"+
         "AND tb.categorieTBId=?4 "
)*/
@Query(
    value = "SELECT COUNT(DISTINCT b.id) FROM Beneficiaire b " +
        "INNER JOIN TypeBeneficiaire tb ON b.typeBeneficiaire.id=tb.id " +
        "WHERE tb.structureId = ?1 " +
         "AND (?2 IS NULL OR ?3 IS NULL OR tb.dateInsert BETWEEN ?2 AND ?3)"+
         "AND tb.categorieTBId=?4 "
)

public Long nbTBClassiqueFiltre(Long structureId, Instant dateDebut, Instant dateFin, Long categorieTBId);
//   value = "SELECT COUNT(DISTINCT tb.id) FROM TypeBeneficiaire tb WHERE tb.structureId = ?1 AND (?2 IS NULL OR ?3 IS NULL OR tb.dateInsert BETWEEN ?2 AND ?3) AND tb.categorieTBId!=?4 AND tb.categorieTBId!=?5")

@Query(
    value = "SELECT COUNT(DISTINCT b.id) FROM Beneficiaire b INNER JOIN TypeBeneficiaire tb ON b.typeBeneficiaire.id=tb.id  WHERE b.structureId = ?1 AND (?2 IS NULL OR ?3 IS NULL OR tb.dateInsert BETWEEN ?2 AND ?3) AND tb.categorieTBId IN ?4")
public Long nbTBCmuEleveFiltre(Long structureId, Instant dateDebut, Instant dateFin,List<Long> tbIds);



@Query(
    value = "SELECT COUNT(DISTINCT b.id) FROM Beneficiaire b INNER JOIN TypeBeneficiaire tb ON b.typeBeneficiaire.id=tb.id  WHERE tb.structureId = ?1 AND (?2 IS NULL OR ?3 IS NULL OR tb.dateInsert BETWEEN ?2 AND ?3) AND tb.categorieTBId IN ?4")
public Long nbTBCmuDaaraFiltre(Long structureId, Instant dateDebut, Instant dateFin,List<Long> tbIdDas);


@Query(
    value = "SELECT COUNT(DISTINCT tb.id) FROM TypeBeneficiaire tb WHERE tb.structureId = ?1 AND (?2 IS NULL OR ?3 IS NULL OR tb.dateInsert BETWEEN ?2 AND ?3) AND tb.categorieTBId!=?4 AND tb.categorieTBId!=?5 AND tb.categorieTBId NOT IN ?6 AND tb.categorieTBId NOT IN ?7")
public Long nbTBAutreFiltre(Long structureId, Instant dateDebut, Instant dateFin,Long categorieTBClassicId,Long categorieTBBSFId,Long categorieTBCECId,List<Long> tbIds,List<Long> tbIdDas);


// Requete regroupant le nombre de type beneficiaire en un seul
@Query(
    value = "SELECT tb.categorieTBId AS categorieId, " +
        "COUNT(DISTINCT tb.id) AS count " +
        "FROM TypeBeneficiaire tb " +
        "WHERE tb.structureId = :structureId " +
        "AND (:dateDebut IS NULL OR :dateFin IS NULL OR tb.dateInsert BETWEEN :dateDebut AND :dateFin) " +
        "AND tb.categorieTBId IN :categorieIds " +
        "GROUP BY tb.categorieTBId",
    nativeQuery = false
)
List<Object[]> countByCategories(
    @Param("structureId") Long structureId,
    @Param("dateDebut") Instant dateDebut,
    @Param("dateFin") Instant dateFin,
    @Param("categorieIds") List<Long> categorieIds
);



@Query(value = "SELECT tb FROM TypeBeneficiaire tb WHERE tb.libelle =?1")
Optional<TypeBeneficiaire> getTypeBeneficiairesByStructureIdAndCode(String code);


    @Query(value = "SELECT Count(tb.id) FROM TypeBeneficiaire tb WHERE tb.structureId=?1")
    public Long nbreTB(Long structureId);


    @Query("SELECT typeBeneficiaire FROM TypeBeneficiaire typeBeneficiaire WHERE  typeBeneficiaire.structureId = ?1 and typeBeneficiaire.id= ?2")
    public Optional<TypeBeneficiaire> findByIdSunu(Long structureId, Long id);

}
