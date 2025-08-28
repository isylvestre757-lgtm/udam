package sn.cmu.udam.service.dto;
import java.io.Serializable;
import java.util.List;

/**
 * A DTO for the InfosDashboardDto.
 */
public class InfosDashboardGesDto implements Serializable {

    public InfosDashboardGesDto() {
        
    }

    private Long nbMutuelle;

    private Long nbBenef;

    private Long nbAdhesion;

    public Long getNbMutuelle() {
        return nbMutuelle;
    }

    public void setNbMutuelle(Long nbMutuelle) {
        this.nbMutuelle = nbMutuelle;
    }

    public Long getNbBenef() {
        return nbBenef;
    }

    public void setNbBenef(Long nbBenef) {
        this.nbBenef = nbBenef;
    }

    public Long getNbAdhesion() {
        return nbAdhesion;
    }

    public void setNbAdhesion(Long nbAdhesion) {
        this.nbAdhesion = nbAdhesion;
    }

    @Override
    public String toString() {
        return "InfosDashboardGesDto [nbMutuelle=" + nbMutuelle + ", nbBenef=" + nbBenef + ", nbAdhesion=" + nbAdhesion
                + "]";
    }

    
 
  

}
