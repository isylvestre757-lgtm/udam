package sn.cmu.udam.domain;

import javax.persistence.*;
import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;
import sn.cmu.udam.domain.Forfait;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;;

/**
 * A ForfaitPrestation.
 */
@Entity
@Table(name = "forfait_prestation")
public class ForfaitPrestation implements Serializable {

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

    @Column(name = "prestation_id", nullable = false)
    private Long prestationId;

    @ManyToOne
  //  @JsonIgnoreProperties("forfaitPrestation")
    private Forfait forfait;

    // jhipster-needle-entity-add-field - JHipster will add fields here
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public ForfaitPrestation id(Long id) {
        this.id = id;
        return this;
    }

    public Instant getDateCreation() {
        return this.dateCreation;
    }

    public ForfaitPrestation dateCreation(Instant dateCreation) {
        this.dateCreation = dateCreation;
        return this;
    }

    public void setDateCreation(Instant dateCreation) {
        this.dateCreation = dateCreation;
    }

    public Instant getDateSuppression() {
        return this.dateSuppression;
    }

    public ForfaitPrestation dateSuppression(Instant dateSuppression) {
        this.dateSuppression = dateSuppression;
        return this;
    }

    public void setDateSuppression(Instant dateSuppression) {
        this.dateSuppression = dateSuppression;
    }

    public Boolean getEtat() {
        return this.etat;
    }

    public ForfaitPrestation etat(Boolean etat) {
        this.etat = etat;
        return this;
    }

    public void setEtat(Boolean etat) {
        this.etat = etat;
    }

    public Long getIdUserInsert() {
        return this.idUserInsert;
    }

    public ForfaitPrestation idUserInsert(Long idUserInsert) {
        this.idUserInsert = idUserInsert;
        return this;
    }

    public void setIdUserInsert(Long idUserInsert) {
        this.idUserInsert = idUserInsert;
    }

    public Long getIdUserDelete() {
        return this.idUserDelete;
    }

    public ForfaitPrestation idUserDelete(Long idUserDelete) {
        this.idUserDelete = idUserDelete;
        return this;
    }

    public void setIdUserDelete(Long idUserDelete) {
        this.idUserDelete = idUserDelete;
    }

    public Forfait getForfait() {
        return this.forfait;
    }

    public ForfaitPrestation forfait(Forfait forfait) {
        this.setForfait(forfait);
        return this;
    }

    public void setForfait(Forfait forfait) {
        this.forfait = forfait;
    }

    public Long getPrestationId() {
        return prestationId;
    }

    public ForfaitPrestation prestationId(Long prestationId) {
        this.prestationId = prestationId;
        return this;
    }

    public void setPrestationId(Long prestationId) {
        this.prestationId = prestationId;
    }


    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here, do not remove


    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ForfaitPrestation)) {
            return false;
        }
        return id != null && id.equals(((ForfaitPrestation) o).id);
    }


    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }
      @Override
      public String toString() {
          return "ForfaitPrestation{" +
              "id=" + getId() +
              "}";
      }

}
