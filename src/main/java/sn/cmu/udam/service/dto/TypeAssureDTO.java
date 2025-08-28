package sn.cmu.udam.service.dto;
import javax.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the TypeAssure entity.
 */
public class TypeAssureDTO implements Serializable {

    private Long id;

    @NotNull
    private String code;

    @NotNull
    private String libelle;

    @NotNull
    private String codeTypeStructure;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getCodeTypeStructure() {
        return codeTypeStructure;
    }

    public void setCodeTypeStructure(String codeTypeStructure) {
        this.codeTypeStructure = codeTypeStructure;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        TypeAssureDTO typeAssureDTO = (TypeAssureDTO) o;
        if (typeAssureDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), typeAssureDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "TypeAssureDTO{" +
            "id=" + getId() +
            ", code='" + getCode() + "'" +
            ", libelle='" + getLibelle() + "'" +
            ", codeTypeStructure='" + getCodeTypeStructure() + "'" +
            "}";
    }
}
