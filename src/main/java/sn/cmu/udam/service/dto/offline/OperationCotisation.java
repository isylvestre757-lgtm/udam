package sn.cmu.udam.service.dto.offline;

import java.util.List;

public class OperationCotisation {

    List<OperationOffline> operationOfflineList;

    List<CotisationOffline> cotisationOfflines;

    public OperationCotisation(List<OperationOffline> operationOfflineList, List<CotisationOffline> cotisationOfflines) {
        this.operationOfflineList = operationOfflineList;
        this.cotisationOfflines = cotisationOfflines;
    }

    public OperationCotisation() {
    }

    public List<OperationOffline> getOperationOfflineList() {
        return operationOfflineList;
    }

    public void setOperationOfflineList(List<OperationOffline> operationOfflineList) {
        this.operationOfflineList = operationOfflineList;
    }

    public List<CotisationOffline> getCotisationOfflines() {
        return cotisationOfflines;
    }

    public void setCotisationOfflines(List<CotisationOffline> cotisationOfflines) {
        this.cotisationOfflines = cotisationOfflines;
    }

    @Override
    public String toString() {
        return "OperationCotisation{" +
            "operationOfflineList=" + operationOfflineList +
            ", cotisationOfflines=" + cotisationOfflines +
            '}';
    }
}
