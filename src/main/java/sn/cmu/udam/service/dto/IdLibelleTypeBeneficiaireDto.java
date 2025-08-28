package sn.cmu.udam.service.dto;
import java.io.Serializable;

/**
 * A DTO for the IdLibelleTypeBeneficiaireDto.
 */
public class IdLibelleTypeBeneficiaireDto implements Serializable {

    private Long id;

    private String code;

    private String libelle;

    private Long categorieTBId;

    private CategorieTBDTO categorieTBDTO;


    

    public IdLibelleTypeBeneficiaireDto(Long id, String code, String libelle, Long categorieTBId,
            CategorieTBDTO categorieTBDTO) {
        this.id = id;
        this.code = code;
        this.libelle = libelle;
        this.categorieTBId = categorieTBId;
        this.categorieTBDTO = categorieTBDTO;
    }



    public IdLibelleTypeBeneficiaireDto() {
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

    


    public CategorieTBDTO getCategorieTBDTO() {
        return categorieTBDTO;
    }

    public void setCategorieTBDTO(CategorieTBDTO categorieTBDTO) {
        this.categorieTBDTO = categorieTBDTO;
    }
    @Override
    public String toString() {
        return "IdLibelleTypeBeneficiaireDto [code=" + code + ", id=" + id + ", libelle=" + libelle  + ", categorieTBDTO=" + categorieTBDTO + "]";
    }



    public Long getCategorieTBId() {
        return categorieTBId;
    }



    public void setCategorieTBId(Long categorieTBId) {
        this.categorieTBId = categorieTBId;
    }



}
