package sn.cmu.udam.service.dto;
import java.io.Serializable;

/**
 * A DTO for the IdLibelleStructureDto.
 */
public class IdLibelleStructureDto implements Serializable {

    private Long id;

    private String libelle;

    private String code;


    public IdLibelleStructureDto(Long id, String libelle, String code) {
        this.id = id;
        this.libelle = libelle;
        this.code = code;
    }

    public IdLibelleStructureDto() {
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
        return "IdLibelleStructureDto [code=" + code + ", id=" + id + ", libelle=" + libelle + "]";
    }




}
