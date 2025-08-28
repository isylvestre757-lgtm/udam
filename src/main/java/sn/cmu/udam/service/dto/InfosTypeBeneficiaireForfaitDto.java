package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link sn.cmu.udam.domain.PaquetSoinServiceOffert} entity.
 */
public class InfosTypeBeneficiaireForfaitDto implements Serializable {

    private Long id;

    private Instant dateCreation;

    private Instant dateSuppression;

    private Boolean etat;

    private Long idUserInsert;

    private Long idUserDelete;

    private Long forfaitId;

    private TypeBeneficiaireDTO typeBeneficiaire;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Instant getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(Instant dateCreation) {
        this.dateCreation = dateCreation;
    }

    public Instant getDateSuppression() {
        return dateSuppression;
    }

    public void setDateSuppression(Instant dateSuppression) {
        this.dateSuppression = dateSuppression;
    }

    public Boolean getEtat() {
        return etat;
    }

    public void setEtat(Boolean etat) {
        this.etat = etat;
    }

    public Long getIdUserInsert() {
        return this.idUserInsert;
    }

    public void setIdUserInsert(Long idUserInsert) {
        this.idUserInsert = idUserInsert;
    }

    public Long getIdUserDelete() {
        return this.idUserDelete;
    }

    public void setIdUserDelete(Long idUserDelete) {
        this.idUserDelete = idUserDelete;
    }

    public Long getForfaitId() {
        return forfaitId;
    }

    public void setForfaitId(Long forfaitId) {
        this.forfaitId = forfaitId;
    }

    public TypeBeneficiaireDTO getTypeBeneficiaire() {
        return typeBeneficiaire;
    }

    public void setTypeBeneficiaire(TypeBeneficiaireDTO typeBeneficiaire) {
        this.typeBeneficiaire = typeBeneficiaire;
    }

  

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore


    @Override
    public String toString() {
        return "InfosTypeBeneficiaireForfaitDto{" +
            "id=" + id +
            ", dateCreation=" + dateCreation +
            ", dateSuppression=" + dateSuppression +
            ", etat=" + etat +
            ", idUserInsert=" + idUserInsert +
            ", idUserDelete=" + idUserDelete +
            ", forfaitId=" + forfaitId +
            ", typeBeneficiaire=" + typeBeneficiaire +
            '}';
    }
}
