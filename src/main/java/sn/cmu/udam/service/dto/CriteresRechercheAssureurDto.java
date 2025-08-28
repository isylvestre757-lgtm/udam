package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.util.List;

/**
 * A DTO for the CriteresRechercheFactureIndiv.
 */
public class CriteresRechercheAssureurDto implements Serializable {
    List<Long> assureurIds;
    String libelleAssureur;

    public List<Long> getAssureurIds() {
        return assureurIds;
    }

    public void setAssureurIds(List<Long> assureurIds) {
        this.assureurIds = assureurIds;
    }

    public String getLibelleAssureur() {
        return libelleAssureur;
    }

    public void setLibelleAssureur(String libelleAssureur) {
        this.libelleAssureur = libelleAssureur;
    }

    @Override
    public String toString() {
        return "CriteresRechercheAssureurDto [assureurIds=" + assureurIds + ", libelleAssureur=" + libelleAssureur
                + "]";
    }




}
