package sn.cmu.udam.service.dto;
import javax.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the NatureOperation entity.
 */
public class NatureOperationDTO implements Serializable {

    private Long id;

    @NotNull
    private String code;

    @NotNull
    private String libelle;

    private String sens;


    private CompteDTO comptePrincipal;

    private CompteDTO compteSecondaire;

    private TypePlanComptableDTO typePlanComptable;

    private TypeMoyenPaiementDTO typeMoyenPaiement;

    private CategorieOperationDTO categorieOperation;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getSens() {
        return sens;
    }

    public void setSens(String sens) {
        this.sens = sens;
    }




    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        NatureOperationDTO natureOperationDTO = (NatureOperationDTO) o;
        if (natureOperationDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), natureOperationDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "NatureOperationDTO{" +
            "id=" + getId() +
            ", code='" + getCode() + "'" +
            ", libelle='" + getLibelle() + "'" +
            ", sens='" + getSens() + "'" +
            ", comptePrincipal=" + getComptePrincipal() +
            ", compteSecondaire=" + getCompteSecondaire() +
            ", typePlanComptable=" + getTypePlanComptable() +
            ", typeMoyenPaiement=" + getTypeMoyenPaiement() +
            ", categorieOperation=" + getCategorieOperation() +
            "}";
    }

    public CompteDTO getComptePrincipal() {
        return comptePrincipal;
    }

    public void setComptePrincipal(CompteDTO comptePrincipal) {
        this.comptePrincipal = comptePrincipal;
    }

    public CompteDTO getCompteSecondaire() {
        return compteSecondaire;
    }

    public void setCompteSecondaire(CompteDTO compteSecondaire) {
        this.compteSecondaire = compteSecondaire;
    }

    public TypePlanComptableDTO getTypePlanComptable() {
        return typePlanComptable;
    }

    public void setTypePlanComptable(TypePlanComptableDTO typePlanComptable) {
        this.typePlanComptable = typePlanComptable;
    }

    public TypeMoyenPaiementDTO getTypeMoyenPaiement() {
        return typeMoyenPaiement;
    }

    public void setTypeMoyenPaiement(TypeMoyenPaiementDTO typeMoyenPaiement) {
        this.typeMoyenPaiement = typeMoyenPaiement;
    }

	public CategorieOperationDTO getCategorieOperation() {
		return categorieOperation;
	}

	public void setCategorieOperation(CategorieOperationDTO categorieOperation) {
		this.categorieOperation = categorieOperation;
	}
}
