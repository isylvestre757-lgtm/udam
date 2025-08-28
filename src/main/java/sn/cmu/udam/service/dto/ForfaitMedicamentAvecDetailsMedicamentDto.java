package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the PaquetSoinServiceOffertAvecDetailsServiceDto.
 */
public class ForfaitMedicamentAvecDetailsMedicamentDto implements Serializable {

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

    private Long forfaitMedicamentId;

    private String libelleService;

    private String typeService;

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

    public Long getForfaitMedicamentId() {
        return forfaitMedicamentId;
    }

    public void setForfaitMedicamentId(Long forfaitMedicamentId) {
        this.forfaitMedicamentId = forfaitMedicamentId;
    }

    public ForfaitDTO getForfait() {
        return forfait;
    }

    public void setForfait(ForfaitDTO forfait) {
        this.forfait = forfait;
    }

    public String getLibelleService() {
        return libelleService;
    }

    public void setLibelleService(String libelleService) {
        this.libelleService = libelleService;
    }

    public String getTypeService() {
        return typeService;
    }

    public void setTypeService(String typeService) {
        this.typeService = typeService;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ForfaitMedicamentAvecDetailsMedicamentDto)) {
            return false;
        }

        ForfaitMedicamentAvecDetailsMedicamentDto paquetSoinServiceOffertDTO = (ForfaitMedicamentAvecDetailsMedicamentDto) o;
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
        return "ForfaitMedicamentAvecDetailsMedicamentDto{" +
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
            ", forfaitMedicamentId=" + forfaitMedicamentId +
            ", libelleService='" + libelleService + '\'' +
            ", typeService='" + typeService + '\'' +
            ", forfait=" + forfait +
            '}';
    }
}
