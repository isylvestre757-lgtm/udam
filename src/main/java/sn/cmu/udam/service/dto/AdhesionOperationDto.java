package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.util.List;


/**
 * A DTO for the Adhesion entity.
 */


public class AdhesionOperationDto implements Serializable {

private AdhesionDTO adhesion;

private BeneficiaireDTO beneficiaire;


private OperationDTO operation;


public AdhesionDTO getAdhesion() {
    return adhesion;
}

public void setAdhesion(AdhesionDTO adhesion) {
    this.adhesion = adhesion;
}

public BeneficiaireDTO getBeneficiaire() {
    return beneficiaire;
}

public void setBeneficiaire(BeneficiaireDTO beneficiaire) {
    this.beneficiaire = beneficiaire;
}

public OperationDTO getOperation() {
    return operation;
}

public void setOperation(OperationDTO operation) {
    this.operation = operation;
}

@Override
public String toString() {
    return "AdhesionOperationDto [adhesion=" + this.adhesion + ", beneficiaire=" + this.beneficiaire +  ", operation=" + this.operation + "]";
}

}

