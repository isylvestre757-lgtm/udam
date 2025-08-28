package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.util.List;

/**
 * A DTO for the CriteresRechercheServiceOffertDto.
 */
public class CriteresRechercheForfaitDto implements Serializable {
    List<Long> forfaitIds;

    public List<Long> getForfaitIds() {
        return forfaitIds;
    }

    public void setForfaitIds(List<Long> forfaitIds) {
        this.forfaitIds = forfaitIds;
    }

    @Override
    public String toString() {
        return "CriteresRechercheForfaitDto{" +
            "forfaitIds=" + forfaitIds +
            '}';
    }
}
