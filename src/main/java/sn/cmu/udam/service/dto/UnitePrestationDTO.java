package sn.cmu.udam.service.dto;

import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the UnitePrestation entity.
 */
public class UnitePrestationDTO implements Serializable {

    private static final long serialVersionUID = 2622865540185531765L;

    private Long id;

    @NotNull
    private String code;

    @NotNull
    private String unite;

    private Long tauxCouverture;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getUnite() {
        return unite;
    }

    public void setUnite(String unite) {
        this.unite = unite;
    }

    


    public Long getTauxCouverture() {
        return tauxCouverture;
    }

    public void setTauxCouverture(Long tauxCouverture) {
        this.tauxCouverture = tauxCouverture;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        UnitePrestationDTO unitePrestationDTO = (UnitePrestationDTO) o;
        if (unitePrestationDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), unitePrestationDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "UnitePrestationDTO{" +
            "id=" + getId() +
            ", code='" + getCode() + "'" +
            ", unite='" + getUnite() + "'" +
            "}";
    }
}
