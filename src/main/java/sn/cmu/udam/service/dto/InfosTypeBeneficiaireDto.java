package sn.cmu.udam.service.dto;

import sn.cmu.udam.domain.enumeration.Categorie;
import sn.cmu.udam.domain.enumeration.Sexe;

import javax.persistence.Lob;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Objects;

/**
 * A DTO for the {@link sn.cmu.udam.domain.Forfait} entity.
 */
public class InfosTypeBeneficiaireDto implements Serializable {

    private Long id;

    private String code;

    private String libelle;

    private Long categorieTBId;

    private CategorieTBDTO categorieTB;


    private Sexe genre;

    private Boolean estGratuit;

    private Boolean estFe;

    private Instant dateInsert;

    // private LocalDate dateEnregistrement;

    private Long userInsertId;

    private Instant dateUpdate;

    private Boolean etat;

    private Long userUpdateId;

    private Double montantCotisation;

    private Double montantDroitAdhesion;

    @Lob
    private byte[] photo;

    private String photoContentType;

    private Integer periodeObservation;

    private TypeBeneficiaireForfaitDTO[] ForfaitChoisis;

    private InfosTypeBeneficiaireForfaitDto[] infosTypeBeneficiaireForfait;
    private PaquetSoinDTO paquetSoin;

    private TypeBeneficiairePaquetSoinsDTO[] paquetSoinChoisis;
    private InfosTypeBeneficiairePaquetSoinDto[] infosTypeBeneficiairePaquetSoin;


    @NotNull
    private Long structureId;

    @NotNull
    private Long typeStructureId;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public CategorieTBDTO getCategorieTB() {
        return categorieTB;
    }

    public void setCategorieTB(CategorieTBDTO categorieTB) {
        this.categorieTB = categorieTB;
    }

    public Long getCategorieTBId() {
        return categorieTBId;
    }

    public void setCategorieTBId(Long categorieTBId) {
        this.categorieTBId = categorieTBId;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public Sexe getGenre() {
        return genre;
    }

    public void setGenre(Sexe genre) {
        this.genre = genre;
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

    public Boolean isEstFe() {
        return this.estFe;
    }

    public Boolean getEstFe() {
        return this.estFe;
    }

    public void setEstFe(Boolean estFe) {
        this.estFe = estFe;
    }

    public Long getStructureId() {
        return structureId;
    }

    public void setStructureId(Long structureId) {
        this.structureId = structureId;
    }

    public Long getTypeStructureId() {
        return typeStructureId;
    }

    public void setTypeStructureId(Long typeStructureId) {
        this.typeStructureId = typeStructureId;
    }

    public Boolean getEtat() {
        return etat;
    }

    public void setEtat(Boolean etat) {
        this.etat = etat;
    }

    public Boolean isEtat() {
        return this.etat;
    }

    public Instant getDateInsert() {
        return dateInsert;
    }

    public void setDateInsert(Instant dateInsert) {
        this.dateInsert = dateInsert;
    }

    public Long getUserInsertId() {
        return userInsertId;
    }

    public void setUserInsertId(Long userInsertId) {
        this.userInsertId = userInsertId;
    }

    public TypeBeneficiaireForfaitDTO[] getForfaitChoisis() {
        return ForfaitChoisis;
    }

    public void setForfaitChoisis(TypeBeneficiaireForfaitDTO[] ForfaitChoisis) {
        this.ForfaitChoisis = ForfaitChoisis;
    }

    public InfosTypeBeneficiaireForfaitDto[] getInfosTypeBeneficiaireForfait() {
        return infosTypeBeneficiaireForfait;
    }

    public void setInfosTypeBeneficiaireForfait(InfosTypeBeneficiaireForfaitDto[] infosTypeBeneficiaireForfait) {
        this.infosTypeBeneficiaireForfait = infosTypeBeneficiaireForfait;
    }

    
    public PaquetSoinDTO getPaquetSoin() {
        return paquetSoin;
    }

    public void setPaquetSoin(PaquetSoinDTO paquetSoin) {
        this.paquetSoin = paquetSoin;
    }

    public TypeBeneficiairePaquetSoinsDTO[] getPaquetSoinChoisis() {
        return paquetSoinChoisis;
    }

    public void setPaquetSoinChoisis(TypeBeneficiairePaquetSoinsDTO[] paquetSoinChoisis) {
        this.paquetSoinChoisis = paquetSoinChoisis;
    }

    public InfosTypeBeneficiairePaquetSoinDto[] getInfosTypeBeneficiairePaquetSoin() {
        return infosTypeBeneficiairePaquetSoin;
    }

    public void setInfosTypeBeneficiairePaquetSoin(InfosTypeBeneficiairePaquetSoinDto[] infosTypeBeneficiairePaquetSoin) {
        this.infosTypeBeneficiairePaquetSoin = infosTypeBeneficiairePaquetSoin;
    }

public Instant getDateUpdate() {
        return dateUpdate;
    }

    public void setDateUpdate(Instant dateUpdate) {
        this.dateUpdate = dateUpdate;
    }

    public Long getUserUpdateId() {
        return userUpdateId;
    }

    public void setUserUpdateId(Long userUpdateId) {
        this.userUpdateId = userUpdateId;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof InfosTypeBeneficiaireDto)) {
            return false;
        }

        InfosTypeBeneficiaireDto ForfaitDTO = (InfosTypeBeneficiaireDto) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, ForfaitDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore

    @Override
    public String toString() {
        return "{" +
                " id='" + getId() + "'" +
                ", code='" + getCode() + "'" +
                ", libelle='" + getLibelle() + "'" +
                ", genre='" + getGenre() + "'" +
                ", estGratuit='" + isEstGratuit() + "'" +
                ", estFe='" + isEstFe() + "'" +
                ", dateInsert='" + getDateInsert() + "'" +
                ", userInsertId='" + getUserInsertId() + "'" +
                ", dateUpdate='" + getDateUpdate() + "'" +
                ", etat='" + isEtat() + "'" +
                ", userUpdateId='" + getUserUpdateId() + "'" +
                ", montantCotisation='" + getMontantCotisation() + "'" +
                ", montantDroitAdhesion='" + getMontantDroitAdhesion() + "'" +
                ", photo='" + getPhoto() + "'" +
                ", photoContentType='" + getPhotoContentType() + "'" +
                ", periodeObservation='" + getPeriodeObservation() + "'" +
                ", ForfaitChoisis='" + getForfaitChoisis() + "'" +
                ", infosTypeBeneficiaireForfait='" + getInfosTypeBeneficiaireForfait() + "'" +
                ", structureId='" + getStructureId() + "'" +
                ", typeStructureId='" + getTypeStructureId() + "'" +
                "}";
    }

}
