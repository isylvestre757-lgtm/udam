package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.time.ZonedDateTime;
import java.util.Objects;

/**
 * A DTO for the {@link sn.cmu.udam.domain.AccountCotisation} entity.
 */
public class AccountCotisationDTO implements Serializable {

    private Long id;

    private Double montant;

    private ZonedDateTime dateEnregistrement;

    private Long exerciceId;

    private String etat;

    private TypeAccountCotisationDTO typeAccountCotisation;

    private AdhesionDTO adhesion;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getMontant() {
        return montant;
    }

    public void setMontant(Double montant) {
        this.montant = montant;
    }

    public ZonedDateTime getDateEnregistrement() {
        return dateEnregistrement;
    }

    public void setDateEnregistrement(ZonedDateTime dateEnregistrement) {
        this.dateEnregistrement = dateEnregistrement;
    }

    public Long getExerciceId() {
        return exerciceId;
    }

    public void setExerciceId(Long exerciceId) {
        this.exerciceId = exerciceId;
    }

    public String getEtat() {
        return etat;
    }

    public void setEtat(String etat) {
        this.etat = etat;
    }

    public TypeAccountCotisationDTO getTypeAccountCotisation() {
        return typeAccountCotisation;
    }

    public void setTypeAccountCotisation(TypeAccountCotisationDTO typeAccountCotisation) {
        this.typeAccountCotisation = typeAccountCotisation;
    }

    public AdhesionDTO getAdhesion() {
        return adhesion;
    }

    public void setAdhesion(AdhesionDTO adhesion) {
        this.adhesion = adhesion;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AccountCotisationDTO)) {
            return false;
        }

        AccountCotisationDTO accountCotisationDTO = (AccountCotisationDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, accountCotisationDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AccountCotisationDTO{" +
            "id=" + getId() +
            ", montant=" + getMontant() +
            ", dateEnregistrement='" + getDateEnregistrement() + "'" +
            ", exerciceId=" + getExerciceId() +
            ", etat='" + getEtat() + "'" +
            ", typeAccountCotisation=" + getTypeAccountCotisation() +
            ", adhesion=" + getAdhesion() +
            "}";
    }
}
