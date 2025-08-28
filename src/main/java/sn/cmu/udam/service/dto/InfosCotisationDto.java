package sn.cmu.udam.service.dto;
import java.io.Serializable;

/**
 * A DTO for the Cotisation entity.
 */
public class InfosCotisationDto implements Serializable {

    private Double montantEmise;

    private Double montantPercue;

    private Double montantPercueAvance;

    public Double getMontantEmise() {
        return montantEmise;
    }

    public void setMontantEmise(Double montantEmise) {
        this.montantEmise = montantEmise;
    }

    public Double getMontantPercue() {
        return montantPercue;
    }

    public void setMontantPercue(Double montantPercue) {
        this.montantPercue = montantPercue;
    }

    public Double getMontantPercueAvance() {
        return montantPercueAvance;
    }

    public void setMontantPercueAvance(Double montantPercueAvance) {
        this.montantPercueAvance = montantPercueAvance;
    }





}
