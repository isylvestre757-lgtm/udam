package sn.cmu.udam.service.dto;

import javax.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the Caisse entity.
 */
public class CaisseDTO implements Serializable {

    private static final long serialVersionUID = -7078393307084190423L;

    private Long id;

    private Long structureId;

    @NotNull
    private Integer numero;

    private String denomination;

    private Double solde;

    private TypeCaisseDTO typeCaisse;

    private CompteDTO compte;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getStructureId() {
        return structureId;
    }

    public void setStructureId(Long structureId) {
        this.structureId = structureId;
    }

    public Integer getNumero() {
        return numero;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

    public String getDenomination() {
        return denomination;
    }

    public void setDenomination(String denomination) {
        this.denomination = denomination;
    }

    public Double getSolde() {
        return solde;
    }

    public void setSolde(Double solde) {
        this.solde = solde;
    }



    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        CaisseDTO caisseDTO = (CaisseDTO) o;
        if (caisseDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), caisseDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "CaisseDTO{" +
            "id=" + getId() +
            ", structureId=" + getStructureId() +
            ", numero=" + getNumero() +
            ", denomination='" + getDenomination() + "'" +
            ", solde=" + getSolde() +
            ", typeCaisse=" + getTypeCaisse() +
            ", compte=" + getCompte() +
            "}";
    }

    public TypeCaisseDTO getTypeCaisse() {
        return typeCaisse;
    }

    public void setTypeCaisse(TypeCaisseDTO typeCaisse) {
        this.typeCaisse = typeCaisse;
    }

    public CompteDTO getCompte() {
        return compte;
    }

    public void setCompte(CompteDTO compte) {
        this.compte = compte;
    }
}
