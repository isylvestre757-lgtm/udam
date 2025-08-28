package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link sn.cmu.udam.domain.Intervalle} entity.
 */
public class IntervalleDTO implements Serializable {

    private Long id;

    private String libelle;

    private Integer nbrMembreMin;

    private Integer nbrMembreMax;

    private Double prixUnitraire;

    private Long structureId;

    
    private TypeCotisationDTO typeCotisation;

    private Long userInsertId;

    private Long userUpdateId;

    private Instant dateInsert;

    private Instant dateUpdate;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

public Integer getNbrMembreMin() {
        return nbrMembreMin;
    }

    public void setNbrMembreMin(Integer nbrMembreMin) {
        this.nbrMembreMin = nbrMembreMin;
    }

    public Integer getNbrMembreMax() {
        return nbrMembreMax;
    }

    public void setNbrMembreMax(Integer nbrMembreMax) {
        this.nbrMembreMax = nbrMembreMax;
    }

    public Double getPrixUnitraire() {
        return prixUnitraire;
    }

    public void setPrixUnitraire(Double prixUnitraire) {
        this.prixUnitraire = prixUnitraire;
    }

    public Long getStructureId() {
        return structureId;
    }

    public void setStructureId(Long structureId) {
        this.structureId = structureId;
    }

    
    public TypeCotisationDTO getTypeCotisation() {
        return typeCotisation;
    }

    public void setTypeCotisation(TypeCotisationDTO typeCotisation) {
        this.typeCotisation = typeCotisation;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof IntervalleDTO)) {
            return false;
        }

        IntervalleDTO intervalleDTO = (IntervalleDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, intervalleDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "IntervalleDTO{" +
            "id=" + getId() +
            ", nbrMembreMin=" + getNbrMembreMin() +
            ", nbrMembreMax=" + getNbrMembreMax() +
            ", prixUnitraire=" + getPrixUnitraire() +
            ", structureId=" + getStructureId() +
            ", typeCotisation=" + getTypeCotisation() +
            ", userInsertId=" + getUserInsertId() +
            ", userUpdateId=" + getUserUpdateId() +
            ", dateInsert='" + getDateInsert() + "'" +
            ", dateUpdate='" + getDateUpdate() + "'" +
            "}";
    }
}
