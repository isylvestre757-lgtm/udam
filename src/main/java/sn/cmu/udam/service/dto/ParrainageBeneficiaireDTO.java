package sn.cmu.udam.service.dto;
import javax.validation.constraints.*;

import sn.cmu.udam.domain.enumeration.EtatParrainageBeneficiaire;

import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the ParrainageBeneficiaire entity.
 */
public class ParrainageBeneficiaireDTO implements Serializable {

    private Long id;


    private ParrainageDTO parrainage;

    private BeneficiaireSunuDTO beneficiaireSunu;

    private EtatParrainageBeneficiaire etatParrainageBeneficiaire;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }



    public ParrainageDTO getParrainage() {
		return parrainage;
	}

	public void setParrainage(ParrainageDTO parrainage) {
		this.parrainage = parrainage;
	}

	public BeneficiaireSunuDTO getBeneficiaireSunu() {
		return beneficiaireSunu;
	}

	public void setBeneficiaireSunu(BeneficiaireSunuDTO beneficiaireSunu) {
		this.beneficiaireSunu = beneficiaireSunu;
	}

	@Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        ParrainageBeneficiaireDTO parrainageBeneficiaireDTO = (ParrainageBeneficiaireDTO) o;
        if (parrainageBeneficiaireDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), parrainageBeneficiaireDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "ParrainageBeneficiaireDTO{" +
            "id=" + getId() +
            ", parrainage=" + getParrainage() +
            ", beneficiaireSunu=" + getBeneficiaireSunu() +
            ", etatParrainageBeneficiaire=" + getEtatParrainageBeneficiaire() +
            "}";
    }

    public EtatParrainageBeneficiaire getEtatParrainageBeneficiaire() {
        return etatParrainageBeneficiaire;
    }

    public void setEtatParrainageBeneficiaire(EtatParrainageBeneficiaire etatParrainageBeneficiaire) {
        this.etatParrainageBeneficiaire = etatParrainageBeneficiaire;
    }
}
