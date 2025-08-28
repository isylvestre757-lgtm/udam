package sn.cmu.udam.service.dto;

import java.time.LocalDate;
import java.util.List;

// import org.springframework.cloud.cloudfoundry.com.fasterxml.jackson.annotation.JsonFormat;
import sn.cmu.udam.domain.enumeration.Sexe;
import sn.cmu.udam.domain.enumeration.TypeFacturation;

import java.util.Date;

import java.io.Serializable;

/**
 * A DTO for the PersonnePhysique entity.
 */
public class InfosFactureIndividuelleUdamDTO implements Serializable {
    public InfosFactureIndividuelleUdamDTO() {

    }

    public InfosFactureIndividuelleUdamDTO(
            Date dateAdhesion,
            Long idAssure,
            String prenom,
            String nom,
            LocalDate dateNaissance,
            String lieuNaissance,
            String adresse,
            String telephone,
            String piece,
            String typePiece,
            String immatriculation,
            String email,
            Sexe genre,
            String activitePrincipal,
            Long typeBeneficiaireId,
            Long categorieBenefId,
            String typeBeneficiaire,
            String categorieBenef,
            Long typeStructureId,
            Long structureAffiliationId,
            Boolean estPaye) {
        this.dateAdhesion = dateAdhesion;
        this.idAssure = idAssure;
        this.prenom = prenom;
        this.nom = nom;
        this.dateNaissance = dateNaissance;
        this.lieuNaissance = lieuNaissance;
        this.adresse = adresse;
        this.telephone = telephone;
        this.piece = piece;
        this.typePiece = typePiece;
        this.immatriculation = immatriculation;
        this.email = email;
        this.genre = genre;
        this.activitePrincipal = activitePrincipal;
        this.typeBeneficiaireId = typeBeneficiaireId;
        this.categorieBenefId = categorieBenefId;
        this.typeBeneficiaire = typeBeneficiaire;
        this.categorieBenef = categorieBenef;
        this.typeStructureId = typeStructureId;
        this.structureAffiliationId = structureAffiliationId;
        this.estPaye = estPaye;
    }

    public InfosFactureIndividuelleUdamDTO(
            Date dateAdhesion,
            Integer periodeObservation,
            Long idAssure,
            String prenom,
            String nom,
            LocalDate dateNaissance,
            String lieuNaissance,
            String adresse,
            String telephone,
            String piece,
            String typePiece,
            String immatriculation,
            String email,
            Sexe genre,
            String activitePrincipal,
            Long typeBeneficiaireId,
            Long categorieBenefId,
            String categorieBenef,
            String typeBeneficiaire,
            Long typeStructureId,
            LocalDate dateDebutCotisation,
            LocalDate dateFinCotisation,
            Long structureAffiliationId,
            Long conventionId,
            String convention,
            TypeFacturation typeFacturation,
            LocalDate dateFinConvention,
            Boolean estPaye) {
        this.dateAdhesion = dateAdhesion;
        this.periodeObservation = periodeObservation;
        this.idAssure = idAssure;
        this.prenom = prenom;
        this.nom = nom;
        this.dateNaissance = dateNaissance;
        this.lieuNaissance = lieuNaissance;
        this.adresse = adresse;
        this.telephone = telephone;
        this.piece = piece;
        this.typePiece = typePiece;
        this.immatriculation = immatriculation;
        this.email = email;
        this.genre = genre;
        this.activitePrincipal = activitePrincipal;
        this.typeBeneficiaireId = typeBeneficiaireId;
        this.categorieBenefId = categorieBenefId;
        this.categorieBenef = categorieBenef;
        this.typeBeneficiaire = typeBeneficiaire;
        this.typeStructureId = typeStructureId;
        this.dateDebutCotisation = dateDebutCotisation;
        this.dateFinCotisation = dateFinCotisation;
        this.structureAffiliationId = structureAffiliationId;
        this.conventionId = conventionId;
        this.convention = convention;
        this.typeFacturation = typeFacturation;
        this.dateFinConvention = dateFinConvention;
        this.estPaye = estPaye;

    }

    public InfosFactureIndividuelleUdamDTO(
            Date dateAdhesion,
            Long idAssure,
            String prenom,
            String nom,
            LocalDate dateNaissance,
            String lieuNaissance,
            String adresse,
            String telephone,
            String piece,
            String typePiece,
            String immatriculation,
            String email,
            Sexe genre,
            String activitePrincipal,
            Long typeBeneficiaireId,
            Long categorieBenefId,
            String typeBeneficiaire,
            String categorieBenef,
            Long typeStructureId,
            LocalDate dateDebutCotisation,
            LocalDate dateFinCotisation,
            Integer periodeObservation,
            Long structureAffiliationId,
            Long conventionId,
            String convention,
            TypeFacturation typeFacturation,
            LocalDate dateFinConvention,
            Boolean estPaye) {
        this.dateAdhesion = dateAdhesion;
        this.idAssure = idAssure;
        this.prenom = prenom;
        this.nom = nom;
        this.dateNaissance = dateNaissance;
        this.lieuNaissance = lieuNaissance;
        this.adresse = adresse;
        this.telephone = telephone;
        this.piece = piece;
        this.typePiece = typePiece;
        this.immatriculation = immatriculation;
        this.email = email;
        this.genre = genre;
        this.activitePrincipal = activitePrincipal;
        this.typeBeneficiaireId = typeBeneficiaireId;
        this.categorieBenefId = categorieBenefId;
        this.typeBeneficiaire = typeBeneficiaire;
        this.categorieBenef = categorieBenef;
        this.typeStructureId = typeStructureId;
        this.dateDebutCotisation = dateDebutCotisation;
        this.dateFinCotisation = dateFinCotisation;
        this.periodeObservation = periodeObservation;
        this.structureAffiliationId = structureAffiliationId;
        this.conventionId = conventionId;
        this.convention = convention;
        this.typeFacturation = typeFacturation;
        this.dateFinConvention = dateFinConvention;
        this.estPaye = estPaye;

    }

    public InfosFactureIndividuelleUdamDTO(
            Date dateAdhesion,
            Long idAssure,
            String prenom,
            String nom,
            LocalDate dateNaissance,
            String lieuNaissance,
            String adresse,
            String telephone,
            String piece,
            String typePiece,
            String immatriculation,
            String email,
            Sexe genre,
            String activitePrincipal,
            Long typeBeneficiaireId,
            Long categorieBenefId,
            String typeBeneficiaire,
            String categorieBenef,
            Long typeStructureId,
            Long structureAffiliationId,
            Long conventionId,
            String convention,
            TypeFacturation typeFacturation,
            LocalDate dateFinConvention,
            Boolean estPaye) {
        this.dateAdhesion = dateAdhesion;
        this.idAssure = idAssure;
        this.prenom = prenom;
        this.nom = nom;
        this.dateNaissance = dateNaissance;
        this.lieuNaissance = lieuNaissance;
        this.adresse = adresse;
        this.telephone = telephone;
        this.piece = piece;
        this.typePiece = typePiece;
        this.immatriculation = immatriculation;
        this.email = email;
        this.genre = genre;
        this.activitePrincipal = activitePrincipal;
        this.typeBeneficiaireId = typeBeneficiaireId;
        this.categorieBenefId = categorieBenefId;
        this.typeBeneficiaire = typeBeneficiaire;
        this.categorieBenef = categorieBenef;
        this.typeStructureId = typeStructureId;
        this.structureAffiliationId = structureAffiliationId;
        this.conventionId = conventionId;
        this.convention = convention;
        this.typeFacturation = typeFacturation;
        this.dateFinConvention = dateFinConvention;
        this.estPaye = estPaye;

    }

    private Date dateAdhesion;

    private Integer periodeObservation;

    private Long idAssure;

    private String prenom;

    private String nom;

    /*
     * @DateTimeFormat(iso = DateTimeFormat.ISO.TIME)
     *
     * @JsonFormat(pattern = "YYYY-MM-dd HH:mm")
     */
    private LocalDate dateNaissance;

    private String lieuNaissance;

    private String adresse;

    private String telephone;

    private String piece;

    private String typePiece;

    private String immatriculation;

    private String email;

    private Sexe genre;

    private Long typeBeneficiaireId;
    private Long categorieBenefId;

    private String typeBeneficiaire;
    private String categorieBenef;

    private Long typeStructureId;

    private String regime;

    private LocalDate dateDebutCotisation;
    private LocalDate dateFinCotisation;

    private Long structureAffiliationId;

    private String structureAffiliation;

    private Long conventionId;

    private String convention;

    private TypeFacturation typeFacturation;

    private String periodeCouverture;

    // @DateTimeFormat(iso = DateTimeFormat.ISO.TIME)
    // @JsonFormat(pattern = "YYYY-MM-dd HH:mm")
    private LocalDate dateFinConvention;

    List<ForfaitDTO> forConv;

    List<UniteprestationPrestationDTO> upps;

    List<PaquetSoinUnitePrestationDTO> psup;

    private Boolean estPaye;

    private String activitePrincipal;

    public Long getIdAssure() {
        return idAssure;
    }

    public void setIdAssure(Long idAssure) {
        this.idAssure = idAssure;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public LocalDate getDateNaissance() {
        return dateNaissance;
    }

    public void setDateNaissance(LocalDate dateNaissance) {
        this.dateNaissance = dateNaissance;
    }

    public String getLieuNaissance() {
        return lieuNaissance;
    }

    public void setLieuNaissance(String lieuNaissance) {
        this.lieuNaissance = lieuNaissance;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getTelephone() {
        return telephone;
    }



    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public Long getCategorieBenefId() {
        return categorieBenefId;
    }

    public void setCategorieBenefId(Long categorieBenefId) {
        this.categorieBenefId = categorieBenefId;
    }

    public String getCategorieBenef() {
        return categorieBenef;
    }

    public void setCategorieBenef(String categorieBenef) {
        this.categorieBenef = categorieBenef;
    }

    public String getPiece() {
        return piece;
    }

    public void setPiece(String piece) {
        this.piece = piece;
    }

    public String getTypePiece() {
        return typePiece;
    }

    public void setTypePiece(String typePiece) {
        this.typePiece = typePiece;
    }

    public String getImmatriculation() {
        return immatriculation;
    }

    public void setImmatriculation(String immatriculation) {
        this.immatriculation = immatriculation;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Sexe getGenre() {
        return genre;
    }

    public void setGenre(Sexe genre) {
        this.genre = genre;
    }

    public Long getTypeBeneficiaireId() {
        return typeBeneficiaireId;
    }

    public void setTypeBeneficiaireId(Long typeBeneficiaireId) {
        this.typeBeneficiaireId = typeBeneficiaireId;
    }

    public String getTypeBeneficiaire() {
        return typeBeneficiaire;
    }

    public void setTypeBeneficiaire(String typeBeneficiaire) {
        this.typeBeneficiaire = typeBeneficiaire;
    }

    public LocalDate getDateFinCotisation() {
        return dateFinCotisation;
    }

    public void setDateFinCotisation(LocalDate dateFinCotisation) {
        this.dateFinCotisation = dateFinCotisation;
    }

    public Long getStructureAffiliationId() {
        return structureAffiliationId;
    }

    public void setStructureAffiliationId(Long structureAffiliationId) {
        this.structureAffiliationId = structureAffiliationId;
    }

    public String getStructureAffiliation() {
        return structureAffiliation;
    }

    public void setStructureAffiliation(String structureAffiliation) {
        this.structureAffiliation = structureAffiliation;
    }

    public Long getConventionId() {
        return conventionId;
    }

    public void setConventionId(Long conventionId) {
        this.conventionId = conventionId;
    }

    public String getConvention() {
        return convention;
    }

    public void setConvention(String convention) {
        this.convention = convention;
    }

    public LocalDate getDateFinConvention() {
        return dateFinConvention;
    }

    public void setDateFinConvention(LocalDate dateFinConvention) {
        this.dateFinConvention = dateFinConvention;
    }

    public List<ForfaitDTO> getForConv() {
        return forConv;
    }

    public void setForConv(List<ForfaitDTO> forConv) {
        this.forConv = forConv;
    }

    public String getRegime() {
        return regime;
    }

    public void setRegime(String regime) {
        this.regime = regime;
    }

    public LocalDate getDateDebutCotisation() {
        return dateDebutCotisation;
    }

    public void setDateDebutCotisation(LocalDate dateDebutCotisation) {
        this.dateDebutCotisation = dateDebutCotisation;
    }

    public Long getTypeStructureId() {
        return typeStructureId;
    }

    public void setTypeStructureId(Long typeStructureId) {
        this.typeStructureId = typeStructureId;
    }

    public Date getDateAdhesion() {
        return dateAdhesion;
    }

    public void setDateAdhesion(Date dateAdhesion) {
        this.dateAdhesion = dateAdhesion;
    }

    public Boolean getEtatAdhesion() {
        return estPaye;
    }

    public void setEtatAdhesion(Boolean estPaye) {
        this.estPaye = estPaye;
    }

    public Integer getPeriodeObservation() {
        return periodeObservation;
    }

    public void setPeriodeObservation(Integer periodeObservation) {
        this.periodeObservation = periodeObservation;
    }

    public String getPeriodeCouverture() {
        return periodeCouverture;
    }

    public void setPeriodeCouverture(String periodeCouverture) {
        this.periodeCouverture = periodeCouverture;
    }

    public String getActivitePrincipal() {
        return activitePrincipal;
    }

    public void setActivitePrincipal(String activitePrincipal) {
        this.activitePrincipal = activitePrincipal;
    }

    public TypeFacturation getTypeFacturation() {
        return typeFacturation;
    }

    public void setTypeFacturation(TypeFacturation typeFacturation) {
        this.typeFacturation = typeFacturation;
    }

    public Boolean getEstPaye() {
        return estPaye;
    }

    public void setEstPaye(Boolean estPaye) {
        this.estPaye = estPaye;
    }

    public List<UniteprestationPrestationDTO> getUpps() {
        return upps;
    }

    public void setUpps(List<UniteprestationPrestationDTO> upps) {
        this.upps = upps;
    }

    public List<PaquetSoinUnitePrestationDTO> getPsup() {
        return psup;
    }

    public void setPsup(List<PaquetSoinUnitePrestationDTO> psup) {
        this.psup = psup;
    }

    @Override
    public String toString() {
        return "InfosFactureIndividuelleUdamDTO [adresse=" + adresse + ", convention="
                + convention + ", conventionId=" + conventionId + ", dateAdhesion=" + dateAdhesion
                + ", dateDebutCotisation=" + dateDebutCotisation + ", dateFinConvention=" + dateFinConvention
                + ", dateFinCotisation=" + dateFinCotisation + ", dateNaissance=" + dateNaissance + ", email=" + email
                + ", genre=" + genre + ", idAssure=" + idAssure + ", immatriculation=" + immatriculation
                + ", lieuNaissance=" + lieuNaissance + ", nom=" + nom + ", piece=" + piece + ", prenom=" + prenom
                + ", periodeCouverture=" + periodeCouverture + ", periodeObservation=" + ", psup='" + psup
                + periodeObservation + ", activitePrincipal='" + activitePrincipal + ", upps='" + upps
                + ", forConventionnes =" + forConv + ", structureAffiliation=" + structureAffiliation
                + ", regime=" + regime + ", structureAffiliationId=" + structureAffiliationId
                + ", telephone=" + telephone + ", TypeFacturation=" + typeFacturation + ", estPaye=" + estPaye
                + ", typeBeneficiaire=" + typeBeneficiaire + ", typeBeneficiaireId=" + typeBeneficiaireId
                + ", typePiece=" + typePiece + ", typeStructureId=" + typeStructureId + "]";
    }

}
