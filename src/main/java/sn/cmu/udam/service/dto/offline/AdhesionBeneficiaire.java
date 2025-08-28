package sn.cmu.udam.service.dto.offline;

import java.util.List;

public class AdhesionBeneficiaire {
    private AdhesionOffline adhesion;
    private List<BeneficiaireOffline> beneficiaire;

    public AdhesionBeneficiaire() {
    }

    public AdhesionOffline getAdhesion() {
        return adhesion;
    }

    public void setAdhesion(AdhesionOffline adhesion) {
        this.adhesion = adhesion;
    }

    public List<BeneficiaireOffline> getBeneficiaire() {
        return beneficiaire;
    }

    public void setBeneficiaire(List<BeneficiaireOffline> beneficiaire) {
        this.beneficiaire = beneficiaire;
    }

    @Override
    public String toString() {
        return "AdhesionBeneficiaire{" +
            "adhesion=" + adhesion +
            ", beneficiaire=" + beneficiaire +
            '}';
    }
}
