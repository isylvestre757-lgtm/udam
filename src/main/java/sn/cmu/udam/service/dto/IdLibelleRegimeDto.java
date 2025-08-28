package sn.cmu.udam.service.dto;
import java.io.Serializable;

/**
 * A DTO for the IdLibelleRegimeDto.
 */
public class IdLibelleRegimeDto implements Serializable {

    private Long id;

    private String code;

    private String libelle;

    public IdLibelleRegimeDto(Long id, String code, String libelle) {
        this.id = id;
        this.code = code;
        this.libelle = libelle;
    }

    public IdLibelleRegimeDto() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    @Override
    public String toString() {
        return "IdLibelleRegimeDto [code=" + code + ", id=" + id + ", libelle=" + libelle + "]";
    }




}
