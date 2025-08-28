package sn.cmu.udam.service.dto;

import sn.cmu.udam.domain.enumeration.Sexe;

import javax.persistence.Lob;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.time.Instant;
import java.util.Arrays;
import java.util.Objects;

/**
 * A DTO for the TypeBeneficiaire entity.
 */
public class TypeBeneficiaireDTO implements Serializable {

    private Long id;

    private String code;

    private Boolean estGratuit;

    private Boolean estFe;

    private Sexe genre;

    private String libelle;

    @NotNull
    private Long structureId;

    @NotNull
    private Long categorieTBId;
    
    private CategorieTBDTO categorieTB;

    private Long typeStructureId;

    private Long userInsertId;

    private Long userUpdateId;

    private Instant dateInsert;

    private Boolean etat;

    private Instant dateUpdate;

    private Double montantCotisation;

    private Double montantDroitAdhesion;

    @Lob
    private byte[] photo;

    private String photoContentType;

    private Integer periodeObservation;

    private ForfaitDTO[] forfaitchoisis;

    private PaquetSoinDTO paquetSoin;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public Boolean isEstGratuit() {
        return this.estGratuit;
    }

    public Boolean getEstGratuit() {
        return this.estGratuit;
    }

    public void setEstGratuit(Boolean estGratuit) {
        this.estGratuit = estGratuit;
    }

    
    public CategorieTBDTO getCategorieTB() {
        return categorieTB;
    }

    public void setCategorieTB(CategorieTBDTO categorieTB) {
        this.categorieTB = categorieTB;
    }

    public Boolean isEstFe() {
        return this.estFe;
    }

    public Boolean getEstFe() {
        return this.estFe;
    }

    public void setEstFe(Boolean estFe) {
        this.estFe = estFe;
    }

    public Boolean isEtat() {
        return this.etat;
    }

    public Sexe getGenre() {
        return genre;
    }

    public void setGenre(Sexe genre) {
        this.genre = genre;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

  

    public Boolean getEtat() {
        return etat;
    }

    public void setEtat(Boolean etat) {
        this.etat = etat;
    }

    public Long getStructureId() {
        return structureId;
    }
    public void setStructureId(Long structureId) {
        this.structureId = structureId;
    }


    
    public Long getCategorieTBId() {
        return categorieTBId;
    }
    public void setCategorieTBId(Long categorieTBId) {
        this.categorieTBId = categorieTBId;
    }

    public ForfaitDTO[] getForfaitchoisis() {
        return forfaitchoisis;
    }

    public void setForfaitchoisis(ForfaitDTO[] forfaitchoisis) {
        this.forfaitchoisis = forfaitchoisis;
    }

    public Long getTypeStructureId() {
        return typeStructureId;
    }

    public void setTypeStructureId(Long typeStructureId) {
        this.typeStructureId = typeStructureId;
    }

    public Double getMontantCotisation() {
        return montantCotisation;
    }

    public void setMontantCotisation(Double montantCotisation) {
        this.montantCotisation = montantCotisation;
    }

    public Double getMontantDroitAdhesion() {
        return montantDroitAdhesion;
    }

    public void setMontantDroitAdhesion(Double montantDroitAdhesion) {
        this.montantDroitAdhesion = montantDroitAdhesion;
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

    public Instant getDateInsert() {
        return dateInsert;
    }

    public void setDateInsert(Instant dateInsert) {
        this.dateInsert = dateInsert;
    }

    public Instant getDateUpdate() {
        return dateUpdate;
    }

    public void setDateUpdate(Instant dateUpdate) {
        this.dateUpdate = dateUpdate;
    }

    public Integer getPeriodeObservation() {
        return periodeObservation;
    }

    public void setPeriodeObservation(Integer periodeObservation) {
        this.periodeObservation = periodeObservation;
    }

    public byte[] getPhoto() {
        return photo;
    }

    public void setPhoto(byte[] photo) {
        this.photo = photo;
    }

    public String getPhotoContentType() {
        return photoContentType;
    }

    public void setPhotoContentType(String photoContentType) {
        this.photoContentType = photoContentType;
    }

    public PaquetSoinDTO getPaquetSoin() {
        return paquetSoin;
    }

    public void setPaquetSoin(PaquetSoinDTO paquetSoin) {
        this.paquetSoin = paquetSoin;
    }

@Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        TypeBeneficiaireDTO typeBeneficiaireDTO = (TypeBeneficiaireDTO) o;
        if (typeBeneficiaireDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), typeBeneficiaireDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "{" +
                " id='" + getId() + "'" +
                ", code='" + getCode() + "'" +
                ", estGratuit='" + isEstGratuit() + "'" +
                ", estFE='" + isEstFe() + "'" +
                ", genre='" + getGenre() + "'" +
                ", libelle='" + getLibelle() + "'" +
                ", structureId='" + getStructureId() + "'" +
                ", categorieTBId='" + getCategorieTBId() + "'" +
                ", typeStructureId='" + getTypeStructureId() + "'" +
                ", userInsertId='" + getUserInsertId() + "'" +
                ", userUpdateId='" + getUserUpdateId() + "'" +
                ", dateInsert='" + getDateInsert() + "'" +
                ", etat='" + isEtat() + "'" +
                ", dateUpdate='" + getDateUpdate() + "'" +
                ", montantCotisation='" + getMontantCotisation() + "'" +
                ", montantDroitAdhesion='" + getMontantDroitAdhesion() + "'" +
                ", photo='" + getPhoto() + "'" +
                ", photoContentType='" + getPhotoContentType() + "'" +
                ", periodeObservation='" + getPeriodeObservation() + "'" +
                ", forfaitchoisis='" + getForfaitchoisis() + "'" +
                "}";
    }

}
