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
import sn.cmu.udam.domain.Beneficiaire;
import sn.cmu.udam.domain.Convention;
import sn.cmu.udam.domain.TypeBeneficiaire;
import sn.cmu.udam.service.dto.*;
import sn.cmu.udam.domain.TypeBeneficiaire;
import sn.cmu.udam.service.dto.*;

/**
 * Spring Data SQL repository for the Beneficiaire entity.
 */
@SuppressWarnings("unused")
@Repository
public interface BeneficiaireRepository extends JpaRepository<Beneficiaire, Long> {
    Optional<Beneficiaire> findByCode(String code);

    // @Query("SELECT adhesion FROM Adhesion as adhesion WHERE (?1 = '' or
    // adhesion.participant.beneficiaire.prenom like %?1%) and (?2 = '' or
    // adhesion.participant.beneficiaire.nom like %?2%) and (?3 = '' or
    // adhesion.participant.beneficiaire.adresse like %?3%) and (?4 = '' or
    // adhesion.participant.statutDroit like %?4%) and (?5 = '' or
    // adhesion.participant.beneficiaire.dateNaissance = ?5) and (?6 = '' or
    // adhesion.participant.beneficiaire.piece like %?6%) and (?7 = '' or
    // adhesion.participant.beneficiaire.typePiece like %?7%) and (?8 = '' or
    // adhesion.participant.beneficiaire.immatriculation like %?8%) ")
    /*
     * @Query("SELECT beneficiaire FROM Beneficiaire as beneficiaire WHERE beneficiaire.cotisation = cotisation"
     * )
     * public Page<Beneficiaire> findByMultiCriteres(
     * Long groupe,
     * Pageable pageable
     * );
     */

    @Query("SELECT b FROM Beneficiaire as b" +
            " WHERE  b.structureId = ?1 and b.adhesion.id=?2  " +
            "and (?3 = '' or b.code is null or b.code like %?3%) " +
            "and (?4 = '' or b.prenom is null or upper(b.prenom) like %?4%) " +
            "and (?5 = '' or b.nom is null or upper(b.nom) like %?5%) " +
            "and (?6 = '' or b.numeroPiece is  null or  b.numeroPiece like %?6%) " +
            "  AND (upper(b.statut) ='VALIDE' or b.statut  is null) and (upper(b.etat) not like '%BLOQUER%' or b.etat is null) ")
    public Page<Beneficiaire> recherches(Long structureId, Long adhesionId, String code, String prenom, String nom,
            String numeroPiece, Pageable pageable);

    @Query("SELECT new sn.cmu.udam.service.dto.InfosBeneficiaireRechercheOrdonnanceDTO(benef.id,benef.code,benef.prenom,benef.nom) FROM Beneficiaire benef WHERE benef.id = ?1 and (upper(benef.etat) not like '%BLOQUER%' or benef.etat is null) ")
    public Optional<InfosBeneficiaireRechercheOrdonnanceDTO> findInfosBeneficiaireBybeneficiaireId(Long beneficiaireId);

    @Query("SELECT distinct  b FROM Beneficiaire as b WHERE  b.structureId = ?1 and b.adhesion.id=?2  and b.adherent=true and (upper(b.etat) not like '%BLOQUER%' or b.etat is null)")
    public Optional<Beneficiaire> getBeneficiaireByAdherent(Long structureId, Long adhesionId);

    // Lister les beneficiaires des adherents
    @Query("SELECT b FROM Beneficiaire as b WHERE  b.structureId = ?1 and b.titulaire.id=?2  and (?3 = '' or b.code = null or b.code like %?3%)  and  b.adherent=false and (?4 = '' or b.numeroPiece = null or  b.numeroPiece like %?4% AND (upper(b.statut) ='VALIDE' or b.statut  is null) and (upper(b.etat) not like '%BLOQUER%' or b.etat is null))")
    public Page<Beneficiaire> recherchesBenef(Long structureId, Long titulaireId, String code, String numero,
            Pageable pageable);

    // ---------------------------------- Début méthodes pour la facturation de
    // l'UDAM au niveau de SITFAC
    // ----------------------------------------------------- //

    /*
     * @Query("SELECT new sn.cmu.udam.service.dto.InfosFactureIndividuelleDto(adhesion.dateAdhesion,beneficiaire.id,beneficiaire.prenom,beneficiaire.nom,beneficiaire.dateNaissance,beneficiaire.lieuNaissance,beneficiaire.adresse,beneficiaire.telephone,beneficiaire.numeroPiece,beneficiaire.typePiece,beneficiaire.code,beneficiaire.email,beneficiaire.sexe,beneficiaire.typeBeneficiaire.id,beneficiaire.typeBeneficiaire.libelle,beneficiaire.typeBeneficiaire.typeStructureId,cotisation.dateDebut,cotisation.dateFin,cotisation.delaiObservation,convention.structureAssureurId,convention.id,convention.denomination,convention.dateFinPeriode) FROM Beneficiaire as beneficiaire JOIN Convention as convention on ( convention.structureAssureurId = beneficiaire.structureId  and convention.structureAssureurId = ?2) JOIN Adhesion as adhesion on (cotisation.beneficiaireId = beneficiaire.id) JOIN Cotisation as cotisation on (adhesion.id = cotisation.adhesionId and cotisation.beneficiaireId = beneficiaire.id) where  ((beneficiaire.code = ?1 or beneficiaire.numeroPiece = ?1) and (convention.etat = 1 and adhesion.estPaye= 1 )) GROUP BY beneficiaire.id"
     * )
     * public List<InfosFactureIndividuelleDto> findInfoBeneficiaire(String
     * codeAssure, Long assureurId);
     */

    @Query(

    "SELECT convention FROM Convention as convention where convention.structureAssureurId = ?1 and convention.structurePrestataireId = ?2 and convention.etat = 1"

    )
    public Optional<Convention> findInfosConvBeneficiairegratuit(Long assureurId, Long prestataireId);

    // @Query("SELECT new sn.cmu.udam.service.dto.(pp.id, pp.nom, pp.prenom) FROM
    // beneficiaire pp where (pp.id IN ?1) AND (?2 is null or pp.dateNaissance
    // BETWEEN ?3 AND ?2) GROUP BY pp.id, pp.nom, pp.prenom")
    // public List<Beneficiaire> findInfosBybeneficiaireIdAndTrancheAge(List<Long>
    // beneficiaireId, LocalDate dateDebut, LocalDate dateFin);

    @Query("SELECT new sn.cmu.udam.service.dto.InfosFactureIndividuelleDto(adhesion.dateAdhesion,beneficiaire.id,beneficiaire.prenom,beneficiaire.nom,beneficiaire.dateNaissance,beneficiaire.lieuNaissance,beneficiaire.adresse,beneficiaire.telephone,beneficiaire.numeroPiece,beneficiaire.typePiece,beneficiaire.code,beneficiaire.email,beneficiaire.sexe,beneficiaire.typeBeneficiaire.id,beneficiaire.typeBeneficiaire.libelle,beneficiaire.typeBeneficiaire.typeStructureId,cotisation.dateDebut,cotisation.dateFin,cotisation.delaiObservation,convention.structureAssureurId,convention.id,convention.denomination,convention.dateFinPeriode) "
            +
            "FROM Beneficiaire beneficiaire " +
            "JOIN Convention as convention on " +
            "( convention.structureAssureurId = beneficiaire.structureId  and convention.structureAssureurId = ?2) " +
            "JOIN Cotisation as cotisation on (cotisation.beneficiaire = beneficiaire.id ) " +
            "JOIN Adhesion as adhesion on (adhesion.id = cotisation.adhesion) " +
            "where  ((beneficiaire.code = ?1 or beneficiaire.numeroPiece = ?1) " +
            "and (convention.etat = 1 and adhesion.estPaye= 1 )) and (upper(beneficiaire.etat) not like '%BLOQUER%' or beneficiaire.etat is null) GROUP BY beneficiaire.id")
    public List<InfosFactureIndividuelleDto> findInfoBeneficiaire(String codeAssure, Long assureurId);

    @Query("SELECT new sn.cmu.udam.service.dto.InfosFactureIndividuelleUdamDTO(" +
            "adhesion.dateAdhesion,beneficiaire.id,beneficiaire.prenom,beneficiaire.nom," +
            "beneficiaire.dateNaissance,beneficiaire.lieuNaissance,beneficiaire.adresse,beneficiaire.telephone," +
            "beneficiaire.numeroPiece,beneficiaire.typePiece,beneficiaire.code,beneficiaire.email,beneficiaire.sexe," +
            "beneficiaire.activitePrincipal,beneficiaire.typeBeneficiaire.id,beneficiaire.typeBeneficiaire.categorieTBId,beneficiaire.typeBeneficiaire.libelle,beneficiaire.typeBeneficiaire.libelle,"
            +
            "beneficiaire.typeBeneficiaire.typeStructureId,cotisation.dateDebut,cotisation.dateFin," +
            "cotisation.delaiObservation,convention.structureAssureurId,convention.id,convention.denomination," +
            "convention.typeFacturation,convention.dateFinPeriode,adhesion.estPaye) " +
            "FROM Beneficiaire beneficiaire " +
            "JOIN Convention as convention on " +
            "( convention.structureAssureurId = beneficiaire.structureId  and convention.structureAssureurId = ?2 and convention.structurePrestataireId = ?3) "
            +
            "JOIN Cotisation as cotisation on (cotisation.beneficiaire = beneficiaire.id ) " +
            "JOIN Adhesion as adhesion on (adhesion.id = cotisation.adhesion) " +
            "JOIN Cotisation as cotisation on (cotisation.beneficiaire = beneficiaire.id ) " +
            "where  ((beneficiaire.code = ?1 or beneficiaire.numeroPiece = ?1) and (convention.etat = 1 and adhesion.estPaye= 1 )) and (upper(beneficiaire.etat) not like '%BLOQUER%' or beneficiaire.etat is null)"
            +
            "GROUP BY beneficiaire.id")
    public List<InfosFactureIndividuelleUdamDTO> findInfosBeneficiaires(String codeAssure, Long assureurId,
            Long prestataireId);

    @Query("SELECT new sn.cmu.udam.service.dto.InfosAssureRechercheFactureIndivUdamDTO(beneficiaire.id,beneficiaire.code,beneficiaire.sexe,beneficiaire.prenom,beneficiaire.nom) FROM Beneficiaire beneficiaire WHERE (?1 is null or ?1 IN beneficiaire.typePiece) and (?2 is null or beneficiaire.numeroPiece like ?2)   and (?3 is null or beneficiaire.sexe like ?3) and (?4 is null or beneficiaire.code like ?4) and (?5 is null or beneficiaire.telephone like ?5) and (upper(beneficiaire.etat) not like '%BLOQUER%' or beneficiaire.etat is null)")
    public List<InfosAssureRechercheFactureIndivUdamDTO> findInfosBeneficiaireByCriteres(
            String typePiece,
            String piece,
            String sexe,
            String codeAssure,
            String telephone);

    @Query("SELECT new sn.cmu.udam.service.dto.InfosBeneficiaireRechercheOrdonnanceDTO(benef.id,benef.code,benef.prenom,benef.nom) FROM Beneficiaire benef WHERE (?1 is null or benef.code= ?1 or benef.numeroPiece = ?1) and (upper(benef.etat) not like '%BLOQUER%' or benef.etat is null)")
    public Optional<InfosBeneficiaireRechercheOrdonnanceDTO> findInfosBeneficiaireByCodeAssureIna(String codeAssureIna);

    @Query("SELECT new sn.cmu.udam.service.dto.InfosBeneficiaireRechercheOrdonnanceDTO(benef.id,benef.code,benef.prenom,benef.nom) FROM Beneficiaire benef WHERE benef.id IN ?1 and (upper(benef.etat) not like '%BLOQUER%' or benef.etat is null)")
    public List<InfosBeneficiaireRechercheOrdonnanceDTO> findInfosBeneficiaireByIdsAssure(List<Long> idsAssure);

    @Query("SELECT new sn.cmu.udam.service.dto.InfosBeneficiaireRechercheOrdonnanceDTO(benef.id,benef.code,benef.prenom,benef.nom) FROM Beneficiaire benef WHERE benef.id = ?1 and (upper(benef.etat) not like '%BLOQUER%' or benef.etat is null) ")
    public Optional<InfosBeneficiaireRechercheOrdonnanceDTO> findInfosBeneficiaireByBeneficiaireId(Long beneficiaireId);

    // @Query(value = "SELECT DISTINCT new
    // sn.cmu.udam.service.dto.BeneficiaireCotisationDto(b.id,b.dateDebutc,b.dateFinc,c.id,c.dateDebut,c.dateFin)
    // FROM Beneficiaire b INNER JOIN Cotisation c ON c.beneficiaire.id = b.id WHERE
    // c.structureId=b.structureId AND c.structureId=?1 and c.dateDebut<= ?2 and
    // c.dateFin>= ?2")
    // public List<BeneficiaireCotisationDto> findAllBeneficiaireCotise(Long
    // structureId, LocalDate today);

    // @Query(value = "SELECT b FROM Beneficiaire b WHERE b.structureId=?1 and
    // b.adhesion.id=?2")
    // public Page<Beneficiaire> findAllBeneficiaireByAdhesion(@Param("structureId")
    // Long structureId,
    // @Param("adhesionId") Long adhesionId,
    // Pageable pageable);

    @Query(value = "SELECT count(*) FROM Beneficiaire b WHERE b.structureId=?1 and b.adhesion.id=?2 AND (upper(b.statut) ='VALIDE' or b.statut  is null) and (upper(b.etat) not like '%BLOQUER%' or b.etat is null)")
    public Long getNbreBeneficiaireByAdhesion(@Param("structureId") Long structureId,
            @Param("adhesionId") Long adhesionId);

    @Query(value = "SELECT b FROM Beneficiaire b WHERE b.structureId=?1 and b.adhesion.id=?2 and (upper(b.etat) not like '%BLOQUER%' or b.etat is null)")
    public Page<Beneficiaire> getBeneficiaireByAdhesion(@Param("structureId") Long structureId,
            @Param("adhesionId") Long adhesionId, Pageable pageable);

    @Query(value = "SELECT b FROM Beneficiaire b WHERE  b.adhesion.id=?1 and (upper(b.etat) not like '%BLOQUER%' or b.etat is null)")
    public Page<Beneficiaire> getBeneficiaireByAdhesionId(@Param("adhesionId") Long adhesionId, Pageable pageable);

    // @Query(value = "SELECT b FROM Beneficiaire b WHERE b.structureId=?1 and
    // b.adhesion.id=?2 and b.adherent=true")
    // public Page<Beneficiaire> findAllAdherentByAdhesion(Long structureId, Long
    // adhesionId,
    // Pageable pageable);

    @Query(value = "SELECT count(*) FROM Beneficiaire b WHERE b.structureId=?1 and b.adhesion.id=?2 and b.adherent=true and (upper(b.etat) not like '%BLOQUER%' or b.etat is null)")
    public Long getNbreAdherentByAdhesion(@Param("structureId") Long structureId, @Param("adhesionId") Long adhesionId);

    @Query(value = "SELECT DISTINCT new sn.cmu.udam.service.dto.BeneficiaireCotisationAjourDto(" +
            "b.id,b.code,b.prenom,b.nom,b.dateNaissance,b.lieuNaissance,b.adresse,b.telephone,b.numeroPiece,b.typePiece,"
            +
            "b.adherent,b.sexe,b.typeBeneficiaire.libelle,b.etat, c.id,c.dateDebut,c.dateFin, b.commune, b.adhesion.dateAdhesion, "
            +
            "b.typeBeneficiaire.montantCotisation) FROM Beneficiaire b INNER JOIN Cotisation c ON c.beneficiaire.id = b.id WHERE c.structureId=b.structureId AND c.structureId=?1 and c.dateDebut<= ?2 and c.dateFin>= ?2 "
            +
            "AND (upper(b.statut) ='VALIDE' or b.statut  is null) and (upper(b.etat) not like '%BLOQUER%' or b.etat is null)")
    public Page<BeneficiaireCotisationAjourDto> findAllBeneficiaireAjour(Long structureId, LocalDate today,
            Pageable pageable);

    @Query(value = "SELECT DISTINCT new sn.cmu.udam.service.dto.BeneficiaireCotisationAjourDto(" +
            "b.id,b.code,b.prenom,b.nom,b.dateNaissance,b.lieuNaissance,b.adresse,b.telephone,b.numeroPiece,b.typePiece,"
            +
            "b.adherent,b.sexe,b.typeBeneficiaire.libelle,b.etat, c.id,c.dateDebut,c.dateFin, b.commune, b.adhesion.dateAdhesion, "
            +
            "b.typeBeneficiaire.montantCotisation) FROM Beneficiaire b INNER JOIN Cotisation c ON c.beneficiaire.id = b.id WHERE c.structureId=b.structureId AND c.structureId=?1 and c.dateDebut<= ?2 and c.dateFin>= ?2 "
            +
            "AND (upper(b.statut) ='VALIDE' or b.statut  is null) and (upper(b.etat) not like '%BLOQUER%' or b.etat is null)")
    public Page<BeneficiaireCotisationAjourDto> findAllBeneficiaireAjourFiltre(Long structureId, LocalDate today,
            Pageable pageable);

    /*
     * @Query(
     * value =
     * "SELECT DISTINCT new sn.cmu.udam.service.dto.BeneficiaireCotisationAjourDto("
     * +
     * "b.id,b.code,b.prenom,b.nom,b.dateNaissance,b.lieuNaissance,b.adresse,b.telephone,b.numeroPiece,b.typePiece,"
     * +
     * "b.adherent,b.sexe,b.typeBeneficiaire.libelle,b.etat, c.id,c.dateDebut,c.dateFin, b.commune, b.adhesion.dateAdhesion, "
     * +
     * "b.typeBeneficiaire.montantCotisation) FROM Beneficiaire b INNER JOIN Cotisation c ON c.beneficiaire.id = b.id WHERE c.structureId=b.structureId AND c.structureId=?1 and (?2 is null or c.dateDebut<= ?2) and (?2 is null or c.dateFin>= ?2) and (?3 is null or ?4 is null or b.dateInsert BETWEEN ?3 AND ?4 "
     * +
     * "AND (upper(b.statut) ='VALIDE' or b.statut  is null) and (upper(b.etat) not like '%BLOQUER%' or b.etat is null)"
     * )
     * public List<BeneficiaireCotisationAjourDto> nbBeneficiaireAjourFiltre(int
     * anneeEncours,Long structureId,Long typeBeneficiaireId, Instant today,Instant
     * dateDebut,Instant dateFin, Instant dateDebutMoisInstant,Instant
     * dateFinMoisInstant);
     */

    /*
     * @Query(
     * value = "SELECT COUNT(DISTINCT b.id) FROM Beneficiaire b " +
     * "WHERE b.structureId = ?1 " +
     * "AND (b.dateFinc >= ?2) " +
     * "AND (?3 IS NULL OR ?4 IS NULL OR b.dateInsert BETWEEN ?3 AND ?4) " +
     * "AND (UPPER(b.statut) = 'VALIDE' OR b.statut IS NULL) " +
     * "AND (UPPER(b.etat) NOT LIKE '%BLOQUER%' OR b.etat IS NULL)"
     * )
     */

    @Query(value = "SELECT COUNT(DISTINCT b.id) FROM Beneficiaire b " +
            "WHERE b.structureId = ?1 " +
            "AND (b.dateFinc >= ?2) " +
            "AND (?3 IS NULL OR ?4 IS NULL OR b.dateInsert BETWEEN ?3 AND ?4) " +
            "AND (UPPER(b.statut) = 'VALIDE' OR b.statut IS NULL) " +
            "AND (UPPER(b.etat) NOT LIKE '%BLOQUER%' OR b.etat IS NULL)")

    public Long nbBeneficiaireAjourFiltre(Long structureId, LocalDate today, Instant dateDebut, Instant dateFin);

    @Query(value = "SELECT COUNT(DISTINCT b.id) FROM Beneficiaire b " +
            "WHERE  (?1 IS NULL OR ?2 IS NULL OR b.dateInsert BETWEEN ?1 AND ?2) " +
            "AND (UPPER(b.statut) = 'VALIDE' OR b.statut IS NULL) " +
            "AND (UPPER(b.etat) NOT LIKE '%BLOQUER%' OR b.etat IS NULL)")

    public Long nbBeneficiaireFiltre(Instant dateDebut, Instant dateFin);

    @Query(value = "SELECT DISTINCT new sn.cmu.udam.service.dto.BeneficiaireCotisationAjourDto(" +
            "b.id,b.code,b.prenom,b.nom,b.dateNaissance,b.lieuNaissance,b.adresse,b.telephone," +
            "b.numeroPiece,b.typePiece,b.adherent,b.sexe,b.typeBeneficiaire.libelle,b.etat, " +
            "c.id,c.dateDebut,c.dateFin, b.commune, b.adhesion.dateAdhesion, b.typeBeneficiaire.montantCotisation) " +
            "FROM Beneficiaire b INNER JOIN Cotisation c ON c.beneficiaire.id = b.id" +
            " WHERE c.structureId=b.structureId AND c.structureId=?1 and c.dateDebut<= ?2 and c.dateFin>= ?2 " +
            "and upper(b.typeBeneficiaire.libelle) like %?3% AND (upper(b.statut) ='VALIDE' or b.statut  is null) and (upper(b.etat) not like '%BLOQUER%' or b.etat is null)")
    public Page<BeneficiaireCotisationAjourDto> findAllBeneficiaireAjourByType(Long structureId, LocalDate today,
            String Type, Pageable pageable);

    @Query(value = "SELECT DISTINCT new sn.cmu.udam.service.dto.BeneficiaireCotisationAjourDto(" +
            "b.id , b.code,b.prenom,b.nom,b.dateNaissance,b.lieuNaissance,b.adresse," +
            "b.telephone,b.numeroPiece,b.typePiece,b.adherent,b.sexe,b.typeBeneficiaire.libelle," +
            "b.etat, c.id,c.dateDebut,c.dateFin, b.commune, b.adhesion.dateAdhesion, b.typeBeneficiaire.montantCotisation ) "
            +
            "FROM Beneficiaire b " +
            "INNER JOIN Cotisation c" +
            " ON c.beneficiaire.id = b.id " +
            "WHERE c.structureId=b.structureId " +
            "AND c.structureId=?1" +
            " AND c.dateDebut<= ?2 " +
            "AND c.dateFin>= ?2 " +
            "AND (b.numeroPiece like %?3% or b.nom like %?3% or" +
            " b.prenom like %?3% or b.code like %?3% or b.telephone like %?3% AND (upper(b.statut) ='VALIDE' or b.statut  is null) and (upper(b.etat) not like '%BLOQUER%' or b.etat is null))")
    public Page<BeneficiaireCotisationAjourDto> findAllBeneficiaireAjourByMotCle(Long structureId, LocalDate today,
            String motCle, Pageable pageable);

    @Query(value = "SELECT DISTINCT new sn.cmu.udam.service.dto.BeneficiaireCotisationAjourDto(" +
            "b.id , b.code,b.prenom,b.nom,b.dateNaissance,b.lieuNaissance,b.adresse," +
            "b.telephone,b.numeroPiece,b.typePiece,b.adherent,b.sexe,b.typeBeneficiaire.libelle," +
            "b.etat, c.id,c.dateDebut,c.dateFin, b.commune, b.adhesion.dateAdhesion, b.typeBeneficiaire.montantCotisation) "
            +
            "FROM Beneficiaire b " +
            "INNER JOIN Cotisation c" +
            " ON c.beneficiaire.id = b.id " +
            "WHERE c.structureId=?1" +
            " AND c.dateDebut<= ?2 " +
            "AND c.dateFin>= ?2 " +
            "AND upper(b.commune) like %?3% AND (upper(b.statut) ='VALIDE' or b.statut  is null) and (upper(b.etat) not like '%BLOQUER%' or b.etat is null)")
    public Page<BeneficiaireCotisationAjourDto> findAllBeneficiaireAjourByCommune(Long structureId, LocalDate today,
            String commune, Pageable pageable);

    @Query(value = "SELECT DISTINCT new sn.cmu.udam.service.dto.BeneficiaireCotisationAjourDto(" +
            "b.id , b.code,b.prenom,b.nom,b.dateNaissance,b.lieuNaissance,b.adresse," +
            "b.telephone,b.numeroPiece,b.typePiece,b.adherent,b.sexe,b.typeBeneficiaire.libelle," +
            "b.etat, c.id,c.dateDebut,c.dateFin, b.commune, b.adhesion.dateAdhesion, b.typeBeneficiaire.montantCotisation) "
            +
            "FROM Beneficiaire b " +
            "INNER JOIN Cotisation c" +
            " ON c.beneficiaire.id = b.id " +
            "WHERE c.structureId=b.structureId " +
            "AND c.structureId=?1" +
            " AND c.dateDebut<= ?2 " +
            "AND c.dateFin>= ?2 " +
            "AND b.dateDebutc = ?3 AND (upper(b.statut) ='VALIDE' or b.statut  is null) and (upper(b.etat) not like '%BLOQUER%' or b.etat is null)")
    public Page<BeneficiaireCotisationAjourDto> findAllBeneficiaireAjourByDateDebut(Long structureId, LocalDate today,
            LocalDate dateDebut, Pageable pageable);

    @Query(value = "SELECT DISTINCT new sn.cmu.udam.service.dto.BeneficiaireCotisationAjourDto(" +
            "b.id, b.code,b.prenom,b.nom,b.dateNaissance,b.lieuNaissance,b.adresse," +
            "b.telephone,b.numeroPiece,b.typePiece,b.adherent,b.sexe,b.typeBeneficiaire.libelle," +
            "b.etat, c.id,c.dateDebut,c.dateFin, b.commune , b.adhesion.dateAdhesion, b.typeBeneficiaire.montantCotisation) "
            +
            "FROM Beneficiaire b " +
            "INNER JOIN Cotisation c" +
            " ON c.beneficiaire.id = b.id " +
            "WHERE c.structureId=b.structureId " +
            "AND c.structureId=?1" +
            " AND c.dateDebut<= ?2 " +
            "AND c.dateFin>= ?2 " +
            "AND b.dateFinc  = ?3 AND (upper(b.statut) ='VALIDE' or b.statut  is null) and (upper(b.etat) not like '%BLOQUER%' or b.etat is null)")
    public Page<BeneficiaireCotisationAjourDto> findAllBeneficiaireAjourByDateFin(Long structureId, LocalDate today,
            LocalDate dateFin, Pageable pageable);

    @Query(value = "SELECT DISTINCT new sn.cmu.udam.service.dto.BeneficiaireCotisationAjourDto(\n" +
            "b.id , b.code,b.prenom,b.nom,b.dateNaissance,b.lieuNaissance,b.adresse, \n" +
            "b.telephone,b.numeroPiece,b.typePiece,b.adherent,b.sexe,b.typeBeneficiaire.libelle, \n" +
            "b.etat, c.id,c.dateDebut,c.dateFin,b.commune , b.adhesion.dateAdhesion, b.typeBeneficiaire.montantCotisation)\n "
            +
            "FROM Beneficiaire b \n" +
            "INNER JOIN Cotisation c \n" +
            " ON c.beneficiaire.id = b.id \n" +
            "WHERE b.structureId =?1 \n" +
            " AND c.dateDebut<= ?2 \n" +
            "AND c.dateFin>= ?2 AND (upper(b.statut) ='VALIDE' or b.statut  is null)\n " +
            "AND (( ?3 = ''  or b.numeroPiece like ?3 or b.nom like ?3 or b.prenom like ?3 or b.code like ?3 or b.telephone like ?3)\n"
            +
            "and ( ?4 = null or ?4 = '' or b.typeBeneficiaire.libelle like ?4 )\n" +
            "and ( ?5 = null or ?5 = '' or b.commune like ?5 ) \n" +
            "and( ?6 = null  or c.dateDebut = ?6 )\n " +
            "and ( ?7 = null  or c.dateFin = ?7 )) and (upper(b.etat) not like '%BLOQUER%' or b.etat is null)\n"

    )
    public Page<BeneficiaireCotisationAjourDto> findAllBeneficiaireAjourMultiCritere(Long structureId, LocalDate today,
            String motcle, String type, String commune, LocalDate datedebut, LocalDate dateFin, Pageable pageable);

    @Query(value = "SELECT DISTINCT new sn.cmu.udam.service.dto.BeneficiaireCotisationAjourDto(" +
            "b.id, b.code, b.prenom, b.nom, b.dateNaissance, b.lieuNaissance, b.adresse, " +
            "b.telephone, b.numeroPiece, b.typePiece, b.adherent, b.sexe, b.typeBeneficiaire.libelle, " +
            "b.etat, c.id, c.dateDebut, c.dateFin, b.commune, b.adhesion.dateAdhesion, b.typeBeneficiaire.montantCotisation) "
            +
            "FROM Beneficiaire b " +
            "INNER JOIN Cotisation c ON c.beneficiaire.id = b.id " +
            "Where c.dateDebut <= :today " +
            "AND c.dateFin >= :today " +
            "AND (UPPER(b.statut) = 'VALIDE' OR b.statut IS NULL) " +
            "AND (:motcle IS NULL OR :motcle = '' OR " +
            "b.numeroPiece LIKE :motcle OR " +
            "b.nom LIKE :motcle OR " +
            "b.prenom LIKE :motcle OR " +
            "b.code LIKE :motcle OR " +
            "b.telephone LIKE :motcle) " +
            "AND (:type IS NULL OR :type = '' OR b.typeBeneficiaire.libelle LIKE :type) " +
            "AND (:commune IS NULL OR :commune = '' OR b.commune LIKE :commune) " +
            "AND (:region IS NULL OR b.regionId = :region) " +
            "AND (:departement IS NULL OR b.departementId = :departement) " +
            "AND (:datedebut IS NULL OR c.dateDebut = :datedebut) " +
            "AND (:dateFin IS NULL OR c.dateFin = :dateFin) " +
            "AND (UPPER(b.etat) NOT LIKE '%BLOQUER%' OR b.etat IS NULL) and :structureId is not null and b.code like 'CSU/%'")
    Page<BeneficiaireCotisationAjourDto> findAllBeneficiaireAjourMultiCritereRegion(
            @Param("structureId") Long structureId,
            @Param("today") LocalDate today,
            @Param("motcle") String motcle,
            @Param("type") String type,
            @Param("commune") String commune,
            @Param("region") Long region,
            @Param("departement") Long departement,
            @Param("datedebut") LocalDate datedebut,
            @Param("dateFin") LocalDate dateFin, Pageable pageable);

    @Query("SELECT DISTINCT b " +
            "FROM Beneficiaire b " +
            "WHERE (b.id not in " +
            "(SELECT c.beneficiaire.id from Cotisation c where c.structureId = ?1)) " +
            "and b.structureId = ?1 AND (upper(b.statut) ='VALIDE' or b.statut  is null) and (upper(b.etat) not like '%BLOQUER%' or b.etat is null)")
    public Page<Beneficiaire> findAllBeneficiaireNonAjour(Long structureId, Pageable pageable);

    @Query(value = "SELECT COUNT(DISTINCT b.id) FROM Beneficiaire b " +
            "WHERE b.structureId = ?1 " +
            "AND (b.dateFinc IS NULL OR b.dateDebutc IS NULL) " +
            "AND (?2 IS NULL OR ?3 IS NULL OR b.dateInsert BETWEEN ?2 AND ?3) " +
            "AND (UPPER(b.statut) = 'VALIDE' OR b.statut IS NULL) " +
            "AND (UPPER(b.etat) NOT LIKE '%BLOQUER%' OR b.etat IS NULL)")
    public Long nbBeneficiaireNonAjourFiltre(Long structureId, Instant dateDebut, Instant dateFin);

    @Query("SELECT DISTINCT b FROM Beneficiaire b " +
            "WHERE (b.id not in " +
            "(SELECT c.beneficiaire.id from Cotisation c where c.structureId = ?1)) " +
            "and b.structureId = ?1 and upper(b.typeBeneficiaire.libelle) like %?2% " +
            "AND (upper(b.statut) ='VALIDE' or b.statut  is null) and (upper(b.etat) not like '%BLOQUER%' or b.etat is null)")
    public Page<Beneficiaire> searchBeneficiaireNonAjourByType(Long structureId, String type, Pageable pageable);

    @Query("SELECT DISTINCT b FROM Beneficiaire b " +
            "WHERE (upper(b.statut) ='VALIDE' or b.statut  is null) AND (b.id not in " +
            "(SELECT c.beneficiaire.id from Cotisation c where c.structureId = ?1)) " +
            "and b.structureId = ?1 and ( b.numeroPiece like %?2% or b.nom like %?2% or b.prenom " +
            "like %?2% or b.code like %?2% or b.telephone like %?2%) and (upper(b.etat) not like '%BLOQUER%' or b.etat is null)")
    public Page<Beneficiaire> searchBeneficiaireNonAjourByMotCle(Long structureId, String motCle, Pageable pageable);

    @Query("SELECT DISTINCT b FROM Beneficiaire b " +
            "WHERE (upper(b.statut) ='VALIDE' or b.statut  is null) AND  (b.id not in " +
            "(SELECT c.beneficiaire.id from Cotisation c where c.structureId = ?1)) " +
            "and b.structureId = ?1 and upper(b.commune) like %?2% and (upper(b.etat) not like '%BLOQUER%' or b.etat is null)")
    public Page<Beneficiaire> searchBeneficiaireNonAjourByCommune(Long structureId, String commune, Pageable pageable);

    @Query("SELECT DISTINCT b FROM Beneficiaire b " +
            "WHERE (upper(b.statut) ='VALIDE' or b.statut  is null) AND  (b.id not in " +
            "(SELECT c.beneficiaire.id from Cotisation c where c.structureId = ?1)) " +
            "AND (( ?2 = ''  or b.numeroPiece like ?2 or b.nom like ?2 or b.prenom like ?2 or b.code like ?2 or b.telephone like ?2)\n"
            +
            "and ( ?3 = null or ?3 = '' or b.typeBeneficiaire.libelle like ?3 )\n" +
            "and ( ?4 = null or ?4 = '' or b.commune like ?4 ) ) and (upper(b.etat) not like '%BLOQUER%' or b.etat is null)\n")
    public Page<Beneficiaire> searchBeneficiaireNonAjourMultiCritere(Long structureId, String motcle, String type,
            String commune, Pageable pageable);

    @Query("SELECT DISTINCT b FROM Beneficiaire b " +
            "WHERE (upper(b.statut) ='VALIDE' or b.statut  is null) AND  (b.id not in " +
            "(SELECT c.beneficiaire.id from Cotisation c where c.beneficiaire.code like 'CSU/%')) " +
            "AND ((?2 is null or ?2 = ''  or b.numeroPiece like ?2 or b.nom like ?2 or b.prenom like ?2 or b.code like ?2 or b.telephone like ?2)\n"
            +
            "and ( ?3 = null or ?3 = '' or b.typeBeneficiaire.libelle like ?3 )\n" +
            "and ( ?4 = null or ?4 = '' or b.commune like ?4 ) ) AND (?5 IS NULL OR b.regionId = ?5) " +
            "AND (?6 IS NULL OR b.departementId = ?6) and ?1 is not null and b.code like 'CSU/%' and (upper(b.etat) not like '%BLOQUER%' or b.etat is null)\n")
    public Page<Beneficiaire> searchBeneficiaireNonAjourMultiCritereRegion(Long structureId, String motcle, String type,
            String commune, Long region, Long departement, Pageable pageable);

    // @Query(
    // "SELECT new
    // sn.cmu.udam.service.dto.InfosBeneficiairesCotisationDTO(beneficiaire.id,beneficiaire.code,adhesion.typeBeneficiaire.id,adhesion.typeBeneficiaire.libelle,adhesion.structureId,cotisation.dateDebut,cotisation.dateFin,convention.structureAssureurId,convention.id,convention.denomination,convention.dateFinPeriode)
    // FROM Beneficiaire beneficiaire JOIN Cotisation as cotisation on
    // (beneficiaire.cotisation = cotisation.id and cotisation.dateFin >=
    // current_date()) JOIN Adhesion as adhesion ON (adhesion.structureId =
    // cotisation.structureId and adhesion.cotisation = cotisation.id) JOIN
    // Convention as convention on (convention.structurePrestataireId = ?1 and
    // convention.structureAssureurId = adhesion.structureId) where beneficiaire.id
    // = ?2 GROUP BY adhesion.structureId ORDER BY cotisation.dateFin DESC"
    // )
    @Query("SELECT new sn.cmu.udam.service.dto.InfosBeneficiairesCotisationDTO(" +
            "beneficiaire.id, beneficiaire.code, adhesion.typeBeneficiaire.id, adhesion.typeBeneficiaire.libelle, " +
            "adhesion.structureId, cotisation.dateDebut, cotisation.dateFin, convention.structureAssureurId, " +
            "convention.id, convention.denomination, convention.dateFinPeriode) " +
            "FROM Beneficiaire as beneficiaire " +
            "JOIN Cotisation as cotisation ON (cotisation.beneficiaire.id = beneficiaire.id AND cotisation.dateFin >= current_date()) "
            +
            "JOIN Adhesion as adhesion ON (adhesion.structureId = cotisation.structureId AND cotisation.adhesion.id = adhesion.id) "
            +
            "JOIN Convention as convention ON (convention.structurePrestataireId = ?1 and convention.structureAssureurId = adhesion.structureId) "
            +
            "WHERE beneficiaire.id = ?2  " +
            "GROUP BY adhesion.structureId " +
            "ORDER BY cotisation.dateFin DESC")
    public List<InfosBeneficiairesCotisationDTO> findInfosBeneficiaireWithAdhesionCotisation(Long structureId,
            Long beneficiaireId);

    @Query("SELECT new sn.cmu.udam.service.dto.InfosPayeBeneficiaireDTO(adhesion.estPaye,cotisation.estPaye)" +
            " FROM Beneficiaire beneficiaire JOIN Convention as convention on" +
            " ( convention.structureAssureurId = beneficiaire.structureId  and convention.structureAssureurId = ?2 " +
            "and convention.structurePrestataireId = ?3)  JOIN Cotisation as cotisation on" +
            " ( cotisation.beneficiaire = beneficiaire.id) JOIN Adhesion as adhesion on " +
            "(adhesion.id = cotisation.adhesion) where  ((beneficiaire.code = ?1 or beneficiaire.numeroPiece = ?1) " +
            "and (convention.etat = 1 )) and (upper(beneficiaire.etat) not like '%BLOQUER%' or beneficiaire.etat is null)GROUP BY beneficiaire.id")
    public InfosPayeBeneficiaireDTO findEtatPayeBeneficiaire(String codeAssure, Long assureurId, Long prestataireId);

    @Query("SELECT b FROM Beneficiaire b  where  b.code like %?1% and b.nom like %?2%  and (upper(b.etat) not like '%BLOQUER%' or b.etat is null) order by b.id desc")
    public List<Beneficiaire> findBeneficiaireByCodeAndNom(String code, String nom);

    // ---------------------------------- Début méthodes pour la facturation de
    // l'UDAM au niveau de SITFAC
    // ----------------------------------------------------- //

    // ..................................Liste des beneficiaires A
    // jour................................................
    /*
     * @Query("SELECT ben FROM Beneficiaire ben WHERE ben.structureId=?1  AND (ben.numeroPiece like %?2% or ben.nom like %?2% or ben.prenom like %?2% or ben.code like %?2% or ben.telephone like %?2%) AND (ben.cotisation.dateFin >?3)"
     * )
     * public Page<Beneficiaire> searchBeneficiaireAjour(Long structureId, String
     * motCle, LocalDate dateJour, Pageable pageable);
     *
     * //------------------------------------Liste des beneficiaires Non A jour
     *
     * @Query("SELECT ben FROM Beneficiaire ben WHERE ben.structureId=?1  AND (ben.numeroPiece like %?2% or ben.nom like %?2% or ben.prenom like %?2% or ben.code like %?2% or ben.telephone like %?2%) AND (ben.cotisation.dateFin=null or ben.cotisation.dateFin <?3)"
     * )
     * public Page<Beneficiaire> searchBeneficiaireNonAjour(Long structureId, String
     * motCle, LocalDate dateJour, Pageable pageable);
     */

    // verification de l'unicité du code avant creation
    @Query("SELECT b FROM Beneficiaire b  WHERE  b.code=:code and (upper(b.etat) not like '%BLOQUER%' or b.etat is null)")
    public List<Beneficiaire> verifUniciteCodeAvantCreation(@Param("code") String code);

    // Lister le nombre d'adherent
    @Query("SELECT b FROM Beneficiaire b  WHERE b.structureId=?1 and  b.adherent=true and (upper(b.etat) not like '%BLOQUER%' or b.etat is null or upper(b.etat) = 'ACTIVE' or upper(b.etat) = 'VALIDE')")
    public List<Beneficiaire> listNbreAdherent(@Param("structureId") Long structureId);

    // Lister le nombre de beneficiaires dans toute la structure
    @Query("SELECT b FROM Beneficiaire b  WHERE b.structureId=?1 and ( b.adherent=true or b.adherent=false) and (upper(b.etat) not like '%BLOQUER%' or b.etat is null)")
    public List<Beneficiaire> listPopulation(@Param("structureId") Long structureId);

    @Query("SELECT b FROM Beneficiaire b  WHERE b.structureId=?1 and (upper(b.etat) not like '%BLOQUER%' or b.etat is null) and ( b.adherent=true or b.adherent=false)  and (upper(b.statut) ='VALIDE' or b.statut  is null)")
    public Page<Beneficiaire> listBenefByStructure(@Param("structureId") Long structureId, Pageable pageable);

    @Query("SELECT b FROM Beneficiaire b  WHERE b.adhesion.codeRegion like 'CSU' and b.code like '%CSU/%' and (upper(b.etat) not like '%BLOQUER%' or b.etat is null) and ( b.adherent=true or b.adherent=false)  and (upper(b.statut) ='VALIDE' or b.statut  is null)")
    public Page<Beneficiaire> getBeneficiaireByRegion(@Param("regionId") Long regionId, Pageable pageable);

    // Obtenir l'adherent selectionné
    @Query("SELECT b FROM Beneficiaire b  WHERE b.structureId=?1 and  b.titulaire.id=?2 and b.adherent=true and (upper(b.etat) not like '%BLOQUER%' or b.etat is null)")
    public List<Beneficiaire> listNbreAdherentSelect(Long structureId, Long titulaireId);

    @Query("SELECT  b FROM Beneficiaire b  WHERE b.structureId=?1 and  b.titulaire.id=?2 and b.adherent=true and (upper(b.etat) not like '%BLOQUER%' or b.etat is null)")
    public List<Beneficiaire> getAdherentByIdTitulaire(Long structureId, Long titulaireId);

    // Obtenir la taille des beneficiaires de meme adherent
    @Query("SELECT b FROM Beneficiaire b  WHERE b.structureId=?1 and  b.titulaire.id=?2 and (b.adherent=true or b.adherent=false) and ((upper(b.etat) not like '%BLOQUER%' or b.etat is null))")
    public List<Beneficiaire> listNbreBenefdeMAdherent(@Param("structureId") Long structureId,
            @Param("titulaireId") Long titulaireId);

    // Obtenir l' adherent par titulaire bénéficiaire
    @Query("SELECT b FROM Beneficiaire b  WHERE b.structureId=?1 and  b.titulaire.id=?2 and b.adherent=true and (upper(b.etat) not like '%BLOQUER%' or b.etat is null)")
    public Optional<Beneficiaire> getAdherentByBenef(@Param("structureId") Long structureId,
            @Param("titulaireId") Long titulaireId);

    @Query("SELECT b FROM Beneficiaire b  WHERE b.structureId=?1 and  b.adhesion.id=?2 and b.adherent=true and (upper(b.etat) not like '%BLOQUER%' or b.etat is null)")
    public Optional<Beneficiaire> getAdherentByAdhesion(@Param("structureId") Long structureId,
            @Param("adhesionId") Long adhesionId);

    // Obtenir la liste des beneficiaires et adherents d'un groupe
    @Query("SELECT b FROM Beneficiaire b  WHERE b.structureId=?1 and b.adhesion.id=?2 and (upper(b.etat) not like '%BLOQUER%' or b.etat is null)")
    public List<Beneficiaire> listNbreBenefAdhesion(@Param("structureId") Long structureId,
            @Param("adhesionId") Long adhesionId);

    // compter le nombre de beneficiaires à jour dans le tableau de bord
    @Query(value = "SELECT DISTINCT new sn.cmu.udam.service.dto.BeneficiaireCotisationAjourDto(b.id,b.code,b.prenom,b.nom,b.dateNaissance,b.lieuNaissance,b.adresse,b.telephone,b.numeroPiece,b.typePiece,b.adherent,b.sexe,b.typeBeneficiaire.libelle,b.etat,c.id,c.dateDebut,c.dateFin, b.commune,b.adhesion.dateAdhesion, b.typeBeneficiaire.montantCotisation) FROM Beneficiaire b INNER JOIN Cotisation c ON c.beneficiaire.id = b.id WHERE c.structureId=b.structureId and (upper(b.etat) not like '%BLOQUER%' or b.etat is null) AND c.structureId=?1 and c.dateDebut<= ?2 and c.dateFin>= ?2")
    public List<BeneficiaireCotisationAjourDto> countBeneficiaireAjour(Long structureId, LocalDate today);

    // compter le nombre de beneficiaires non à jour dans le tableau de bord
    // @Query("SELECT ben FROM Beneficiaire ben WHERE (ben.structureId=?1 AND
    // ben.dateFinc < ?2) or ben.dateFinc = null")
    @Query("SELECT ben FROM Beneficiaire ben WHERE  (upper(ben.etat) not like '%BLOQUER%' or ben.etat is null)   AND (upper(ben.statut) =  'VALIDE' or ben.statut  is null) and ((ben.structureId=?1 AND ben.dateFinc < ?2) OR (ben.structureId=?1 AND ben.dateFinc = null) OR (ben.structureId=?1 AND ben.dateDebutc = null) ) ")
    public List<Beneficiaire> countBeneficiaireNonAjour(Long structureId, LocalDate today);

    @Query("SELECT ben FROM Beneficiaire ben  INNER JOIN Cotisation c WHERE (ben.structureId=?1 AND ben.id=c.beneficiaire.id AND ben.adhesion.id=?2 AND c.adhesion.id=?2 AND ben.etat='active') ")
    public List<Beneficiaire> benAjourActif(Long structureId, Long adhesionId);

    // Recuperer bénéf par etat
    @Query("SELECT ben FROM Beneficiaire ben INNER JOIN Adhesion adh ON ben.adhesion.id = adh.id WHERE ben.etat = ?1 AND ben.structureId = ?2 and (upper(ben.etat) not like '%BLOQUER%' or ben.etat is null)")
    public List<Beneficiaire> findBeneficiaireByEtat(String etat, Long structureId, Pageable pageable);

    @Query("SELECT count(*) FROM Beneficiaire ben WHERE (ben.structureId=?1 AND ben.statut='SAISI' AND ben.prenom IS NOT null) and (upper(ben.etat) not like '%BLOQUER%' or ben.etat is null)")
    public Long countBeneficiaireEnAttente(Long structureId);

    @Query("SELECT ben FROM Beneficiaire ben WHERE (ben.structureId=?1 AND ben.statut='SAISI' AND ben.prenom IS NOT null) and (upper(ben.etat) not like '%BLOQUER%' or ben.etat is null)")
    public Page<Beneficiaire> listBeneficiaireEnAttente(Long structureId, Pageable pageable);

    @Query("SELECT ben FROM Beneficiaire ben WHERE (ben.structureId=?1 AND ben.statut='SAISI' AND ben.prenom IS NOT null) and ben.typeBeneficiaire.libelle like %?2% and (upper(ben.etat) not like '%BLOQUER%' or ben.etat is null)")
    public Page<Beneficiaire> listBeneficiaireEnAttenteBytype(Long structureId, String type, Pageable pageable);

    @Query("SELECT ben FROM Beneficiaire ben WHERE (ben.structureId=?1 AND ben.statut='SAISI' AND ben.prenom IS NOT null) and ben.commune like %?2% and (upper(ben.etat) not like '%BLOQUER%' or ben.etat is null)")
    public Page<Beneficiaire> listBeneficiaireEnAttenteByCommune(Long structureId, String commune, Pageable pageable);

    @Query("SELECT ben FROM Beneficiaire ben WHERE  (upper(ben.etat) not like '%BLOQUER%' or ben.etat is null) and (ben.structureId=?1 AND ben.statut='SAISI' AND ben.prenom IS NOT null ) and ( ben.numeroPiece like %?2% or ben.nom like %?2% or ben.prenom like %?2% or ben.code like %?2% or ben.telephone like %?2%)")
    public Page<Beneficiaire> listBeneficiaireEnAttenteByMotCle(Long structureId, String motCle, Pageable pageable);

    @Query("SELECT b FROM Beneficiaire b WHERE (b.structureId=?1 AND b.statut='SAISI' AND b.prenom IS NOT null)" +
            "AND (( ?2 = ''  or b.numeroPiece like ?2 or b.nom like ?2 or b.prenom like ?2 or b.code like ?2 or b.telephone like ?2)\n"
            +
            "and ( ?3 = null or ?3 = '' or b.typeBeneficiaire.libelle like ?3 )\n" +
            "and ( ?4 = null or ?4 = '' or b.commune like ?4 ) ) and (upper(b.etat) not like '%BLOQUER%' or b.etat is null)\n")
    public Page<Beneficiaire> listBeneficiaireEnAttenteByMulticritere(Long structureId, String motCle, String type,
            String commune, Pageable pageable);

    @Query("SELECT b FROM Beneficiaire b WHERE ( b.statut='SAISI' AND b.prenom IS NOT null)" +
            "AND (( ?2 = ''  or b.numeroPiece like ?2 or b.nom like ?2 or b.prenom like ?2 or b.code like ?2 or b.telephone like ?2)\n"
            +
            "and ( ?3 = null or ?3 = '' or b.typeBeneficiaire.libelle like ?3 )\n" +
            "and ( ?4 = null or ?4 = '' or b.commune like ?4  )) and (upper(b.etat) not like '%BLOQUER%' or b.etat is null) AND (?5 IS NULL OR b.regionId = ?5) "
            +
            "AND (?6 IS NULL OR b.departementId = ?6) and ?1 is not null and b.code like 'CSU/%' and (upper(b.etat) not like '%BLOQUER%' or b.etat is null)\n")
    public Page<Beneficiaire> listBeneficiaireEnAttenteByMulticritereRegion(Long structureId, String motCle,
            String type, String commune, Long region, Long departement, Pageable pageable);

    @Query("SELECT count(*) FROM Beneficiaire ben WHERE (ben.structureId=?1 AND ben.statut='REJETE' AND ben.prenom IS NOT null) and (upper(ben.etat) not like '%BLOQUER%' or ben.etat is null)")
    public Long countBeneficiaireRejete(Long structureId);

    @Query("SELECT ben FROM Beneficiaire ben WHERE (ben.structureId=?1 AND ben.statut='REJETE' AND ben.prenom IS NOT null) and (upper(ben.etat) not like '%BLOQUER%' or ben.etat is null)")
    public Page<Beneficiaire> listBeneficiaireRejete(Long structureId, Pageable pageable);

    @Query("SELECT ben FROM Beneficiaire ben WHERE (ben.structureId=?1 AND ben.statut='REJETE' AND ben.prenom IS NOT null) and ben.typeBeneficiaire.libelle like %?2% and (upper(ben.etat) not like '%BLOQUER%' or ben.etat is null)")
    public Page<Beneficiaire> listBeneficiaireRejeteBytype(Long structureId, String type, Pageable pageable);

    @Query("SELECT ben FROM Beneficiaire ben WHERE (ben.structureId=?1 AND ben.statut='REJETE' AND ben.prenom IS NOT null) and ben.commune like %?2% and (upper(ben.etat) not like '%BLOQUER%' or ben.etat is null)")
    public Page<Beneficiaire> listBeneficiaireRejeteByCommune(Long structureId, String commune, Pageable pageable);

    @Query("SELECT ben FROM Beneficiaire ben WHERE (ben.structureId=?1 AND ben.statut='REJETE' AND ben.prenom IS NOT null ) and (upper(ben.etat) not like '%BLOQUER%' or ben.etat is null) and ( ben.numeroPiece like %?2% or ben.nom like %?2% or ben.prenom like %?2% or ben.code like %?2% or ben.telephone like %?2%)")
    public Page<Beneficiaire> listBeneficiaireRejeteByMotCle(Long structureId, String motCle, Pageable pageable);

    @Query("SELECT b FROM Beneficiaire b WHERE (b.structureId=?1 AND b.statut='REJETE' AND b.prenom IS NOT null)" +
            "AND (( ?2 = ''  or b.numeroPiece like %?2% or b.nom like %?2% or b.prenom like %?2% or b.code like %?2% or b.telephone like %?2%)\n"
            +
            "and ( ?3 = null or ?3 = '' or b.typeBeneficiaire.libelle like %?3% )\n" +
            "and ( ?4 = null or ?4 = '' or b.commune like %?4% ) ) and (upper(b.etat) not like '%BLOQUER%' or b.etat is null)\n")
    public Page<Beneficiaire> listBeneficiaireRejeteByMulticritere(Long structureId, String motCle, String type,
            String commune, Pageable pageable);

    @Query("SELECT count(*) FROM Beneficiaire ben WHERE (ben.structureId=?1 AND ben.dateFinc < ?2) and (upper(ben.etat) not like '%BLOQUER%' or ben.etat is null)")
    public Long countBeneficiaireAEcheance(Long structureId, LocalDate today);

    @Query("SELECT ben FROM Beneficiaire ben WHERE (ben.structureId=?1 AND ben.dateFinc < ?2) and (upper(ben.statut) ='VALIDE' or ben.statut  is null) and (upper(ben.etat) not like '%BLOQUER%' or ben.etat is null)")
    public Page<Beneficiaire> listBeneficiaireAEcheance(Long structureId, LocalDate today, Pageable pageable);

    @Query("SELECT ben FROM Beneficiaire ben WHERE (ben.structureId=?1 AND ben.dateFinc < ?2) and ben.typeBeneficiaire.libelle like %?3% and (upper(ben.statut) ='VALIDE' or ben.statut  is null) and (upper(ben.etat) not like '%BLOQUER%' or ben.etat is null)")
    public Page<Beneficiaire> listBeneficiaireAEcheanceBytype(Long structureId, LocalDate today, String type,
            Pageable pageable);

    @Query("SELECT ben FROM Beneficiaire ben WHERE (ben.structureId=?1 AND ben.dateFinc < ?2) and ben.commune like %?3% and (upper(ben.statut) ='VALIDE' or ben.statut  is null) and (upper(ben.etat) not like '%BLOQUER%' or ben.etat is null)")
    public Page<Beneficiaire> listBeneficiaireAEcheanceByCommune(Long structureId, LocalDate today, String commune,
            Pageable pageable);

    @Query("SELECT ben FROM Beneficiaire ben WHERE (ben.structureId=?1 AND ben.dateFinc < ?2) and (upper(ben.statut) ='VALIDE' or ben.statut  is null) and ( ben.numeroPiece like %?3% or ben.nom like %?3% or ben.prenom like %?3% or ben.code like %?3% or ben.telephone like %?3%) and (upper(ben.etat) not like '%BLOQUER%' or ben.etat is null)")
    public Page<Beneficiaire> listBeneficiaireAEcheanceByMotCle(Long structureId, LocalDate today, String motCle,
            Pageable pageable);

    @Query("SELECT b FROM Beneficiaire b WHERE (b.structureId=?1 AND b.dateFinc < ?2) and  (upper(b.statut) ='VALIDE' or b.statut  is null)"
            +
            "AND (( ?3 = ''  or b.numeroPiece like ?3 or b.nom like ?3 or b.prenom like ?3 or b.code like ?3 or b.telephone like ?3)\n"
            +
            "and ( ?4 = null or ?4 = '' or b.typeBeneficiaire.libelle like ?4 )\n" +
            "and ( ?5 = null or ?5 = '' or b.commune like ?5  )) and (upper(b.etat) not like '%BLOQUER%' or b.etat is null)\n")
    public Page<Beneficiaire> listBeneficiaireAEcheanceByMulticritere(Long structureId, LocalDate today, String motCle,
            String type, String commune, Pageable pageable);

    @Query("SELECT b FROM Beneficiaire b WHERE (b.dateFinc < ?2) and  (upper(b.statut) ='VALIDE' or b.statut  is null)"
            +
            "AND (( ?3 = ''  or b.numeroPiece like %?3% or b.nom like %?3% or b.prenom like %?3% or b.code like %?3% or b.telephone like %?3%)\n"
            +
            "and ( ?4 = null or ?4 = '' or b.typeBeneficiaire.libelle like %?4% )\n" +
            "and ( ?5 = null or ?5 = '' or b.commune like %?5%  )) and (upper(b.etat) not like '%BLOQUER%' or b.etat is null) AND (?6 IS NULL OR b.regionId = ?6) "
            +
            "AND (?7 IS NULL OR b.departementId = ?7) and ?1 is not null and b.code like 'CSU/%' and (upper(b.etat) not like '%BLOQUER%' or b.etat is null)\n")
    public Page<Beneficiaire> listBeneficiaireAEcheanceByMulticritereRegion(Long structureId, LocalDate today,
            String motCle, String type, String commune, Long region, Long departement, Pageable pageable);

    @Query("SELECT ben FROM Beneficiaire ben WHERE ben.structureId=?1  AND (ben.numeroPiece like %?2% or ben.nom like %?2% or ben.prenom like %?2% or ben.code like %?2% or ben.telephone like %?2%) "
            +
            "and (upper(ben.statut) ='VALIDE' or ben.statut is null) and (upper(ben.etat) not like '%BLOQUER%' or ben.etat is null)")
    public Page<Beneficiaire> searchBeneficiaireAll(Long structureId, String motCle, Pageable pageable);

    @Query("SELECT new sn.cmu.udam.service.dto.BeneficiaireAllExportDTO(" +
            "b.code , b.nom , b.prenom,t.libelle, b.numRNU, b.sexe , b.dateNaissance, " +
            "b.lieuNaissance , b.typePiece , b.numeroPiece  ,a.dateAdhesion , " +
            "b.telephone,b.adherent, b.etat, b.commune)\n" +
            "FROM Beneficiaire b\n" +
            "INNER JOIN TypeBeneficiaire t\n" +
            "ON t.id = b.typeBeneficiaire.id\n" +
            " INNER JOIN Adhesion  a\n" +
            "ON b.adhesion.id = a.id\n" +
            "WHERE b.structureId = ?1 and (upper(b.statut) ='VALIDE' or b.statut  is null)\n" +
            "AND (b.numeroPiece like %?2% or b.nom like %?2% or " +
            "b.prenom like %?2% or b.code like %?2% or b.telephone like %?2% ) and (upper(b.etat) not like '%BLOQUER%' or b.etat is null)")
    public List<BeneficiaireAllExportDTO> searchBeneficiaireAllInList(Long structureId, String motCle);

    @Query("SELECT ben FROM Beneficiaire ben WHERE ben.structureId=?1  AND ben.typeBeneficiaire.libelle " +
            "like %?2% AND (upper(ben.statut) ='VALIDE' or ben.statut  is null) and (upper(ben.etat) not like '%BLOQUER%' or ben.etat is null)")
    public Page<Beneficiaire> searchBeneficiaireAllByTypeBenef(Long structureId, String typeBenf, Pageable pageable);

    @Query("SELECT ben FROM Beneficiaire ben WHERE ben.structureId=?1  AND ben.commune like %?2% " +
            "AND (upper(ben.statut) ='VALIDE' or ben.statut is null) and (upper(ben.etat) not like '%BLOQUER%' or ben.etat is null)")
    public Page<Beneficiaire> searchBeneficiaireAllByCommune(Long structureId, String commune, Pageable pageable);

    // First method (simple search without region/departement)
    @Query("SELECT ben FROM Beneficiaire ben WHERE ben.structureId = :structureId " +
            "AND (:motCle IS NULL OR :motCle = '' OR " +
            "     ben.numeroPiece LIKE %:motCle% OR " +
            "     ben.nom LIKE %:motCle% OR " +
            "     ben.prenom LIKE %:motCle% OR " +
            "     ben.code LIKE %:motCle% OR " +
            "     ben.telephone LIKE %:motCle%) " +
            "AND (:type IS NULL OR :type = '' OR ben.typeBeneficiaire.libelle LIKE %:type%) " +
            "AND (:commune IS NULL OR :commune = '' OR ben.commune LIKE %:commune%) " +
            "AND (UPPER(ben.statut) = 'VALIDE' OR ben.statut IS NULL) " +
            "AND (ben.etat IS NULL OR UPPER(ben.etat) NOT LIKE '%BLOQUER%')")
    Page<Beneficiaire> searchBeneficiaireAllByMulticritere(
            @Param("structureId") Long structureId,
            @Param("motCle") String motCle,
            @Param("type") String type,
            @Param("commune") String commune,
            Pageable pageable);

    // Second method (with region/departement)
    @Query("SELECT ben FROM Beneficiaire ben WHERE " +
            " (:motCle IS NULL OR :motCle = '' OR " +
            "     ben.numeroPiece LIKE %:motCle% OR " +
            "     ben.nom LIKE %:motCle% OR " +
            "     ben.prenom LIKE %:motCle% OR " +
            "     ben.code LIKE %:motCle% OR " +
            "     ben.telephone LIKE %:motCle%) " +
            "AND (:type IS NULL OR :type = '' OR ben.typeBeneficiaire.libelle LIKE %:type%) " +
            "AND (:commune IS NULL OR :commune = '' OR ben.commune LIKE %:commune%) " +
            "AND (:region IS NULL OR ben.regionId = :region) " +
            "AND (:departement IS NULL OR ben.departementId = :departement) " +
            "AND (UPPER(ben.statut) = 'VALIDE' OR ben.statut IS NULL) " +
            "AND (ben.etat IS NULL OR UPPER(ben.etat) NOT LIKE '%BLOQUER%') and :structureId is not null and ben.code like 'CSU/%'")
    Page<Beneficiaire> searchBeneficiaireAllByMulticritereRegionAndDepartement(
            @Param("structureId") Long structureId,
            @Param("motCle") String motCle,
            @Param("type") String type,
            @Param("commune") String commune,
            @Param("region") Long region,
            @Param("departement") Long departement,
            Pageable pageable);

    @Query("SELECT  count (b.id) FROM Beneficiaire b inner join TypeBeneficiaire  " +
            "t on b.typeBeneficiaire.id = t.id WHERE b.structureId=?1 and t.categorieTBId = ?2 AND (upper(b.statut) ='VALIDE' or b.statut  is null) and (upper(b.etat) not like '%BLOQUER%' or b.etat is null)")
    public Long getNombreTypeBeneficiaire(Long structureId, Long categorieID);

    // Recuperer la liste des cartes beneficiaire pour une fammille x
    @Query("SELECT new sn.cmu.udam.service.dto.CarteBeneficiaireDTO(b.code,b.nom,b.prenom,b.adresse,b.dateNaissance,b.lieuNaissance,b.telephone,b.sexe,b.photo,b.photoContentType,b.numeroPiece,b.activitePrincipal,b.structureId, b.typeBeneficiaire,b.typePiece,b.trancheAge,b.dateDebutc,b.dateFinc) FROM Beneficiaire b where b.structureId=?1 and b.titulaire.id=?2")
    public List<CarteBeneficiaireDTO> findListeCarteBeneficiaire(Long structureId, Long titulaireId);

    @Query("SELECT  count (b.id) FROM Beneficiaire b inner join TypeBeneficiaire  t on b.typeBeneficiaire.id = t.id WHERE b.structureId=?1 and (t.categorieTBId <> ?2 and t.categorieTBId <>?3) and (upper(b.etat) not like '%BLOQUER%' or b.etat is null)  AND (upper(b.statut) ='VALIDE' or b.statut  is null)")
    public Long getNombreTypeBeneficiaireAutre(Long structureId, Long idBsf, Long idClassique);

    @Query("SELECT ben FROM Beneficiaire ben  where ben.structureId = ?1")
    public List<Beneficiaire> benSynchronisation(Long structureId);

    @Query("SELECT  pp FROM Beneficiaire pp where (pp.id IN ?1) AND (?2 is null or pp.dateNaissance BETWEEN ?3 AND ?2) GROUP BY pp.id, pp.nom, pp.prenom")
    public List<Beneficiaire> findInfosBybeneficiaireIdAndTrancheAge(List<Long> beneficiaireId, LocalDate dateDebut,
            LocalDate dateFin);

    // Retrouver les beneficiaires à jour en fonction du code

    @Query("SELECT new sn.cmu.udam.service.dto.BeneficiaireAjourDTO(benef.code,benef.nom,benef.prenom,benef.adresse,benef.dateNaissance,benef.lieuNaissance,benef.sexe,benef.typePiece,benef.numeroPiece,benef.dateDebutc,benef.dateFinc,benef.typeBeneficiaire) FROM Beneficiaire benef WHERE benef.code = ?1 and (upper(benef.etat) not like '%BLOQUER%')")
    public Optional<BeneficiaireAjourDTO> findBeneficiaireAjourByCode(String code);

    @Query("SELECT b from Beneficiaire b where b.code = ?1")
    public Optional<Beneficiaire> findIdBeneficiaireByCode(String code);

    @Query("SELECT count(benef) FROM Beneficiaire benef WHERE benef.structureId = ?1")
    public Long findTotalBeneficiaireByStructure(Long structureID);

    // retourne le nombre total de Beneficiaire annuel par structure
    @Query("SELECT count(benef) FROM Beneficiaire benef WHERE benef.structureId = ?1 AND YEAR(benef.dateInsert) = ?2 ")
    public Long findTotalBenefByStructureByAnne(Long structureID, int annee);

    @Query("SELECT count(benef) FROM Beneficiaire benef WHERE benef.structureId = ?1 AND benef.dateDebutc IS NOT null AND benef.dateFinc IS NOT null AND benef.dateFinc >= ?2 AND benef.adherent=true")
    public Long findTotalAdherentValidByStructure(Long structureID, LocalDate today);

    @Query("SELECT count(ad) FROM Beneficiaire ad WHERE ad.structureId = ?1 AND DAY(ad.dateInsert) = ?2 ")
    public Long findTotalBeneficiaireByStructureByDay(Long structureID, int jour);

    // Cotisation emise
    @Query("SELECT SUM(tb.montantCotisation)  FROM Beneficiaire ad INNER JOIN TypeBeneficiaire tb ON (tb.id=ad.typeBeneficiaire.id) WHERE ad.structureId=?1")
    public Long montantTotalCotisationEmise(Long structureId);

    // SUNU CSU
    @Query("SELECT DISTINCT ben.titulaire.id FROM Beneficiaire ben WHERE  ben.structureId= ?1 AND ben.adhesion.id= ?2")
    public List<Long> recuperationTitulaire(Long structureId, Long adhesionId);

    @Query("SELECT ben FROM Beneficiaire ben  WHERE ben.structureId=?1 AND ben.adhesion.id=?2 ")
    public List<Beneficiaire> listBeneficiaireSunu(Long structureId, Long adhesionId);

    // Optimisation beneficiaire à jour
    @Query("SELECT b FROM Beneficiaire  b WHERE  b.structureId = ?1 AND b.dateDebutc <= ?2 AND b.dateFinc >= ?2 AND  (upper(b.statut) ='VALIDE'  or b.statut  is null) and (upper(b.etat) not like '%BLOQUER%' or b.etat is null)")
    public List<Beneficiaire> listBenefAJourByInListOpt(Long structureId, LocalDate date);

    @Query("SELECT b FROM Beneficiaire  b WHERE b.structureId = ?1 AND (upper(b.statut) ='VALIDE' or b.statut  is null) and (upper(b.etat) not like '%BLOQUER%' or b.etat is null)")
    public List<Beneficiaire> listBenefByStructureInListOpt(Long structureId);

    @Query("SELECT b FROM Beneficiaire  b WHERE b.structureId = ?1  AND b.dateDebutc <= ?2  AND b.dateFinc >= ?2 AND upper(b.typeBeneficiaire.libelle) like %?3% AND (upper(b.statut) ='VALIDE' or b.statut  is null) and (upper(b.etat) not like '%BLOQUER%' or b.etat is null)")
    public List<Beneficiaire> findAllBeneficiaireAjourByTypeInList(Long structureId, LocalDate today, String Type);

    @Query("SELECT b FROM Beneficiaire  b WHERE b.structureId = ?1  AND b.dateDebutc <= ?2  AND b.dateFinc >= ?2 AND (b.numeroPiece like %?3% or b.nom like %?3% or b.prenom like %?3% or b.code like %?3% or b.telephone like %?3% AND (upper(b.statut) ='VALIDE' or b.statut  is null) and (upper(b.etat) not like '%BLOQUER%' or b.etat is null))")
    public List<Beneficiaire> findAllBeneficiaireAjourByMotCleInList(Long structureId, LocalDate today, String motCle);

    @Query("SELECT b FROM Beneficiaire  b WHERE b.structureId = ?1  AND b.dateDebutc <= ?2  AND b.dateFinc >= ?2 AND upper(b.commune) like %?3% AND (upper(b.statut) ='VALIDE' or b.statut  is null) and (upper(b.etat) not like '%BLOQUER%' or b.etat is null)")
    public List<Beneficiaire> findAllBeneficiaireAjourByCommuneInList(Long structureId, LocalDate today,
            String commune);

    @Query("SELECT b FROM Beneficiaire  b WHERE b.structureId = ?1  AND b.dateDebutc <= ?2  AND b.dateFinc >= ?2 AND b.dateDebutc = ?3 AND (upper(b.statut) ='VALIDE' or b.statut  is null) and (upper(b.etat) not like '%BLOQUER%' or b.etat is null)")
    public List<Beneficiaire> findAllBeneficiaireAjourByDateDebutInList(Long structureId, LocalDate today,
            LocalDate dateDebut);

    @Query("SELECT b FROM Beneficiaire  b WHERE b.structureId = ?1  AND b.dateDebutc <= ?2  AND b.dateFinc >= ?2 AND b.dateFinc  = ?3 AND (upper(b.statut) ='VALIDE' or b.statut  is null) and (upper(b.etat) not like '%BLOQUER%' or b.etat is null)")
    public List<Beneficiaire> findAllBeneficiaireAjourByDateFinInList(Long structureId, LocalDate today,
            LocalDate dateFin);

    @Query("SELECT b FROM Beneficiaire  b WHERE b.structureId = ?1  AND b.dateDebutc <= ?2  AND b.dateFinc >= ?2 AND (upper(b.statut) ='VALIDE' or b.statut is null) AND (( ?3 = ''  or b.numeroPiece like %?3% or b.nom like %?3% or b.prenom like %?3% or b.code like %?3% or b.telephone like %?3%) and ( ?4 = null or ?4 = '' or b.typeBeneficiaire.libelle like %?4% ) and ( ?5 = null or ?5 = '' or b.commune like %?5% ) and ( ?5 = null or ?5 = '' or b.commune like %?5% ) and( ?6 = null  or b.dateDebutc = ?6 ) and ( ?7 = null  or b.dateFinc = ?7 )) and (upper(b.etat) not like '%BLOQUER%' or b.etat is null)")
    public List<Beneficiaire> findAllBeneficiaireAjourMultiCritereInList(Long structureId, LocalDate today,
            String motcle, String type, String commune, LocalDate datedebut, LocalDate dateFin);

    @Query("SELECT b FROM Beneficiaire  b WHERE b.structureId = ?1 and (upper(b.statut) ='VALIDE' or b.statut  is null) and (upper(b.etat) not like '%BLOQUER%' or b.etat is null)  and  b.typeBeneficiaire.libelle like %?2% ")
    public List<Beneficiaire> searchBeneficiaireAllByTypeBenefInList(Long structureId, String typeBenf);

    @Query("SELECT b FROM Beneficiaire  b WHERE b.structureId = ?1  AND ( ?2 = '' or b.numeroPiece like %?2% or b.nom like %?2% or b.prenom like %?2% or b.code like %?2% or b.telephone like %?2%) AND ( ?3 = '' or ?3 = null or b.typeBeneficiaire.libelle like %?3%) AND (?4 = ''or ?4 = null or b.commune like %?4%  AND (upper(b.statut) ='VALIDE' or b.statut  is null)) and (upper(b.etat) not like '%BLOQUER%' or b.etat is null)")
    public List<Beneficiaire> searchBeneficiaireAllByMulticritereInList(Long structureId, String motCle, String type,
            String commune);

    @Query("SELECT b FROM Beneficiaire b WHERE b.structureId = ?1 AND (?2 = '' OR UPPER(b.numeroPiece) LIKE %?2% OR UPPER(b.nom) LIKE %?2% OR UPPER(b.prenom) LIKE %?2% OR UPPER(b.code) LIKE %?2% OR UPPER(b.telephone) LIKE %?2%) AND (?3 = '' OR UPPER(b.typeBeneficiaire.libelle) LIKE %?3%)"
            +
            " AND (?4 = '' OR UPPER(b.commune) LIKE %?4%) AND (UPPER(b.statut) = 'VALIDE' OR b.statut IS NULL) " +
            "AND (UPPER(b.etat) NOT LIKE '%BLOQUER%' OR b.etat IS NULL) AND (?5 IS NULL OR b.regionId = ?5) " +
            "AND (?6 IS NULL OR b.departementId = ?6)")
    List<Beneficiaire> searchBeneficiaireAllByMulticritereInListRegion(
            Long structureId,
            String motCleUpper,
            String typeUpper,
            String communeUpper,
            Long regionId,
            Long departementId);

    @Query("SELECT b FROM Beneficiaire  b WHERE b.structureId = ?1 AND b.commune like %?2% AND (upper(b.statut) ='VALIDE' or b.statut  is null) and (upper(b.etat) not like '%BLOQUER%' or b.etat is null)")
    public List<Beneficiaire> searchBeneficiaireAllByCommuneInList(Long structureId, String commune);

    @Query("SELECT  ben FROM Beneficiaire ben WHERE  ben.structureId= ?1 AND ben.adhesion.id= ?2")
    public List<Beneficiaire> getBeneficiairesByAdhesion(Long structureId, Long adhesionId);
    // Fin optimisation

    // Pagination
    @Query("SELECT b FROM Beneficiaire b " +
            "JOIN b.structure s " +
            "WHERE s.id = :structureId AND s.typeStructure.id = :typeStructureId")
    Page<Beneficiaire> findAllByTypeAssureur(
            @Param("structureId") Long structureId,
            @Param("typeStructureId") Long typeStructureId,
            Pageable pageable);

    // Export complet (liste)
    @Query("SELECT new sn.cmu.udam.service.dto.BeneficiaireAllExportDTO(b.code, b.nom, b.prenom) " +
            "FROM Beneficiaire b " +
            "JOIN b.structure s " +
            "WHERE s.id = :structureId AND s.typeStructure.id = :typeStructureId")
    List<BeneficiaireAllExportDTO> findAllByTypeAssureurInList(
            @Param("structureId") Long structureId,
            @Param("typeStructureId") Long typeStructureId);

    // Recherche par code pour enrichissement export
    Optional<Beneficiaire> findOneByCode(String code);

}
