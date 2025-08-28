package sn.cmu.udam.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.io.Serializable;
import java.time.ZonedDateTime;
import javax.persistence.*;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A AccountCotisation.
 */
@Entity
@Table(name = "account_cotisation")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class AccountCotisation implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "montant")
    private Double montant;

    @Column(name = "date_enregistrement")
    private ZonedDateTime dateEnregistrement;

    @Column(name = "exercice_id")
    private Long exerciceId;

    @Column(name = "etat")
    private String etat;

    @ManyToOne
    @JsonIgnoreProperties("accountCotisations")
    private TypeAccountCotisation typeAccountCotisation;

    @ManyToOne
    @JsonIgnoreProperties("accountCotisations")
    private Adhesion adhesion;

    // jhipster-needle-entity-add-field - JHipster will add fields here
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public AccountCotisation id(Long id) {
        this.id = id;
        return this;
    }

    public Double getMontant() {
        return this.montant;
    }

    public AccountCotisation montant(Double montant) {
        this.montant = montant;
        return this;
    }

    public void setMontant(Double montant) {
        this.montant = montant;
    }

    public ZonedDateTime getDateEnregistrement() {
        return this.dateEnregistrement;
    }

    public AccountCotisation dateEnregistrement(ZonedDateTime dateEnregistrement) {
        this.dateEnregistrement = dateEnregistrement;
        return this;
    }

    public void setDateEnregistrement(ZonedDateTime dateEnregistrement) {
        this.dateEnregistrement = dateEnregistrement;
    }

    public Long getExerciceId() {
        return this.exerciceId;
    }

    public AccountCotisation exerciceId(Long exerciceId) {
        this.exerciceId = exerciceId;
        return this;
    }

    public void setExerciceId(Long exerciceId) {
        this.exerciceId = exerciceId;
    }

    public String getEtat() {
        return this.etat;
    }

    public AccountCotisation etat(String etat) {
        this.etat = etat;
        return this;
    }

    public void setEtat(String etat) {
        this.etat = etat;
    }

    public TypeAccountCotisation getTypeAccountCotisation() {
        return this.typeAccountCotisation;
    }

    public AccountCotisation typeAccountCotisation(TypeAccountCotisation typeAccountCotisation) {
        this.setTypeAccountCotisation(typeAccountCotisation);
        return this;
    }

    public void setTypeAccountCotisation(TypeAccountCotisation typeAccountCotisation) {
        this.typeAccountCotisation = typeAccountCotisation;
    }

    public Adhesion getAdhesion() {
        return this.adhesion;
    }

    public AccountCotisation adhesion(Adhesion adhesion) {
        this.setAdhesion(adhesion);
        return this;
    }

    public void setAdhesion(Adhesion adhesion) {
        this.adhesion = adhesion;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AccountCotisation)) {
            return false;
        }
        return id != null && id.equals(((AccountCotisation) o).id);
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AccountCotisation{" +
            "id=" + getId() +
            ", montant=" + getMontant() +
            ", dateEnregistrement='" + getDateEnregistrement() + "'" +
            ", exerciceId=" + getExerciceId() +
            ", etat='" + getEtat() + "'" +
            "}";
    }
}
