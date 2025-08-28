package sn.cmu.udam.service.dto;
import java.io.Serializable;

/**
 * A DTO for the EnrolUser entity.
 */
public class CriteresRechercheDTO implements Serializable {

    private Long structureId;

    private Long personnePhysiqueId;

    public Long getStructureId() {
        return structureId;
    }

    public void setStructureId(Long structureId) {
        this.structureId = structureId;
    }

    public Long getPersonnePhysiqueId() {
        return personnePhysiqueId;
    }

    public void setPersonnePhysiqueId(Long personnePhysiqueId) {
        this.personnePhysiqueId = personnePhysiqueId;
    }

    @Override
    public String toString() {
        return "BeneficiaireDTO{" +
            " structureId = " + structureId +
            ", personnePhysiqueId = " + personnePhysiqueId +
            '}';
    }


}
