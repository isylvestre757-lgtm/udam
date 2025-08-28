package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the PaquetSoinServiceOffertAvecDetailsServiceDto.
 */
public class ForfaitPrestationAvecDetailsPrestationDto implements Serializable {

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

    private Long forfaitPrestationId;

    private String libellePrestation;

    // private String typeService;

    private ForfaitDTO forfait;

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

    public Long getTauxCouverture() {
        return tauxCouverture;
    }

    public void setTauxCouverture(Long tauxCouverture) {
        this.tauxCouverture = tauxCouverture;
    }

    public Long getForfaitPrestationId() {
        return forfaitPrestationId;
    }

    public void setForfaitPrestationId(Long forfaitPrestationId) {
        this.forfaitPrestationId = forfaitPrestationId;
    }

    public String getLibellePrestation() {
        return libellePrestation;
    }

    public void setLibellePrestation(String libellePrestation) {
        this.libellePrestation = libellePrestation;
    }

    public ForfaitDTO getForfait() {
        return forfait;
    }

    public void setForfait(ForfaitDTO forfait) {
        this.forfait = forfait;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ForfaitPrestationAvecDetailsPrestationDto)) {
            return false;
        }

        ForfaitPrestationAvecDetailsPrestationDto paquetSoinServiceOffertDTO = (ForfaitPrestationAvecDetailsPrestationDto) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, paquetSoinServiceOffertDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore

    @Override
    public String toString() {
        return "ForfaitPrestationAvecDetailsPrestationDto{" +
            "id=" + id +
            ", dateCreation=" + dateCreation +
            ", dateSuppression=" + dateSuppression +
            ", etat=" + etat +
            ", idUserInsert=" + idUserInsert +
            ", idUserDelete=" + idUserDelete +
            ", dureePlafond=" + dureePlafond +
            ", plafondActe=" + plafondActe +
            ", plafondParPeriode=" + plafondParPeriode +
            ", tauxCouverture=" + tauxCouverture +
            ", forfaitPrestationId=" + forfaitPrestationId +
            ", libellePrestation='" + libellePrestation + '\'' +
            ", forfait=" + forfait +
            '}';
    }
}
