package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link sn.cmu.udam.domain.TypeCotisation} entity.
 */
public class TypeCotisationDTO implements Serializable {

    private Long id;

    private String code;

    private Integer nbreJours;

    private Integer delaiObservation;

    private Long structureId;

    private Long userInsertId;

    private Long userUpdateId;

    private Instant dateInsert;

    private Instant dateUpdate;

    private IntervalleDTO intervalle;

    private OptionDTO option;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCode() {
        return code;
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
        return structureId;
    }

    public void setStructureId(Long structureId) {
        this.structureId = structureId;
    }

    public Long getUserInsertId() {
        return userInsertId;
    }

    public void setUserInsertId(Long userInsertId) {
        this.userInsertId = userInsertId;
    }

    public Long getUserUpdateId() {
        return userUpdateId;
    }

    public void setUserUpdateId(Long userUpdateId) {
        this.userUpdateId = userUpdateId;
    }

    public Instant getDateInsert() {
        return dateInsert;
    }

    public void setDateInsert(Instant dateInsert) {
        this.dateInsert = dateInsert;
    }

    public Instant getDateUpdate() {
        return dateUpdate;
    }

    public void setDateUpdate(Instant dateUpdate) {
        this.dateUpdate = dateUpdate;
    }

    public IntervalleDTO getIntervalle() {
        return intervalle;
    }

    public void setIntervalle(IntervalleDTO intervalle) {
        this.intervalle = intervalle;
    }

    public OptionDTO getOption() {
        return option;
    }

    public void setOption(OptionDTO option) {
        this.option = option;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TypeCotisationDTO)) {
            return false;
        }

        TypeCotisationDTO typeCotisationDTO = (TypeCotisationDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, typeCotisationDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TypeCotisationDTO{" +
                "id=" + getId() +
                ", code='" + getCode() + "'" +
                ", structureId=" + getStructureId() +
                ", userInsertId=" + getUserInsertId() +
                ", userUpdateId=" + getUserUpdateId() +
                ", dateInsert='" + getDateInsert() + "'" +
                ", dateUpdate='" + getDateUpdate() + "'" +
                ", intervalle=" + getIntervalle() +
                ", option=" + getOption() +
                "}";
    }
}
