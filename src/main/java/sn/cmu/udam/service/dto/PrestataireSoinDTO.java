package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link sn.cmu.udam.domain.PrestataireSoin} entity.
 */
public class PrestataireSoinDTO implements Serializable {

    private Long id;

    private String nom;

    private String prenom;

    private String email;

    private String telephone;

    private String adresse;

    private Long structureId;

    private Long userInsertId;

    private Long userUpdateId;

    private Instant dateInsert;

    private Instant dateUpdate;

    private ProfilPrestataireDTO profilPrestatire;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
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

    public ProfilPrestataireDTO getProfilPrestatire() {
        return profilPrestatire;
    }

    public void setProfilPrestatire(ProfilPrestataireDTO profilPrestatire) {
        this.profilPrestatire = profilPrestatire;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PrestataireSoinDTO)) {
            return false;
        }

        PrestataireSoinDTO prestataireSoinDTO = (PrestataireSoinDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, prestataireSoinDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "PrestataireSoinDTO{" +
            "id=" + getId() +
            ", nom='" + getNom() + "'" +
            ", prenom='" + getPrenom() + "'" +
            ", email='" + getEmail() + "'" +
            ", telephone='" + getTelephone() + "'" +
            ", adresse='" + getAdresse() + "'" +
            ", structureId=" + getStructureId() +
            ", userInsertId=" + getUserInsertId() +
            ", userUpdateId=" + getUserUpdateId() +
            ", dateInsert='" + getDateInsert() + "'" +
            ", dateUpdate='" + getDateUpdate() + "'" +
            ", profilPrestatire=" + getProfilPrestatire() +
            "}";
    }
}
