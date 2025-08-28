package sn.cmu.udam.service.dto;

import java.io.Serializable;

/**
 * A DTO for the Adhesion entity.
 */
public class AdhesionBenefDto implements Serializable {

    private Long idadhesion;
    private Long idBeneficiaire;

    public AdhesionBenefDto() {
    }

    public AdhesionBenefDto(Long idadhesion, Long idBeneficiaire) {
        this.idadhesion = idadhesion;
        this.idBeneficiaire = idBeneficiaire;
    }

    public Long getIdadhesion() {
        return this.idadhesion;
    }

    public void setIdadhesion(Long idadhesion) {
        this.idadhesion = idadhesion;
    }

    public Long getIdBeneficiaire() {
        return this.idBeneficiaire;
    }

    public void setIdBeneficiaire(Long idBeneficiaire) {
        this.idBeneficiaire = idBeneficiaire;
    }

    @Override
    public String toString() {
        return "{" +
                " idadhesion='" + getIdadhesion() + "'" +
                ", idBeneficiaire='" + getIdBeneficiaire() + "'" +
                "}";
    }

}
