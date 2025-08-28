package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.util.Objects;

public class PrestationMedicamentDTO implements Serializable {

    private Long id;

    private PrestationDTO prestation;

    private MedicamentDTO medicament;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public PrestationDTO getPrestation() {
        return prestation;
    }

    public void setPrestation(PrestationDTO prestation) {
        this.prestation = prestation;
    }

    public MedicamentDTO getMedicament() {
        return medicament;
    }

    public void setMedicament(MedicamentDTO medicament) {
        this.medicament = medicament;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        PrestationMedicamentDTO prestationMedicamentDTO = (PrestationMedicamentDTO) o;
        if (prestationMedicamentDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), prestationMedicamentDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return (
            "PrestationMedicamentDTO{" +
            "id=" +
            getId() +
            ", prestation=" +
            getPrestation() +
            ", medicament=" +
            getMedicament() +
            "}"
        );
    }
}
