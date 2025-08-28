package sn.cmu.udam.service.dto.sunucsu;

import sn.cmu.udam.service.dto.BeneficiaireSunuDTO;
import sn.cmu.udam.service.dto.ParrainDTO;
import sn.cmu.udam.service.dto.ParrainageDTO;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class ParrainageSunuDTO implements Serializable {

    private ParrainageDTO parrainage;

    private ParrainDTO parrain;

    private List<BeneficiaireSunuDTO> beneficiaires;


    public ParrainageSunuDTO() {
        this.parrainage = new ParrainageDTO();
        this.parrain = new ParrainDTO();
        this.beneficiaires = new ArrayList<>();
    }

    public ParrainageSunuDTO(ParrainageDTO parrainage, ParrainDTO parrain, List<BeneficiaireSunuDTO> beneficiaires) {
        this.parrainage = parrainage;
        this.parrain = parrain;
        this.beneficiaires = beneficiaires;
    }

    public ParrainageDTO getParrainage() {
        return parrainage;
    }

    public void setParrainage(ParrainageDTO parrainage) {
        this.parrainage = parrainage;
    }

    public ParrainDTO getParrain() {
        return parrain;
    }

    public void setParrain(ParrainDTO parrain) {
        this.parrain = parrain;
    }

    public List<BeneficiaireSunuDTO> getBeneficiaires() {
        return beneficiaires;
    }

    public void setBeneficiaires(List<BeneficiaireSunuDTO> beneficiaires) {
        this.beneficiaires = beneficiaires;
    }

    @Override
    public String toString() {
        return "ParrainageSunuDTO{" +
                "parrainage=" + parrainage +
                ", parrain=" + parrain +
                ", beneficiaires=" + beneficiaires +
                '}';
    }
    
}
