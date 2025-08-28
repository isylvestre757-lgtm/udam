package sn.cmu.udam.service.dto;

import java.util.List;

import java.time.*;
public class CotisationResponseDTO {
    private Long adhesionId;
    private LocalDate adhesionDateDebut;
    private LocalDate adhesionDateFin;

    private String beneficiaireCode;
    private LocalDate beneficiaireDateDebutC;
    private LocalDate beneficiaireDateFinC;

    private Double montant;
    private Boolean ecritureComptable;
    private Long beneficiaireId;

    // Getters et Setters

    public Long getAdhesionId() {
        return adhesionId;
    }

    public void setAdhesionId(Long adhesionId) {
        this.adhesionId = adhesionId;
    }

    public LocalDate getAdhesionDateDebut() {
        return adhesionDateDebut;
    }

    public void setAdhesionDateDebut(LocalDate adhesionDateDebut) {
        this.adhesionDateDebut = adhesionDateDebut;
    }

    public LocalDate getAdhesionDateFin() {
        return adhesionDateFin;
    }

    public void setAdhesionDateFin(LocalDate adhesionDateFin) {
        this.adhesionDateFin = adhesionDateFin;
    }

    public String getBeneficiaireCode() {
        return beneficiaireCode;
    }

    public void setBeneficiaireCode(String beneficiaireCode) {
        this.beneficiaireCode = beneficiaireCode;
    }

    public LocalDate getBeneficiaireDateDebutC() {
        return beneficiaireDateDebutC;
    }

    public void setBeneficiaireDateDebutC(LocalDate beneficiaireDateDebutC) {
        this.beneficiaireDateDebutC = beneficiaireDateDebutC;
    }

    public LocalDate getBeneficiaireDateFinC() {
        return beneficiaireDateFinC;
    }

    public void setBeneficiaireDateFinC(LocalDate beneficiaireDateFinC) {
        this.beneficiaireDateFinC = beneficiaireDateFinC;
    }

    public Double getMontant() {
        return montant;
    }

    public void setMontant(Double montant) {
        this.montant = montant;
    }

    public Boolean getEcritureComptable() {
        return ecritureComptable;
    }

    public void setEcritureComptable(Boolean ecritureComptable) {
        this.ecritureComptable = ecritureComptable;
    }

    public Long getBeneficiaireId() {
        return beneficiaireId;
    }

    public void setBeneficiaireId(Long beneficiaireId) {
        this.beneficiaireId = beneficiaireId;
    }
}
