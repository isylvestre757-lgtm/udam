package sn.cmu.udam.domain;

import javax.persistence.*;
import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;
import sn.cmu.udam.domain.Forfait;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;;

/**
 * A ForfaitMedicament.
 */
@Entity
@Table(name = "forfait_medicament")
public class ForfaitMedicament implements Serializable {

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

    @Column(name = "medicament_id", nullable = false)
    private Long medicamentId;

    @ManyToOne
    @JsonIgnoreProperties("forfaitMedicament")
    private Forfait forfait;

    // jhipster-needle-entity-add-field - JHipster will add fields here
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public ForfaitMedicament id(Long id) {
        this.id = id;
        return this;
    }

    public Instant getDateCreation() {
        return this.dateCreation;
    }

    public ForfaitMedicament dateCreation(Instant dateCreation) {
        this.dateCreation = dateCreation;
        return this;
    }

    public void setDateCreation(Instant dateCreation) {
        this.dateCreation = dateCreation;
    }

    public Instant getDateSuppression() {
        return this.dateSuppression;
    }

    public ForfaitMedicament dateSuppression(Instant dateSuppression) {
        this.dateSuppression = dateSuppression;
        return this;
    }

    public void setDateSuppression(Instant dateSuppression) {
        this.dateSuppression = dateSuppression;
    }

    public Boolean getEtat() {
        return this.etat;
    }

    public ForfaitMedicament etat(Boolean etat) {
        this.etat = etat;
        return this;
    }

    public void setEtat(Boolean etat) {
        this.etat = etat;
    }

    public Long getIdUserInsert() {
        return this.idUserInsert;
    }

    public ForfaitMedicament idUserInsert(Long idUserInsert) {
        this.idUserInsert = idUserInsert;
        return this;
    }

    public void setIdUserInsert(Long idUserInsert) {
        this.idUserInsert = idUserInsert;
    }

    public Long getIdUserDelete() {
        return this.idUserDelete;
    }

    public ForfaitMedicament idUserDelete(Long idUserDelete) {
        this.idUserDelete = idUserDelete;
        return this;
    }

    public void setIdUserDelete(Long idUserDelete) {
        this.idUserDelete = idUserDelete;
    }

    public Forfait getForfait() {
        return this.forfait;
    }

    public ForfaitMedicament forfait(Forfait forfait) {
        this.setForfait(forfait);
        return this;
    }

    public void setForfait(Forfait forfait) {
        this.forfait = forfait;
    }

    public Long getMedicamentId() {
        return medicamentId;
    }

    public ForfaitMedicament medicamentId(Long medicamentId) {
        this.medicamentId = medicamentId;
        return this;
    }

    public void setMedicamentId(Long medicamentId) {
        this.medicamentId = medicamentId;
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
          ForfaitMedicament forfaitMedicament = (ForfaitMedicament) o;
          if (forfaitMedicament.getId() == null || getId() == null) {
              return false;
          }
          return Objects.equals(getId(), forfaitMedicament.getId());
      }

      @Override
      public int hashCode() {
          return Objects.hashCode(getId());
      }

      @Override
      public String toString() {
          return "ForfaitMedicament{" +
              "id=" + getId() +
              "}";
      }

}
