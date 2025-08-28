package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.util.List;

/**
 * A DTO for the CriteresRechercheFactureIndiv.
 */
public class CriteresRechercheAssureurRegimeDto implements Serializable {
    List<Long> assureurIds;
    String codeRegime;

    public List<Long> getAssureurIds() {
        return assureurIds;
    }

    public void setAssureurIds(List<Long> assureurIds) {
        this.assureurIds = assureurIds;
    }

    public String getCodeRegime() {
        return codeRegime;
    }

    public void setCodeRegime(String codeRegime) {
        this.codeRegime = codeRegime;
    }

    @Override
    public String toString() {
        return "CriteresRechercheAssureurRegimeDto [assureurIds=" + assureurIds + ", codeRegime=" + codeRegime
                + "]";
    }






}
