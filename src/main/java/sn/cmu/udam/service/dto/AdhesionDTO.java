package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;
import java.util.Date;

import org.mapstruct.Builder;
import sn.cmu.udam.domain.enumeration.Sexe;

import javax.persistence.Column;
import javax.persistence.Lob;
import java.time.LocalDate;

/**
 * A DTO for the {@link sn.cmu.udam.domain.Adhesion} entity.
 */
public class AdhesionDTO implements Serializable {

    private Long id;

    private Date dateAdhesion;

    private String adhesionType;

    private Integer nbrMembre;

    private Integer nbrMembreInsert;

    private Integer nbrAdherent;

    private String prenom;

    private String nom;

    private String statut;

    private String adresse;

    private Sexe sexe;

    private String email;

    private String telephone;

    private String lieuNaissance;

    private LocalDate dateNaissance;

    private String typePiece;

    private String numeroPiece;
        private String numeroRNU;

    private String denomination;

    private String codeRegion;

    private Double montantAcompte;

    private Boolean estPaye;

    private Boolean ecritureComptable;

    private Long structureId;

    private Long userInsertId;

    private Long userUpdateId;

    private Instant dateInsert;

    private Instant dateUpdate;

    private GroupeDTO groupe;

    private LocalDate dateDebutc;

    private LocalDate dateFinc;

    // private CotisationDTO cotisation;

    private RelationDTO relation;

    private TypeBeneficiaireDTO typeBeneficiaire;

    private TypeGroupeDTO typeGroupe;

    @Lob
    private byte[] photo;

    private String photoContentType;

    private String commune;

    private String reference;

    private Long idOffLine;

    private Long idRegion;

    private Long idDepartement;

    public String getCommune() {
        return commune;
    }

    public void setCommune(String commune) {
        this.commune = commune;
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

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Date getDateAdhesion() {
        return dateAdhesion;
    }

    public void setDateAdhesion(Date dateAdhesion) {
        this.dateAdhesion = dateAdhesion;
    }

    public Integer getNbrMembre() {
        return nbrMembre;
    }

    public void setNbrMembre(Integer nbrMembre) {
        this.nbrMembre = nbrMembre;
    }

    public Integer getNbrMembreInsert() {
        return this.nbrMembreInsert;
    }

    public void setNbrMembreInsert(Integer nbrMembreInsert) {
        this.nbrMembreInsert = nbrMembreInsert;
    }

    public Integer getNbrAdherent() {
        return nbrAdherent;
    }

    public void setNbrAdherent(Integer nbrAdherent) {
        this.nbrAdherent = nbrAdherent;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public Sexe getSexe() {
        return sexe;
    }

    public void setSexe(Sexe sexe) {
        this.sexe = sexe;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getLieuNaissance() {
        return lieuNaissance;
    }

    public void setLieuNaissance(String lieuNaissance) {
        this.lieuNaissance = lieuNaissance;
    }

    public LocalDate getDateNaissance() {
        return dateNaissance;
    }

    public void setDateNaissance(LocalDate dateNaissance) {
        this.dateNaissance = dateNaissance;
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

    public String getDenomination() {
        return denomination;
    }

    public void setDenomination(String denomination) {
        this.denomination = denomination;
    }

    public Double getMontantAcompte() {
        return montantAcompte;
    }

    public void setMontantAcompte(Double montantAcompte) {
        this.montantAcompte = montantAcompte;
    }

    public Boolean getEstPaye() {
        return estPaye;
    }

    public void setEstPaye(Boolean estPaye) {
        this.estPaye = estPaye;
    }

    public Boolean getEcritureComptable() {
        return ecritureComptable;
    }

    public void setEcritureComptable(Boolean ecritureComptable) {
        this.ecritureComptable = ecritureComptable;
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

    public String getCodeRegion() {
        return codeRegion;
    }

    public void setCodeRegion(String codeRegion) {
        this.codeRegion = codeRegion;
    }

    public GroupeDTO getGroupe() {
        return groupe;
    }

    public void setGroupe(GroupeDTO groupe) {
        this.groupe = groupe;
    }

    public Boolean isEstPaye() {
        return this.estPaye;
    }

    public Boolean isEcritureComptable() {
        return this.ecritureComptable;
    }

    public LocalDate getDateDebutc() {
        return this.dateDebutc;
    }

    public void setDateDebutc(LocalDate dateDebutc) {
        this.dateDebutc = dateDebutc;
    }

    public LocalDate getDateFinc() {
        return this.dateFinc;
    }

    public void setDateFinc(LocalDate dateFinc) {
        this.dateFinc = dateFinc;
    }

    public String getNumeroRNU() {
        return numeroRNU;
    }

    public void setNumeroRNU(String numeroRNU) {
        this.numeroRNU = numeroRNU;
    }

    public RelationDTO getRelation() {
        return relation;
    }

    public void setRelation(RelationDTO relation) {
        this.relation = relation;
    }

    public TypeBeneficiaireDTO getTypeBeneficiaire() {
        return typeBeneficiaire;
    }

    public void setTypeBeneficiaire(TypeBeneficiaireDTO typeBeneficiaire) {
        this.typeBeneficiaire = typeBeneficiaire;
    }

    public TypeGroupeDTO getTypeGroupe() {
        return typeGroupe;
    }

    public void setTypeGroupe(TypeGroupeDTO typeGroupe) {
        this.typeGroupe = typeGroupe;
    }

    public String getAdhesionType() {
        return adhesionType;
    }

    public void setAdhesionType(String adhesionType) {
        this.adhesionType = adhesionType;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }


    public Long getIdOffLine() {
        return idOffLine;
    }

    public void setIdOffLine(Long idOffLine) {
        this.idOffLine = idOffLine;
    }

    public Long getIdRegion(){
        return idRegion;
    }
    public void setIdRegion(Long idRegion){
        this.idRegion = idRegion;
    }

    public Long getIdDepartement(){
        return idDepartement;
    }

    public void setIdDepartement(Long idDepartement){
        this.idDepartement = idDepartement;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AdhesionDTO)) {
            return false;
        }

        AdhesionDTO adhesionDTO = (AdhesionDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, adhesionDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    @Override
    public String toString() {
        return "{" +
                " id='" + getId() + "'" +
                ", dateAdhesion='" + getDateAdhesion() + "'" +
                ", adhesionType='" + getAdhesionType() + "'" +
                ", nbrMembre='" + getNbrMembre() + "'" +
                ", nbrMembreInsert='" + getNbrMembreInsert() + "'" +
                ", nbrAdherent='" + getNbrAdherent() + "'" +
                ", prenom='" + getPrenom() + "'" +
                ", nom='" + getNom() + "'" +
                ", statut='" + getStatut() + "'" +
                ", adresse='" + getAdresse() + "'" +
                ", sexe='" + getSexe() + "'" +
                ", email='" + getEmail() + "'" +
                ", telephone='" + getTelephone() + "'" +
                ", lieuNaissance='" + getLieuNaissance() + "'" +
                ", dateNaissance='" + getDateNaissance() + "'" +
                ", typePiece='" + getTypePiece() + "'" +
                ", numeroPiece='" + getNumeroPiece() + "'" +
                ", denomination='" + getDenomination() + "'" +
                ", codeRegion='" + getCodeRegion() + "'" +
                ", montantAcompte='" + getMontantAcompte() + "'" +
                ", estPaye='" + isEstPaye() + "'" +
                ", ecritureComptable='" + isEcritureComptable() + "'" +
                ", structureId='" + getStructureId() + "'" +
                ", userInsertId='" + getUserInsertId() + "'" +
                ", userUpdateId='" + getUserUpdateId() + "'" +
                ", dateInsert='" + getDateInsert() + "'" +
                ", dateUpdate='" + getDateUpdate() + "'" +
                ", groupe='" + getGroupe() + "'" +
                ", dateDebutc='" + getDateDebutc() + "'" +
                ", dateFinc='" + getDateFinc() + "'" +
                ", relation='" + getRelation() + "'" +
                ", typeBeneficiaire='" + getTypeBeneficiaire() + "'" +
                ", typeGroupe='" + getTypeGroupe() + "'" +
                ", region='" + getIdRegion() + "'" +
                ", departement='" + getIdDepartement() + "'" +
                "}";
    }



}
