package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * A DTO for the list of UnitePrestationMedicamentListDto entity.
 */
public class UnitePrestationMedicamentListDto implements Serializable {

    private List<UniteprestationMedicamentDTO> upps;

    private String structureLibelle;

    private String regime;

    public UnitePrestationMedicamentListDto() {
        upps = new ArrayList<UniteprestationMedicamentDTO>();
    }

    public List<UniteprestationMedicamentDTO> getUpps() {
        return upps;
    }

    public void setUpps(List<UniteprestationMedicamentDTO> upps) {
        this.upps = upps;
    }

    public String getStructureLibelle() {
        return structureLibelle;
    }

    public void setStructureLibelle(String structureLibelle) {
        this.structureLibelle = structureLibelle;
    }

    public String getRegime() {
        return regime;
    }

    public void setRegime(String regime) {
        this.regime = regime;
    }
}
