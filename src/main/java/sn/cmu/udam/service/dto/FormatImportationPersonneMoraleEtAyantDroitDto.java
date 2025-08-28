package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;
import javax.persistence.Lob;
import sn.cmu.udam.domain.enumeration.Sexe;
import com.fasterxml.jackson.annotation.JsonFormat;
import javax.validation.constraints.*;


/**
 * A DTO for the {@link sn.cmu.udam.domain.Beneficiaire} entity.
 */

public class FormatImportationPersonneMoraleEtAyantDroitDto implements Serializable {

    @NotNull
    private Long id;

    private String code;

    private String codeMutuelle;

    private Boolean adherent;

    private String nom;

    private String prenom;

    private String adresse;

    private Boolean enceinte;

    private Boolean aligner;

    private String dateNaissance;

    private String lieuNaissance;

    private String telephone;

    private String email;

    private Sexe sexe;

    private Boolean etat;

    @Lob
    private byte[] photo;

    private String photoContentType;

    private String numeroPiece;

    private String activitePrincipal;

    private Long structureId;

    private Long userInsertId;

    private Long userUpdateId;

    private Instant dateInsert;

    private Instant dateUpdate;

    private String typeBeneficiaire;

    private String typePiece;

    private String trancheAge;


    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd")
    private CotisationDTO cotisation;

    private String relation;

    private AdhesionDTO adhesion;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public String getCodeMutuelle() {
        return codeMutuelle;
    }

    public void setCodeMutuelle(String codeMutuelle) {
        this.codeMutuelle = codeMutuelle;
    }

    public Boolean getAdherent() {
        return adherent;
    }

    public void setAdherent(Boolean adherent) {
        this.adherent = adherent;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public Boolean getEnceinte() {
        return enceinte;
    }

    public void setEnceinte(Boolean enceinte) {
        this.enceinte = enceinte;
    }

    public String getDateNaissance() {
        return dateNaissance;
    }

    public void setDateNaissance(String dateNaissance) {
        this.dateNaissance = dateNaissance;
    }

    public String getLieuNaissance() {
        return lieuNaissance;
    }

    public void setLieuNaissance(String lieuNaissance) {
        this.lieuNaissance = lieuNaissance;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Sexe getSexe() {
        return sexe;
    }

    public void setSexe(Sexe sexe) {
        this.sexe = sexe;
    }

    public Boolean getEtat() {
        return etat;
    }

    public void setEtat(Boolean etat) {
        this.etat = etat;
    }

    public Boolean getAligner() {
        return this.aligner;
    }

    public void setAligner(Boolean aligner) {
        this.aligner = aligner;
    }

    public byte[] getPhoto() {
        return photo;
    }

    public void setPhoto(byte[] photo) {
        this.photo = photo;
    }

    public String getPhotoContentType() {
        return photoContentType;
    }

    public void setPhotoContentType(String photoContentType) {
        this.photoContentType = photoContentType;
    }

    public String getNumeroPiece() {
        return numeroPiece;
    }

    public void setNumeroPiece(String numeroPiece) {
        this.numeroPiece = numeroPiece;
    }

    public String getActivitePrincipal() {
        return activitePrincipal;
    }

    public void setActivitePrincipal(String activitePrincipal) {
        this.activitePrincipal = activitePrincipal;
    }

    public Long getStructureId() {
        return structureId;
    }

    public void setStructureId(Long structureId) {
        this.structureId = structureId;
    }

    public Long getUserInsertId() {
        return userInsertId;
    }

    public void setUserInsertId(Long userInsertId) {
        this.userInsertId = userInsertId;
    }

    public Long getUserUpdateId() {
        return userUpdateId;
    }

    public void setUserUpdateId(Long userUpdateId) {
        this.userUpdateId = userUpdateId;
    }

    public Instant getDateInsert() {
        return dateInsert;
    }

    public void setDateInsert(Instant dateInsert) {
        this.dateInsert = dateInsert;
    }

    public Instant getDateUpdate() {
        return dateUpdate;
    }

    public void setDateUpdate(Instant dateUpdate) {
        this.dateUpdate = dateUpdate;
    }

    public String getTypeBeneficiaire() {
        return typeBeneficiaire;
    }

    public void setTypeBeneficiaire(String typeBeneficiaire) {
        this.typeBeneficiaire = typeBeneficiaire;
    }

    public String getTypePiece() {
            return typePiece;
        }

    public void setTypePiece(String typePiece) {
        this.typePiece = typePiece;
    }


    public String getTrancheAge() {
        return trancheAge;
    }

    public void setTrancheAge(String trancheAge) {
        this.trancheAge = trancheAge;
    }

    public CotisationDTO getCotisation() {
        return cotisation;
    }

    public void setCotisation(CotisationDTO cotisation) {
        this.cotisation = cotisation;
    }

    public String getRelation() {
        return relation;
    }

    public void setRelation(String relation) {
        this.relation = relation;
    }

    public AdhesionDTO getAdhesion() {
            return adhesion;
        }

    public void setAdhesion(AdhesionDTO adhesion) {
        this.adhesion = adhesion;
    }


@Override
public boolean equals(Object o) {
    if (this == o) {
        return true;
    }
    if (!(o instanceof FormatImportationPersonneMoraleEtAyantDroitDto)) {
        return false;
    }

    FormatImportationPersonneMoraleEtAyantDroitDto beneficiaireDTO = (FormatImportationPersonneMoraleEtAyantDroitDto) o;
    if (this.id == null) {
        return false;
    }
    return Objects.equals(this.id, beneficiaireDTO.id);
}

@Override
public int hashCode() {
    return Objects.hash(this.id);
}


@java.lang.Override
    public java.lang.String toString() {
        return "BeneficiaireDTO{" +
            "id=" + id +
            ", code='" + code + '\'' +
            ", nom='" + nom + '\'' +
            ", prenom='" + prenom + '\'' +
            ", adresse='" + adresse + '\'' +
            ", dateNaissance='" + dateNaissance + '\'' +
            ", lieuNaissance='" + lieuNaissance + '\'' +
            ", telephone='" + telephone + '\'' +
            ", email='" + email + '\'' +
            ", sexe=" + sexe +
            ", photo=" + java.util.Arrays.toString(photo) +
            ", photoContentType='" + photoContentType + '\'' +
            ", numeroPiece='" + numeroPiece + '\'' +
            ", activitePrincipal='" + activitePrincipal + '\'' +
            ", structureId=" + structureId +
            ", userInsertId=" + userInsertId +
            ", userUpdateId=" + userUpdateId +
            ", dateInsert=" + dateInsert +
            ", dateUpdate=" + dateUpdate +
            ", typeBeneficiaire=" + typeBeneficiaire +
            ", typePiece=" + typePiece +
            '}';
    }
}


