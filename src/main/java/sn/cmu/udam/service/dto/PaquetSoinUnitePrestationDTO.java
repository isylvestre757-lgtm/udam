package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link sn.cmu.udam.domain.PaquetSoinUnitePrestation} entity.
 */
public class PaquetSoinUnitePrestationDTO implements Serializable {

    private Long id;

    private Instant dateCreation;

    private Instant dateSuppression;

    private Boolean etat;

    private Long userInsertId;

    private Long userDeleteId;

    private Double dureePlafond;

    private Double plafondActe;

    private Integer plafondParPeriode;

    private Long tauxCouverture;

    private Long uniteId;

    private PaquetSoinDTO paquetSoin;

    private UnitePrestationDTO UnitePrestation;

    private boolean selectedInConvention;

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

    public UnitePrestationDTO getUnitePrestation() {
        return UnitePrestation;
    }

    public void setUnitePrestation(UnitePrestationDTO UnitePrestation) {
        this.UnitePrestation = UnitePrestation;
    }

    public boolean isSelectedInConvention() {
        return selectedInConvention;
    }

    public void setSelectedInConvention(boolean selectedInConvention) {
        this.selectedInConvention = selectedInConvention;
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

    public Double getDureePlafond() {
        return dureePlafond;
    }

    public void setDureePlafond(Double dureePlafond) {
        this.dureePlafond = dureePlafond;
    }

    public Double getPlafondActe() {
        return plafondActe;
    }

    public void setPlafondActe(Double plafondActe) {
        this.plafondActe = plafondActe;
    }

    public Integer getPlafondParPeriode() {
        return plafondParPeriode;
    }

    public void setPlafondParPeriode(Integer plafondParPeriode) {
        this.plafondParPeriode = plafondParPeriode;
    }

    /**
     * @return the tauxCouverture
     */
    public Long getTauxCouverture() {
        return tauxCouverture;
    }

    /**
     * @param tauxCouverture the tauxCouverture to set
     */
    public void setTauxCouverture(Long tauxCouverture) {
        this.tauxCouverture = tauxCouverture;
    }

    public Long getUniteId() {
        return uniteId;
    }

    public void setUniteId(Long uniteId) {
        this.uniteId = uniteId;
    }

    public PaquetSoinDTO getPaquetSoin() {
        return paquetSoin;
    }

    public void setPaquetSoin(PaquetSoinDTO paquetSoin) {
        this.paquetSoin = paquetSoin;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PaquetSoinUnitePrestationDTO)) {
            return false;
        }

        PaquetSoinUnitePrestationDTO paquetSoinUnitePrestationDTO = (PaquetSoinUnitePrestationDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, paquetSoinUnitePrestationDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore

    @Override
    public String toString() {
        return "PaquetSoinUnitePrestationDTO{" +
            "id=" + id +
            ", dateCreation=" + dateCreation +
            ", dateSuppression=" + dateSuppression +
            ", etat=" + etat +
            ", userInsertId=" + userInsertId +
            ", userDeleteId=" + userDeleteId +
            ", dureePlafond=" + dureePlafond +
            ", plafondActe=" + plafondActe +
            ", plafondParPeriode=" + plafondParPeriode +
            ", tauxCouverture=" + tauxCouverture +
            ", uniteId=" + uniteId +
            ", paquetSoin=" + paquetSoin +
            '}';
    }
}
