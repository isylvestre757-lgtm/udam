package sn.cmu.udam.service.dto;
import java.time.LocalDate;
 import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/**
 * A DTO for the Convention entity.
 */
public class ConventionPrettyDTO implements Serializable {

    private Long id;

    private LocalDate dateCreation;

    private Boolean etat;

    private String denomination;

    private LocalDate dateDebutPeriode;

    private LocalDate dateFinPeriode;

    private Double caution;


    private StructureDTO structureAssureur;

    private StructureDTO structurePrestataire;

    private List<PaquetSoinUnitePrestationDTO> paquetSoinsUnitePrestations;

	public List<PaquetSoinUnitePrestationDTO> getPaquetSoinsUnitePrestations() {
		return paquetSoinsUnitePrestations;
	}

	public void setPaquetSoinsUnitePrestations(List<PaquetSoinUnitePrestationDTO> paquetSoinsUnitePrestations) {
		this.paquetSoinsUnitePrestations = paquetSoinsUnitePrestations;
	}

	public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(LocalDate dateCreation) {
        this.dateCreation = dateCreation;
    }

    public Boolean isEtat() {
        return etat;
    }

    public void setEtat(Boolean etat) {
        this.etat = etat;
    }

    public String getDenomination() {
        return denomination;
    }

    public void setDenomination(String denomination) {
        this.denomination = denomination;
    }

    public LocalDate getDateDebutPeriode() {
        return dateDebutPeriode;
    }

    public void setDateDebutPeriode(LocalDate dateDebutPeriode) {
        this.dateDebutPeriode = dateDebutPeriode;
    }

    public LocalDate getDateFinPeriode() {
        return dateFinPeriode;
    }

    public void setDateFinPeriode(LocalDate dateFinPeriode) {
        this.dateFinPeriode = dateFinPeriode;
    }

    public Double getCaution() {
        return caution;
    }

    public void setCaution(Double caution) {
        this.caution = caution;
    }



    public StructureDTO getStructureAssureur() {
		return structureAssureur;
	}

	public void setStructureAssureur(StructureDTO structureAssureur) {
		this.structureAssureur = structureAssureur;
	}

	public StructureDTO getStructurePrestataire() {
		return structurePrestataire;
	}

	public void setStructurePrestataire(StructureDTO structurePrestataire) {
		this.structurePrestataire = structurePrestataire;
	}

	@Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        ConventionPrettyDTO conventionDTO = (ConventionPrettyDTO) o;
        if (conventionDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), conventionDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "ConventionDTO{" +
            "id=" + getId() +
            ", dateCreation='" + getDateCreation() + "'" +
            ", etat='" + isEtat() + "'" +
            ", denomination='" + getDenomination() + "'" +
            ", dateDebutPeriode='" + getDateDebutPeriode() + "'" +
            ", dateFinPeriode='" + getDateFinPeriode() + "'" +
            ", caution=" + getCaution() +
            ", structureAssureurId=" + getStructureAssureur() +
            ", structurePrestataireId=" + getStructurePrestataire() +
            "}";
    }
}
