package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * A DTO for the list of UnitePrestationPrestation entity.
 */
public class UnitePrestationPrestationListDto implements Serializable {

    private List<UniteprestationPrestationDTO> upps;

    private String structureLibelle;

    private String regime;

    public UnitePrestationPrestationListDto() {
        upps = new ArrayList<UniteprestationPrestationDTO>();
    }

    public List<UniteprestationPrestationDTO> getUpps() {
        return upps;
    }

    public void setUpps(List<UniteprestationPrestationDTO> upps) {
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
