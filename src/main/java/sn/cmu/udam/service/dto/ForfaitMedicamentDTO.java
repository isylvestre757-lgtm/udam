package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link sn.cmu.udam.domain.ForfaitMedicament} entity.
 */
public class ForfaitMedicamentDTO implements Serializable {

    private Long id;

    private Instant dateCreation;

    private Instant dateSuppression;

    private Boolean etat;

    private Long userInsertId;

    private Long userDeleteId;

    private Long tauxCouverture;

    private Long forfaitMedicamentId;

    private ForfaitDTO forfait;

    private MedicamentDTO medicament;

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

    public Boolean getEtat() {
        return etat;
    }

    public void setEtat(Boolean etat) {
        this.etat = etat;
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

    public Long getForfaitMedicamentId() {
        return forfaitMedicamentId;
    }

    public void setForfaitMedicamentId(Long forfaitMedicamentId) {
        this.forfaitMedicamentId = forfaitMedicamentId;
    }

    public ForfaitDTO getForfait() {
        return forfait;
    }

    public void setTauxCouverture(Long tauxCouverture) {
        this.tauxCouverture = tauxCouverture;
    }

    public MedicamentDTO getMedicament() {
        return medicament;
    }

    public void setMedicament(MedicamentDTO medicament) {
        this.medicament = medicament;
    }

    /**
     * @return the tauxCouverture
     */
    public Long getTauxCouverture() {
        return tauxCouverture;
    }

    public Long getMedicamentId() {
        return medicamentId;
    }

    public void setMedicamentId(Long medicamentId) {
        this.medicamentId = medicamentId;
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

        ForfaitMedicamentDTO forfaitMedicamentDTO = (ForfaitMedicamentDTO) o;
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
        return "ForfaitMedicamentDTO{" +
            "id=" + id +
            ", dateCreation=" + dateCreation +
            ", dateSuppression=" + dateSuppression +
            ", etat=" + etat +
            ", userInsertId=" + userInsertId +
            ", userDeleteId=" + userDeleteId +
            ", medicamentId=" + medicamentId +
            ", medicament =" + medicament +
            ", forfait=" + forfait +
            ", medicament=" + medicament +

            '}';
    }
}
