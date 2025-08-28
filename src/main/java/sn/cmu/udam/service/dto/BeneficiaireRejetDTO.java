package sn.cmu.udam.service.dto;
import java.time.Instant;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the BeneficiaireRejet entity.
 */
public class BeneficiaireRejetDTO implements Serializable {

    private Long id;

    private String commentaire;

    private Instant dateRejet;


    private BeneficiaireDTO beneficiaire;

    private MotifRejetBenefDTO motifRejetBenef;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCommentaire() {
        return commentaire;
    }

    public void setCommentaire(String commentaire) {
        this.commentaire = commentaire;
    }

    public Instant getDateRejet() {
        return dateRejet;
    }

    public void setDateRejet(Instant dateRejet) {
        this.dateRejet = dateRejet;
    }

    
    
    public BeneficiaireDTO getBeneficiaire() {
		return beneficiaire;
	}

	public void setBeneficiaire(BeneficiaireDTO beneficiaire) {
		this.beneficiaire = beneficiaire;
	}

	public MotifRejetBenefDTO getMotifRejetBenef() {
		return motifRejetBenef;
	}

	public void setMotifRejetBenef(MotifRejetBenefDTO motifRejetBenef) {
		this.motifRejetBenef = motifRejetBenef;
	}

	@Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        BeneficiaireRejetDTO beneficiaireRejetDTO = (BeneficiaireRejetDTO) o;
        if (beneficiaireRejetDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), beneficiaireRejetDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "BeneficiaireRejetDTO{" +
            "id=" + getId() +
            ", commentaire='" + getCommentaire() + "'" +
            ", dateRejet='" + getDateRejet() + "'" +
            ", beneficiaire=" + getBeneficiaire() +
            ", motifRejetBenef=" + getMotifRejetBenef() +
            "}";
    }
}
