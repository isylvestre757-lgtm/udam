package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * A DTO for the list of ServiceOffertPrestation entity.
 */
public class PrestationMedicamentListDTO implements Serializable {

    private List<PrestationMedicamentDTO> psm;

    private String structureLibelle;

    private String regime;

    public PrestationMedicamentListDTO() {
        psm = new ArrayList<PrestationMedicamentDTO>();
    }

    public List<PrestationMedicamentDTO> getPsm() {
        return psm;
    }

    public void setPsm(List<PrestationMedicamentDTO> psm) {
        this.psm = psm;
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
