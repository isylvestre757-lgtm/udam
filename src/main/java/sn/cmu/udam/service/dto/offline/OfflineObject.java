package sn.cmu.udam.service.dto.offline;

import java.util.List;

public class OfflineObject {

    List<AdhesionBeneficiaire> adhesionBeneficiaireList ;
    List<BeneficiaireOffline> beneficiaireOfflineList;
    List<OperationOffline> operationOfflineList;


    public OfflineObject() {
    }

    public List<AdhesionBeneficiaire> getAdhesionBeneficiaireList() {
        return adhesionBeneficiaireList;
    }

    public void setAdhesionBeneficiaireList(List<AdhesionBeneficiaire> adhesionBeneficiaireList) {
        this.adhesionBeneficiaireList = adhesionBeneficiaireList;
    }

    public List<BeneficiaireOffline> getBeneficiaireOfflineList() {
        return beneficiaireOfflineList;
    }

    public void setBeneficiaireOfflineList(List<BeneficiaireOffline> beneficiaireOfflineList) {
        this.beneficiaireOfflineList = beneficiaireOfflineList;
    }

    public List<OperationOffline> getOperationOfflineList() {
        return operationOfflineList;
    }

    public void setOperationOfflineList(List<OperationOffline> operationOfflineList) {
        this.operationOfflineList = operationOfflineList;
    }

    @Override
    public String toString() {
        return "OfflineObject{" +
            "adhesionBeneficiaireList=" + adhesionBeneficiaireList +
            ", beneficiaireOfflineList=" + beneficiaireOfflineList +
            ", operationOfflineList=" + operationOfflineList +
            '}';
    }
}
