package sn.cmu.udam.domain;

import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import javax.persistence.*;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Historique.
 */
@Entity
@Table(name = "historique")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class Historique implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "beneficiaire")
    private String beneficiaire;

    @Column(name = "beneficiaire_id")
    private Long beneficiaireId;

    @Column(name = "date_ajout")
    private Instant dateAjout;

    @Column(name = "structure_id")
    private Long structureId;

    @Column(name = "groupe_adhesion")
    private String groupeAdhesion;

    @Column(name = "date_debut_c")
    private LocalDate dateDebutC;

    @Column(name = "date_fin_c")
    private LocalDate dateFinC;

    @Column(name = "statut")
    private String statut;

    // jhipster-needle-entity-add-field - JHipster will add fields here
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Historique id(Long id) {
        this.id = id;
        return this;
    }

    public String getBeneficiaire() {
        return this.beneficiaire;
    }

    public Historique beneficiaire(String beneficiaire) {
        this.beneficiaire = beneficiaire;
        return this;
    }

    public void setBeneficiaire(String beneficiaire) {
        this.beneficiaire = beneficiaire;
    }

    public Long getBeneficiaireId() {
        return this.beneficiaireId;
    }

    public Historique beneficiaireId(Long beneficiaireId) {
        this.beneficiaireId = beneficiaireId;
        return this;
    }

    public void setBeneficiaireId(Long beneficiaireId) {
        this.beneficiaireId = beneficiaireId;
    }

    public Instant getDateAjout() {
        return this.dateAjout;
    }

    public Historique dateAjout(Instant dateAjout) {
        this.dateAjout = dateAjout;
        return this;
    }

    public void setDateAjout(Instant dateAjout) {
        this.dateAjout = dateAjout;
    }

    public Long getStructureId() {
        return this.structureId;
    }

    public Historique structureId(Long structureId) {
        this.structureId = structureId;
        return this;
    }

    public void setStructureId(Long structureId) {
        this.structureId = structureId;
    }

    public String getGroupeAdhesion() {
        return this.groupeAdhesion;
    }

    public Historique groupeAdhesion(String groupeAdhesion) {
        this.groupeAdhesion = groupeAdhesion;
        return this;
    }

    public void setGroupeAdhesion(String groupeAdhesion) {
        this.groupeAdhesion = groupeAdhesion;
    }

    public LocalDate getDateDebutC() {
        return this.dateDebutC;
    }

    public Historique dateDebutC(LocalDate dateDebutC) {
        this.dateDebutC = dateDebutC;
        return this;
    }

    public void setDateDebutC(LocalDate dateDebutC) {
        this.dateDebutC = dateDebutC;
    }

    public LocalDate getDateFinC() {
        return this.dateFinC;
    }

    public Historique dateFinC(LocalDate dateFinC) {
        this.dateFinC = dateFinC;
        return this;
    }

    public void setDateFinC(LocalDate dateFinC) {
        this.dateFinC = dateFinC;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Historique)) {
            return false;
        }
        return id != null && id.equals(((Historique) o).id);
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Historique{" +
            "id=" + getId() +
            ", beneficiaire='" + getBeneficiaire() + "'" +
            ", beneficiaireId=" + getBeneficiaireId() +
            ", dateAjout='" + getDateAjout() + "'" +
            ", structureId=" + getStructureId() +
            ", groupeAdhesion='" + getGroupeAdhesion() + "'" +
            ", dateDebutC='" + getDateDebutC() + "'" +
            ", dateFinC='" + getDateFinC() + "'" +
            "}";
    }
}
