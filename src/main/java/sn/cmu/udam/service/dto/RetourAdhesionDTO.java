package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.*;


public class RetourAdhesionDTO {

private AdhesionDTO  adhesionDTO;

private List<BeneficiaireDTO> listBeneficiaire;

public AdhesionDTO getAdhesionDTO() {
    return adhesionDTO;
}

public void setAdhesionDTO(AdhesionDTO adhesionDTO) {
    this.adhesionDTO = adhesionDTO;
}

public List<BeneficiaireDTO> getListBeneficiaire() {
    return listBeneficiaire;
}

public void setListBeneficiaire(List<BeneficiaireDTO> listBeneficiaire) {
    this.listBeneficiaire = listBeneficiaire;
}
}
