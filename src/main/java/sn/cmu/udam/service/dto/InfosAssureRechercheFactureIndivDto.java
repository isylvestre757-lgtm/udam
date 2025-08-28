package sn.cmu.udam.service.dto;
import java.io.Serializable;

/**
 * A DTO for the PersonnePhysique entity.
 */
public class InfosAssureRechercheFactureIndivDto implements Serializable {

    public InfosAssureRechercheFactureIndivDto() {

    }

    private Long id;

    private String codeAssure;

    private String ina;

    private String prenom;

    private String nom;

    public InfosAssureRechercheFactureIndivDto(Long id, String codeAssure, String ina, String prenom, String nom) {
        this.id = id;
        this.codeAssure = codeAssure;
        this.ina = ina;
        this.prenom = prenom;
        this.nom = nom;
    }

    public InfosAssureRechercheFactureIndivDto(Long id, String codeAssure, String prenom, String nom) {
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

    public String getIna() {
        return ina;
    }

    public void setIna(String ina) {
        this.ina = ina;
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
        return "InfosAssureRechercheFactureIndivDto [codeAssure=" + codeAssure + ", id=" + id + ", ina=" + ina
                + ", nom=" + nom + ", prenom=" + prenom + "]";
    }


}
