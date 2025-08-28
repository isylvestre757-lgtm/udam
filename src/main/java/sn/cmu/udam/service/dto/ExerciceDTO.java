package sn.cmu.udam.service.dto;
import java.time.LocalDate;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the Exercice entity.
 */
public class ExerciceDTO implements Serializable {

    private Long id;

    private String annee;

    private LocalDate dateDebut;

    private LocalDate dateFin;

    private Long structureId;



    public Long getStructureId() {
		return structureId;
	}

	public void setStructureId(Long structureId) {
		this.structureId = structureId;
	}

	public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAnnee() {
        return annee;
    }

    public void setAnnee(String annee) {
        this.annee = annee;
    }

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(LocalDate dateDebut) {
        this.dateDebut = dateDebut;
    }

    public LocalDate getDateFin() {
        return dateFin;
    }

    public void setDateFin(LocalDate dateFin) {
        this.dateFin = dateFin;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        ExerciceDTO exerciceDTO = (ExerciceDTO) o;
        if (exerciceDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), exerciceDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "ExerciceDTO{" +
            "id=" + getId() +
            ", annee='" + getAnnee() + "'" +
            ", dateDebut='" + getDateDebut() + "'" +
            ", dateFin='" + getDateFin() + "'" +
            ", structureId='" + getStructureId() + "'" +
            "}";
    }
}
