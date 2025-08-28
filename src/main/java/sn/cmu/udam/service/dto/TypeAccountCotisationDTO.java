
package sn.cmu.udam.service.dto;
import javax.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;
/**
 * A DTO for the TypeAccountCotisation entity.
 */
public class TypeAccountCotisationDTO implements Serializable {

private Long id;

@NotNull
private String code;

@NotNull
private String libelle;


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

@Override
public boolean equals(Object o) {
    if (this == o) {
        return true;
    }
    if (o == null || getClass() != o.getClass()) {
        return false;
    }

    TypeAccountCotisationDTO typeAccountCotisationDTO = (TypeAccountCotisationDTO) o;
    if (typeAccountCotisationDTO.getId() == null || getId() == null) {
        return false;
    }
    return Objects.equals(getId(), typeAccountCotisationDTO.getId());
}

@Override
public int hashCode() {
    return Objects.hashCode(getId());
}

@Override
public String toString() {
    return "TypeAccountCotisationDTO{" +
        "id=" + getId() +
        ", code='" + getCode() + "'" +
        ", libelle='" + getLibelle() + "'" +
        "}";
}
}
