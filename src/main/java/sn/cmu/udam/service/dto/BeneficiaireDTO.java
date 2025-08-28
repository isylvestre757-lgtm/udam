package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Objects;
import java.util.Date;
import javax.persistence.Lob;
import sn.cmu.udam.domain.enumeration.Sexe;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * A DTO for the {@link sn.cmu.udam.domain.Beneficiaire} entity.
 */
public class BeneficiaireDTO implements Serializable {

    private Long id;

    private String code;

    private Boolean adherent;

    private String nom;

    private String prenom;

    private String adresse;

    private Boolean enceinte;

    private Boolean aligner;

    private Boolean createwhithadhesion;

    private LocalDate dateNaissance;

    private String lieuNaissance;

    private String telephone;

    private String email;

    private String autreRelation;

    private Sexe sexe;

    private String etat;

    private String statut;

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

    private LocalDate dateDebutc;

    private LocalDate dateFinc;

    private TypeBeneficiaireDTO typeBeneficiaire;

    private String typePiece;

    private String trancheAge;

    private TitulaireDTO titulaire;

    private String commune;

    private String numRNU;

    private String reference;

    private Long idOffLine;

    private Long regionId;

    private Long departementId;

    // @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd")
    // private CotisationDTO cotisation;

    private RelationDTO relation;

    private AdhesionDTO adhesion;

    private Boolean quitter;

    private Long titulaire_adherent;

    private String numeroCsu;

    public Long getTitulaire_adherent() {
        return titulaire_adherent;
    }

    public void setTitulaire_adherent(Long titulaire_adherent) {
        this.titulaire_adherent = titulaire_adherent;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getRegionId() {
        return regionId;
    }
    public void setRegionId(Long regionId) {
        this.regionId = regionId;
    }
    public Long getDepartementId() {
        return departementId;
    }
    public void setDepartementId(Long departementId) {
        this.departementId = departementId;
    }

    public String getCode() {
        return code;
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

    public String getAutreRelation() {
        return autreRelation;
    }

    public void setAutreRelation(String autreRelation) {
        this.autreRelation = autreRelation;
    }

    public Sexe getSexe() {
        return sexe;
    }

    public void setSexe(Sexe sexe) {
        this.sexe = sexe;
    }

    public String getEtat() {
        return etat;
    }

    public void setEtat(String etat) {
        this.etat = etat;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Boolean getAligner() {
        return this.aligner;
    }

    public void setAligner(Boolean aligner) {
        this.aligner = aligner;
    }

    public Boolean isCreatewhithadhesion() {
        return this.createwhithadhesion;
    }

    public Boolean getCreatewhithadhesion() {
        return this.createwhithadhesion;
    }

    public void setCreatewhithadhesion(Boolean createwhithadhesion) {
        this.createwhithadhesion = createwhithadhesion;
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

    public TypeBeneficiaireDTO getTypeBeneficiaire() {
        return typeBeneficiaire;
    }

    public void setTypeBeneficiaire(TypeBeneficiaireDTO typeBeneficiaire) {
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

    public Boolean isAdherent() {
        return this.adherent;
    }

    public Boolean isEnceinte() {
        return this.enceinte;
    }

    public Boolean isAligner() {
        return this.aligner;
    }

    public LocalDate getDateDebutc() {
        return this.dateDebutc;
    }

    public void setDateDebutc(LocalDate dateDebutc) {
        this.dateDebutc = dateDebutc;
    }

    public LocalDate getDateFinc() {
        return this.dateFinc;
    }

    public void setDateFinc(LocalDate dateFinc) {
        this.dateFinc = dateFinc;
    }


    public RelationDTO getRelation() {
        return relation;
    }

    public void setRelation(RelationDTO relation) {
        this.relation = relation;
    }

    public AdhesionDTO getAdhesion() {
        return adhesion;
    }

    public void setAdhesion(AdhesionDTO adhesion) {
        this.adhesion = adhesion;
    }

    public TitulaireDTO getTitulaire() {
        return titulaire;
    }

    public void setTitulaire(TitulaireDTO titulaire) {
        this.titulaire = titulaire;
    }

    public String getCommune() {
        return this.commune;
    }

    public void setCommune(String commune) {
        this.commune = commune;
    }

    public String getNumRNU() {
        return this.numRNU;
    }

    public void setNumRNU(String numRNU) {
        this.numRNU = numRNU;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public Long getIdOffLine() {
        return idOffLine;
    }

    public void setIdOffLine(Long idOffLine) {
        this.idOffLine = idOffLine;
    }

    public Boolean getQuitter() {
        return quitter;
    }

    public void setQuitter(Boolean quitter) {
        this.quitter = quitter;
    }

    public String getNumeroCsu() {
        return numeroCsu;
    }

    public void setNumeroCsu(String numeroCsu) {
        this.numeroCsu = numeroCsu;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof BeneficiaireDTO)) {
            return false;
        }

        BeneficiaireDTO beneficiaireDTO = (BeneficiaireDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, beneficiaireDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    @Override
    public String toString() {
        return "{" +
                " id='" + getId() + "'" +
                ", code='" + getCode() + "'" +
                ", adherent='" + isAdherent() + "'" +
                ", nom='" + getNom() + "'" +
                ", prenom='" + getPrenom() + "'" +
                ", adresse='" + getAdresse() + "'" +
                ", enceinte='" + isEnceinte() + "'" +
                ", aligner='" + isAligner() + "'" +
                ", createwhithadhesion='" + isCreatewhithadhesion() + "'" +
                ", dateNaissance='" + getDateNaissance() + "'" +
                ", lieuNaissance='" + getLieuNaissance() + "'" +
                ", telephone='" + getTelephone() + "'" +
                ", email='" + getEmail() + "'" +
                ", autreRelation='" + getAutreRelation() + "'" +
                ", sexe='" + getSexe() + "'" +
                ", etat='" + getEtat() + "'" +
                ", statut='" + getStatut() + "'" +
                ", photo='" + getPhoto() + "'" +
                ", photoContentType='" + getPhotoContentType() + "'" +
                ", numeroPiece='" + getNumeroPiece() + "'" +
                ", activitePrincipal='" + getActivitePrincipal() + "'" +
                ", structureId='" + getStructureId() + "'" +
                ", userInsertId='" + getUserInsertId() + "'" +
                ", userUpdateId='" + getUserUpdateId() + "'" +
                ", dateInsert='" + getDateInsert() + "'" +
                ", dateUpdate='" + getDateUpdate() + "'" +
                ", dateDebutc='" + getDateDebutc() + "'" +
                ", dateFinc='" + getDateFinc() + "'" +
                ", typeBeneficiaire='" + getTypeBeneficiaire() + "'" +
                ", typePiece='" + getTypePiece() + "'" +
                ", trancheAge='" + getTrancheAge() + "'" +
                ", titulaire='" + getTitulaire() + "'" +
                ", relation='" + getRelation() + "'" +
                ", adhesion='" + getAdhesion() + "'" +
                ", regionid'" + getRegionId() + "'" +
                ", departementId'" + getDepartementId() + "'" +
                "}";
    }



}
