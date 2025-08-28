package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link sn.cmu.udam.domain.DetailConvention} entity.
 */
public class DetailConventionDTO implements Serializable {

    private Long id;

    private ConventionDTO convention;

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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DetailConventionDTO)) {
            return false;
        }

        DetailConventionDTO detailConventionDTO = (DetailConventionDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, detailConventionDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "DetailConventionDTO{" +
            "id=" + getId() +
            ", convention=" + getConvention() +
            "}";
    }
}
