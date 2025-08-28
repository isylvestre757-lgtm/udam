package sn.cmu.udam.domain;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import javax.persistence.*;
import javax.validation.constraints.*;

import java.io.Serializable;
import java.util.Objects;

import sn.cmu.udam.domain.enumeration.EtatParrainageBeneficiaire;

/**
 * A ParrainageBeneficiaire.
 */
@Entity
@Table(name = "parrainage_beneficiaire")
public class ParrainageBeneficiaire implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "etat_parrainage_beneficiaire")
    private EtatParrainageBeneficiaire etatParrainageBeneficiaire;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties("parrainageBeneficiaires")
    private Parrainage parrainage;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties("parrainageBeneficiaires")
    private BeneficiaireSunu beneficiaireSunu;

    // jhipster-needle-entity-add-field - JHipster will add fields here, do not remove
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public EtatParrainageBeneficiaire getEtatParrainageBeneficiaire() {
        return etatParrainageBeneficiaire;
    }

    public ParrainageBeneficiaire etatParrainageBeneficiaire(EtatParrainageBeneficiaire etatParrainageBeneficiaire) {
        this.etatParrainageBeneficiaire = etatParrainageBeneficiaire;
        return this;
    }

    public void setEtatParrainageBeneficiaire(EtatParrainageBeneficiaire etatParrainageBeneficiaire) {
        this.etatParrainageBeneficiaire = etatParrainageBeneficiaire;
    }

    public Parrainage getParrainage() {
        return parrainage;
    }

    public ParrainageBeneficiaire parrainage(Parrainage parrainage) {
        this.parrainage = parrainage;
        return this;
    }

    public void setParrainage(Parrainage parrainage) {
        this.parrainage = parrainage;
    }

    public BeneficiaireSunu getBeneficiaireSunu() {
        return beneficiaireSunu;
    }

    public ParrainageBeneficiaire beneficiaireSunu(BeneficiaireSunu beneficiaireSunu) {
        this.beneficiaireSunu = beneficiaireSunu;
        return this;
    }

    public void setBeneficiaireSunu(BeneficiaireSunu beneficiaireSunu) {
        this.beneficiaireSunu = beneficiaireSunu;
    }
    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here, do not remove

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        ParrainageBeneficiaire parrainageBeneficiaire = (ParrainageBeneficiaire) o;
        if (parrainageBeneficiaire.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), parrainageBeneficiaire.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "ParrainageBeneficiaire{" +
            "id=" + getId() +
            ", etatParrainageBeneficiaire='" + getEtatParrainageBeneficiaire() + "'" +
            "}";
    }
}
