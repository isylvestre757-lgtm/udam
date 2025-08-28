
package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Objects;
import java.util.Date;
import javax.persistence.Lob;
import sn.cmu.udam.domain.enumeration.Sexe;
import sn.cmu.udam.domain.TypeBeneficiaire;
import com.fasterxml.jackson.annotation.JsonFormat;


public class CarteBeneficiaireDTO {


private String code;

private String nom;

private String prenom;

private String adresse;

private LocalDate dateNaissance;

private String lieuNaissance;

private String telephone;

private Sexe sexe;

private byte[] photo;

private String photoContentType;

private String numeroPiece;

private String activitePrincipal;

private Long structureId;

private TypeBeneficiaire typeBeneficiaire;

private String typePiece;

private String trancheAge;

private LocalDate dateDebutc;

private LocalDate dateFinc;


public CarteBeneficiaireDTO(String code, String nom, String prenom, String adresse, LocalDate dateNaissance, String lieuNaissance, String telephone, Sexe sexe, byte[] photo, String photoContentType, String numeroPiece, String activitePrincipal, Long structureId, TypeBeneficiaire typeBeneficiaire, String typePiece, String trancheAge, LocalDate dateDebutc, LocalDate dateFinc) {
    this.code = code;
    this.nom = nom;
    this.prenom = prenom;
    this.adresse = adresse;
    this.dateNaissance = dateNaissance;
    this.lieuNaissance = lieuNaissance;
    this.telephone = telephone;
    this.sexe = sexe;
    this.photo = photo;
    this.photoContentType = photoContentType;
    this.numeroPiece = numeroPiece;
    this.activitePrincipal = activitePrincipal;
    this.structureId = structureId;
    this.typeBeneficiaire = typeBeneficiaire;
    this.typePiece = typePiece;
    this.trancheAge = trancheAge;
    this.dateDebutc = dateDebutc;
    this.dateFinc = dateFinc;
}

public String getCode() {
    return code;
}

public void setCode(String code) {
    this.code = code;
}

public String getNom() {
    return nom;
}

public void setNom(String nom) {
    this.nom = nom;
}

public String getPrenom() {
    return prenom;
}

public void setPrenom(String prenom) {
    this.prenom = prenom;
}

public String getAdresse() {
    return adresse;
}

public void setAdresse(String adresse) {
    this.adresse = adresse;
}

public LocalDate getDateNaissance() {
    return dateNaissance;
}

public void setDateNaissance(LocalDate dateNaissance) {
    this.dateNaissance = dateNaissance;
}

public String getLieuNaissance() {
    return lieuNaissance;
}

public void setLieuNaissance(String lieuNaissance) {
    this.lieuNaissance = lieuNaissance;
}

public String getTelephone() {
    return telephone;
}

public void setTelephone(String telephone) {
    this.telephone = telephone;
}

public Sexe getSexe() {
    return sexe;
}

public void setSexe(Sexe sexe) {
    this.sexe = sexe;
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

public String getNumeroPiece() {
    return numeroPiece;
}

public void setNumeroPiece(String numeroPiece) {
    this.numeroPiece = numeroPiece;
}

public String getActivitePrincipal() {
    return activitePrincipal;
}

public void setActivitePrincipal(String activitePrincipal) {
    this.activitePrincipal = activitePrincipal;
}

public Long getStructureId() {
    return structureId;
}

public void setStructureId(Long structureId) {
    this.structureId = structureId;
}

public TypeBeneficiaire getTypeBeneficiaire() {
    return typeBeneficiaire;
}

public void setTypeBeneficiaire(TypeBeneficiaire typeBeneficiaire) {
    this.typeBeneficiaire = typeBeneficiaire;
}

public String getTypePiece() {
    return typePiece;
}

public void setTypePiece(String typePiece) {
    this.typePiece = typePiece;
}

public String getTrancheAge() {
    return trancheAge;
}

public void setTrancheAge(String trancheAge) {
    this.trancheAge = trancheAge;
}

public LocalDate getDateDebutc() {
    return dateDebutc;
}

public void setDateDebutc(LocalDate dateDebutc) {
    this.dateDebutc = dateDebutc;
}

public LocalDate getDateFinc() {
    return dateFinc;
}

public void setDateFinc(LocalDate dateFinc) {
    this.dateFinc = dateFinc;
}

}
