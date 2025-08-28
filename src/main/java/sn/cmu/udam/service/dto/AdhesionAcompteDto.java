package sn.cmu.udam.service.dto;

import java.io.Serializable;

/**
 * A DTO for the Adhesion entity.
 */
public class AdhesionAcompteDto implements Serializable {

private AdhesionDTO adhesion;

private double montant;

public AdhesionDTO getAdhesion() {
    return adhesion;
}

public void setAdhesion(AdhesionDTO adhesion) {
    this.adhesion = adhesion;
}

public double getMontant() {
    return montant;
}

public void setMontant(double montant) {
    this.montant = montant;
}

@Override
public String toString() {
    return "AdhesionAcompteDto [Adhesion=" + adhesion + ", montant=" + montant + "]";
}


}
