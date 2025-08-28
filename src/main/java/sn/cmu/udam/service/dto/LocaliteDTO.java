package sn.cmu.udam.service.dto;

import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

/**
 * A DTO for the Localite entity.
 */
public class LocaliteDTO implements Serializable {

    private Long id;

    @NotNull
    private String code;

    @NotNull
    private String libelle;

    private Long niveau;

    private LocalDate insertDate;

    private LocalDate updateDate;

    private Long insertUserId;

    private Long updateUserId;

    private Long version;

    private Long ordre;

    private Boolean estParDefaut;

    private LocaliteDTO localiteRattachement;

    private Long paysId;

    private sn.cmu.udam.service.dto.TypeLocaliteDTO type;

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

    public Long getNiveau() {
        return niveau;
    }

    public void setNiveau(Long niveau) {
        this.niveau = niveau;
    }

    public LocalDate getInsertDate() {
        return insertDate;
    }

    public void setInsertDate(LocalDate insertDate) {
        this.insertDate = insertDate;
    }

    public LocalDate getUpdateDate() {
        return updateDate;
    }

    public void setUpdateDate(LocalDate updateDate) {
        this.updateDate = updateDate;
    }

    public Long getInsertUserId() {
        return insertUserId;
    }

    public void setInsertUserId(Long insertUserId) {
        this.insertUserId = insertUserId;
    }

    public Long getUpdateUserId() {
        return updateUserId;
    }

    public void setUpdateUserId(Long updateUserId) {
        this.updateUserId = updateUserId;
    }

    public Long getVersion() {
        return version;
    }

    public void setVersion(Long version) {
        this.version = version;
    }

    public Long getOrdre() {
        return ordre;
    }

    public void setOrdre(Long ordre) {
        this.ordre = ordre;
    }

    public Boolean isEstParDefaut() {
        return estParDefaut;
    }

    public void setEstParDefaut(Boolean estParDefaut) {
        this.estParDefaut = estParDefaut;
    }




    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        LocaliteDTO localiteDTO = (LocaliteDTO) o;
        if (localiteDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), localiteDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "LocaliteDTO{" +
            "id=" + getId() +
            ", code='" + getCode() + "'" +
            ", libelle='" + getLibelle() + "'" +
            ", niveau=" + getNiveau() +
            ", insertDate='" + getInsertDate() + "'" +
            ", updateDate='" + getUpdateDate() + "'" +
            ", insertUserId=" + getInsertUserId() +
            ", updateUserId=" + getUpdateUserId() +
            ", version=" + getVersion() +
            ", ordre=" + getOrdre() +
            ", estParDefaut='" + isEstParDefaut() + "'" +
            ", localiteRattachement=" + getLocaliteRattachement() +
            ", pays=" + getPaysId() +
            ", type=" + getType() +
            "}";
    }

    /**
     * @return the estParDefaut
     */
    public Boolean getEstParDefaut() {
        return estParDefaut;
    }

    /**
     * @return the localiteRattachement
     */
    public LocaliteDTO getLocaliteRattachement() {
        return localiteRattachement;
    }

    /**
     * @param localiteRattachement the localiteRattachement to set
     */
    public void setLocaliteRattachement(LocaliteDTO localiteRattachement) {
        this.localiteRattachement = localiteRattachement;
    }



    /**
     * @return the type
     */
    public sn.cmu.udam.service.dto.TypeLocaliteDTO getType() {
        return type;
    }

    /**
     * @param type the type to set
     */
    public void setType(sn.cmu.udam.service.dto.TypeLocaliteDTO type) {
        this.type = type;
    }

    /**
     * @return the paysId
     */
    public Long getPaysId() {
        return paysId;
    }

    /**
     * @param paysId the paysId to set
     */
    public void setPaysId(Long paysId) {
        this.paysId = paysId;
    }
}
