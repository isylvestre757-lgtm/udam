package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.util.List;

/**
 * A DTO for the CriteresRechercheServiceOffertDto.
 */
public class CriteresRechercheForfaitPrestationDto implements Serializable {
    List<Long> forfaitPrestationIds;

    public List<Long> getForfaitPrestationIds() {
        return forfaitPrestationIds;
    }

    public void setForfaitPrestationIds(List<Long> forfaitPrestationIds) {
        this.forfaitPrestationIds = forfaitPrestationIds;
    }


    @Override
    public String toString() {
        return "CriteresRechercheForfaitPrestationDto{" +
            "forfaitPrestationIds=" + forfaitPrestationIds +
            '}';
    }
}
