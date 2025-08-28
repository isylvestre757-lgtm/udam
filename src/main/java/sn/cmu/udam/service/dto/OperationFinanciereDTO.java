package sn.cmu.udam.service.dto;
import javax.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the OperationFinanciere entity. BIG NON UTILISE MAINTENANT
 */
public class OperationFinanciereDTO implements Serializable {

    private Long id;

    @NotNull
    private String typePiece;

    @NotNull
    private String numeroPiece;

    private Double montant;

    private Long structureId;

    private String provenance;


    private Long natureOperationId;

    private Long caisseId;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTypePiece() {
        return typePiece;
    }

    public void setTypePiece(String typePiece) {
        this.typePiece = typePiece;
    }

    public String getNumeroPiece() {
        return numeroPiece;
    }

    public void setNumeroPiece(String numeroPiece) {
        this.numeroPiece = numeroPiece;
    }

    public Double getMontant() {
        return montant;
    }

    public void setMontant(Double montant) {
        this.montant = montant;
    }

    public Long getStructureId() {
        return structureId;
    }

    public void setStructureId(Long structureId) {
        this.structureId = structureId;
    }

    public String getProvenance() {
        return provenance;
    }

    public void setProvenance(String provenance) {
        this.provenance = provenance;
    }

    public Long getNatureOperationId() {
        return natureOperationId;
    }

    public void setNatureOperationId(Long natureOperationId) {
        this.natureOperationId = natureOperationId;
    }

    public Long getCaisseId() {
        return caisseId;
    }

    public void setCaisseId(Long caisseId) {
        this.caisseId = caisseId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        OperationFinanciereDTO operationFinanciereDTO = (OperationFinanciereDTO) o;
        if (operationFinanciereDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), operationFinanciereDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "OperationFinanciereDTO{" +
            "id=" + getId() +
            ", typePiece='" + getTypePiece() + "'" +
            ", numeroPiece='" + getNumeroPiece() + "'" +
            ", montant=" + getMontant() +
            ", structureId=" + getStructureId() +
            ", provenance='" + getProvenance() + "'" +
            ", natureOperation=" + getNatureOperationId() +
            ", caisse=" + getCaisseId() +
            "}";
    }
}
