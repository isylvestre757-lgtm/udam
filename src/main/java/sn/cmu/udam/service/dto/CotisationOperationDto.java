package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.util.List;

/**
 * A DTO for the Cotisation and Operation entities.
 */
public class CotisationOperationDto implements Serializable {

    private CotisationDTO cotisation;

    private OperationDTO operation;

    private int nbreMois;

    public CotisationDTO getCotisation() {
        return cotisation;
    }

    public void setCotisation(CotisationDTO cotisation) {
        this.cotisation = cotisation;
    }

    public OperationDTO getOperation() {
        return operation;
    }

    public void setOperation(OperationDTO operation) {
        this.operation = operation;
    }

    public int getNbreMois() {
        return nbreMois;
    }

    public void setNbreMois(int nbreMois) {
        this.nbreMois = nbreMois;
    }

@Override
    public String toString() {
        return "CotisationOperationDto [cotisation=" + cotisation + ", operation=" + operation+"]";
    }






}
