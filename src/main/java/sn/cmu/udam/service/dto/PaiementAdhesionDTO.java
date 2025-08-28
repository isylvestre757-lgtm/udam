package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.util.List;


/**
 * A DTO for the Adhesion entity.
 */


public class PaiementAdhesionDTO implements Serializable {

    private AdhesionDTO adhesion;

    private OperationDTO operation;

    private Double montant;

    private  Long structureId;

    private Long moyenPaiementId;

    public AdhesionDTO getAdhesion() {
        return adhesion;
    }

    public void setAdhesion(AdhesionDTO adhesion) {
        this.adhesion = adhesion;
    }

    public OperationDTO getOperation() {
        return operation;
    }

    public void setOperation(OperationDTO operation) {
        this.operation = operation;
    }

    public Double getMontant() {
        return montant;
    }

    public void setMontant(Double montant) {
        this.montant = montant;
    }

    public Long getStructureId() {
        return structureId;
    }

    public void setStructureId(Long structureId) {
        this.structureId = structureId;
    }

    public Long getMoyenPaiementId() {
        return moyenPaiementId;
    }

    public void setMoyenPaiementId(Long moyenPaiementId) {
        this.moyenPaiementId = moyenPaiementId;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "PaiementAdhesionDTO{" +
            "adhesion=" + adhesion +
            ", operation=" + operation +
            ", montant=" + montant +
            ", structureId=" + structureId +
            ", moyenPaiementId=" + moyenPaiementId +
            '}';
    }
}

