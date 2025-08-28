package sn.cmu.udam.domain;

import java.io.Serializable;
import java.time.Instant;
import javax.persistence.*;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Groupe.
 */
@Entity
@Table(name = "groupe")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class Groupe implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "description")
    private String description;

    @Column(name = "denomination")
    private String denomination;

    @Column(name = "montant_acompte")
    private Double montantAcompte;

    @Column(name = "montant_adhesion")
    private Double montantAdhesion;

    @Column(name = "etat")
    private Boolean etat;

    @Column(name = "nbr_membre")
    private Integer nbrMembre;

    @Column(name = "user_insert_id")
    private Long userInsertId;

    @Column(name = "user_update_id")
    private Long userUpdateId;

    @Column(name = "date_insert")
    private Instant dateInsert;

    @Column(name = "date_update")
    private Instant dateUpdate;

    @Column(name = "structureId")
    private Long structureId;


    @ManyToOne
    private TypeGroupe typeGroupe;

    @ManyToOne
    private TypeBeneficiaire typeBeneficiaire;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Groupe id(Long id) {
        this.id = id;
        return this;
    }

    public String getDescription() {
        return this.description;
    }

    public Groupe description(String description) {
        this.description = description;
        return this;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDenomination() {
        return this.denomination;
    }

    public Groupe denomination(String denomination) {
        this.denomination = denomination;
        return this;
    }

    public void setDenomination(String denomination) {
        this.denomination = denomination;
    }

    public Double getMontantAcompte() {
        return this.montantAcompte;
    }

    public Groupe montantAcompte(Double montantAdhesion) {
        this.montantAcompte = montantAdhesion;
        return this;
    }

    public void setMontantAcompte(Double montantAcompte) {
        this.montantAcompte = montantAcompte;
    }

    public Double getMontantAdhesion() {
        return montantAdhesion;
    }

    public void setMontantAdhesion(Double montantAdhesion) {
        this.montantAdhesion = montantAdhesion;
    }

public Boolean getEtat() {
        return this.etat;
    }

    public Groupe etat(Boolean etat) {
        this.etat = etat;
        return this;
    }

    public void setEtat(Boolean etat) {
        this.etat = etat;
    }

    public Integer getNbrMembre() {
        return this.nbrMembre;
    }

    public Groupe nbrMembre(Integer nbrMembre) {
        this.nbrMembre = nbrMembre;
        return this;
    }

    public void setNbrMembre(Integer nbrMembre) {
        this.nbrMembre = nbrMembre;
    }

    public Long getUserInsertId() {
        return this.userInsertId;
    }

    public Groupe userInsertId(Long userInsertId) {
        this.userInsertId = userInsertId;
        return this;
    }

    public void setUserInsertId(Long userInsertId) {
        this.userInsertId = userInsertId;
    }

    public Long getUserUpdateId() {
        return this.userUpdateId;
    }

    public Groupe userUpdateId(Long userUpdateId) {
        this.userUpdateId = userUpdateId;
        return this;
    }

    public void setUserUpdateId(Long userUpdateId) {
        this.userUpdateId = userUpdateId;
    }

    public Instant getDateInsert() {
        return this.dateInsert;
    }

    public Groupe dateInsert(Instant dateInsert) {
        this.dateInsert = dateInsert;
        return this;
    }

    public void setDateInsert(Instant dateInsert) {
        this.dateInsert = dateInsert;
    }

    public Instant getDateUpdate() {
        return this.dateUpdate;
    }

    public Groupe dateUpdate(Instant dateUpdate) {
        this.dateUpdate = dateUpdate;
        return this;
    }

    public void setDateUpdate(Instant dateUpdate) {
        this.dateUpdate = dateUpdate;
    }

    public TypeGroupe getTypeGroupe() {
        return this.typeGroupe;
    }

    public Groupe typeGroupe(TypeGroupe typeGroupe) {
        this.setTypeGroupe(typeGroupe);
        return this;
    }

    public void setTypeGroupe(TypeGroupe typeGroupe) {
        this.typeGroupe = typeGroupe;
    }

    public Long getStructureId() {
        return structureId;
    }

    public void setStructureId(Long structureId) {
        this.structureId = structureId;
    }

    public TypeBeneficiaire getTypeBeneficiaire() {
        return typeBeneficiaire;
    }

    public void setTypeBeneficiaire(TypeBeneficiaire typeBeneficiaire) {
        this.typeBeneficiaire = typeBeneficiaire;
    }
// jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Groupe)) {
            return false;
        }
        return id != null && id.equals(((Groupe) o).id);
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Groupe{" +
            "id=" + getId() +
            ", description='" + getDescription() + "'" +
            ", denomination='" + getDenomination() + "'" +
            ", montantAcompte=" + getMontantAcompte() +
            ", etat='" + getEtat() + "'" +
            ", nbrMembre=" + getNbrMembre() +
            ", userInsertId=" + getUserInsertId() +
            ", userUpdateId=" + getUserUpdateId() +
            ", dateInsert='" + getDateInsert() + "'" +
            ", dateUpdate='" + getDateUpdate() + "'" +
            "}";
    }
}
