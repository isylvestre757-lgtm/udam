package sn.cmu.udam.domain;

import javax.persistence.*;
import java.io.Serializable;
import java.time.Instant;

/**
 * A PaquetSoinUnitePrestation.
 */
@Entity
@Table(name = "paquet_soin_unite_prestation")
public class PaquetSoinUnitePrestation implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "date_creation")
    private Instant dateCreation;

    @Column(name = "date_suppression")
    private Instant dateSuppression;

    @Column(name = "etat")
    private Boolean etat;

    @Column(name = "id_user_insert")
    private Long idUserInsert;


    @Column(name = "id_user_delete")
    private Long idUserDelete;

    @Column(name = "duree_plafond")
    private Double dureePlafond;

    @Column(name = "plafond_acte")
    private Double plafondActe;

    @Column(name = "plafond_par_periode")
    private Integer plafondParPeriode;

    @Column(name = "taux_couverture")
    private Long tauxCouverture;

    @Column(name = "unite_id", nullable = false)
    private Long uniteId;

    @ManyToOne
    private PaquetSoin paquetSoin;

    // jhipster-needle-entity-add-field - JHipster will add fields here
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public PaquetSoinUnitePrestation id(Long id) {
        this.id = id;
        return this;
    }

    public Instant getDateCreation() {
        return this.dateCreation;
    }

    public PaquetSoinUnitePrestation dateCreation(Instant dateCreation) {
        this.dateCreation = dateCreation;
        return this;
    }

    public void setDateCreation(Instant dateCreation) {
        this.dateCreation = dateCreation;
    }

    public Instant getDateSuppression() {
        return this.dateSuppression;
    }

    public PaquetSoinUnitePrestation dateSuppression(Instant dateSuppression) {
        this.dateSuppression = dateSuppression;
        return this;
    }

    public void setDateSuppression(Instant dateSuppression) {
        this.dateSuppression = dateSuppression;
    }

    public Boolean getEtat() {
        return this.etat;
    }

    public PaquetSoinUnitePrestation etat(Boolean etat) {
        this.etat = etat;
        return this;
    }

    public void setEtat(Boolean etat) {
        this.etat = etat;
    }

    public Long getIdUserInsert() {
        return this.idUserInsert;
    }

    public PaquetSoinUnitePrestation idUserInsert(Long idUserInsert) {
        this.idUserInsert = idUserInsert;
        return this;
    }

    public void setIdUserInsert(Long idUserInsert) {
        this.idUserInsert = idUserInsert;
    }

    public Long getIdUserDelete() {
        return this.idUserDelete;
    }

    public PaquetSoinUnitePrestation idUserDelete(Long idUserDelete) {
        this.idUserDelete = idUserDelete;
        return this;
    }

    public void setIdUserDelete(Long idUserDelete) {
        this.idUserDelete = idUserDelete;
    }

    public Double getDureePlafond() {
        return this.dureePlafond;
    }

    public PaquetSoinUnitePrestation dureePlafond(Double dureePlafond) {
        this.dureePlafond = dureePlafond;
        return this;
    }

    public void setDureePlafond(Double dureePlafond) {
        this.dureePlafond = dureePlafond;
    }

    public Double getPlafondActe() {
        return this.plafondActe;
    }

    public PaquetSoinUnitePrestation plafondActe(Double plafondActe) {
        this.plafondActe = plafondActe;
        return this;
    }

    public void setPlafondActe(Double plafondActe) {
        this.plafondActe = plafondActe;
    }

    public Integer getPlafondParPeriode() {
        return this.plafondParPeriode;
    }

    public PaquetSoinUnitePrestation plafondParPeriode(Integer plafondParPeriode) {
        this.plafondParPeriode = plafondParPeriode;
        return this;
    }

    public void setPlafondParPeriode(Integer plafondParPeriode) {
        this.plafondParPeriode = plafondParPeriode;
    }

    public Long getTauxCouverture() {
        return tauxCouverture;
    }

    public PaquetSoinUnitePrestation tauxCouverture(Long tauxCouverture) {
        this.tauxCouverture = tauxCouverture;
        return this;
    }

    public void setTauxCouverture(Long tauxCouverture) {
        this.tauxCouverture = tauxCouverture;
    }

    public Long getUniteId() {
        return uniteId;
    }

    public PaquetSoinUnitePrestation uniteId(Long uniteId) {
        this.uniteId = uniteId;
        return this;
    }

    public void setUniteId(Long uniteId) {
        this.uniteId = uniteId;
    }

    public PaquetSoin getPaquetSoin() {
        return this.paquetSoin;
    }

    public PaquetSoinUnitePrestation paquetSoin(PaquetSoin paquetSoin) {
        this.setPaquetSoin(paquetSoin);
        return this;
    }

    public void setPaquetSoin(PaquetSoin paquetSoin) {
        this.paquetSoin = paquetSoin;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PaquetSoinUnitePrestation)) {
            return false;
        }
        return id != null && id.equals(((PaquetSoinUnitePrestation) o).id);
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "PaquetSoinUnitePrestation{" +
            "id=" + getId() +
            ", dureePlafond=" + getDureePlafond() +
            ", plafondActe=" + getPlafondActe() +
            ", plafondParPeriode=" + getPlafondParPeriode() +
            "}";
    }
}
