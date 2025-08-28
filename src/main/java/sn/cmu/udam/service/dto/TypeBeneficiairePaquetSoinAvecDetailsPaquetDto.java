package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the TypeBeneficiairePaquetSoinAvecDetailsPaquetDto.
 */
public class TypeBeneficiairePaquetSoinAvecDetailsPaquetDto implements Serializable {

    private Long id;


    private Long userInsertId;

    private Long userDeleteId;

    private Long paquetId;

    private String libellePaquet;

    private String codePaquet;


    private TypeBeneficiaireDTO typeBeneficiaire;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getLibellePaquet() {
        return libellePaquet;
    }

    public void setLibellePaquet(String libellePaquet) {
        this.libellePaquet = libellePaquet;
    }

    public TypeBeneficiaireDTO getTypeBeneficiaire() {
        return typeBeneficiaire;
    }

    public void setTypeBeneficiaire(TypeBeneficiaireDTO typeBeneficiaire) {
        this.typeBeneficiaire = typeBeneficiaire;
    }

    public String getCodePaquet() {
        return codePaquet;
    }

    public void setCodePaquet(String codePaquet) {
        this.codePaquet = codePaquet;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TypeBeneficiairePaquetSoinAvecDetailsPaquetDto)) {
            return false;
        }

        TypeBeneficiairePaquetSoinAvecDetailsPaquetDto typeBeneficiairepaquetSoinDTO = (TypeBeneficiairePaquetSoinAvecDetailsPaquetDto) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, typeBeneficiairepaquetSoinDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore


    @Override
    public String toString() {
        return "TypeBeneficiairePaquetSoinAvecDetailsPaquetDto{" +
            "id=" + id +
            ", userInsertId=" + userInsertId +
            ", userDeleteId=" + userDeleteId +
            ", paquetId=" + paquetId +
            ", libellePaquet='" + libellePaquet + '\'' +
            ", typeBeneficiaire=" + typeBeneficiaire +
            '}';
    }
}
