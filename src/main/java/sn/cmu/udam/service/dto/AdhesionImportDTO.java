package sn.cmu.udam.service.dto;

import java.util.Date;
import java.util.List;

public class AdhesionImportDTO {

    private AdhesionDTO adhesion;

    private List<BeneficiaireDTO> beneficiaireDTOS;

    private String typeBeneficiaire;

    public String getTypeBeneficiaire() {
        return typeBeneficiaire;
    }

    public void setTypeBeneficiaire(String typeBeneficiaire) {
        this.typeBeneficiaire = typeBeneficiaire;
    }

    public AdhesionDTO getAdhesion() {
        return adhesion;
    }

    public void setAdhesion(AdhesionDTO adhesion) {
        this.adhesion = adhesion;
    }

    public List<BeneficiaireDTO> getBeneficiaireDTOS() {
        return beneficiaireDTOS;
    }

    public void setBeneficiaireDTOS(List<BeneficiaireDTO> beneficiaireDTOS) {
        this.beneficiaireDTOS = beneficiaireDTOS;
    }
}
