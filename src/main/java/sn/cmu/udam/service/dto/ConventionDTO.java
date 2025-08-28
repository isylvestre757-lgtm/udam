package sn.cmu.udam.service.dto;
import org.springframework.web.multipart.MultipartFile;

import sn.cmu.udam.domain.enumeration.TypeFacturation;

import javax.persistence.Column;
import javax.persistence.Lob;
import java.io.File;
import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Objects;

/**
 * A DTO for the {@link sn.cmu.udam.domain.Convention} entity.
 */
public class ConventionDTO implements Serializable {

    private Long id;
    private Double caution;
    private String denomination;
    private Long structureAssureurId;
    private Long structurePrestataireId;
    private boolean etat;
    private Long userInsertId;
    private Long userUpdateId;
    private LocalDate dateInsert;
    private LocalDate dateDebutPeriode;
    private LocalDate dateFinPeriode;
    private Instant dateUpdate;
    private TypeFacturation typeFacturation;


    private String libellePrestataire;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public boolean getEtat() {
        return etat;
    }

    public void setEtat(boolean etat) {
        this.etat = etat;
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

    public Instant getDateUpdate() {
        return dateUpdate;
    }

    public void setDateUpdate(Instant dateUpdate) {
        this.dateUpdate = dateUpdate;
    }

    public Double getCaution() {
        return caution;
    }

    public String getLibellePrestataire() {
        return libellePrestataire;
    }

    public void setLibellePrestataire(String libellePrestataire) {
        this.libellePrestataire = libellePrestataire;
    }

    public void setCaution(Double caution) {
        this.caution = caution;
    }

    public boolean isEtat() {
        return etat;
    }

    public String getDenomination() {
        return denomination;
    }

    public void setDenomination(String denomination) {
        this.denomination = denomination;
    }

    public Long getStructureAssureurId() {
        return structureAssureurId;
    }

    public void setStructureAssureurId(Long structureAssureurId) {
        this.structureAssureurId = structureAssureurId;
    }

    public Long getStructurePrestataireId() {
        return structurePrestataireId;
    }

    public void setStructurePrestataireId(Long structurePrestataireId) {
        this.structurePrestataireId = structurePrestataireId;
    }

    public LocalDate getDateDebutPeriode() {
        return dateDebutPeriode;
    }

    public void setDateDebutPeriode(LocalDate dateDebutPeriode) {
        this.dateDebutPeriode = dateDebutPeriode;
    }

    public LocalDate getDateFinPeriode() {
        return dateFinPeriode;
    }

    public void setDateFinPeriode(LocalDate dateFinPeriode) {
        this.dateFinPeriode = dateFinPeriode;
    }

    
    public TypeFacturation getTypeFacturation() {
        return typeFacturation;
    }

    public void setTypeFacturation(TypeFacturation typeFacturation) {
        this.typeFacturation = typeFacturation;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ConventionDTO)) {
            return false;
        }

        ConventionDTO conventionDTO = (ConventionDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, conventionDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    @Override
    public String toString() {
        return "ConventionDTO{" +
            "id=" + id +
            ", caution=" + caution +
            ", denomination='" + denomination + '\'' +
            ", structureAssureurId=" + structureAssureurId +
            ", structurePrestataireId=" + structurePrestataireId +
            ", etat=" + etat +
            ", typeFacturation=" + typeFacturation +
            ", userInsertId=" + userInsertId +
            ", userUpdateId=" + userUpdateId +
            ", dateInsert=" + dateInsert +
            ", dateDebutPeriode=" + dateDebutPeriode +
            ", dateFinPeriode=" + dateFinPeriode +
            ", dateUpdate=" + dateUpdate +
           ", libellePrestataire='" + libellePrestataire + '\'' +
            '}';
    }
}
