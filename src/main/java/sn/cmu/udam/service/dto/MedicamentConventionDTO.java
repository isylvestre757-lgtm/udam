package sn.cmu.udam.service.dto;
import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Objects;

/**
 * A DTO for the ServiceConvention entity.
 */
public class MedicamentConventionDTO implements Serializable {

    private Long id;

    private LocalDate dateCreation;

    private Instant dateSuppression;

    private Boolean etat;

    private Long userInsertId;

    private Long userDeleteid;


    private ConventionDTO convention;

  //  private PaquetSoinServiceOffertDTO paquetSoinServiceOffert;

    private Long forfaitMedicamentId;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }



    public ConventionDTO getConvention() {
		return convention;
	}

	public void setConvention(ConventionDTO convention) {
		this.convention = convention;
	}

    public LocalDate getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(LocalDate dateCreation) {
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

    public Long getUserInsertId() {
        return userInsertId;
    }

    public void setUserInsertId(Long userInsertId) {
        this.userInsertId = userInsertId;
    }

    public Long getUserDeleteid() {
        return userDeleteid;
    }

    public void setUserDeleteid(Long userDeleteid) {
        this.userDeleteid = userDeleteid;
    }

    public Long getForfaitMedicamentId() {
        return forfaitMedicamentId;
    }

    public void setForfaitMedicamentId(Long forfaitMedicamentId) {
        this.forfaitMedicamentId = forfaitMedicamentId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        MedicamentConventionDTO medicamentConventionDTO = (MedicamentConventionDTO) o;
        if (medicamentConventionDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), medicamentConventionDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "MedicamentConventionDTO{" +
            "id=" + id +
            ", dateCreation=" + dateCreation +
            ", dateSuppression=" + dateSuppression +
            ", etat=" + etat +
            ", userInsertId=" + userInsertId +
            ", userDeleteid=" + userDeleteid +
            ", convention=" + convention +
            ", forfaitMedicamentId=" + forfaitMedicamentId +
            '}';
    }
}
