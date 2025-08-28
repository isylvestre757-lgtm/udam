package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.util.List;

/**
 * A DTO for the CriteresRechercheUnitePrestationDto.
 */
public class CriteresRechercheUnitePrestationDto implements Serializable {
    List<Long> unitePrestationIds;

    public List<Long> getUnitePrestationIds() {
        return unitePrestationIds;
    }

    public void setUnitePrestationIds(List<Long> unitePrestationIds) {
        this.unitePrestationIds = unitePrestationIds;
    }

    @Override
    public String toString() {
        return "CriteresRechercheUnitePrestationDto [unitePrestationIds=" + unitePrestationIds + "]";
    }





}
