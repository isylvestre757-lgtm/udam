package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

/**
 * A DTO for the Medicament entity.
 */
public class MedicamentDTO implements Serializable {

    private Long id;

    private String nomCommercial;

    private String dci;

    private String dosage;

    private String formePharmaceutique;

    private String presentation;

    private String prixPublic;

    private String laboratoire;

    private String numAutorisation;

    private LocalDate dateAutorisation;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNomCommercial() {
        return nomCommercial;
    }

    public void setNomCommercial(String nomCommercial) {
        this.nomCommercial = nomCommercial;
    }

    public String getDci() {
        return dci;
    }

    public void setDci(String dci) {
        this.dci = dci;
    }

    public String getDosage() {
        return dosage;
    }

    public void setDosage(String dosage) {
        this.dosage = dosage;
    }

    public String getFormePharmaceutique() {
        return formePharmaceutique;
    }

    public void setFormePharmaceutique(String formePharmaceutique) {
        this.formePharmaceutique = formePharmaceutique;
    }

    public String getPresentation() {
        return presentation;
    }

    public void setPresentation(String presentation) {
        this.presentation = presentation;
    }

    public String getPrixPublic() {
        return prixPublic;
    }

    public void setPrixPublic(String prixPublic) {
        this.prixPublic = prixPublic;
    }

    public String getLaboratoire() {
        return laboratoire;
    }

    public void setLaboratoire(String laboratoire) {
        this.laboratoire = laboratoire;
    }

    public String getNumAutorisation() {
        return numAutorisation;
    }

    public void setNumAutorisation(String numAutorisation) {
        this.numAutorisation = numAutorisation;
    }

    public LocalDate getDateAutorisation() {
        return dateAutorisation;
    }

    public void setDateAutorisation(LocalDate dateAutorisation) {
        this.dateAutorisation = dateAutorisation;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        MedicamentDTO medicamentDTO = (MedicamentDTO) o;
        if (medicamentDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), medicamentDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return (
            "MedicamentDTO{" +
            "id=" +
            getId() +
            ", nomCommercial='" +
            getNomCommercial() +
            "'" +
            ", dci='" +
            getDci() +
            "'" +
            ", dosage='" +
            getDosage() +
            "'" +
            ", formePharmaceutique='" +
            getFormePharmaceutique() +
            "'" +
            ", presentation='" +
            getPresentation() +
            "'" +
            ", prixPublic='" +
            getPrixPublic() +
            "'" +
            ", laboratoire='" +
            getLaboratoire() +
            "'" +
            ", numAutorisation='" +
            getNumAutorisation() +
            "'" +
            ", dateAutorisation='" +
            getDateAutorisation() +
            "'" +
            "}"
        );
    }
}
