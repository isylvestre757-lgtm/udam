package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the Prestataire entity.
 */
public class PrestataireDTO implements Serializable {

    private Long id;

    private PyramideSanitaireDTO pyramideSanitaire;

    private TableValeurDTO modePrestataire;

    private LocaliteDTO region;

    private LocaliteDTO departement;

    private LocaliteDTO commune;

    // private TypePrestataireDTO typePrestataire;

    // @NotNull
    private StructureDTO structure;

    private TypeStructureDTO typeStructure;

    private PrestataireDTO prestataireFaitiere;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }


    public PyramideSanitaireDTO getPyramideSanitaire() {
		return pyramideSanitaire;
	}

	public void setPyramideSanitaire(PyramideSanitaireDTO pyramideSanitaire) {
		this.pyramideSanitaire = pyramideSanitaire;
	}

	public TableValeurDTO getModePrestataire() {
		return modePrestataire;
	}

	public void setModePrestataire(TableValeurDTO modePrestataire) {
		this.modePrestataire = modePrestataire;
	}

	public LocaliteDTO getRegion() {
		return region;
	}

	public void setRegion(LocaliteDTO region) {
		this.region = region;
	}

	public LocaliteDTO getDepartement() {
		return departement;
	}

	public void setDepartement(LocaliteDTO departement) {
		this.departement = departement;
	}

	public LocaliteDTO getCommune() {
		return commune;
	}

	public void setCommune(LocaliteDTO commune) {
		this.commune = commune;
	}

	// public TypePrestataireDTO getTypePrestataire() {
	// 	return typePrestataire;
	// }

	// public void setTypePrestataire(TypePrestataireDTO typePrestataire) {
	// 	this.typePrestataire = typePrestataire;
	// }

	public StructureDTO getStructure() {
		return structure;
	}

	public void setStructure(StructureDTO structure) {
		this.structure = structure;
    }

    public TypeStructureDTO getTypeStructure() {
        return typeStructure;
    }

    public void setTypeStructure(TypeStructureDTO typeStructure) {
        this.typeStructure = typeStructure;
    }


	public PrestataireDTO getPrestataireFaitiere() {
		return prestataireFaitiere;
	}

	public void setPrestataireFaitiere(PrestataireDTO prestataireFaitiere) {
		this.prestataireFaitiere = prestataireFaitiere;
	}

	@Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        PrestataireDTO prestataireDTO = (PrestataireDTO) o;
        if (prestataireDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), prestataireDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "PrestataireDTO{" +
            "id=" + getId() +
            ", pyramideSanitaire=" + getPyramideSanitaire() +
            ", modePrestataire=" + getModePrestataire() +
            ", region=" + getRegion() +
            ", departement=" + getDepartement() +
            ", commune=" + getCommune() +
            // ", typePrestataire=" + getTypePrestataire() +
            ", structure=" + getStructure() +
            ", typeStructure=" + getTypeStructure() +
            "}";
    }
}
