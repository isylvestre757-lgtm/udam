package sn.cmu.udam.domain;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import javax.persistence.*;
import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A TypeBeneficiairePaquetSoin.
 */
@Entity
@Table(name = "type_beneficiaire_paquet_soin")
public class TypeBeneficiairePaquetSoin implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(name = "date_creation")
    private Instant dateCreation;

    @Column(name = "date_suppression")
    private Instant dateSuppression;

    @Column(name = "etat")
    private Boolean etat;

    @Column(name = "id_user_insert")
    private Long userInsertId;


    @Column(name = "id_user_delete")
    private Long userDeleteId;

  //  @ManyToOne
   // @JsonIgnoreProperties("typeBeneficiairesPaquetSoins")
   // private PaquetSoin paquetSoins;

    @Column(name = "paquet_soins_id", nullable = false)
    private Long paquetId;

    @ManyToOne
    @JsonIgnoreProperties("typeBeneficiairesPaquetSoins")
    private TypeBeneficiaire typeBeneficiaire;

    // jhipster-needle-entity-add-field - JHipster will add fields here, do not remove
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Instant getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(Instant dateCreation) {
        this.dateCreation = dateCreation;
    }

    public Instant getDateSuppression() {
        return dateSuppression;
    }

    public void setDateSuppression(Instant dateSuppression) {
        this.dateSuppression = dateSuppression;
    }

    public Boolean getEtat() {
        return etat;
    }

    public void setEtat(Boolean etat) {
        this.etat = etat;
    }

    public Long getUserInsertId() {
        return userInsertId;
    }

    public void setUserInsertId(Long userInsertId) {
        this.userInsertId = userInsertId;
    }

    public Long getUserDeleteId() {
        return userDeleteId;
    }

    public void setUserDeleteId(Long userDeleteId) {
        this.userDeleteId = userDeleteId;
    }

    public Long getPaquetId() {
        return paquetId;
    }

    public void setPaquetId(Long paquetId) {
        this.paquetId = paquetId;
    }

    public TypeBeneficiaire getTypeBeneficiaire() {
        return typeBeneficiaire;
    }

    public TypeBeneficiairePaquetSoin typeBeneficiaire(TypeBeneficiaire typeBeneficiaire) {
        this.typeBeneficiaire = typeBeneficiaire;
        return this;
    }

    public void setTypeBeneficiaire(TypeBeneficiaire typeBeneficiaire) {
        this.typeBeneficiaire = typeBeneficiaire;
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
        TypeBeneficiairePaquetSoin typeBeneficiairePaquetSoin = (TypeBeneficiairePaquetSoin) o;
        if (typeBeneficiairePaquetSoin.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), typeBeneficiairePaquetSoin.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "PaquetSoinsTypeBeneficiaire{" +
            "id=" + getId() +
            "}";
    }
}
