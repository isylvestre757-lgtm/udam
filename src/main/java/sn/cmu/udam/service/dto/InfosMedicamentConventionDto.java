package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link sn.cmu.udam.domain.ForfaitMedicament} entity.
 */
public class InfosMedicamentConventionDto implements Serializable {

    private Long id;

    private Instant dateCreation;

    private Instant dateSuppression;

    private Boolean etat;

    private Long idUserInsert;

    private Long idUserDelete;

    private Long forfaitMedicamentId;

    private ConventionDTO convention;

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

    public Long getForfaitMedicamentId() {
        return forfaitMedicamentId;
    }

    public void setForfaitMedicamentId(Long forfaitMedicamentId) {
        this.forfaitMedicamentId = forfaitMedicamentId;
    }

    public ConventionDTO getConvention() {
        return convention;
    }

    public void setConvention(ConventionDTO convention) {
        this.convention = convention;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ForfaitMedicamentDTO)) {
            return false;
        }

        InfosMedicamentConventionDto forfaitMedicamentDTO = (InfosMedicamentConventionDto) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, forfaitMedicamentDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore


    @Override
    public String toString() {
        return "InfosMedicamentConventionDto{" +
            "id=" + id +
            ", dateCreation=" + dateCreation +
            ", dateSuppression=" + dateSuppression +
            ", etat=" + etat +
            ", idUserInsert=" + idUserInsert +
            ", idUserDelete=" + idUserDelete +
            ", forfaitMedicamentId=" + forfaitMedicamentId +
            ", convention=" + convention +
            '}';
    }
}
