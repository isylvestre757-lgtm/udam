package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Objects;

/**
 * A DTO for the {@link sn.cmu.udam.domain.Historique} entity.
 */
public class HistoriqueDTO implements Serializable {

    private Long id;

    private String beneficiaire;

    private Long beneficiaireId;

    private Instant dateAjout;

    private Long structureId;

    private String groupeAdhesion;

    private LocalDate dateDebutC;

    private LocalDate dateFinC;

    private String statut;
    private String etat;
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBeneficiaire() {
        return beneficiaire;
    }

    public void setBeneficiaire(String beneficiaire) {
        this.beneficiaire = beneficiaire;
    }

    public Long getBeneficiaireId() {
        return beneficiaireId;
    }

    public void setBeneficiaireId(Long beneficiaireId) {
        this.beneficiaireId = beneficiaireId;
    }

    public Instant getDateAjout() {
        return dateAjout;
    }

    public void setDateAjout(Instant dateAjout) {
        this.dateAjout = dateAjout;
    }

    public Long getStructureId() {
        return structureId;
    }

    public void setStructureId(Long structureId) {
        this.structureId = structureId;
    }

    public String getGroupeAdhesion() {
        return groupeAdhesion;
    }

    public void setGroupeAdhesion(String groupeAdhesion) {
        this.groupeAdhesion = groupeAdhesion;
    }

    public LocalDate getDateDebutC() {
        return dateDebutC;
    }

    public void setDateDebutC(LocalDate dateDebutC) {
        this.dateDebutC = dateDebutC;
    }

    public LocalDate getDateFinC() {
        return dateFinC;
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

    public String getEtat() {
        return etat;
    }

    public void setEtat(String etat) {
        this.etat = etat;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof HistoriqueDTO)) {
            return false;
        }

        HistoriqueDTO historiqueDTO = (HistoriqueDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, historiqueDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "HistoriqueDTO{" +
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
