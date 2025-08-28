package sn.cmu.udam.domain;

import java.io.Serializable;
import java.time.Instant;
import javax.persistence.*;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Intervalle.
 */
@Entity
@Table(name = "intervalle")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class Intervalle implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "libellé")
    private String libelle;

    @Column(name = "nbr_membre_min")
    private Integer nbrMembreMin;

    @Column(name = "nbr_membre_max")
    private Integer nbrMembreMax;

    @Column(name = "prix_unitraire")
    private Double prixUnitraire;

    @Column(name = "structure_id")
    private Long structureId;

    @ManyToOne
    private TypeCotisation typeCotisation;
    

    @Column(name = "user_insert_id")
    private Long userInsertId;

    @Column(name = "user_update_id")
    private Long userUpdateId;

    @Column(name = "date_insert")
    private Instant dateInsert;

    @Column(name = "date_update")
    private Instant dateUpdate;

    // jhipster-needle-entity-add-field - JHipster will add fields here
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Intervalle id(Long id) {
        this.id = id;
        return this;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

public Integer getNbrMembreMin() {
        return this.nbrMembreMin;
    }

    public Intervalle nbrMembreMin(Integer nbrMembreMin) {
        this.nbrMembreMin = nbrMembreMin;
        return this;
    }

    public void setNbrMembreMin(Integer nbrMembreMin) {
        this.nbrMembreMin = nbrMembreMin;
    }

    public Integer getNbrMembreMax() {
        return this.nbrMembreMax;
    }

    public Intervalle nbrMembreMax(Integer nbrMembreMax) {
        this.nbrMembreMax = nbrMembreMax;
        return this;
    }

    public void setNbrMembreMax(Integer nbrMembreMax) {
        this.nbrMembreMax = nbrMembreMax;
    }

    public Double getPrixUnitraire() {
        return this.prixUnitraire;
    }

    public Intervalle prixUnitraire(Double prixUnitraire) {
        this.prixUnitraire = prixUnitraire;
        return this;
    }

    public void setPrixUnitraire(Double prixUnitraire) {
        this.prixUnitraire = prixUnitraire;
    }

    public Long getStructureId() {
        return this.structureId;
    }

    public Intervalle structureId(Long structureId) {
        this.structureId = structureId;
        return this;
    }

    
    public void setStructureId(Long structureId) {
        this.structureId = structureId;
    }

   

    public TypeCotisation getTypeCotisation() {
        return typeCotisation;
    }
    
    public void setTypeCotisation(TypeCotisation typeCotisation) {
        this.typeCotisation = typeCotisation;
    }
    

    public Long getUserInsertId() {
        return this.userInsertId;
    }

    public Intervalle userInsertId(Long userInsertId) {
        this.userInsertId = userInsertId;
        return this;
    }

    public void setUserInsertId(Long userInsertId) {
        this.userInsertId = userInsertId;
    }

    public Long getUserUpdateId() {
        return this.userUpdateId;
    }

    public Intervalle userUpdateId(Long userUpdateId) {
        this.userUpdateId = userUpdateId;
        return this;
    }

    public void setUserUpdateId(Long userUpdateId) {
        this.userUpdateId = userUpdateId;
    }

    public Instant getDateInsert() {
        return this.dateInsert;
    }

    public Intervalle dateInsert(Instant dateInsert) {
        this.dateInsert = dateInsert;
        return this;
    }

    public void setDateInsert(Instant dateInsert) {
        this.dateInsert = dateInsert;
    }

    public Instant getDateUpdate() {
        return this.dateUpdate;
    }

    public Intervalle dateUpdate(Instant dateUpdate) {
        this.dateUpdate = dateUpdate;
        return this;
    }

    public void setDateUpdate(Instant dateUpdate) {
        this.dateUpdate = dateUpdate;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Intervalle)) {
            return false;
        }
        return id != null && id.equals(((Intervalle) o).id);
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Intervalle{" +
            "id=" + getId() +
            ", nbrMembreMin=" + getNbrMembreMin() +
            ", nbrMembreMax=" + getNbrMembreMax() +
            ", prixUnitraire=" + getPrixUnitraire() +
            ", structureId=" + getStructureId() +
            ", typeCotisation=" + getTypeCotisation() +
            ", userInsertId=" + getUserInsertId() +
            ", userUpdateId=" + getUserUpdateId() +
            ", dateInsert='" + getDateInsert() + "'" +
            ", dateUpdate='" + getDateUpdate() + "'" +
            "}";
    }
}
