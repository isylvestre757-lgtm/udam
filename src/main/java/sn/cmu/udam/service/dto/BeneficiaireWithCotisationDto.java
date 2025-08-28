package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the Adhesion entity.
 */
public class BeneficiaireWithCotisationDto implements Serializable {

private BeneficiaireDTO beneficiaire;

private CotisationDTO cotisation;

private StructureDTO structure;

private Integer nbrMembres;

private Double montantCotisation;


public BeneficiaireWithCotisationDto() {
}


public BeneficiaireWithCotisationDto(
    BeneficiaireDTO beneficiaire,
    CotisationDTO cotisation
){
    this.beneficiaire = beneficiaire;
    this.cotisation = cotisation;
}


public BeneficiaireWithCotisationDto(
    BeneficiaireDTO beneficiaire,
    CotisationDTO cotisation,
    StructureDTO structure
){
    this.beneficiaire = beneficiaire;
    this.cotisation = cotisation;
    this.structure = structure;
}

/**
 * @return the adhesion
 */
public BeneficiaireDTO getBeneficiaire() {
    return beneficiaire;
}

/**
 * @param adhesion the adhesion to set
 */
public void setBeneficiaire(BeneficiaireDTO beneficiaire) {
    this.beneficiaire = beneficiaire;
}

public CotisationDTO getCotisation() {
    return cotisation;
}

public void setCotisation(CotisationDTO cotisation) {
    this.cotisation = cotisation;
}

/**
 * @return the structure
 */
public StructureDTO getStructure() {
    return structure;
}

/**
 * @param structure the structure to set
 */
public void setStructure(StructureDTO structure) {
    this.structure = structure;
}


@Override
public boolean equals(Object o) {
    if (o == this)
        return true;
    if (!(o instanceof BeneficiaireWithCotisationDto)) {
        return false;
    }
    BeneficiaireWithCotisationDto beneficiaireWithCotisationDto = (BeneficiaireWithCotisationDto) o;
    return Objects.equals(beneficiaire, beneficiaireWithCotisationDto.beneficiaire) && Objects.equals(cotisation, beneficiaireWithCotisationDto.cotisation)  && Objects.equals(structure, beneficiaireWithCotisationDto.structure);
}

@Override
public int hashCode() {
    return Objects.hash(beneficiaire, cotisation, structure);
}

@Override
public String toString() {
    return "{" +
        " beneficiaire='" + getBeneficiaire() + "'" +
        ", cotisation='" + getCotisation() + "'" +
        ", structure='" + getStructure() + "'" +
        "}";
}

public BeneficiaireWithCotisationDto(BeneficiaireDTO beneficiaire, CotisationDTO cotisation, Integer nbrMembres,
                                 Double montantCotisation) {
    this.beneficiaire = beneficiaire;
    this.cotisation = cotisation;
    this.nbrMembres = nbrMembres;
    this.montantCotisation = montantCotisation;
}

public Integer getNbrMembres() {
    return nbrMembres;
}

public void setNbrMembres(Integer nbrMembres) {
    this.nbrMembres = nbrMembres;
}

public Double getMontantCotisation() {
    return montantCotisation;
}

public void setMontantCotisation(Double montantCotisation) {
    this.montantCotisation = montantCotisation;
}


}
