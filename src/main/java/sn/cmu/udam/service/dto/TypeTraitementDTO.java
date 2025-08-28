package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link sn.cmu.udam.domain.TypeTraitement} entity.
 */
public class TypeTraitementDTO implements Serializable {

    private Long id;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TypeTraitementDTO)) {
            return false;
        }

        TypeTraitementDTO typeTraitementDTO = (TypeTraitementDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, typeTraitementDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TypeTraitementDTO{" +
            "id=" + getId() +
            "}";
    }
}
