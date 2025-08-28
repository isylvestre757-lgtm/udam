package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.util.List;

/**
 * A DTO for the Adhesion entity.
 */
public class GroupeOperationDto implements Serializable {

private List<GroupeDTO> groupes;

private OperationDTO operation;

public List<GroupeDTO> getGroupes() {
    return groupes;
}

public void setGroupes(List<GroupeDTO> groupes) {
    this.groupes = groupes;
}

public OperationDTO getOperation() {
    return operation;
}

public void setOperation(OperationDTO operation) {
    this.operation = operation;
}

@Override
public String toString() {
    return "GroupeOperationDto [groupes=" + groupes + ", operation=" + operation + "]";
}

}
