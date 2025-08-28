package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the PaquetSoinUnitePrestationAvecDetailsServiceDto.
 */
public class PaquetSoinUnitePrestationAvecDetailsUniteDto implements Serializable {

    private Long id;

    private Instant dateCreation;

    private Instant dateSuppression;

    private Boolean etat;

    private Long idUserInsert;

    private Long idUserDelete;

    private Double dureePlafond;

    private Double plafondActe;

    private Integer plafondParPeriode;

    private Long tauxCouverture;

    private Long uniteId;

    private String libelleUnite;

    private PaquetSoinDTO paquetSoin;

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

    public String getLibelleUnite() {
        return libelleUnite;
    }

    public void setLibelleUnite(String libelleUnite) {
        this.libelleUnite = libelleUnite;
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
        if (!(o instanceof PaquetSoinUnitePrestationAvecDetailsUniteDto)) {
            return false;
        }

        PaquetSoinUnitePrestationAvecDetailsUniteDto paquetSoinUnitePrestationDTO = (PaquetSoinUnitePrestationAvecDetailsUniteDto) o;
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
        return "PaquetSoinUnitePrestationAvecDetailsServiceDto{" +
            "id=" + getId() +
            ", dureePlafond=" + getDureePlafond() +
            ", plafondActe=" + getPlafondActe() +
            ", plafondParPeriode=" + getPlafondParPeriode() +
            ", paquetSoin=" + getPaquetSoin() +
            ", paquetSoin=" + getPaquetSoin() +
            "}";
    }
}
