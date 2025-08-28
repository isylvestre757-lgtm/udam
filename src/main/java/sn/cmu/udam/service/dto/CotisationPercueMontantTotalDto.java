package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.util.List;

/**
 * A DTO for the Cotisation entity.
 */
public class CotisationPercueMontantTotalDto implements Serializable {

    
    private List<CotisationPercueDto> cotisations;

    private Double montantTotal ;

    @Override
    public String toString() {
        return "CotisationPercueMontantTotalDto{" +
            "cotisations=" + getCotisations() +
            ", montantTotal='" + getMontantTotal() + "'" +
            "}";
    }

    public List<CotisationPercueDto> getCotisations() {
        return cotisations;
    }

    public void setCotisations(List<CotisationPercueDto> cotisations) {
        this.cotisations = cotisations;
    }

    public Double getMontantTotal() {
        return montantTotal;
    }

    public void setMontantTotal(Double montantTotal) {
        this.montantTotal = montantTotal;
    }

    
    

    
}
