package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Objects;
import java.util.Date;
import javax.persistence.Lob;
import sn.cmu.udam.domain.enumeration.Sexe;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * A DTO for the {@link sn.cmu.udam.domain.Beneficiaire} entity.
 */
public class BeneficiaireWithAdhesionDTO implements Serializable {

    private String code;

    private Boolean adherent;

    private String nom;

    private String prenom;

    private String adresse;

    private LocalDate dateNaissance;

    private String lieuNaissance;

    private Sexe sexe;

    public BeneficiaireWithAdhesionDTO() {
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public Boolean getAdherent() {
        return adherent;
    }

    public void setAdherent(Boolean adherent) {
        this.adherent = adherent;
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

    public Sexe getSexe() {
        return sexe;
    }

    public void setSexe(Sexe sexe) {
        this.sexe = sexe;
    }
}
