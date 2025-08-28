package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.util.List;
import java.time.LocalDate;

/**
 * A DTO for the Cotisation and Operation entities.
 */
public class CotisationOperationRenouvellementDto implements Serializable {

private CotisationDTO cotisation;

private OperationDTO operation;

private int nbreMois;

private LocalDate dateDebut;

private LocalDate dateFin;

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

public LocalDate getDateDebut() {
    return dateDebut;
}

public void setDateDebut(LocalDate dateDebut) {
    this.dateDebut = dateDebut;
}

public LocalDate getDateFin() {
    return dateFin;
}

public void setDateFin(LocalDate dateFin) {
    this.dateFin = dateFin;
}
}
