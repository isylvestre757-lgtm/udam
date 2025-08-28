package sn.cmu.udam.domain;

import java.io.Serializable;
import java.time.Instant;
import javax.persistence.*;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Option.
 */
@Entity
@Table(name = "jhi_option")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class Option implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "libelle")
    private String libelle;

    @Column(name = "delai_observation")
    private Integer delaiObservation;

    @Column(name = "structure_id")
    private Long structureId;

    @Column(name = "user_insert_id")
    private Long userInsertId;

    @Column(name = "user_update_id")
    private Long userUpdateId;

    @Column(name = "date_insert")
    private Instant dateInsert;

    @Column(name = "date_update")
    private Instant dateUpdate;

    // jhipster-needle-entity-add-field - JHipster will add fields here
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Option id(Long id) {
        this.id = id;
        return this;
    }

    public String getLibelle() {
        return this.libelle;
    }

    public Option libelle(String libelle) {
        this.libelle = libelle;
        return this;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public Integer getDelaiObservation() {
        return this.delaiObservation;
    }

    public Option delaiObservation(Integer delaiObservation) {
        this.delaiObservation = delaiObservation;
        return this;
    }

    public void setDelaiObservation(Integer delaiObservation) {
        this.delaiObservation = delaiObservation;
    }

    public Long getStructureId() {
        return this.structureId;
    }

    public Option structureId(Long structureId) {
        this.structureId = structureId;
        return this;
    }

    public void setStructureId(Long structureId) {
        this.structureId = structureId;
    }

    public Long getUserInsertId() {
        return this.userInsertId;
    }

    public Option userInsertId(Long userInsertId) {
        this.userInsertId = userInsertId;
        return this;
    }

    public void setUserInsertId(Long userInsertId) {
        this.userInsertId = userInsertId;
    }

    public Long getUserUpdateId() {
        return this.userUpdateId;
    }

    public Option userUpdateId(Long userUpdateId) {
        this.userUpdateId = userUpdateId;
        return this;
    }

    public void setUserUpdateId(Long userUpdateId) {
        this.userUpdateId = userUpdateId;
    }

    public Instant getDateInsert() {
        return this.dateInsert;
    }

    public Option dateInsert(Instant dateInsert) {
        this.dateInsert = dateInsert;
        return this;
    }

    public void setDateInsert(Instant dateInsert) {
        this.dateInsert = dateInsert;
    }

    public Instant getDateUpdate() {
        return this.dateUpdate;
    }

    public Option dateUpdate(Instant dateUpdate) {
        this.dateUpdate = dateUpdate;
        return this;
    }

    public void setDateUpdate(Instant dateUpdate) {
        this.dateUpdate = dateUpdate;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Option)) {
            return false;
        }
        return id != null && id.equals(((Option) o).id);
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Option{" +
            "id=" + getId() +
            ", libelle='" + getLibelle() + "'" +
            ", delaiObservation=" + getDelaiObservation() +
            ", structureId=" + getStructureId() +
            ", userInsertId=" + getUserInsertId() +
            ", userUpdateId=" + getUserUpdateId() +
            ", dateInsert='" + getDateInsert() + "'" +
            ", dateUpdate='" + getDateUpdate() + "'" +
            "}";
    }
}
