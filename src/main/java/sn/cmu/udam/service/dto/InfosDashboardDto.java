package sn.cmu.udam.service.dto;
import java.io.Serializable;
import java.util.List;

/**
 * A DTO for the InfosDashboardDto.
 */
public class InfosDashboardDto implements Serializable {

    public InfosDashboardDto() {
        
    }

    private Long nbBenefAjour;

    private Long nbBenefNonAjour;

    private Long nbAdhesionGroupe;

    private Long nbAdhesionFamille;

    private Long nbTBClassique;

    private Long nbTBBSF;

    private Long nbTBCEC;

    private Long nbTBCmuDaara;

    private Long nbTBCmuEleve;

    private Long nbTBAutre;

    private Long nbConvActe;

    private Long nbConvForfait;

    public Long getNbBenefAjour() {
        return nbBenefAjour;
    }

    public void setNbBenefAjour(Long nbBenefAjour) {
        this.nbBenefAjour = nbBenefAjour;
    }

    public Long getNbBenefNonAjour() {
        return nbBenefNonAjour;
    }

    public void setNbBenefNonAjour(Long nbBenefNonAjour) {
        this.nbBenefNonAjour = nbBenefNonAjour;
    }

    public Long getNbAdhesionGroupe() {
        return nbAdhesionGroupe;
    }

    public void setNbAdhesionGroupe(Long nbAdhesionGroupe) {
        this.nbAdhesionGroupe = nbAdhesionGroupe;
    }

   

    public Long getNbAdhesionFamille() {
        return nbAdhesionFamille;
    }

    public void setNbAdhesionFamille(Long nbAdhesionFamille) {
        this.nbAdhesionFamille = nbAdhesionFamille;
    }

    public Long getNbTBClassique() {
        return nbTBClassique;
    }

    public void setNbTBClassique(Long nbTBClassique) {
        this.nbTBClassique = nbTBClassique;
    }

    public Long getNbTBBSF() {
        return nbTBBSF;
    }

    public void setNbTBBSF(Long nbTBBSF) {
        this.nbTBBSF = nbTBBSF;
    }

    
    public Long getNbTBAutre() {
        return nbTBAutre;
    }

    public void setNbTBAutre(Long nbTBAutre) {
        this.nbTBAutre = nbTBAutre;
    }

    public Long getNbConvActe() {
        return nbConvActe;
    }

    public void setNbConvActe(Long nbConvActe) {
        this.nbConvActe = nbConvActe;
    }

    public Long getNbConvForfait() {
        return nbConvForfait;
    }

    public void setNbConvForfait(Long nbConvForfait) {
        this.nbConvForfait = nbConvForfait;
    }

    public Long getNbTBCEC() {
        return nbTBCEC;
    }

    public void setNbTBCEC(Long nbTBCEC) {
        this.nbTBCEC = nbTBCEC;
    }

    public Long getNbTBCmuDaara() {
        return nbTBCmuDaara;
    }

    public void setNbTBCmuDaara(Long nbTBCmuDaara) {
        this.nbTBCmuDaara = nbTBCmuDaara;
    }

    public Long getNbTBCmuEleve() {
        return nbTBCmuEleve;
    }

    public void setNbTBCmuEleve(Long nbTBCmuEleve) {
        this.nbTBCmuEleve = nbTBCmuEleve;
    }

    @Override
    public String toString() {
        return "InfosDashboardDto [nbBenefAjour=" + nbBenefAjour + ", nbBenefNonAjour=" + nbBenefNonAjour
                + ", nbAdhesionGroupe=" + nbAdhesionGroupe + ", nbAdhesionFamille=" + nbAdhesionFamille
                + ", nbTBClassique=" + nbTBClassique + ", nbTBBSF=" + nbTBBSF + ", nbTBCEC=" + nbTBCEC
                + ", nbTBCmuDaara=" + nbTBCmuDaara + ", nbTBCmuEleve=" + nbTBCmuEleve + ", nbTBAutre=" + nbTBAutre
                + ", nbConvActe=" + nbConvActe + ", nbConvForfait=" + nbConvForfait + "]";
    }






}
