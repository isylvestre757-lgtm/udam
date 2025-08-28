package sn.cmu.udam.domain;

import java.io.Serializable;
import java.time.Instant;
import javax.persistence.*;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import sn.cmu.udam.domain.enumeration.Sexe;
import sn.cmu.udam.service.dto.CategorieTBDTO;

/**
 * A TypeBeneficiaire.
 */
@Entity
@Table(name = "type_beneficiaire")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class TypeBeneficiaire implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "code")
    private String code;

    @Column(name = "categorieTBId")
    private Long categorieTBId;
    

    @Column(name = "libelle")
    private String libelle;

    @Column(name = "est_gratuit")
    private Boolean estGratuit;

    @Column(name = "est_Fe")
    private Boolean estFe;

    @Enumerated(EnumType.STRING)
    @Column(name = "genre")
    private Sexe genre;

    @Column(name = "montant_cotisation")
    private Double montantCotisation;

    @Column(name = "montant_droit_adhesion")
    private Double montantDroitAdhesion;

    @Column(name = "periode_observation")
    private Integer periodeObservation;

    @Column(name = "structure_id")
    private Long structureId;

    @Column(name = "type_structure_id")
    private Long typeStructureId;

    @Column(name = "user_insert_id")
    private Long userInsertId;

    @Column(name = "etat")
    private Boolean etat;

    @Lob
    @Column(name = "photo")
    private byte[] photo;

    @Column(name = "photo_content_type")
    private String photoContentType;

    @Column(name = "user_update_id")
    private Long userUpdateId;

    @Column(name = "date_insert")
    private Instant dateInsert;

    @Column(name = "date_update")
    private Instant dateUpdate;

    @ManyToOne
    private PaquetSoin paquetSoin;

    private CategorieTBDTO categorieTB;

    // jhipster-needle-entity-add-field - JHipster will add fields here
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public TypeBeneficiaire id(Long id) {
        this.id = id;
        return this;
    }

    public Boolean getEtat() {
        return etat;
    }

    public void setEtat(Boolean etat) {
        this.etat = etat;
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

    

    public CategorieTBDTO getCategorieTB() {
        return categorieTB;
    }

    public void setCategorieTB(CategorieTBDTO categorieTB) {
        this.categorieTB = categorieTB;
    }

    public String getCode() {
        return this.code;
    }


    public TypeBeneficiaire code(String code) {
        this.code = code;
        return this;
    }

    public void setCode(String code) {
        this.code = code;
    }


    public Long getCategorieTBId() {
        return this.categorieTBId;
    }

    public TypeBeneficiaire categorieTBId(Long categorieTBId) {
        this.categorieTBId = categorieTBId;
        return this;
    }

    public void setCategorieTBId(Long categorieTBId) {
        this.categorieTBId = categorieTBId;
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
        return this.libelle;
    }

    public TypeBeneficiaire libelle(String libelle) {
        this.libelle = libelle;
        return this;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public Long getStructureId() {
        return this.structureId;
    }

    public TypeBeneficiaire structureId(Long structureId) {
        this.structureId = structureId;
        return this;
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

    public Long getUserInsertId() {
        return this.userInsertId;
    }

    public TypeBeneficiaire userInsertId(Long userInsertId) {
        this.userInsertId = userInsertId;
        return this;
    }

    public void setUserInsertId(Long userInsertId) {
        this.userInsertId = userInsertId;
    }

    public Long getUserUpdateId() {
        return this.userUpdateId;
    }

    public TypeBeneficiaire userUpdateId(Long userUpdateId) {
        this.userUpdateId = userUpdateId;
        return this;
    }

    public void setUserUpdateId(Long userUpdateId) {
        this.userUpdateId = userUpdateId;
    }

    public Instant getDateInsert() {
        return this.dateInsert;
    }

    public TypeBeneficiaire dateInsert(Instant dateInsert) {
        this.dateInsert = dateInsert;
        return this;
    }

    public void setDateInsert(Instant dateInsert) {
        this.dateInsert = dateInsert;
    }

    public Instant getDateUpdate() {
        return this.dateUpdate;
    }

    public TypeBeneficiaire dateUpdate(Instant dateUpdate) {
        this.dateUpdate = dateUpdate;
        return this;
    }

    public void setDateUpdate(Instant dateUpdate) {
        this.dateUpdate = dateUpdate;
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

    public PaquetSoin getPaquetSoin() {
        return paquetSoin;
    }

    public void setPaquetSoin(PaquetSoin paquetSoin) {
        this.paquetSoin = paquetSoin;
    }

// jhipster-needle-entity-add-getters-setters - JHipster will add getters and
    // setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TypeBeneficiaire)) {
            return false;
        }
        return id != null && id.equals(((TypeBeneficiaire) o).id);
    }

    @Override
    public int hashCode() {
        // see
        // https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    @Override
    public String toString() {
        return "{" +
                " id='" + getId() + "'" +
                ", code='" + getCode() + "'" +
                ", categorieTBId='" + getCategorieTBId() + "'" +
                ", libelle='" + getLibelle() + "'" +
                ", estGratuit='" + isEstGratuit() + "'" +
                ", estFe='" + isEstFe() + "'" +
                ", genre='" + getGenre() + "'" +
                ", montantCotisation='" + getMontantCotisation() + "'" +
                ", montantDroitAdhesion='" + getMontantDroitAdhesion() + "'" +
                ", periodeObservation='" + getPeriodeObservation() + "'" +
                ", structureId='" + getStructureId() + "'" +
                ", typeStructureId='" + getTypeStructureId() + "'" +
                ", userInsertId='" + getUserInsertId() + "'" +
                ", etat='" + isEtat() + "'" +
                ", photo='" + getPhoto() + "'" +
                ", photoContentType='" + getPhotoContentType() + "'" +
                ", userUpdateId='" + getUserUpdateId() + "'" +
                ", dateInsert='" + getDateInsert() + "'" +
                ", dateUpdate='" + getDateUpdate() + "'" +
                "}";
    }

}
