package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link sn.cmu.udam.domain.DetailVisite} entity.
 */
public class DetailVisiteDTO implements Serializable {

    private Long id;

    private VisiteDTO visite;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public VisiteDTO getVisite() {
        return visite;
    }

    public void setVisite(VisiteDTO visite) {
        this.visite = visite;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DetailVisiteDTO)) {
            return false;
        }

        DetailVisiteDTO detailVisiteDTO = (DetailVisiteDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, detailVisiteDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "DetailVisiteDTO{" +
            "id=" + getId() +
            ", visite=" + getVisite() +
            "}";
    }
}
