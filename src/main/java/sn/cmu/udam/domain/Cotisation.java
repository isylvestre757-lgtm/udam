package sn.cmu.udam.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import javax.persistence.*;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Cotisation.
 */
@Entity
@Table(name = "cotisation")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class Cotisation implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "montant")
    private Double montant;

    // @Column(name = "total_a_payer")
    // private Double totalAPayer;

    @Column(name = "date_debut")
    private LocalDate dateDebut;

    @Column(name = "date_fin")
    private LocalDate dateFin;

    @Column(name = "date_cotisation")
    private LocalDate dateCotisation;

    @Column(name = "structure_id")
    private Long structureId;

    @Column(name = "user_insert_id")
    private Long userInsertId;

    @Column(name = "user_update_id")
    private Long userUpdateId;

    @Column(name = "date_insert")
    private LocalDate dateInsert;

    @Column(name = "date_update")
    private LocalDate dateUpdate;

    @Column(name = "ecritureComptable")
    private Boolean ecritureComptable;

    @Column(name = "statut")
    private String statut;

    @Column(name = "estPaye")
    private Boolean estPaye;

    @Column(name = "nbreJours")
    private Integer nbreJours;

    @Column(name = "delaiObservation")
    private Integer delaiObservation;

    /*
     * @Column(name = "NatureOperation")
     * private String NatureOperation;
     */

    @Column(name = "renouvellement")
    private Boolean renouvellement;

    @ManyToOne
    private TypeBeneficiaire typeBeneficiaire;

    @ManyToOne
    private TypeCotisation typeCotisation;

    @ManyToOne
    private Beneficiaire beneficiaire;

    @ManyToOne
    private Adhesion adhesion;

    // jhipster-needle-entity-add-field - JHipster will add fields here
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Cotisation id(Long id) {
        this.id = id;
        return this;
    }

    public Double getMontant() {
        return this.montant;
    }

    public Cotisation montant(Double montant) {
        this.montant = montant;
        return this;
    }

    public void setMontant(Double montant) {
        this.montant = montant;
    }

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(LocalDate dateDebut) {
        this.dateDebut = dateDebut;
    }

    public LocalDate getDateFin() {
        return dateFin;
    }

    public void setDateFin(LocalDate dateFin) {
        this.dateFin = dateFin;
    }

    public LocalDate getDateCotisation() {
        return dateCotisation;
    }

    public void setDateCotisation(LocalDate dateCotisation) {
        this.dateCotisation = dateCotisation;
    }

    public Long getStructureId() {
        return this.structureId;
    }

    public Cotisation structureId(Long structureId) {
        this.structureId = structureId;
        return this;
    }

    public void setStructureId(Long structureId) {
        this.structureId = structureId;
    }

    public Long getUserInsertId() {
        return this.userInsertId;
    }

    public Cotisation userInsertId(Long userInsertId) {
        this.userInsertId = userInsertId;
        return this;
    }

    public void setUserInsertId(Long userInsertId) {
        this.userInsertId = userInsertId;
    }

    public Long getUserUpdateId() {
        return this.userUpdateId;
    }

    public Cotisation userUpdateId(Long userUpdateId) {
        this.userUpdateId = userUpdateId;
        return this;
    }

    public void setUserUpdateId(Long userUpdateId) {
        this.userUpdateId = userUpdateId;
    }

    public LocalDate getDateInsert() {
        return this.dateInsert;
    }

    public String getStatut() {
        return statut;
    }

    public Cotisation statut(String statut) {
        this.statut = statut;
        return this;
    }

    public Cotisation dateInsert(LocalDate dateInsert) {
        this.dateInsert = dateInsert;
        return this;
    }

    public void setDateInsert(LocalDate dateInsert) {
        this.dateInsert = dateInsert;
    }

    public LocalDate getDateUpdate() {
        return this.dateUpdate;
    }

    public Cotisation dateUpdate(LocalDate dateUpdate) {
        this.dateUpdate = dateUpdate;
        return this;
    }

    public void setDateUpdate(LocalDate dateUpdate) {
        this.dateUpdate = dateUpdate;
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

    public Integer getNbreJours() {
        return nbreJours;
    }

    public void setNbreJours(Integer nbreJours) {
        this.nbreJours = nbreJours;
    }

    public Integer getDelaiObservation() {
        return delaiObservation;
    }

    public void setDelaiObservation(Integer delaiObservation) {
        this.delaiObservation = delaiObservation;
    }

    /*
     * public String getNatureOperation() {
     * return NatureOperation;
     * }
     * 
     * public void setNatureOperation(String natureOperation) {
     * NatureOperation = natureOperation;
     * }
     */

    public Boolean getRenouvellement() {
        return renouvellement;
    }

    public void setRenouvellement(Boolean renouvellement) {
        this.renouvellement = renouvellement;
    }

    public TypeBeneficiaire getTypeBeneficiaire() {
        return typeBeneficiaire;
    }

    public void setTypeBeneficiaire(TypeBeneficiaire typeBeneficiaire) {
        this.typeBeneficiaire = typeBeneficiaire;
    }

    public TypeCotisation getTypeCotisation() {
        return typeCotisation;
    }

    public void setTypeCotisation(TypeCotisation typeCotisation) {
        this.typeCotisation = typeCotisation;
    }

    public Beneficiaire getBeneficiaire() {
        return beneficiaire;
    }

    public void setBeneficiaire(Beneficiaire beneficiaire) {
        this.beneficiaire = beneficiaire;
    }

    public Adhesion getAdhesion() {
        return adhesion;
    }

    public void setAdhesion(Adhesion adhesion) {
        this.adhesion = adhesion;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and
    // setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Cotisation)) {
            return false;
        }
        return id != null && id.equals(((Cotisation) o).id);
    }

    @Override
    public int hashCode() {
        // see
        // https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Cotisation{" +
                "id=" + getId() +
                ", montant=" + getMontant() +
                ", dateDebut='" + getDateDebut() + "'" +
                ", dateFin='" + getDateFin() + "'" +
                ", structureId=" + getStructureId() +
                ", userInsertId=" + getUserInsertId() +
                ", userUpdateId=" + getUserUpdateId() +
                ", dateInsert='" + getDateInsert() + "'" +
                ", dateUpdate='" + getDateUpdate() + "'" +
                "}";
    }
}
