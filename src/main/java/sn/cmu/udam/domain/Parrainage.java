package sn.cmu.udam.domain;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import javax.persistence.*;
import javax.validation.constraints.*;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

import sn.cmu.udam.domain.enumeration.EtatParrainage;

/**
 * A Parrainage.
 */
@Entity
@Table(name = "parrainage")
public class Parrainage implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "montant_adhesion")
    private Double montantAdhesion;

    @Column(name = "montant_cotisation")
    private Double montantCotisation;

    @Column(name = "moyen_paiement")
    private String moyenPaiement;

    @Column(name = "numero_transaction")
    private String numeroTransaction;

    @Column(name = "nombre_beneficiaire")
    private Integer nombreBeneficiaire;

    @Column(name = "date_parrainage")
    private Instant dateParrainage;

    @Column(name = "code_mutuelle")
    private String codeMutuelle;

    @Column(name = "type_beneficiaire_id")
    private String typeBeneficiaireId;

    @Column(name = "type_adhesion_id")
    private String typeAdhesionId;

    @Column(name = "prenom_contact")
    private String prenomContact;

    @Column(name = "nom_contact")
    private String nomContact;
    @Column(name = "telephone_contact")
    private String telephoneContact;
    @Column(name = "adresse_contact")
    private String adresseContact;


    @Column(name = "reference")
    private String reference;

    @Column(name = "paiment_adhesion")
    private Boolean paimentAdhesion;

    @Column(name = "id_region")
    private Long idRegion;

    @Column(name = "id_departement")
    private Long idDepartement;

    @Column(name = "structure_id")
    private Long structureId;

    @Enumerated(EnumType.STRING)
    @Column(name = "etat_parrainage")
    private EtatParrainage etatParrainage;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties("parrainages")
    private Parrain parrain;


    public String getTypeBeneficiaireId() {
        return typeBeneficiaireId;
    }

    public void setTypeBeneficiaireId(String typeBeneficiaireId) {
        this.typeBeneficiaireId = typeBeneficiaireId;
    }

    public String getTypeAdhesionId() {
        return typeAdhesionId;
    }

    public void setTypeAdhesionId(String typeAdhesionId) {
        this.typeAdhesionId = typeAdhesionId;
    }

    public String getPrenomContact() {
        return prenomContact;
    }

    public void setPrenomContact(String prenomContact) {
        this.prenomContact = prenomContact;
    }

    public String getNomContact() {
        return nomContact;
    }

    public void setNomContact(String nomContact) {
        this.nomContact = nomContact;
    }

    public String getTelephoneContact() {
        return telephoneContact;
    }

    public void setTelephoneContact(String telephoneContact) {
        this.telephoneContact = telephoneContact;
    }

    public String getAdresseContact() {
        return adresseContact;
    }

    public void setAdresseContact(String adresseContact) {
        this.adresseContact = adresseContact;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public Boolean getPaimentAdhesion() {
        return paimentAdhesion;
    }

    public void setPaimentAdhesion(Boolean paimentAdhesion) {
        this.paimentAdhesion = paimentAdhesion;
    }

    // jhipster-needle-entity-add-field - JHipster will add fields here, do not remove
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getMontantAdhesion() {
        return montantAdhesion;
    }

    public Parrainage montantAdhesion(Double montantAdhesion) {
        this.montantAdhesion = montantAdhesion;
        return this;
    }

    public void setMontantAdhesion(Double montantAdhesion) {
        this.montantAdhesion = montantAdhesion;
    }

    public Double getMontantCotisation() {
        return montantCotisation;
    }

    public Parrainage montantCotisation(Double montantCotisation) {
        this.montantCotisation = montantCotisation;
        return this;
    }

    public void setMontantCotisation(Double montantCotisation) {
        this.montantCotisation = montantCotisation;
    }

    public String getMoyenPaiement() {
        return moyenPaiement;
    }

    public Parrainage moyenPaiement(String moyenPaiement) {
        this.moyenPaiement = moyenPaiement;
        return this;
    }

    public void setMoyenPaiement(String moyenPaiement) {
        this.moyenPaiement = moyenPaiement;
    }

    public String getNumeroTransaction() {
        return numeroTransaction;
    }

    public Parrainage numeroTransaction(String numeroTransaction) {
        this.numeroTransaction = numeroTransaction;
        return this;
    }

    public void setNumeroTransaction(String numeroTransaction) {
        this.numeroTransaction = numeroTransaction;
    }

    public Integer getNombreBeneficiaire() {
        return nombreBeneficiaire;
    }

    public Parrainage nombreBeneficiaire(Integer nombreBeneficiaire) {
        this.nombreBeneficiaire = nombreBeneficiaire;
        return this;
    }

    public void setNombreBeneficiaire(Integer nombreBeneficiaire) {
        this.nombreBeneficiaire = nombreBeneficiaire;
    }

    public Instant getDateParrainage() {
        return dateParrainage;
    }

    public Parrainage dateParrainage(Instant dateParrainage) {
        this.dateParrainage = dateParrainage;
        return this;
    }

    public void setDateParrainage(Instant dateParrainage) {
        this.dateParrainage = dateParrainage;
    }

    public String getCodeMutuelle() {
        return codeMutuelle;
    }

    public Parrainage codeMutuelle(String codeMutuelle) {
        this.codeMutuelle = codeMutuelle;
        return this;
    }

    public void setCodeMutuelle(String codeMutuelle) {
        this.codeMutuelle = codeMutuelle;
    }

    public EtatParrainage getEtatParrainage() {
        return etatParrainage;
    }

    public Parrainage etatParrainage(EtatParrainage etatParrainage) {
        this.etatParrainage = etatParrainage;
        return this;
    }

    public void setEtatParrainage(EtatParrainage etatParrainage) {
        this.etatParrainage = etatParrainage;
    }

    public Parrain getParrain() {
        return parrain;
    }

    public Parrainage parrain(Parrain parrain) {
        this.parrain = parrain;
        return this;
    }

    public void setParrain(Parrain parrain) {
        this.parrain = parrain;
    }
    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here, do not remove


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
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Parrainage parrainage = (Parrainage) o;
        if (parrainage.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), parrainage.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "Parrainage{" +
            "id=" + getId() +
            ", montantAdhesion=" + getMontantAdhesion() +
            ", montantCotisation=" + getMontantCotisation() +
            ", moyenPaiement='" + getMoyenPaiement() + "'" +
            ", numeroTransaction='" + getNumeroTransaction() + "'" +
            ", nombreBeneficiaire=" + getNombreBeneficiaire() +
            ", dateParrainage='" + getDateParrainage() + "'" +
            ", codeMutuelle='" + getCodeMutuelle() + "'" +
            ", etatParrainage='" + getEtatParrainage() + "'" +
            "}";
    }
}
