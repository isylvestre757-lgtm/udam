package sn.cmu.udam.service.dto;

import javax.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the TableValeur entity.
 */
public class TableValeurDTO implements Serializable {

    private Long id;

    @NotNull
    private String code;

    @NotNull
    private String libelle;

   //  private TableTypeValeurDTO tableTypeValeur;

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



    // public TableTypeValeurDTO getTableTypeValeur() {
	// 	return tableTypeValeur;
	// }

	// public void setTableTypeValeur(TableTypeValeurDTO tableTypeValeur) {
	// 	this.tableTypeValeur = tableTypeValeur;
	// }

	@Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        TableValeurDTO tableValeurDTO = (TableValeurDTO) o;
        if (tableValeurDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), tableValeurDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "TableValeurDTO{" +
            "id=" + getId() +
            ", code='" + getCode() + "'" +
            ", libelle='" + getLibelle() + "'" +
            // ", tableTypeValeur=" + getTableTypeValeur() +
            "}";
    }
}
