package sn.cmu.udam.service.dto;

import java.util.List;

public class ObjetParrainageRetour {

    private AdhesionDTO adhesionDTO;
    private List<BeneficiaireDTO> beneficiaireDTO;
    private Long idParrainage;

    public AdhesionDTO getAdhesionDTO() {
        return adhesionDTO;
    }

    public void setAdhesionDTO(AdhesionDTO adhesionDTO) {
        this.adhesionDTO = adhesionDTO;
    }

    public List<BeneficiaireDTO> getBeneficiaireDTO() {
        return beneficiaireDTO;
    }

    public void setBeneficiaireDTO(List<BeneficiaireDTO> beneficiaireDTO) {
        this.beneficiaireDTO = beneficiaireDTO;
    }

    public Long getIdParrainage() {
        return idParrainage;
    }

    public void setIdParrainage(Long idParrainage) {
        this.idParrainage = idParrainage;
    }


    public ObjetParrainageRetour(AdhesionDTO adhesionDTO, List<BeneficiaireDTO> beneficiaireDTO, Long idParrainage) {
        this.adhesionDTO = adhesionDTO;
        this.beneficiaireDTO = beneficiaireDTO;
        this.idParrainage = idParrainage;
    }

    public ObjetParrainageRetour() {

    }

    @Override
    public String toString() {
        return "ObjetParrainageRetour{" +
            "adhesionDTO=" + adhesionDTO +
            ", beneficiaireDTO=" + beneficiaireDTO +
            ", idParrainage=" + idParrainage +
            '}';
    }
}
