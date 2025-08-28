package sn.cmu.udam.service.dto;

import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.Objects;

public class TypeStructureDTO implements Serializable {

    private Long id;

    @NotNull
    private String code;

    @NotNull
    private String libelle;

    private CategorieDTO categorie;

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

    public CategorieDTO getCategorie() {
        return categorie;
    }

    public void setCategorie(CategorieDTO categorie) {
        this.categorie = categorie;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        TypeStructureDTO typeStructureDTO = (TypeStructureDTO) o;
        if (typeStructureDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), typeStructureDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return (
            "TypeStructureDTO{" +
            "id=" +
            getId() +
            ", code='" +
            getCode() +
            "'" +
            ", libelle='" +
            getLibelle() +
            "'" +
            ", categorie=" +
            getCategorie() +
            "}"
        );
    }
}
