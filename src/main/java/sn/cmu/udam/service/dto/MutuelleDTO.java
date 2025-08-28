package sn.cmu.udam.service.dto;

import java.time.LocalDate;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the Mutuelle entity.
 */
public class MutuelleDTO implements Serializable {

    private Long id;     

    private Double populationCible;

    private Double populationTotale;

    private LocalDate dateAgrement;

    private String numeroAgrement;

    private TableValeurDTO categorie;

    private TableValeurDTO champIntervention;

    private StructureDTO structureFaitiere;

    private StructureDTO structure;

    private TableValeurDTO typeOrganisation;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }    

    public Double getPopulationCible() {
        return populationCible;
    }

    public void setPopulationCible(Double populationCible) {
        this.populationCible = populationCible;
    }

    public Double getPopulationTotale() {
        return populationTotale;
    }

    public void setPopulationTotale(Double populationTotale) {
        this.populationTotale = populationTotale;
    }

    public LocalDate getDateAgrement() {
        return dateAgrement;
    }

    public void setDateAgrement(LocalDate dateAgrement) {
        this.dateAgrement = dateAgrement;
    }

    public String getNumeroAgrement() {
        return numeroAgrement;
    }

    public void setNumeroAgrement(String numeroAgrement) {
        this.numeroAgrement = numeroAgrement;
    }

    
    
    public TableValeurDTO getCategorie() {
		return categorie;
	}

	public void setCategorie(TableValeurDTO categorie) {
		this.categorie = categorie;
	}

	public TableValeurDTO getChampIntervention() {
		return champIntervention;
	}

	public void setChampIntervention(TableValeurDTO champIntervention) {
		this.champIntervention = champIntervention;
	}

	public StructureDTO getStructureFaitiere() {
		return structureFaitiere;
	}

	public void setStructureFaitiere(StructureDTO structureFaitiere) {
		this.structureFaitiere = structureFaitiere;
	}

	public StructureDTO getStructure() {
		return structure;
	}

	public void setStructure(StructureDTO structure) {
		this.structure = structure;
	}

	public TableValeurDTO getTypeOrganisation() {
		return typeOrganisation;
	}

	public void setTypeOrganisation(TableValeurDTO typeOrganisation) {
		this.typeOrganisation = typeOrganisation;
	}

	@Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        MutuelleDTO mutuelleDTO = (MutuelleDTO) o;
        if (mutuelleDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), mutuelleDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "MutuelleDTO{" +
            "id=" + getId() +           
            ", populationCible=" + getPopulationCible() +
            ", populationTotale=" + getPopulationTotale() +
            ", dateAgrement='" + getDateAgrement() + "'" +
            ", numeroAgrement='" + getNumeroAgrement() + "'" +
            ", categorie=" + getCategorie() +
            ", champIntervention=" + getChampIntervention() +
            ", structureFaitiere=" + getStructureFaitiere() +
            ", structure=" + getStructure() +
            ", typeOrganisation=" + getTypeOrganisation() +
            "}";
    }
}
