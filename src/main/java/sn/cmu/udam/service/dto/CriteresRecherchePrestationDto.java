package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.util.List;

/**
 * A DTO for the CriteresRechercheServiceOffertDto.
 */
public class CriteresRecherchePrestationDto implements Serializable {
    List<Long> prestationIds;

    public List<Long> getPrestationIds() {
        return prestationIds;
    }

    public void setPrestationIds(List<Long> prestationIds) {
        this.prestationIds = prestationIds;
    }

    @Override
    public String toString() {
        return "CriteresRecherchePrestationIdsDto [prestationIds=" + prestationIds + "]";
    }





}
