package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.util.Objects;

public class UniteprestationPrestationDTO implements Serializable {

    private Long id;

    private UnitePrestationDTO unitePrestation;

    private PrestationDTO prestation;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public UnitePrestationDTO getUnitePrestation() {
        return unitePrestation;
    }

    public void setUnitePrestation(UnitePrestationDTO unitePrestation) {
        this.unitePrestation = unitePrestation;
    }

    public PrestationDTO getPrestation() {
        return prestation;
    }

    public void setPrestation(PrestationDTO prestation) {
        this.prestation = prestation;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        UniteprestationPrestationDTO uniteprestationPrestationDTO = (UniteprestationPrestationDTO) o;
        if (uniteprestationPrestationDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), uniteprestationPrestationDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return (
            "UniteprestationPrestationDTO{" +
            "id=" +
            getId() +
            ", unitePrestation=" +
            getUnitePrestation() +
            ", prestation=" +
            getPrestation() +
            "}"
        );
    }
}
