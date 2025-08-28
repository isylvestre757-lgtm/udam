package sn.cmu.udam.domain;



import javax.persistence.*;

import java.io.Serializable;
import java.util.Objects;

/**
 * A BeneficiaireSunu.
 */
@Entity
@Table(name = "beneficiaire_sunu")
public class BeneficiaireSunu implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "prenom")
    private String prenom;

    @Column(name = "nom")
    private String nom;

    @Column(name = "telephone")
    private String telephone;

    @Column(name = "ordre")
    private Integer ordre;

    @Column(name = "code_assure")
    private String codeAssure;

    // jhipster-needle-entity-add-field - JHipster will add fields here, do not remove
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPrenom() {
        return prenom;
    }

    public BeneficiaireSunu prenom(String prenom) {
        this.prenom = prenom;
        return this;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getNom() {
        return nom;
    }

    public BeneficiaireSunu nom(String nom) {
        this.nom = nom;
        return this;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getTelephone() {
        return telephone;
    }

    public BeneficiaireSunu telephone(String telephone) {
        this.telephone = telephone;
        return this;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public Integer getOrdre() {
        return ordre;
    }

    public BeneficiaireSunu ordre(Integer ordre) {
        this.ordre = ordre;
        return this;
    }

    public void setOrdre(Integer ordre) {
        this.ordre = ordre;
    }

    public String getCodeAssure() {
        return codeAssure;
    }

    public BeneficiaireSunu codeAssure(String codeAssure) {
        this.codeAssure = codeAssure;
        return this;
    }

    public void setCodeAssure(String codeAssure) {
        this.codeAssure = codeAssure;
    }
    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here, do not remove

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        BeneficiaireSunu beneficiaireSunu = (BeneficiaireSunu) o;
        if (beneficiaireSunu.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), beneficiaireSunu.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "BeneficiaireSunu{" +
            "id=" + getId() +
            ", prenom='" + getPrenom() + "'" +
            ", nom='" + getNom() + "'" +
            ", telephone='" + getTelephone() + "'" +
            ", ordre=" + getOrdre() +
            ", codeAssure='" + getCodeAssure() + "'" +
            "}";
    }
}
