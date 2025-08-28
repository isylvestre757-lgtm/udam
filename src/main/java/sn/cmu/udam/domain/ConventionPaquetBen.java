package sn.cmu.udam.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import javax.persistence.*;
import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Objects;

;

/**
 * A ConventionPaquetBen.
 */
@Entity
@Table(name = "convention_paquetBen")
public class ConventionPaquetBen implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "date_creation")
    private LocalDate dateCreation;

    @Column(name = "date_suppression")
    private Instant dateSuppression;

    @Column(name = "etat")
    private Boolean etat;

    @Column(name = "id_user_insert")
    private Long idUserInsert;


    @Column(name = "id_user_delete")
    private Long idUserDelete;

    @Column(name = "paquet_ben_id", nullable = false)
    private Long paquetBenId;

    @Column(name = "type_benf_id")
    private Long idTB;

    @ManyToOne
    @JsonIgnoreProperties("conventionPaquetBen")
    private Convention convention;

    // jhipster-needle-entity-add-field - JHipster will add fields here
    public Long getId() {
        return id;
    }



    public void setId(Long id) {
        this.id = id;
    }

    public Long getIdTB() {
        return idTB;
    }

    public void setIdTB(Long idTB) {
        this.idTB = idTB;
    }

    public ConventionPaquetBen id(Long id) {
        this.id = id;
        return this;
    }

    public LocalDate getDateCreation() {
        return this.dateCreation;
    }

    public ConventionPaquetBen dateCreation(LocalDate dateCreation) {
        this.dateCreation = dateCreation;
        return this;
    }

    public void setDateCreation(LocalDate dateCreation) {
        this.dateCreation = dateCreation;
    }

    public Instant getDateSuppression() {
        return this.dateSuppression;
    }

    public ConventionPaquetBen dateSuppression(Instant dateSuppression) {
        this.dateSuppression = dateSuppression;
        return this;
    }

    public void setDateSuppression(Instant dateSuppression) {
        this.dateSuppression = dateSuppression;
    }

    public Boolean getEtat() {
        return this.etat;
    }

    public ConventionPaquetBen etat(Boolean etat) {
        this.etat = etat;
        return this;
    }

    public void setEtat(Boolean etat) {
        this.etat = etat;
    }

    public Long getIdUserInsert() {
        return this.idUserInsert;
    }

    public ConventionPaquetBen idUserInsert(Long idUserInsert) {
        this.idUserInsert = idUserInsert;
        return this;
    }

    public void setIdUserInsert(Long idUserInsert) {
        this.idUserInsert = idUserInsert;
    }

    public Long getIdUserDelete() {
        return this.idUserDelete;
    }

    public ConventionPaquetBen idUserDelete(Long idUserDelete) {
        this.idUserDelete = idUserDelete;
        return this;
    }

    public void setIdUserDelete(Long idUserDelete) {
        this.idUserDelete = idUserDelete;
    }

    public Convention getConvention() {
        return this.convention;
    }

    public void setConvention(Convention convention) {
        this.convention = convention;
    }

    public Long getPaquetBenId() {
        return paquetBenId;
    }

    public ConventionPaquetBen paquetBenId(Long paquetBenId) {
        this.paquetBenId = paquetBenId;
        return this;
    }

    public void setPaquetBenId(Long paquetBenId) {
        this.paquetBenId = paquetBenId;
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
          ConventionPaquetBen conventionPaquetBen = (ConventionPaquetBen) o;
          if (conventionPaquetBen.getId() == null || getId() == null) {
              return false;
          }
          return Objects.equals(getId(), conventionPaquetBen.getId());
      }

      @Override
      public int hashCode() {
          return Objects.hashCode(getId());
      }

      @Override
      public String toString() {
          return "ConventionPaquetBen{" +
              "id=" + getId() +
              "}";
      }

}
