package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.util.List;

/**
 * A DTO for the TypeStructure entity.
 */
public class IdLibelleStructureListDto implements Serializable {

    private List<sn.cmu.udam.service.dto.IdLibelleStructureDto> assureurs;

    public List<sn.cmu.udam.service.dto.IdLibelleStructureDto> getAssureurs() {
        return assureurs;
    }

    public void setAssureurs(List<sn.cmu.udam.service.dto.IdLibelleStructureDto> assureurs) {
        this.assureurs = assureurs;
    }

    @Override
    public String toString() {
        return "IdLibelleStructureListDto [assureurs=" + assureurs + "]";
    }


}
