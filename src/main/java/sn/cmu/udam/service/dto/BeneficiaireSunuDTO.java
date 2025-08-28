package sn.cmu.udam.service.dto;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the BeneficiaireSunu entity.
 */
public class BeneficiaireSunuDTO implements Serializable {

    private Long id;

    private String prenom;

    private String nom;

    private String telephone;

    private Integer ordre;

    private String codeAssure;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public Integer getOrdre() {
        return ordre;
    }

    public void setOrdre(Integer ordre) {
        this.ordre = ordre;
    }

    public String getCodeAssure() {
        return codeAssure;
    }

    public void setCodeAssure(String codeAssure) {
        this.codeAssure = codeAssure;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        BeneficiaireSunuDTO beneficiaireSunuDTO = (BeneficiaireSunuDTO) o;
        if (beneficiaireSunuDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), beneficiaireSunuDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "BeneficiaireSunuDTO{" +
            "id=" + getId() +
            ", prenom='" + getPrenom() + "'" +
            ", nom='" + getNom() + "'" +
            ", telephone='" + getTelephone() + "'" +
            ", ordre=" + getOrdre() +
            ", codeAssure='" + getCodeAssure() + "'" +
            "}";
    }
}
