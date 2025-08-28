package sn.cmu.udam.service.dto;

import java.io.Serializable;

/**
 * A DTO for the Prestataire entity.
 */
public class InfosPrestataireDTO implements Serializable {

    private Long id;

    private String codeStructure;

    private String libelleStructure;

    private String adresseStructure;

    private String telephoneStructure;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCodeStructure() {
        return codeStructure;
    }

    public void setCodeStructure(String codeStructure) {
        this.codeStructure = codeStructure;
    }

    public String getLibelleStructure() {
        return libelleStructure;
    }

    public void setLibelleStructure(String libelleStructure) {
        this.libelleStructure = libelleStructure;
    }

    public String getTelephoneStructure() {
        return telephoneStructure;
    }

    public void setTelephoneStructure(String telephoneStructure) {
        this.telephoneStructure = telephoneStructure;
    }

    public String getAdresseStructure() {
        return adresseStructure;
    }

    public void setAdresseStructure(String adresseStructure) {
        this.adresseStructure = adresseStructure;
    }

    public InfosPrestataireDTO() {
    }

    public InfosPrestataireDTO(Long id, String codeStructure, String libelleStructure) {
        this.id = id;
        this.codeStructure = codeStructure;
        this.libelleStructure = libelleStructure;
    }

    public InfosPrestataireDTO(Long id, String codeStructure, String libelleStructure, String adresseStructure, String telephoneStructure) {
        this.id = id;
        this.codeStructure = codeStructure;
        this.libelleStructure = libelleStructure;
        this.telephoneStructure = telephoneStructure;
        this.adresseStructure = adresseStructure;
    }



}
