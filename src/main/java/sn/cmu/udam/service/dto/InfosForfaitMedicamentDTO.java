package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;


/**
 * A DTO for the {@link sn.cmu.udam.domain.ForfaitMedicament} entity.
 */
public class InfosForfaitMedicamentDTO implements Serializable {
    private Long id;

    private Instant dateCreation;

    private Instant dateSuppression;

    private Boolean etat;

    private Long userInsertId;

    private Long userDeleteId;

    private ForfaitDTO forfait;

    private Long medicamentId;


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

    public Long getUserInsertId() {
        return userInsertId;
    }

    public void setUserInsertId(Long userInsertId) {
        this.userInsertId = userInsertId;
    }

    public Long getUserDeleteId() {
        return userDeleteId;
    }

    public void setUserDeleteId(Long userDeleteId) {
        this.userDeleteId = userDeleteId;
    }

    public Boolean getEtat() {
        return etat;
    }

    public void setEtat(Boolean etat) {
        this.etat = etat;
    }

    public Long getMedicamentId() {
        return medicamentId;
    }

    public void setMedicamentId(Long medicamentId) {
        this.medicamentId = medicamentId;
    }

    public ForfaitDTO getForfait() {
        return forfait;
    }

    public void setForfait (ForfaitDTO forfait) {
        this.forfait = forfait;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ForfaitMedicamentDTO)) {
            return false;
        }

        InfosForfaitMedicamentDTO forfaitMedicamentDTO = (InfosForfaitMedicamentDTO) o;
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
        return "InfosForfaitMedicamentDTO{" +
            "id=" + id +
            ", dateCreation=" + dateCreation +
            ", dateSuppression=" + dateSuppression +
            ", etat=" + etat +
            ", userInsertId=" + userInsertId +
            ", userDeleteId=" + userDeleteId +
            ", medicament =" + medicamentId +
            ", forfait=" + forfait +
            '}';
    }

}
