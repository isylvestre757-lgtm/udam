package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;


/**
 * A DTO for the {@link sn.cmu.udam.domain.ForfaitPrestation} entity.
 */
public class ForfaitPrestationDTO implements Serializable {
    private Long id;

    private Instant dateCreation;

    private Instant dateSuppression;

    private Boolean etat;

    private Long userInsertId;

    private Long userDeleteId;

    private ForfaitDTO forfait;

    private Long tauxCouverture;

    private PrestationDTO prestation;

    private Long prestationId;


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

    public PrestationDTO getPrestation() {
        return prestation;
    }

    public Long getPrestationId() {
        return prestationId;
    }

    public void setPrestationId(Long prestationId) {
        this.prestationId = prestationId;
    }

    public void setPrestation(PrestationDTO prestation) {
        this.prestation = prestation;
    }

    public ForfaitDTO getForfait() {
        return forfait;
    }

    public void setForfait (ForfaitDTO forfait) {
        this.forfait = forfait;
    }

    public Long getTauxCouverture() {
        return tauxCouverture;
    }

    public void setTauxCouverture(Long tauxCouverture) {
        this.tauxCouverture = tauxCouverture;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ForfaitPrestationDTO)) {
            return false;
        }

        ForfaitPrestationDTO forfaitPrestationDTO = (ForfaitPrestationDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, forfaitPrestationDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore

    @Override
    public String toString() {
        return "ForfaitPrestationDTO{" +
            "id=" + id +
            ", dateCreation=" + dateCreation +
            ", dateSuppression=" + dateSuppression +
            ", etat=" + etat +
            ", userInsertId=" + userInsertId +
            ", userDeleteId=" + userDeleteId +
            ", prestationId=" + prestationId +
            ", prestation =" + prestation +
            ", prestationId=" + prestationId +
            ", forfait=" + forfait +
            '}';
    }


}
