package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.time.Instant;

/**
 * A DTO for the {@link sn.cmu.udam.domain.TypeBeneficiairePaquetSoin} entity.
 */
public class TypeBeneficiairePaquetSoinsDTO implements Serializable {

    private Long id;

    private Instant dateCreation;

    private Instant dateSuppression;

    private Boolean etat;

    private Long userInsertId;

    private Long userDeleteid;


    private TypeBeneficiaireDTO typeBeneficiaire;

    private Long paquetId;

    private Long taux;

   // private PaquetSoinDTO[] paquetSoins;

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

    public Long getUserDeleteid() {
        return userDeleteid;
    }

    public void setUserDeleteid(Long userDeleteid) {
        this.userDeleteid = userDeleteid;
    }

    public TypeBeneficiaireDTO getTypeBeneficiaire() {
        return typeBeneficiaire;
    }

    public void setTypeBeneficiaire(TypeBeneficiaireDTO typeBeneficiaire) {
        this.typeBeneficiaire = typeBeneficiaire;
    }

    public Long getPaquetId() {
        return paquetId;
    }

    public void setPaquetId(Long paquetId) {
        this.paquetId = paquetId;
    }

    public Long getTaux() {
        return taux;
    }

    public void setTaux(Long taux) {
        this.taux = taux;
    }
    /*  public PaquetSoinDTO[] getPaquetSoins() {
        return paquetSoins;
    }

    public void setPaquetSoins(PaquetSoinDTO[] paquetSoins) {
        this.paquetSoins = paquetSoins;
    }*/


    @Override
    public String toString() {
        return "TypeBeneficiairePaquetSoinsDTO{" +
            "id=" + id +
            ", dateCreation=" + dateCreation +
            ", dateSuppression=" + dateSuppression +
            ", etat=" + etat +
            ", userInsertId=" + userInsertId +
            ", userDeleteid=" + userDeleteid +
            ", typeBeneficiaire=" + typeBeneficiaire +
            ", paquetId=" + paquetId +
            '}';
    }
}
