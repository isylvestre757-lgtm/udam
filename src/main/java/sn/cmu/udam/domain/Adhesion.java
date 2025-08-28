package sn.cmu.udam.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.io.Serializable;
import java.time.Instant;
import javax.persistence.*;
import java.util.Date;
import java.time.LocalDate;

import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Adhesion.
 */
@Entity
@Table(name = "adhesion")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)

public class Adhesion implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "type_adhesion")
    private String typeAdhesion;

    @Column(name = "adhesion_type")
    private String adhesionType;

    @Column(name = "denomination")
    private String denomination;

    @Column(name = "date_adhesion")
    private Date dateAdhesion;

    @Column(name = "montant_acompte")
    private Double montantAcompte;

    @Column(name = "nbr_membre")
    private Integer nbrMembre;

    @Column(name = "nbr_membre_insert")
    private Integer nbrMembreInsert;

    @Column(name = "nbr_adherent")
    private Integer nbrAdherent;

    @Column(name = "prenom")
    private String prenom;

    @Column(name = "nom")
    private String nom;

    @Column(name = "sexe")
    private String sexe;

    @Column(name = "date_naissance")
    private LocalDate dateNaissance;

    @Column(name = "lieu_naissance")
    private String lieuNaissance;

    @Column(name = "type_piece")
    private String typePiece;

    @Column(name = "numero_piece")
    private String numeroPiece;

    @Column(name = "email")
    private String email;

    @Column(name = "telephone")
    private String telephone;

    @Column(name = "adresse")
    private String adresse;

    @Column(name = "ecriture_comptable")
    private Boolean ecritureComptable;

    @Column(name = "est_paye")
    private Boolean estPaye;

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

    @Column(name = "code_region")
    private String codeRegion;

    @Column(name = "date_debutc")
    private LocalDate dateDebutc;

    @Column(name = "date_finc")
    private LocalDate dateFinc;

    @Column(name = "numero_rnu")
    private String numeroRNU;

    @Column(name = "reference")
    private String reference;

    private Long idOffLine;

    public String getNumeroRNU() {
        return numeroRNU;
    }

    public void setNumeroRNU(String numeroRNU) {
        this.numeroRNU = numeroRNU;
    }

    @ManyToOne
    @JsonIgnoreProperties(value = { "Groupe" }, allowSetters = true)
    private Groupe groupe;

    @Column(name = "idRegion")
    private Long idRegion;

    @Column(name = "idDepartement")
    private Long idDepartement;

    @ManyToOne
    @JsonIgnoreProperties("adhesions")
    private Relation relation;

    @ManyToOne
    @JsonIgnoreProperties("adhesions")
    private TypeBeneficiaire typeBeneficiaire;

    @ManyToOne
    @JsonIgnoreProperties("adhesions")
    private TypeGroupe typeGroupe;

    // jhipster-needle-entity-add-field - JHipster will add fields here
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Adhesion id(Long id) {
        this.id = id;
        return this;
    }

    public Date getDateAdhesion() {
        return dateAdhesion;
    }

    public void setDateAdhesion(Date dateAdhesion) {
        this.dateAdhesion = dateAdhesion;
    }

    public Integer getNbrMembre() {
        return this.nbrMembre;
    }

    public Integer getNbrAdherent() {
        return nbrAdherent;
    }

    public Integer getNbrMembreInsert() {
        return this.nbrMembreInsert;
    }

    public void setNbrMembreInsert(Integer nbrMembreInsert) {
        this.nbrMembreInsert = nbrMembreInsert;
    }

    public void setNbrAdherent(Integer nbrAdherent) {
        this.nbrAdherent = nbrAdherent;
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

    public String getSexe() {
        return sexe;
    }

    public void setSexe(String sexe) {
        this.sexe = sexe;
    }

    public LocalDate getDateNaissance() {
        return this.dateNaissance;
    }

    public void setDateNaissance(LocalDate dateNaissance) {
        this.dateNaissance = dateNaissance;
    }

    public String getLieuNaissance() {
        return this.lieuNaissance;
    }

    public void setLieuNaissance(String lieuNaissance) {
        this.lieuNaissance = lieuNaissance;
    }

    public String getTypePiece() {
        return typePiece;
    }

    public void setTypePiece(String typePiece) {
        this.typePiece = typePiece;
    }

    public String getNumeroPiece() {
        return numeroPiece;
    }

    public void setNumeroPiece(String numeroPiece) {
        this.numeroPiece = numeroPiece;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public Boolean getEcritureComptable() {
        return ecritureComptable;
    }

    public void setEcritureComptable(Boolean ecritureComptable) {
        this.ecritureComptable = ecritureComptable;
    }

    public Boolean getEstPaye() {
        return estPaye;
    }

    public void setEstPaye(Boolean estPaye) {
        this.estPaye = estPaye;
    }

    public void setNbrMembre(Integer nbrMembre) {
        this.nbrMembre = nbrMembre;
    }

    public Long getStructureId() {
        return this.structureId;
    }

    public Adhesion structureId(Long structureId) {
        this.structureId = structureId;
        return this;
    }

    public void setStructureId(Long structureId) {
        this.structureId = structureId;
    }

    public Long getUserInsertId() {
        return this.userInsertId;
    }

    public Adhesion userInsertId(Long userInsertId) {
        this.userInsertId = userInsertId;
        return this;
    }

    public void setUserInsertId(Long userInsertId) {
        this.userInsertId = userInsertId;
    }

    public Long getUserUpdateId() {
        return this.userUpdateId;
    }

    public Adhesion userUpdateId(Long userUpdateId) {
        this.userUpdateId = userUpdateId;
        return this;
    }

    public void setUserUpdateId(Long userUpdateId) {
        this.userUpdateId = userUpdateId;
    }

    public Instant getDateInsert() {
        return this.dateInsert;
    }

    public Adhesion dateInsert(Instant dateInsert) {
        this.dateInsert = dateInsert;
        return this;
    }

    public void setDateInsert(Instant dateInsert) {
        this.dateInsert = dateInsert;
    }

    public Instant getDateUpdate() {
        return this.dateUpdate;
    }

    public Adhesion dateUpdate(Instant dateUpdate) {
        this.dateUpdate = dateUpdate;
        return this;
    }

    public void setDateUpdate(Instant dateUpdate) {
        this.dateUpdate = dateUpdate;
    }

    public String getCodeRegion() {
        return codeRegion;
    }

    public void setCodeRegion(String codeRegion) {
        this.codeRegion = codeRegion;
    }

    public Groupe getGroupe() {
        return this.groupe;
    }

    public Adhesion groupe(Groupe groupe) {
        this.setGroupe(groupe);
        return this;
    }

    public void setGroupe(Groupe groupe) {
        this.groupe = groupe;
    }

    public Boolean isEcritureComptable() {
        return this.ecritureComptable;
    }

    public Boolean isEstPaye() {
        return this.estPaye;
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

    public Relation getRelation() {
        return relation;
    }

    public void setRelation(Relation relation) {
        this.relation = relation;
    }

    public String getDenomination() {
        return denomination;
    }

    public void setDenomination(String denomination) {
        this.denomination = denomination;
    }

    public TypeBeneficiaire getTypeBeneficiaire() {
        return typeBeneficiaire;
    }

    public void setTypeBeneficiaire(TypeBeneficiaire typeBeneficiaire) {
        this.typeBeneficiaire = typeBeneficiaire;
    }

    public TypeGroupe getTypeGroupe() {
        return typeGroupe;
    }

    public void setTypeGroupe(TypeGroupe typeGroupe) {
        this.typeGroupe = typeGroupe;
    }

    public Double getMontantAcompte() {
        return montantAcompte;
    }

    public void setMontantAcompte(Double montantAcompte) {
        this.montantAcompte = montantAcompte;
    }

    public String getTypeAdhesion() {
        return typeAdhesion;
    }

    public void setTypeAdhesion(String typeAdhesion) {
        this.typeAdhesion = typeAdhesion;
    }

    public String getAdhesionType() {
        return adhesionType;
    }

    public void setAdhesionType(String adhesionType) {
        this.adhesionType = adhesionType;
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


    public Long getIdRegion() {
        return idRegion;
    }

    public void setIdRegion(Long idRegion) {
        this.idRegion = idRegion;
    }

    public Long getIdDepartement() {
        return idDepartement;
    }

    public void setIdDepartement(Long idDepartement) {
        this.idDepartement = idDepartement;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Adhesion)) {
            return false;
        }
        return id != null && id.equals(((Adhesion) o).id);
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
                ", typeAdhesion='" + getTypeAdhesion() + "'" +
                ", adhesionType='" + getAdhesionType() + "'" +
                ", denomination='" + getDenomination() + "'" +
                ", dateAdhesion='" + getDateAdhesion() + "'" +
                ", montantAcompte='" + getMontantAcompte() + "'" +
                ", nbrMembre='" + getNbrMembre() + "'" +
                ", nbrMembreInsert='" + getNbrMembreInsert() + "'" +
                ", nbrAdherent='" + getNbrAdherent() + "'" +
                ", prenom='" + getPrenom() + "'" +
                ", nom='" + getNom() + "'" +
                ", sexe='" + getSexe() + "'" +
                ", dateNaissance='" + getDateNaissance() + "'" +
                ", lieuNaissance='" + getLieuNaissance() + "'" +
                ", typePiece='" + getTypePiece() + "'" +
                ", numeroPiece='" + getNumeroPiece() + "'" +
                ", email='" + getEmail() + "'" +
                ", telephone='" + getTelephone() + "'" +
                ", adresse='" + getAdresse() + "'" +
                ", ecritureComptable='" + isEcritureComptable() + "'" +
                ", estPaye='" + isEstPaye() + "'" +
                ", structureId='" + getStructureId() + "'" +
                ", userInsertId='" + getUserInsertId() + "'" +
                ", userUpdateId='" + getUserUpdateId() + "'" +
                ", dateInsert='" + getDateInsert() + "'" +
                ", dateUpdate='" + getDateUpdate() + "'" +
                ", codeRegion='" + getCodeRegion() + "'" +
                ", dateDebutc='" + getDateDebutc() + "'" +
                ", dateFinc='" + getDateFinc() + "'" +
                ", groupe='" + getGroupe() + "'" +
                ", relation='" + getRelation() + "'" +
                ", typeBeneficiaire='" + getTypeBeneficiaire() + "'" +
                ", typeGroupe='" + getTypeGroupe() + "'" +
                "}";
    }

}
