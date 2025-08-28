package sn.cmu.udam.domain;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import javax.persistence.*;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A BeneficiaireRejet.
 */
@Entity
@Table(name = "beneficiaire_rejet")
public class BeneficiaireRejet implements Serializable {

    private static final long serialVersionUID = 1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "commentaire")
    private String commentaire;

    @Column(name = "date_rejet")
    private Instant dateRejet;

    @ManyToOne
    @JsonIgnoreProperties("beneficiaireRejets")
    private Beneficiaire beneficiaire;

    @ManyToOne
    @JsonIgnoreProperties("beneficiaireRejets")
    private MotifRejetBenef motifRejetBenef;

    // jhipster-needle-entity-add-field - JHipster will add fields here, do not remove
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCommentaire() {
        return commentaire;
    }

    public BeneficiaireRejet commentaire(String commentaire) {
        this.commentaire = commentaire;
        return this;
    }

    public void setCommentaire(String commentaire) {
        this.commentaire = commentaire;
    }

    public Instant getDateRejet() {
        return dateRejet;
    }

    public BeneficiaireRejet dateRejet(Instant dateRejet) {
        this.dateRejet = dateRejet;
        return this;
    }

    public void setDateRejet(Instant dateRejet) {
        this.dateRejet = dateRejet;
    }

    public Beneficiaire getBeneficiaire() {
        return beneficiaire;
    }

    public BeneficiaireRejet beneficiaire(Beneficiaire beneficiaire) {
        this.beneficiaire = beneficiaire;
        return this;
    }

    public void setBeneficiaire(Beneficiaire beneficiaire) {
        this.beneficiaire = beneficiaire;
    }

    public MotifRejetBenef getMotifRejetBenef() {
        return motifRejetBenef;
    }

    public BeneficiaireRejet motifRejetBenef(MotifRejetBenef motifRejetBenef) {
        this.motifRejetBenef = motifRejetBenef;
        return this;
    }

    public void setMotifRejetBenef(MotifRejetBenef motifRejetBenef) {
        this.motifRejetBenef = motifRejetBenef;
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
        BeneficiaireRejet beneficiaireRejet = (BeneficiaireRejet) o;
        if (beneficiaireRejet.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), beneficiaireRejet.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "BeneficiaireRejet{" +
            "id=" + getId() +
            ", commentaire='" + getCommentaire() + "'" +
            ", dateRejet='" + getDateRejet() + "'" +
            "}";
    }
}
