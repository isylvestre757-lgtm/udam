package sn.cmu.udam.domain;

import javax.persistence.*;
import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;
import sn.cmu.udam.domain.TypeBeneficiaire;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;;

/**
 * A TypeBeneficiaireForfait.
 */
@Entity
@Table(name = "typeBeneficiaire_forfait")
public class TypeBeneficiaireForfait implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "date_creation")
    private Instant dateCreation;

    @Column(name = "date_suppression")
    private Instant dateSuppression;

    @Column(name = "etat")
    private Boolean etat;

    @Column(name = "id_user_insert")
    private Long idUserInsert;


    @Column(name = "id_user_delete")
    private Long idUserDelete;

    @Column(name = "forfait_id", nullable = false)
    private Long forfaitId;

    @ManyToOne
    @JsonIgnoreProperties("typeBeneficiaireForfait")
    private TypeBeneficiaire typeBeneficiaire;

    // jhipster-needle-entity-add-field - JHipster will add fields here
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public TypeBeneficiaireForfait id(Long id) {
        this.id = id;
        return this;
    }

    public Instant getDateCreation() {
        return this.dateCreation;
    }

    public TypeBeneficiaireForfait dateCreation(Instant dateCreation) {
        this.dateCreation = dateCreation;
        return this;
    }

    public void setDateCreation(Instant dateCreation) {
        this.dateCreation = dateCreation;
    }

    public Instant getDateSuppression() {
        return this.dateSuppression;
    }

    public TypeBeneficiaireForfait dateSuppression(Instant dateSuppression) {
        this.dateSuppression = dateSuppression;
        return this;
    }

    public void setDateSuppression(Instant dateSuppression) {
        this.dateSuppression = dateSuppression;
    }

    public Boolean getEtat() {
        return this.etat;
    }

    public TypeBeneficiaireForfait etat(Boolean etat) {
        this.etat = etat;
        return this;
    }

    public void setEtat(Boolean etat) {
        this.etat = etat;
    }

    public Long getIdUserInsert() {
        return this.idUserInsert;
    }

    public TypeBeneficiaireForfait idUserInsert(Long idUserInsert) {
        this.idUserInsert = idUserInsert;
        return this;
    }

    public void setIdUserInsert(Long idUserInsert) {
        this.idUserInsert = idUserInsert;
    }

    public Long getIdUserDelete() {
        return this.idUserDelete;
    }

    public TypeBeneficiaireForfait idUserDelete(Long idUserDelete) {
        this.idUserDelete = idUserDelete;
        return this;
    }

    public void setIdUserDelete(Long idUserDelete) {
        this.idUserDelete = idUserDelete;
    }

    public TypeBeneficiaire getTypeBeneficiaire() {
        return this.typeBeneficiaire;
    }

    public TypeBeneficiaireForfait typeBeneficiaire(TypeBeneficiaire typeBeneficiaire) {
        this.setTypeBeneficiaire(typeBeneficiaire);
        return this;
    }

    public void setTypeBeneficiaire(TypeBeneficiaire typeBeneficiaire) {
        this.typeBeneficiaire = typeBeneficiaire;
    }

    public Long getForfaitId() {
        return forfaitId;
    }

    public TypeBeneficiaireForfait forfaitId(Long forfaitId) {
        this.forfaitId = forfaitId;
        return this;
    }

    public void setForfaitId(Long forfaitId) {
        this.forfaitId = forfaitId;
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
          TypeBeneficiaireForfait typeBeneficiaireForfait = (TypeBeneficiaireForfait) o;
          if (typeBeneficiaireForfait.getId() == null || getId() == null) {
              return false;
          }
          return Objects.equals(getId(), typeBeneficiaireForfait.getId());
      }

      @Override
      public int hashCode() {
          return Objects.hashCode(getId());
      }

      @Override
      public String toString() {
          return "TypeBeneficiaireForfait{" +
              "id=" + getId() +
              "}";
      }

}
