package sn.cmu.udam.service.dto;

import javax.validation.constraints.*;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * A DTO for the Structure entity.
 */
public class StructureListDto implements Serializable {

    private List<StructureDTO> structures;

    public StructureListDto() {
        structures = new ArrayList<StructureDTO>();
    }

    public List<StructureDTO> getStructures() {
        return structures;
    }

    public void setStructures(List<StructureDTO> structures) {
        this.structures = structures;
    }

}
