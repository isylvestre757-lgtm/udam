package sn.cmu.udam.domain;

import java.io.Serializable;
import javax.persistence.*;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import java.time.Instant;


/**
 * A forfait.
 */
@Entity
@Table(name = "forfait")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class Forfait implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(name = "structure_id")
    private Long structureId;

    @Column(name = "type_structure_id")
    private Long typeStructureId;

    @Column(name = "user_insert_id")
    private Long userInsertId;

    @Column(name = "user_update_id")
    private Long userUpdateId;

    @Column(name = "date_insert")
    private Instant dateInsert;

    @Column(name = "date_update")
    private Instant dateUpdate;

    @Column(name = "libelle")
    private String libelle;

    @Column(name = "code")
    private String code;

    @Column(name = "etat")
    private Boolean etat;

    @Column(name = "montant")
    private Double montant;

    @Column(name = "ticket_moderateur")
    private Double ticketModerateur;

    @Column(name = "tiers_payant")
    private Double tiersPayant;

    @Column(name = "taux")
    private Double taux;

    @Column(name = "statut")
    private Boolean statut;


    // jhipster-needle-entity-add-field - JHipster will add fields here
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Forfait id(Long id) {
        this.id = id;
        return this;
    }

    public Long getTypeStructureId() {
        return typeStructureId;
    }

    public void setTypeStructureId(Long typeStructureId) {
        this.typeStructureId = typeStructureId;
    }

    public Forfait typeStructureId(Long typeStructureId) {
        this.typeStructureId = typeStructureId;
        return this;
    }

    public Long getStructureId() {
        return structureId;
    }

    public void setStructureId(Long structureId) {
        this.structureId = structureId;
    }

    public Forfait structureId(Long structureId) {
        this.structureId = structureId;
        return this;
    }

    public Long getUserInsertId() {
        return this.userInsertId;
    }

    public Forfait userInsertId(Long userInsertId) {
        this.userInsertId = userInsertId;
        return this;
    }

    public void setUserInsertId(Long userInsertId) {
        this.userInsertId = userInsertId;
    }

    public Long getUserUpdateId() {
        return this.userUpdateId;
    }

    public Forfait userUpdateId(Long userUpdateId) {
        this.userUpdateId = userUpdateId;
        return this;
    }

    public void setUserUpdateId(Long userUpdateId) {
        this.userUpdateId = userUpdateId;
    }

    public Instant getDateInsert() {
        return this.dateInsert;
    }

    public Forfait dateInsert(Instant dateInsert) {
        this.dateInsert = dateInsert;
        return this;
    }

    public void setDateInsert(Instant dateInsert) {
        this.dateInsert = dateInsert;
    }

    public Instant getDateUpdate() {
        return this.dateUpdate;
    }

    public Forfait dateUpdate(Instant dateUpdate) {
        this.dateUpdate = dateUpdate;
        return this;
    }

    public void setDateUpdate(Instant dateUpdate) {
        this.dateUpdate = dateUpdate;
    }

    public String getLibelle() {
        return this.libelle;
    }

    public Forfait libelle(String libelle) {
        this.libelle = libelle;
        return this;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getCode() {
        return this.code;
    }

    public Forfait code(String code) {
        this.code = code;
        return this;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public Boolean getEtat() {
        return this.etat;
    }

    public Forfait etat(Boolean etat) {
        this.etat = etat;
        return this;
    }


    public void setEtat(Boolean etat) {
        this.etat = etat;
    }

    public Double getTaux() {
        return taux;
    }

    public Forfait taux(Double taux) {
        this.taux = taux;
        return this;
    }

    public void setTaux(Double taux) {
        this.taux = taux;
    }

    public Boolean getStatut() {
        return this.statut;
    }

    public Forfait statut(Boolean statut) {
        this.statut = statut;
        return this;
    }


    public void setStatut(Boolean statut) {
        this.statut = statut;
    }


    public Double getTicketModerateur() {
        return ticketModerateur;
    }

    public Forfait ticketModerateur(Double ticketModerateur) {
        this.ticketModerateur = ticketModerateur;
        return this;
    }

    public void setTicketModerateur(Double ticketModerateur) {
        this.ticketModerateur = ticketModerateur;
    }

    public Double getMontant() {
        return montant;
    }

    public Forfait montant(Double montant) {
        this.montant = montant;
        return this;
    }

    public void setMontant(Double montant) {
        this.montant = montant;
    }

    public Double getTiersPayant() {
        return tiersPayant;
    }

    public Forfait tiersPayant(Double tiersPayant) {
        this.tiersPayant = tiersPayant;
        return this;
    }

    public void setTiersPayant(Double tiersPayant) {
        this.tiersPayant = tiersPayant;
    }

   // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Forfait)) {
            return false;
        }
        return id != null && id.equals(((Forfait) o).id);
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Forfait{" +
        "id=" + getId() +
        ", typeStructureId=" + getTypeStructureId() +
        ", structureId=" + getStructureId() +
        ", userInsertId=" + getUserInsertId() +
        ", userUpdateId=" + getUserUpdateId() +
        ", dateInsert='" + getDateInsert() + "'" +
        ", dateUpdate='" + getDateUpdate() + "'" +
        ", libelle='" + getLibelle() + "'" +
        ", code='" + getCode() + "'" +
        ", etat='" + getEtat() + "'" +
        ", statut='" + getStatut() + "'" +
        "}";
    }
}
