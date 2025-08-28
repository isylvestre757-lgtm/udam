package sn.cmu.udam.service.dto.offline;

import sn.cmu.udam.service.dto.CotisationDTO;
import sn.cmu.udam.service.dto.OperationDTO;

import java.util.List;

public class OperationCotisationSaved {

    List<OperationDTO> operationDTOList;
    List<CotisationDTO> cotisationDTOList;


    public OperationCotisationSaved() {
    }

    @Override
    public String toString() {
        return "OperationCotisationSaved{" +
            "operationDTOList=" + operationDTOList +
            ", cotisationDTOList=" + cotisationDTOList +
            '}';
    }

    public OperationCotisationSaved(List<OperationDTO> operationDTOList, List<CotisationDTO> cotisationDTOList) {
        this.operationDTOList = operationDTOList;
        this.cotisationDTOList = cotisationDTOList;
    }

    public List<OperationDTO> getOperationDTOList() {
        return operationDTOList;
    }

    public void setOperationDTOList(List<OperationDTO> operationDTOList) {
        this.operationDTOList = operationDTOList;
    }

    public List<CotisationDTO> getCotisationDTOList() {
        return cotisationDTOList;
    }

    public void setCotisationDTOList(List<CotisationDTO> cotisationDTOList) {
        this.cotisationDTOList = cotisationDTOList;
    }
}
