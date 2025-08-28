package sn.cmu.udam.service.dto;

import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Objects;


/**
 * A DTO for the {@link sn.cmu.udam.domain.PaquetSoin} entity.
 */
public class InfosPaquetSoinDto implements Serializable {

    private Long id;

    private String code;

    private String libelle;

    private Long taux;

    private Instant dateInsert;


    private Long userInsertId;

    private Instant dateUpdate;

    private Boolean etat;

    private Long userUpdateId;

    private PaquetSoinUnitePrestationDTO[] unitePrestationsChoisis;
    private InfosPaquetSoinUnitePrestationDto[] infosPaquetSoinUnitePrestation;

    @NotNull
    private Long typeStructureId;

    @NotNull
    private Long structureId;

    public Long getTaux() {
        return taux;
    }

    public void setTaux(Long taux) {
        this.taux = taux;
    }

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

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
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

    public Instant getDateInsert() {
        return dateInsert;
    }

    public void setDateInsert(Instant dateInsert) {
        this.dateInsert = dateInsert;
    }

    public Long getUserInsertId() {
        return userInsertId;
    }

    public void setUserInsertId(Long userInsertId) {
        this.userInsertId = userInsertId;
    }

    public Instant getDateUpdate() {
        return dateUpdate;
    }

    public void setDateUpdate(Instant dateUpdate) {
        this.dateUpdate = dateUpdate;
    }

    public Long getUserUpdateId() {
        return userUpdateId;
    }

    public void setUserUpdateId(Long userUpdateId) {
        this.userUpdateId = userUpdateId;
    }

    public Boolean getEtat() {
        return etat;
    }

    public void setEtat(Boolean etat) {
        this.etat = etat;
    }


    public Boolean isEtat() {
        return this.etat;
    }

    public PaquetSoinUnitePrestationDTO[] getUnitePrestationsChoisis() {
        return this.unitePrestationsChoisis;
    }

    public void setUnitePrestationsChoisis(PaquetSoinUnitePrestationDTO[] unitePrestationsChoisis) {
        this.unitePrestationsChoisis = unitePrestationsChoisis;
    }

    public InfosPaquetSoinUnitePrestationDto[] getInfosPaquetSoinUnitePrestation() {
        return this.infosPaquetSoinUnitePrestation;
    }

    public void setInfosPaquetSoinUnitePrestation(InfosPaquetSoinUnitePrestationDto[] infosPaquetSoinUnitePrestation) {
        this.infosPaquetSoinUnitePrestation = infosPaquetSoinUnitePrestation;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof InfosPaquetSoinDto)) {
            return false;
        }

        InfosPaquetSoinDto paquetSoinDTO = (InfosPaquetSoinDto) o;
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
        return "InfosPaquetSoinDto{" +
            "id=" + id +
            ", code='" + code + '\'' +
            ", libelle='" + libelle + '\'' +
            ", dateInsert=" + dateInsert +
            ", userInsertId=" + userInsertId +
            ", dateUpdate=" + dateUpdate +
            ", etat=" + etat +
            ", userUpdateId=" + userUpdateId +
            ", unitePrestationsChoisis=" + Arrays.toString(unitePrestationsChoisis) +
            ", infosPaquetSoinUnitePrestation=" + Arrays.toString(infosPaquetSoinUnitePrestation) +
            ", typeStructureId=" + typeStructureId +
            ", StructureId=" + getStructureId() +
            '}';
    }
}
