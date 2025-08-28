package sn.cmu.udam.domain;

import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Arrays;
import javax.persistence.*;
import javax.validation.constraints.NotNull;

import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.web.multipart.MultipartFile;

import sn.cmu.udam.domain.enumeration.TypeFacturation;

/**
 * A Convention.
 */
@Entity
@Table(name = "convention")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class Convention implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "caution")
    private Double caution;

    @Column(name = "denomination")
    private String denomination;

    @NotNull
    @Column(name = "structure_assureur_id", nullable = false)
    private Long structureAssureurId;

    @NotNull
    @Column(name = "structure_prestataire_id", nullable = false)
    private Long structurePrestataireId;


    @Column(name = "etat")
    private boolean etat;

    @Column(name = "user_insert_id")
    private Long userInsertId;

    @Column(name = "user_update_id")
    private Long userUpdateId;

    @Column(name = "date_insert")
    private LocalDate dateInsert;

    @Column(name = "date_debut_periode")
    private LocalDate dateDebutPeriode;

    @Column(name = "date_fin_periode")
    private LocalDate dateFinPeriode;


    @Column(name = "date_update")
    private Instant dateUpdate;

    
    @Enumerated(EnumType.STRING)
    @Column(name = "typeFacturation")
    private TypeFacturation typeFacturation;



    // jhipster-needle-entity-add-field - JHipster will add fields here
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Convention id(Long id) {
        this.id = id;
        return this;
    }


    public boolean getEtat() {
        return this.etat;
    }

    public Convention etat(boolean etat) {
        this.etat = etat;
        return this;
    }

    public void setEtat(boolean etat) {
        this.etat = etat;
    }

    public Long getUserInsertId() {
        return this.userInsertId;
    }

    public Convention userInsertId(Long userInsertId) {
        this.userInsertId = userInsertId;
        return this;
    }

    public void setUserInsertId(Long userInsertId) {
        this.userInsertId = userInsertId;
    }

    public Long getUserUpdateId() {
        return this.userUpdateId;
    }

    public Convention userUpdateId(Long userUpdateId) {
        this.userUpdateId = userUpdateId;
        return this;
    }

    public void setUserUpdateId(Long userUpdateId) {
        this.userUpdateId = userUpdateId;
    }

    public LocalDate getDateInsert() {
        return this.dateInsert;
    }

    public Convention dateInsert(LocalDate dateInsert) {
        this.dateInsert = dateInsert;
        return this;
    }

    public void setDateInsert(LocalDate dateInsert) {
        this.dateInsert = dateInsert;
    }

    public Instant getDateUpdate() {
        return this.dateUpdate;
    }

    public Convention dateUpdate(Instant dateUpdate) {
        this.dateUpdate = dateUpdate;
        return this;
    }

    public void setDateUpdate(Instant dateUpdate) {
        this.dateUpdate = dateUpdate;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here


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

    public Double getCaution() {
        return caution;
    }

    public void setCaution(Double caution) {
        this.caution = caution;
    }

    public String getDenomination() {
        return denomination;
    }

    public void setDenomination(String denomination) {
        this.denomination = denomination;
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
        if (!(o instanceof Convention)) {
            return false;
        }
        return id != null && id.equals(((Convention) o).id);
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    @Override
    public String toString() {
        return "Convention{" +
            "id=" + id +
            ", caution=" + caution +
            ", denomination='" + denomination + '\'' +
            ", structureAssureurId=" + structureAssureurId +
            ", structurePrestataireId=" + structurePrestataireId +
            ", etat=" + etat +
            ", userInsertId=" + userInsertId +
            ", userUpdateId=" + userUpdateId +
            ", dateInsert=" + dateInsert +
            ", dateDebutPeriode=" + dateDebutPeriode +
            ", typeFacturation=" + typeFacturation +
            ", dateFinPeriode=" + dateFinPeriode +
            ", dateUpdate=" + dateUpdate +
            '}';
    }
}


