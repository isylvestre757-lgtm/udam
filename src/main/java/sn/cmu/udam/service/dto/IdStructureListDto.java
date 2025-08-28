package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.util.List;

/**
 * A DTO for the IdStructureListDto.
 */
public class IdStructureListDto implements Serializable {

    private List<Long> assureurIDs;

    public List<Long> getAssureurIDs() {
        return assureurIDs;
    }

    public void setAssureurIDs(List<Long> assureurIDs) {
        this.assureurIDs = assureurIDs;
    }

    @Override
    public String toString() {
        return "IdStructureListDto [assureurIDs=" + assureurIDs + "]";
    }



}
