package sn.cmu.udam.service.dto;

import org.springframework.web.multipart.MultipartFile;

import sn.cmu.udam.domain.enumeration.TypeFacturation;
import sn.cmu.udam.service.ConventionService;

import javax.persistence.Lob;
import javax.validation.constraints.NotNull;
import java.io.File;
import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Date;
import java.util.Objects;


/**
 * A DTO for the {@link sn.cmu.udam.domain.Convention} entity.
 */
public class InfosConventionDto implements Serializable {

    private Long id;

    private Double caution;

    private boolean etat;

    private String denomination;

    @NotNull
    private Long structureAssureurId;
    @NotNull
    private Long structurePrestataireId;

    @NotNull
    private TypeFacturation typeFacturation;
  
    private Long userInsertId;
    private Long userUpdateId;
    private LocalDate dateInsert;
    private LocalDate dateDebutPeriode;
    private LocalDate dateFinPeriode;
    private Instant dateUpdate;
//avantmodif
   // private PaquetSoinServiceOffertDTO[] serviceOffertsChoisis;
   // private PaquetSoinServiceOffertDTO[] infosConventionServiceOffert;

//apres modif

   private ConventionForfaitDTO[] forfaitsChoisis;
    private InfosConventionForfaitDto[] infosConventionForfaits;
    private ConventionPaquetBenDTO[] paquetBensChoisis;
    private InfosConventionPaquetBenDto[] infosConventionPaquetBens;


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

    public boolean isEtat() {
        return etat;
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

    public Instant getDateUpdate() {
        return dateUpdate;
    }

    public void setDateUpdate(Instant dateUpdate) {
        this.dateUpdate = dateUpdate;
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



//avant modif

   /* public PaquetSoinServiceOffertDTO[] getServiceOffertsChoisis() {
        return serviceOffertsChoisis;
    }

    public void setServiceOffertsChoisis(PaquetSoinServiceOffertDTO[] serviceOffertsChoisis) {
        this.serviceOffertsChoisis = serviceOffertsChoisis;
    }

    public PaquetSoinServiceOffertDTO[] getInfosConventionServiceOffert() {
        return infosConventionServiceOffert;
    }

    public void setInfosConventionServiceOffert(PaquetSoinServiceOffertDTO[] infosConventionServiceOffert) {
        this.infosConventionServiceOffert = infosConventionServiceOffert;
    }*/



    //apres modif


    public ConventionForfaitDTO[] getForfaitsChoisis() {
        return forfaitsChoisis;
    }

    public void setForfaitsChoisis(ConventionForfaitDTO[] forfaitsChoisis) {
        this.forfaitsChoisis = forfaitsChoisis;
    }

    public InfosConventionForfaitDto[] getInfosConventionForfaits() {
        return infosConventionForfaits;
    }

    public void setInfosConventionForfaits(InfosConventionForfaitDto[] infosConventionForfaits) {
        this.infosConventionForfaits = infosConventionForfaits;
    }

    public ConventionPaquetBenDTO[] getPaquetBensChoisis() {
        return paquetBensChoisis;
    }

    public void setPaquetBensChoisis(ConventionPaquetBenDTO[] paquetBensChoisis) {
        this.paquetBensChoisis = paquetBensChoisis;
    }

    public InfosConventionPaquetBenDto[] getInfosConventionPaquetBens() {
        return infosConventionPaquetBens;
    }

    public void setInfosConventionPaquetBens(InfosConventionPaquetBenDto[] infosConventionPaquetBens) {
        this.infosConventionPaquetBens = infosConventionPaquetBens;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof InfosConventionDto)) {
            return false;
        }

        InfosConventionDto conventionDto = (InfosConventionDto) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, conventionDto.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore

}
