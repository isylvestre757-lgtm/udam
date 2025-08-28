package sn.cmu.udam.service.dto;
import java.io.Serializable;

/**
 * A DTO for the Convention entity.
 */
public class ConventionAssureurDto implements Serializable {

    private  ConventionDTO convention;
    private StructureDTO assureur;




    @Override
    public String toString() {
        return "ConventionAssureurDto{" +
            "convention=" + getConvention() +
            ", assureur='" + getAssureur() + "'" +
            "}";
    }

    public ConventionDTO getConvention() {
        return convention;
    }

    public void setConvention(ConventionDTO convention) {
        this.convention = convention;
    }

    public StructureDTO getAssureur() {
        return assureur;
    }

    public void setAssureur(StructureDTO assureur) {
        this.assureur = assureur;
    }
}
