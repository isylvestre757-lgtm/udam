package sn.cmu.udam.service.dto;
import java.io.Serializable;

import sn.cmu.udam.domain.enumeration.Sexe;

/**
 * A DTO for the PersonnePhysique entity.
 */
public class InfosAssureRechercheFactureIndivUdamDTO implements Serializable {

    public InfosAssureRechercheFactureIndivUdamDTO() {

    }

    private Long id;

    private String codeAssure;

    private Sexe sexe;

    private String prenom;

    private String nom;

    public InfosAssureRechercheFactureIndivUdamDTO(Long id, String codeAssure, Sexe sexe, String prenom, String nom) {
        this.id = id;
        this.codeAssure = codeAssure;
        this.sexe = sexe;
        this.prenom = prenom;
        this.nom = nom;
    }

    public InfosAssureRechercheFactureIndivUdamDTO(Long id, String codeAssure, String prenom, String nom) {
        this.id = id;
        this.codeAssure = codeAssure;
        this.prenom = prenom;
        this.nom = nom;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCodeAssure() {
        return codeAssure;
    }

    public void setCodeAssure(String codeAssure) {
        this.codeAssure = codeAssure;
    }

    public Sexe getSexe() {
        return sexe;
    }

    public void setSexe(Sexe sexe) {
        this.sexe = sexe;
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

    @Override
    public String toString() {
        return "InfosAssureRechercheFactureIndivUdamDTO [codeAssure=" + codeAssure + ", id=" + id + ", sexe=" + sexe
                + ", nom=" + nom + ", prenom=" + prenom + "]";
    }


}
