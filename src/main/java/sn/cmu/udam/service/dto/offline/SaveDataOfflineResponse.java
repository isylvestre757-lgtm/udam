package sn.cmu.udam.service.dto.offline;

import sn.cmu.udam.service.dto.AdhesionImportDTO;
import sn.cmu.udam.service.dto.BeneficiaireDTO;

import java.util.List;

public class SaveDataOfflineResponse {
    private List<AdhesionImportDTO> adhesionImportDTOList;
    private List<BeneficiaireDTO> beneficiaireDTOList;

    // Constructor, getters, and setters
    public SaveDataOfflineResponse(List<AdhesionImportDTO> adhesionImportDTOList, List<BeneficiaireDTO> beneficiaireDTOList) {
        this.adhesionImportDTOList = adhesionImportDTOList;
        this.beneficiaireDTOList = beneficiaireDTOList;
    }

    public List<AdhesionImportDTO> getAdhesionImportDTOList() {
        return adhesionImportDTOList;
    }

    public void setAdhesionImportDTOList(List<AdhesionImportDTO> adhesionImportDTOList) {
        this.adhesionImportDTOList = adhesionImportDTOList;
    }

    public List<BeneficiaireDTO> getBeneficiaireDTOList() {
        return beneficiaireDTOList;
    }

    public void setBeneficiaireDTOList(List<BeneficiaireDTO> beneficiaireDTOList) {
        this.beneficiaireDTOList = beneficiaireDTOList;
    }
}

