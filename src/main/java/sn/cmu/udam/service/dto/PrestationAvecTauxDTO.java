package sn.cmu.udam.service.dto;

import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.Objects;

public class PrestationAvecTauxDTO implements Serializable {

    private Long id;

    @NotNull
    private String code;

    @NotNull
    private String libelle;

    private String codeOrigine;

    private String codeFamille;

    private String codeSousFamille;

    private String cotation;

    private String categorie;

    private String valeurCotation;

    private String kAnesthesie;

    private String codeDepotPrincipal;

    private Double prix;

    private Boolean prixFixe;

    private Long tauxCouverture;

    private Long serviceOffertID;

    public Long getId() {
        return this.id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCode() {
        return this.code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLibelle() {
        return this.libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getCodeOrigine() {
        return this.codeOrigine;
    }

    public void setCodeOrigine(String codeOrigine) {
        this.codeOrigine = codeOrigine;
    }

    public String getCodeFamille() {
        return this.codeFamille;
    }

    public void setCodeFamille(String codeFamille) {
        this.codeFamille = codeFamille;
    }

    public String getCodeSousFamille() {
        return this.codeSousFamille;
    }

    public void setCodeSousFamille(String codeSousFamille) {
        this.codeSousFamille = codeSousFamille;
    }

    public String getCotation() {
        return this.cotation;
    }

    public void setCotation(String cotation) {
        this.cotation = cotation;
    }

    public String getCategorie() {
        return this.categorie;
    }

    public void setCategorie(String categorie) {
        this.categorie = categorie;
    }

    public String getValeurCotation() {
        return this.valeurCotation;
    }

    public void setValeurCotation(String valeurCotation) {
        this.valeurCotation = valeurCotation;
    }

    public String getKAnesthesie() {
        return this.kAnesthesie;
    }

    public void setKAnesthesie(String kAnesthesie) {
        this.kAnesthesie = kAnesthesie;
    }

    public String getCodeDepotPrincipal() {
        return this.codeDepotPrincipal;
    }

    public void setCodeDepotPrincipal(String codeDepotPrincipal) {
        this.codeDepotPrincipal = codeDepotPrincipal;
    }

    public Double getPrix() {
        return this.prix;
    }

    public void setPrix(Double prix) {
        this.prix = prix;
    }

    public Boolean isPrixFixe() {
        return this.prixFixe;
    }

    public Boolean getPrixFixe() {
        return this.prixFixe;
    }

    public void setPrixFixe(Boolean prixFixe) {
        this.prixFixe = prixFixe;
    }

    public Long getTauxCouverture() {
        return this.tauxCouverture;
    }

    public void setTauxCouverture(Long tauxCouverture) {
        this.tauxCouverture = tauxCouverture;
    }

    public Long getServiceOffertID() {
        return this.serviceOffertID;
    }

    public void setServiceOffertID(Long serviceOffertID) {
        this.serviceOffertID = serviceOffertID;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        PrestationDTO prestationDTO = (PrestationDTO) o;
        if (prestationDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), prestationDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return (
            "PrestationDTO{" +
            "id=" +
            getId() +
            ", code='" +
            getCode() +
            "'" +
            ", libelle='" +
            getLibelle() +
            "'" +
            ", codeOrigine='" +
            getCodeOrigine() +
            "'" +
            ", codeFamille='" +
            getCodeFamille() +
            "'" +
            ", codeSousFamille='" +
            getCodeSousFamille() +
            "'" +
            ", cotation='" +
            getCotation() +
            "'" +
            ", categorie='" +
            getCategorie() +
            "'" +
            ", valeurCotation='" +
            getValeurCotation() +
            "'" +
            ", kAnesthesie='" +
            getKAnesthesie() +
            "'" +
            ", codeDepotPrincipal='" +
            getCodeDepotPrincipal() +
            "'" +
            ", prix=" +
            getPrix() +
            ", prixFixe='" +
            isPrixFixe() +
            ", tauxCouverture='" +
            getTauxCouverture() +
            ", serviceOffertID='" +
            getServiceOffertID() +
            "'" +
            "}"
        );
    }
}
