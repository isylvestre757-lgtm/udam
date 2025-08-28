package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.util.List;

/**
 * A DTO for the Adhesion entity.
 */
public class StructureTypeBeneficiaireDto implements Serializable {

    private StructureDTO structure;

    private List<TypeBeneficiaireDTO> typeBeneficiaires;

    private ConventionDTO convention;

    public StructureDTO getStructure() {
        return structure;
    }

    public void setStructure(StructureDTO structure) {
        this.structure = structure;
    }

    public List<TypeBeneficiaireDTO> getTypeBeneficiaires() {
        return typeBeneficiaires;
    }

    public void setTypeBeneficiaires(List<TypeBeneficiaireDTO> typeBeneficiaires) {
        this.typeBeneficiaires = typeBeneficiaires;
    }

    public ConventionDTO getConvention() {
        return convention;
    }

    public void setConvention(ConventionDTO convention) {
        this.convention = convention;
    }

    @Override
    public String toString() {
        return "StructureTypeBeneficiaireDto [convention=" + convention + ", structure=" + structure
                + ", typeBeneficiaires=" + typeBeneficiaires + "]";
    }





}
