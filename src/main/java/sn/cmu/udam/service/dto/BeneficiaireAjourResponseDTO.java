package sn.cmu.udam.service.dto;

import java.time.LocalDate;

public class BeneficiaireAjourResponseDTO {

private BeneficiaireAjourDTO beneficiaireAjourDTO;
private String statusMessage;

public BeneficiaireAjourResponseDTO(BeneficiaireAjourDTO beneficiaireAjourDTO, String statusMessage) {
    this.beneficiaireAjourDTO = beneficiaireAjourDTO;
    this.statusMessage = statusMessage;
}

public BeneficiaireAjourDTO getBeneficiaireAjourDTO() {
    return beneficiaireAjourDTO;
}

public void setBeneficiaireAjourDTO(BeneficiaireAjourDTO beneficiaireAjourDTO) {
    this.beneficiaireAjourDTO = beneficiaireAjourDTO;
}

public String getStatusMessage() {
    return statusMessage;
}

public void setStatusMessage(String statusMessage) {
    this.statusMessage = statusMessage;
}
}
