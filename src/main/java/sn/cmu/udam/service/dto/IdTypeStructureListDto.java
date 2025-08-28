package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.util.List;

/**
 * A DTO for the IdTypeStructureListDto.
 */
public class IdTypeStructureListDto implements Serializable {

    private List<Long> typeStructureIDs;

    public List<Long> getTypeStructureIDs() {
        return typeStructureIDs;
    }

    public void setTypeStructureIDs(List<Long> typeStructureIDs) {
        this.typeStructureIDs = typeStructureIDs;
    }

    @Override
    public String toString() {
        return "IdTypeStructureListDto [typeStructureIDs=" + typeStructureIDs + "]";
    }





}
