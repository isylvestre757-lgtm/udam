package sn.cmu.udam.service.dto;

import java.time.LocalDate;
import java.time.Instant;
import java.util.List;

// import org.springframework.cloud.cloudfoundry.com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import sn.cmu.udam.domain.enumeration.Genre;
import sn.cmu.udam.domain.enumeration.Sexe;
import sn.cmu.udam.domain.enumeration.TypePiece;
import java.util.Date;

import java.io.Serializable;

/**
 * A DTO for the PersonnePhysique entity.
 */
public class InfosFactureIndividuelleDto implements Serializable {
    public InfosFactureIndividuelleDto() {

    }

    public InfosFactureIndividuelleDto(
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
            Long typeBeneficiaireId,
            String typeBeneficiaire,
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
        this.typeBeneficiaireId = typeBeneficiaireId;
        this.typeBeneficiaire = typeBeneficiaire;
        this.typeStructureId = typeStructureId;
        this.structureAffiliationId = structureAffiliationId;
        this.estPaye = estPaye;
    }

    public InfosFactureIndividuelleDto(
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
            Long typeBeneficiaireId,
            String typeBeneficiaire,
            Long typeStructureId,
            LocalDate dateDebutCotisation,
            LocalDate dateFinCotisation,
            Long structureAffiliationId,
            Long conventionId,
            String convention,
            LocalDate dateFinConvention) {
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
        this.typeBeneficiaireId = typeBeneficiaireId;
        this.typeBeneficiaire = typeBeneficiaire;
        this.typeStructureId = typeStructureId;
        this.dateDebutCotisation = dateDebutCotisation;
        this.dateFinCotisation = dateFinCotisation;
        this.structureAffiliationId = structureAffiliationId;
        this.conventionId = conventionId;
        this.convention = convention;
        this.dateFinConvention = dateFinConvention;
    }

    public InfosFactureIndividuelleDto(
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
            Long typeBeneficiaireId,
            String typeBeneficiaire,
            Long typeStructureId,
            LocalDate dateDebutCotisation,
            LocalDate dateFinCotisation,
            Integer periodeObservation,
            Long structureAffiliationId,
            Long conventionId,
            String convention,
            LocalDate dateFinConvention) {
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
        this.typeBeneficiaireId = typeBeneficiaireId;
        this.typeBeneficiaire = typeBeneficiaire;
        this.typeStructureId = typeStructureId;
        this.dateDebutCotisation = dateDebutCotisation;
        this.dateFinCotisation = dateFinCotisation;
        this.periodeObservation = periodeObservation;
        this.structureAffiliationId = structureAffiliationId;
        this.conventionId = conventionId;
        this.convention = convention;
        this.dateFinConvention = dateFinConvention;
    }

    public InfosFactureIndividuelleDto(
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
            Long typeBeneficiaireId,
            String typeBeneficiaire,
            Long typeStructureId,
            Long structureAffiliationId,
            Long conventionId,
            String convention,
            LocalDate dateFinConvention) {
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
        this.typeBeneficiaireId = typeBeneficiaireId;
        this.typeBeneficiaire = typeBeneficiaire;
        this.typeStructureId = typeStructureId;
        this.dateDebutCotisation = dateDebutCotisation;
        this.dateFinCotisation = dateFinCotisation;
        this.structureAffiliationId = structureAffiliationId;
        this.conventionId = conventionId;
        this.convention = convention;
        this.dateFinConvention = dateFinConvention;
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

    private String typeBeneficiaire;

    private Long typeStructureId;

    private String regime;

    private LocalDate dateDebutCotisation;
    private LocalDate dateFinCotisation;

    private Long structureAffiliationId;

    private String structureAffiliation;

    private Long conventionId;

    private String convention;

    private String periodeCouverture;

    // @DateTimeFormat(iso = DateTimeFormat.ISO.TIME)
    // @JsonFormat(pattern = "YYYY-MM-dd HH:mm")
    private LocalDate dateFinConvention;

    List<UniteprestationPrestationDTO> sops;

    //List<ServicesByTypeBeneficiaireDto> pstbsDTO;

    String modeIdentification;
    Long idEnrollement;

    private Boolean estPaye;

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

    public List<UniteprestationPrestationDTO> getSops() {
        return sops;
    }

    public void setSops(List<UniteprestationPrestationDTO> sops) {
        this.sops = sops;
    }

   /*  public List<ServicesByTypeBeneficiaireDto> getPstbsDTO() {
        return pstbsDTO;
    }

    public void setPstbsDTO(List<ServicesByTypeBeneficiaireDto> pstbsDTO) {
        this.pstbsDTO = pstbsDTO;
    } */

    public String getModeIdentification() {
        return modeIdentification;
    }

    public void setModeIdentification(String modeIdentification) {
        this.modeIdentification = modeIdentification;
    }

    public Long getIdEnrollement() {
        return idEnrollement;
    }

    public void setIdEnrollement(Long idEnrollement) {
        this.idEnrollement = idEnrollement;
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

    @Override
    public String toString() {
        return "InfosFactureIndividuelleDto [adresse=" + adresse + ", convention="
                + convention + ", conventionId=" + conventionId + ", dateAdhesion=" + dateAdhesion
                + ", dateDebutCotisation=" + dateDebutCotisation + ", dateFinConvention=" + dateFinConvention
                + ", dateFinCotisation=" + dateFinCotisation + ", dateNaissance=" + dateNaissance + ", email=" + email
                + ", genre=" + genre + ", idAssure=" + idAssure + ", idEnrollement=" + idEnrollement
                + ", immatriculation=" + immatriculation + ", lieuNaissance=" + lieuNaissance + ", modeIdentification="
                + modeIdentification + ", nom=" + nom + ", periodeCouverture=" + periodeCouverture
                + ", periodeObservation=" + periodeObservation + ", piece=" + piece + ", prenom=" + prenom
                + ",  regime=" + regime + ",  structureAffiliation="
                + structureAffiliation + ", structureAffiliationId=" + structureAffiliationId + ", telephone="
                + telephone + ", typeBeneficiaire=" + typeBeneficiaire + ", typeBeneficiaireId=" + typeBeneficiaireId
                + ", typePiece=" + typePiece + ", typeStructureId=" + typeStructureId + "]";
    }

    public Boolean getEtatAdhesion() {
        return estPaye;
    }

    public void setEtatAdhesion(Boolean estPaye) {
        this.estPaye = estPaye;
    }

}
