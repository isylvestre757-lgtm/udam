package sn.cmu.udam.service.dto;
import javax.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the Compte entity.
 */
public class CompteDTO implements Serializable {

    private Long id;

    @NotNull
    private String numero;

    @NotNull
    private String code;

    @NotNull
    private String libelle;

    private Boolean feuille;


    private CompteDTO sousCompte;

    private ClasseDTO classe;

    private TypeCompteDTO typeCompte;

    private TypePlanComptableDTO typePlanComptable;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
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

    public Boolean isFeuille() {
        return feuille;
    }

    public void setFeuille(Boolean feuille) {
        this.feuille = feuille;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        CompteDTO compteDTO = (CompteDTO) o;
        if (compteDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), compteDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "CompteDTO{" +
            "id=" + getId() +
            ", numero='" + getNumero() + "'" +
            ", code='" + getCode() + "'" +
            ", libelle='" + getLibelle() + "'" +
            ", feuille='" + isFeuille() + "'" +
            ", sousCompte=" + getSousCompte() +
            ", classe=" + getClasse() +
            ", typeCompte=" + getTypeCompte() +
            ", typePlanComptable=" + getTypePlanComptable() +
            "}";
    }

    public CompteDTO getSousCompte() {
        return sousCompte;
    }

    public void setSousCompte(CompteDTO sousCompte) {
        this.sousCompte = sousCompte;
    }

    public ClasseDTO getClasse() {
        return classe;
    }

    public void setClasse(ClasseDTO classe) {
        this.classe = classe;
    }

    public TypeCompteDTO getTypeCompte() {
        return typeCompte;
    }

    public void setTypeCompte(TypeCompteDTO typeCompte) {
        this.typeCompte = typeCompte;
    }

    public TypePlanComptableDTO getTypePlanComptable() {
        return typePlanComptable;
    }

    public void setTypePlanComptable(TypePlanComptableDTO typePlanComptable) {
        this.typePlanComptable = typePlanComptable;
    }
}
