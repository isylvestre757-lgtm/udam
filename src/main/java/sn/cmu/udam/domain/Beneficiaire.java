package sn.cmu.udam.domain;

import org.checkerframework.common.aliasing.qual.Unique;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import sn.cmu.udam.domain.enumeration.Sexe;

import javax.persistence.*;

import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Date;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

/**
 * A Beneficiaire.
 */
@Entity
@Table(name = "beneficiaire")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class Beneficiaire implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "code")
    private String code;

    @Column(name = "adherent")
    private Boolean adherent;

    @Column(name = "aligner")
    private Boolean aligner;

    @Column(name = "createwhithadhesion")
    private Boolean createwhithadhesion;

    @Column(name = "nom")
    private String nom;

    @Column(name = "prenom")
    private String prenom;

    @Column(name = "adresse")
    private String adresse;

    @Column(name = "enceinte")
    private Boolean enceinte;

    @Column(name = "date_naissance")
    private LocalDate dateNaissance;

    @Column(name = "lieu_naissance")
    private String lieuNaissance;

    @Column(name = "telephone")
    private String telephone;

    @Column(name = "email")
    private String email;

    @Column(name = "autre_relation")
    private String autreRelation;

    @Enumerated(EnumType.STRING)
    @Column(name = "sexe")
    private Sexe sexe;

    @Column(name = "etat")
    private String etat;

    @Column(name = "statut")
    private String statut;

    @Lob
    @Column(name = "photo")
    private byte[] photo;

    @Column(name = "photo_content_type")
    private String photoContentType;

    @Column(name = "numero_piece")
    private String numeroPiece;

    @Column(name = "activite_principal")
    private String activitePrincipal;

    @Column(name = "structure_id")
    private Long structureId;

    @Column(name = "user_insert_id")
    private Long userInsertId;

    @Column(name = "user_update_id")
    private Long userUpdateId;

    @Column(name = "date_insert")
    private Instant dateInsert;

    @Column(name = "date_update")
    private Instant dateUpdate;

    @ManyToOne
    private TypeBeneficiaire typeBeneficiaire;

    @Column(name = "type_piece")
    private String typePiece;

    @Column(name = "tranche_age")
    private String trancheAge;

    @Column(name = "date_debutc")
    private LocalDate dateDebutc;

    @Column(name = "date_finc")
    private LocalDate dateFinc;

    @Column(name = "commune")
    private String commune;

    @Column(name = "numRNU")
    private String numRNU;

    @Column(name = "reference")
    private String reference;

    private Long idOffLine;

    @Column(name = "region_id")
    private Long regionId;

    @Column(name = "departement_id")
    private Long departementId;

    // @ManyToOne
    // @JacksonXmlElementWrapper(useWrapping = false)
    // private Cotisation cotisation;

    @ManyToOne
    private Relation relation;

    @ManyToOne
    private Adhesion adhesion;

    @ManyToOne
    private Titulaire titulaire;

    @Column(name = "numeroCsu")
    private String numeroCsu;

    /*
     * @Column(name = "quitter")
     * private Boolean quitter;
     */
    // jhipster-needle-entity-add-field - JHipster will add fields here
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Beneficiaire id(Long id) {
        this.id = id;
        return this;
    }

    public String getCode() {
        return this.code;
    }

    public Beneficiaire code(String code) {
        this.code = code;
        return this;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public Boolean getAdherent() {
        return adherent;
    }

    public void setAdherent(Boolean adherent) {
        this.adherent = adherent;
    }

    public String getNom() {
        return this.nom;
    }

    public Beneficiaire nom(String nom) {
        this.nom = nom;
        return this;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return this.prenom;
    }

    public Beneficiaire prenom(String prenom) {
        this.prenom = prenom;
        return this;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getAdresse() {
        return this.adresse;
    }

    public Beneficiaire adresse(String adresse) {
        this.adresse = adresse;
        return this;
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

    public LocalDate getDateNaissance() {
        return this.dateNaissance;
    }

    public Beneficiaire dateNaissance(LocalDate dateNaissance) {
        this.dateNaissance = dateNaissance;
        return this;
    }

    public void setDateNaissance(LocalDate dateNaissance) {
        this.dateNaissance = dateNaissance;
    }

    public String getLieuNaissance() {
        return this.lieuNaissance;
    }

    public Beneficiaire lieuNaissance(String lieuNaissance) {
        this.lieuNaissance = lieuNaissance;
        return this;
    }

    public void setLieuNaissance(String lieuNaissance) {
        this.lieuNaissance = lieuNaissance;
    }

    public String getTelephone() {
        return this.telephone;
    }

    public Beneficiaire telephone(String telephone) {
        this.telephone = telephone;
        return this;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getEmail() {
        return this.email;
    }

    public Beneficiaire email(String email) {
        this.email = email;
        return this;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAutreRelation() {
        return this.autreRelation;
    }

    public Beneficiaire autreRelation(String autreRelation) {
        this.autreRelation = autreRelation;
        return this;
    }

    public void setAutreRelation(String autreRelation) {
        this.autreRelation = autreRelation;
    }

    public Sexe getSexe() {
        return this.sexe;
    }

    public Beneficiaire sexe(Sexe sexe) {
        this.sexe = sexe;
        return this;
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
        return this.numeroPiece;
    }

    public Beneficiaire numeroPiece(String numeroPiece) {
        this.numeroPiece = numeroPiece;
        return this;
    }

    public void setNumeroPiece(String numeroPiece) {
        this.numeroPiece = numeroPiece;
    }

    public String getActivitePrincipal() {
        return this.activitePrincipal;
    }

    public Beneficiaire activitePrincipal(String activitePrincipal) {
        this.activitePrincipal = activitePrincipal;
        return this;
    }

    public void setActivitePrincipal(String activitePrincipal) {
        this.activitePrincipal = activitePrincipal;
    }

    public Long getStructureId() {
        return this.structureId;
    }

    public Beneficiaire structureId(Long structureId) {
        this.structureId = structureId;
        return this;
    }

    public void setStructureId(Long structureId) {
        this.structureId = structureId;
    }

    public Long getUserInsertId() {
        return this.userInsertId;
    }

    public Beneficiaire userInsertId(Long userInsertId) {
        this.userInsertId = userInsertId;
        return this;
    }

    public void setUserInsertId(Long userInsertId) {
        this.userInsertId = userInsertId;
    }

    public Long getUserUpdateId() {
        return this.userUpdateId;
    }

    public Beneficiaire userUpdateId(Long userUpdateId) {
        this.userUpdateId = userUpdateId;
        return this;
    }

    public void setUserUpdateId(Long userUpdateId) {
        this.userUpdateId = userUpdateId;
    }

    public Instant getDateInsert() {
        return this.dateInsert;
    }

    public Beneficiaire dateInsert(Instant dateInsert) {
        this.dateInsert = dateInsert;
        return this;
    }

    public void setDateInsert(Instant dateInsert) {
        this.dateInsert = dateInsert;
    }

    public Instant getDateUpdate() {
        return this.dateUpdate;
    }

    public Beneficiaire dateUpdate(Instant dateUpdate) {
        this.dateUpdate = dateUpdate;
        return this;
    }

    public void setDateUpdate(Instant dateUpdate) {
        this.dateUpdate = dateUpdate;
    }

    public TypeBeneficiaire getTypeBeneficiaire() {
        return this.typeBeneficiaire;
    }

    public Beneficiaire typeBeneficiaire(TypeBeneficiaire typeBeneficiaire) {
        this.setTypeBeneficiaire(typeBeneficiaire);
        return this;
    }

    public void setTypeBeneficiaire(TypeBeneficiaire typeBeneficiaire) {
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

    public Boolean isAligner() {
        return this.aligner;
    }

    public Boolean isEnceinte() {
        return this.enceinte;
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

    /*
     * public Cotisation getCotisation() {
     * return cotisation;
     * }
     *
     * public void setCotisation(Cotisation cotisation) {
     * this.cotisation = cotisation;
     * }
     */

    public Relation getRelation() {
        return relation;
    }

    public void setRelation(Relation relation) {
        this.relation = relation;
    }

    public Adhesion getAdhesion() {
        return adhesion;
    }

    public void setAdhesion(Adhesion adhesion) {
        this.adhesion = adhesion;
    }

    public Titulaire getTitulaire() {
        return titulaire;
    }

    public void setTitulaire(Titulaire titulaire) {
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
        if (!(o instanceof Beneficiaire)) {
            return false;
        }
        return id != null && id.equals(((Beneficiaire) o).id);
    }

    @Override
    public int hashCode() {
        // see
        // https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    @Override
    public String toString() {
        return "{" +
                " id='" + getId() + "'" +
                ", code='" + getCode() + "'" +
                ", adherent='" + isAdherent() + "'" +
                ", aligner='" + isAligner() + "'" +
                ", createwhithadhesion='" + isCreatewhithadhesion() + "'" +
                ", nom='" + getNom() + "'" +
                ", prenom='" + getPrenom() + "'" +
                ", adresse='" + getAdresse() + "'" +
                ", enceinte='" + isEnceinte() + "'" +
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
                ", typeBeneficiaire='" + getTypeBeneficiaire() + "'" +
                ", typePiece='" + getTypePiece() + "'" +
                ", trancheAge='" + getTrancheAge() + "'" +
                ", dateDebutc='" + getDateDebutc() + "'" +
                ", dateFinc='" + getDateFinc() + "'" +
                ", relation='" + getRelation() + "'" +
                ", adhesion='" + getAdhesion() + "'" +
                ", titulaire='" + getTitulaire() + "'" +
                ", commune='" + getCommune() + "'" +
                ", region='" + getRegionId() + "'" +
                 ", departement='" + getDepartementId() + "'" +
                "}";
    }

}
