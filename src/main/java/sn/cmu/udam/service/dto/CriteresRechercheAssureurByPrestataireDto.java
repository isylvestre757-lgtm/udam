package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.util.List;

/**
 * A DTO for the CriteresRechercheAssureurByPrestataireDto.
 */
public class CriteresRechercheAssureurByPrestataireDto implements Serializable {
    List<Long> assureurIds;

    public List<Long> getAssureurIds() {
        return assureurIds;
    }

    public void setAssureurIds(List<Long> assureurIds) {
        this.assureurIds = assureurIds;
    }

    @Override
    public String toString() {
        return "CriteresRechercheAssureurByPrestataireDto [assureurIds=" + assureurIds + "]";
    }





}
