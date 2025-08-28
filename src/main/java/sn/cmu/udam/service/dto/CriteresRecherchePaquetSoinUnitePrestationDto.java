package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.util.List;

/**
 * A DTO for the CriteresRechercheUnitePrestationDto.
 */
public class CriteresRecherchePaquetSoinUnitePrestationDto implements Serializable {
    List<Long> paquetSoinUnitePrestationIds;

    public List<Long> getPaquetSoinUnitePrestationIds() {
        return paquetSoinUnitePrestationIds;
    }

    public void setPaquetSoinUnitePrestationIds(List<Long> paquetSoinUnitePrestationIds) {
        this.paquetSoinUnitePrestationIds = paquetSoinUnitePrestationIds;
    }


    @Override
    public String toString() {
        return "CriteresRecherchePaquetSoinUnitePrestationDto{" +
            "paquetSoinUnitePrestationIds=" + paquetSoinUnitePrestationIds +
            '}';
    }
}
