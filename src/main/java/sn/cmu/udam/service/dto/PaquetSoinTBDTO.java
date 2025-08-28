package sn.cmu.udam.service.dto;

import java.time.Instant;

public class PaquetSoinTBDTO {
    private Long idPs;

    private Long idTB;

    private Long taux;

    private String code;
    private String libelle;
    private String libelleTypeBenef;

    public String getLibelleTypeBenef() {
        return libelleTypeBenef;
    }

    public void setLibelleTypeBenef(String libelleTypeBenef) {
        this.libelleTypeBenef = libelleTypeBenef;
    }

    public Long getIdTB() {
        return idTB;
    }

    public void setIdTB(Long idTB) {
        this.idTB = idTB;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }
    public Long getTaux() {
        return taux;
    }

    public void setTaux(Long taux) {
        this.taux = taux;
    }

    public Long getIdPs() {
        return idPs;
    }

    public void setIdPs(Long idPs) {
        this.idPs = idPs;
    }


    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public PaquetSoinTBDTO(Long idPs, Long idTB, String code, String libelle , Long taux, String libelleTypeBenef) {
        this.idPs = idPs;
        this.idTB = idTB;
        this.code = code;
        this.libelle = libelle;
        this.taux = taux;
        this.libelleTypeBenef = libelleTypeBenef;
    }







}
