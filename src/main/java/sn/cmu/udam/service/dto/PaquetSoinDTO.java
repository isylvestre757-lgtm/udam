package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link sn.cmu.udam.domain.PaquetSoin} entity.
 */
public class PaquetSoinDTO implements Serializable {

    private Long id;

    private Long typeStructureId;

    private Long structureId;

    private Long userInsertId;

    private Long userUpdateId;

    private Instant dateInsert;

    private Instant dateUpdate;

    private String libelle;

    private String code;

    private Long taux;


    private Boolean etat;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getTypeStructureId() {
        return typeStructureId;
    }

    public void setTypeStructureId(Long typeStructureId) {
        this.typeStructureId = typeStructureId;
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

    public Long getTaux() {

        return taux;
    }

    public void setTaux(Long taux) {
        this.taux = taux;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public Boolean getEtat() {
        return etat;
    }

    public void setEtat(Boolean etat) {
        this.etat = etat;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PaquetSoinDTO)) {
            return false;
        }

        PaquetSoinDTO paquetSoinDTO = (PaquetSoinDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, paquetSoinDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "PaquetSoinDTO{" +
            "id=" + getId() +
            ", typeStructureId=" + getTypeStructureId() +
            ", StructureId=" + getStructureId() +
            ", userInsertId=" + getUserInsertId() +
            ", userUpdateId=" + getUserUpdateId() +
            ", dateInsert='" + getDateInsert() + "'" +
            ", dateUpdate='" + getDateUpdate() + "'" +
            ", libelle='" + getLibelle() + "'" +
            ", code='" + getCode() + "'" +
            ", etat='" + getEtat() + "'" +
            "}";
    }
}
