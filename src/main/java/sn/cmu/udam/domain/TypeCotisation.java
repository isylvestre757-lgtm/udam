package sn.cmu.udam.domain;

import java.io.Serializable;
import java.time.Instant;
import javax.persistence.*;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A TypeCotisation.
 */
@Entity
@Table(name = "type_cotisation")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class TypeCotisation implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nbreJours")
    private Integer nbreJours;

    @Column(name = "delaiObservation")
    private Integer delaiObservation;

    @Column(name = "code")
    private String code;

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

    @ManyToOne
    private Intervalle intervalle;

    @ManyToOne
    private Option option;

    // jhipster-needle-entity-add-field - JHipster will add fields here
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public TypeCotisation id(Long id) {
        this.id = id;
        return this;
    }

    public String getCode() {
        return this.code;
    }

    public TypeCotisation code(String code) {
        this.code = code;
        return this;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public Integer getNbreJours() {
        return this.nbreJours;
    }

    public void setNbreJours(Integer nbreJours) {
        this.nbreJours = nbreJours;
    }

    public Integer getDelaiObservation() {
        return this.delaiObservation;
    }

    public void setDelaiObservation(Integer delaiObservation) {
        this.delaiObservation = delaiObservation;
    }

    public Long getStructureId() {
        return this.structureId;
    }

    public TypeCotisation structureId(Long structureId) {
        this.structureId = structureId;
        return this;
    }

    public void setStructureId(Long structureId) {
        this.structureId = structureId;
    }

    public Long getUserInsertId() {
        return this.userInsertId;
    }

    public TypeCotisation userInsertId(Long userInsertId) {
        this.userInsertId = userInsertId;
        return this;
    }

    public void setUserInsertId(Long userInsertId) {
        this.userInsertId = userInsertId;
    }

    public Long getUserUpdateId() {
        return this.userUpdateId;
    }

    public TypeCotisation userUpdateId(Long userUpdateId) {
        this.userUpdateId = userUpdateId;
        return this;
    }

    public void setUserUpdateId(Long userUpdateId) {
        this.userUpdateId = userUpdateId;
    }

    public Instant getDateInsert() {
        return this.dateInsert;
    }

    public TypeCotisation dateInsert(Instant dateInsert) {
        this.dateInsert = dateInsert;
        return this;
    }

    public void setDateInsert(Instant dateInsert) {
        this.dateInsert = dateInsert;
    }

    public Instant getDateUpdate() {
        return this.dateUpdate;
    }

    public TypeCotisation dateUpdate(Instant dateUpdate) {
        this.dateUpdate = dateUpdate;
        return this;
    }

    public void setDateUpdate(Instant dateUpdate) {
        this.dateUpdate = dateUpdate;
    }

    public Intervalle getIntervalle() {
        return this.intervalle;
    }

    public TypeCotisation intervalle(Intervalle intervalle) {
        this.setIntervalle(intervalle);
        return this;
    }

    public void setIntervalle(Intervalle intervalle) {
        this.intervalle = intervalle;
    }

    public Option getOption() {
        return this.option;
    }

    public TypeCotisation option(Option option) {
        this.setOption(option);
        return this;
    }

    public void setOption(Option option) {
        this.option = option;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and
    // setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TypeCotisation)) {
            return false;
        }
        return id != null && id.equals(((TypeCotisation) o).id);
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
        return "TypeCotisation{" +
                "id=" + getId() +
                ", code='" + getCode() + "'" +
                ", delaiObservation='" + getDelaiObservation() + "'" +
                ", nbreJours='" + getNbreJours() + "'" +
                ", structureId=" + getStructureId() +
                ", userInsertId=" + getUserInsertId() +
                ", userUpdateId=" + getUserUpdateId() +
                ", dateInsert='" + getDateInsert() + "'" +
                ", dateUpdate='" + getDateUpdate() + "'" +
                "}";
    }
}
