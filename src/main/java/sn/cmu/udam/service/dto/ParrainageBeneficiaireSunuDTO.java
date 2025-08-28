package sn.cmu.udam.service.dto;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/**
 * A DTO for the ParrainageBeneficiaire entity.
 */
public class ParrainageBeneficiaireSunuDTO implements Serializable {

    private Long id;


    private ParrainageDTO parrainage;

    private List<BeneficiaireSunuDTO> beneficiaireSunus;

    private String codeMutuelle;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }



	public String getCodeMutuelle() {
		return codeMutuelle;
	}

	public void setCodeMutuelle(String codeMutuelle) {
		this.codeMutuelle = codeMutuelle;
	}

	public ParrainageDTO getParrainage() {
		return parrainage;
	}

	public void setParrainage(ParrainageDTO parrainage) {
		this.parrainage = parrainage;
	}


	public List<BeneficiaireSunuDTO> getBeneficiaireSunus() {
		return beneficiaireSunus;
	}

	public void setBeneficiaireSunus(List<BeneficiaireSunuDTO> beneficiaireSunus) {
		this.beneficiaireSunus = beneficiaireSunus;
	}

	@Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        ParrainageBeneficiaireSunuDTO parrainageBeneficiaireDTO = (ParrainageBeneficiaireSunuDTO) o;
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
            ", codeMutuelle=" + getCodeMutuelle() +
            ", parrainage=" + getParrainage() +
            ", beneficiaireSunus=" + getBeneficiaireSunus() +
            "}";
    }
}
