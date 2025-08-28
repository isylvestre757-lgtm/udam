package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.util.List;

/**
 * A DTO for the CriteresRecherchePrestataireCodeTypePrestataireDto.
 */
public class CriteresRecherchePrestataireCodeTypePrestataireDto implements Serializable {
    List<Long> prestataireIds;
    String codeTypePrestataire;

    public List<Long> getPrestataireIds() {
        return prestataireIds;
    }

    public void setPrestataireIds(List<Long> prestataireIds) {
        this.prestataireIds = prestataireIds;
    }

    public String getCodeTypePrestataire() {
        return codeTypePrestataire;
    }

    public void setCodeTypePrestataire(String codeTypePrestataire) {
        this.codeTypePrestataire = codeTypePrestataire;
    }

    @Override
    public String toString() {
        return "CriteresRecherchePrestataireCodeTypePrestataireDto [prestataireIds=" + prestataireIds + ", codeTypePrestataire=" + codeTypePrestataire
                + "]";
    }






}
