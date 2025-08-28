package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonCreator;

/**
 * A DTO for the {@link sn.cmu.udam.domain.Cotisation} entity.
 */
// @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
public class CotisationDTO implements Serializable {

    private Long id;

    private Double montant;

    private Double totalAPayer;

    private LocalDate dateDebut;

    private LocalDate dateFin;

    private Long structureId;

    private Long userInsertId;

    private Long userUpdateId;

    private LocalDate dateInsert;

    private LocalDate dateUpdate;

    private Boolean ecritureComptable;

    private Boolean estPaye;

    private Integer nbreJours;

    private Integer delaiObservation;

    private LocalDate dateCotisation;

    // private String NatureOperation;

    private Boolean renouvellement;

    private TypeBeneficiaireDTO typeBeneficiaire;

    private TypeCotisationDTO typeCotisation;

    private BeneficiaireDTO beneficiaire;

    private AdhesionDTO adhesion;

    private OperationDTO operation;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public Long getUserInsertId() {
        return userInsertId;
    }

    public void setUserInsertId(Long userInsertId) {
        this.userInsertId = userInsertId;
    }

    public Long getUserUpdateId() {
        return userUpdateId;
    }

    public void setUserUpdateId(Long userUpdateId) {
        this.userUpdateId = userUpdateId;
    }

    public LocalDate getDateInsert() {
        return dateInsert;
    }

    public void setDateInsert(LocalDate dateInsert) {
        this.dateInsert = dateInsert;
    }

    public LocalDate getDateUpdate() {
        return dateUpdate;
    }

    public void setDateUpdate(LocalDate dateUpdate) {
        this.dateUpdate = dateUpdate;
    }

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(LocalDate dateDebut) {
        this.dateDebut = dateDebut;
    }

    public LocalDate getDateFin() {
        return dateFin;
    }

    public void setDateFin(LocalDate dateFin) {
        this.dateFin = dateFin;
    }

    public LocalDate getDateCotisation() {
        return dateCotisation;
    }

    public void setDateCotisation(LocalDate dateCotisation) {
        this.dateCotisation = dateCotisation;
    }

    public Double getTotalAPayer() {
        return totalAPayer;
    }

    public void setTotalAPayer(Double totalAPayer) {
        this.totalAPayer = totalAPayer;
    }

    public Boolean getEcritureComptable() {
        return ecritureComptable;
    }

    public void setEcritureComptable(Boolean ecritureComptable) {
        this.ecritureComptable = ecritureComptable;
    }

    public Boolean getEstPaye() {
        return estPaye;
    }

    public void setEstPaye(Boolean estPaye) {
        this.estPaye = estPaye;
    }

    public Integer getNbreJours() {
        return nbreJours;
    }

    public void setNbreJours(Integer nbreJours) {
        this.nbreJours = nbreJours;
    }

    public Integer getDelaiObservation() {
        return delaiObservation;
    }

    public void setDelaiObservation(Integer delaiObservation) {
        this.delaiObservation = delaiObservation;
    }

    /*
     * public String getNatureOperation() {
     * return NatureOperation;
     * }
     * 
     * public void setNatureOperation(String natureOperation) {
     * NatureOperation = natureOperation;
     * }
     */

    public Boolean getRenouvellement() {
        return renouvellement;
    }

    public void setRenouvellement(Boolean renouvellement) {
        this.renouvellement = renouvellement;
    }

    public TypeBeneficiaireDTO getTypeBeneficiaire() {
        return typeBeneficiaire;
    }

    public void setTypeBeneficiaire(TypeBeneficiaireDTO typeBeneficiaire) {
        this.typeBeneficiaire = typeBeneficiaire;
    }

    public TypeCotisationDTO getTypeCotisation() {
        return typeCotisation;
    }

    public void setTypeCotisation(TypeCotisationDTO typeCotisation) {
        this.typeCotisation = typeCotisation;
    }

    public BeneficiaireDTO getBeneficiaire() {
        return beneficiaire;
    }

    public void setBeneficiaire(BeneficiaireDTO beneficiaire) {
        this.beneficiaire = beneficiaire;
    }

    public AdhesionDTO getAdhesion() {
        return adhesion;
    }

    public void setAdhesion(AdhesionDTO adhesion) {
        this.adhesion = adhesion;
    }

    public OperationDTO getOperation() {
        return operation;
    }

    public void setOperation(OperationDTO operation) {
        this.operation = operation;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CotisationDTO)) {
            return false;
        }

        CotisationDTO cotisationDTO = (CotisationDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, cotisationDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "CotisationDTO{" +
                "id=" + getId() +
                ", montant=" + getMontant() +
                ", totalAPayer=" + getTotalAPayer() +
                ", dateDebut='" + getDateDebut() + "'" +
                ", dateFin='" + getDateFin() + "'" +
                ", structureId=" + getStructureId() +
                ", userInsertId=" + getUserInsertId() +
                ", userUpdateId=" + getUserUpdateId() +
                ", dateInsert='" + getDateInsert() + "'" +
                ", dateUpdate='" + getDateUpdate() + "'" +
                "}";
    }
}
