package sn.cmu.udam.service.dto;

import sn.cmu.udam.service.dto.LocaliteDTO;
import sn.cmu.udam.service.dto.TypeLocaliteDTO;
import sn.cmu.udam.service.dto.TypeStructureDTO;
import sn.cmu.udam.service.dto.UserInfosDTO;

import javax.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the Structure entity.
 */
public class StructureDTO implements Serializable {

    private Long id;

    @NotNull
    private String code;

    @NotNull
    private String libelle;

    @NotNull
    private String adresse;

    @NotNull
    private String telephone;

    private String email;

    private String horaire;

    private String siteWeb;

    private String sigle;

    private String fax;

    private Double longitude;

    private Double latitude;

    private String contactNom;

    private String contactTelephone;

    private String contactEmail;

    private TypeStructureDTO type;

    private LocaliteDTO region;

    private LocaliteDTO departement;

    private LocaliteDTO commune;

    private TypeLocaliteDTO champIntervention;

    private UserInfosDTO userInfos;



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

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }


    public UserInfosDTO getUserInfos() {
        return userInfos;
    }

    public void setUserInfos(UserInfosDTO userInfos) {
        this.userInfos = userInfos;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        StructureDTO structureDTO = (StructureDTO) o;
        if (structureDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), structureDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "StructureDTO{" +
            "id=" + getId() +
            ", code='" + getCode() + "'" +
            ", libelle='" + getLibelle() + "'" +
            ", adresse='" + getAdresse() + "'" +
            ", telephone='" + getTelephone() + "'" +
            ", email='" + getEmail() + "'" +
        //    ", type=" + getType().getId() +
        //    ", champIntervention=" + getChampIntervention().getId() +
            "}";
    }

    /**
     * @return the type
     */
    public TypeStructureDTO getType() {
        return type;
    }

    /**
     * @param type the type to set
     */
    public void setType(TypeStructureDTO type) {
        this.type = type;
    }



    /**
     * @return the champIntervention
     */
    public TypeLocaliteDTO getChampIntervention() {
        return champIntervention;
    }

    /**
     * @param champIntervention the champIntervention to set
     */
    public void setChampIntervention(TypeLocaliteDTO champIntervention) {
        this.champIntervention = champIntervention;
    }

    /**
     * @return the region
     */
    public LocaliteDTO getRegion() {
        return region;
    }

    /**
     * @param region the region to set
     */
    public void setRegion(LocaliteDTO region) {
        this.region = region;
    }

    /**
     * @return the departement
     */
    public LocaliteDTO getDepartement() {
        return departement;
    }

    /**
     * @param departement the departement to set
     */
    public void setDepartement(LocaliteDTO departement) {
        this.departement = departement;
    }

    /**
     * @return the commune
     */
    public LocaliteDTO getCommune() {
        return commune;
    }

    /**
     * @param commune the commune to set
     */
    public void setCommune(LocaliteDTO commune) {
        this.commune = commune;
    }

    public String getHoraire() {
        return horaire;
    }

    public void setHoraire(String horaire) {
        this.horaire = horaire;
    }

    public String getSiteWeb() {
        return siteWeb;
    }

    public void setSiteWeb(String siteWeb) {
        this.siteWeb = siteWeb;
    }

    public String getSigle() {
        return sigle;
    }

    public void setSigle(String sigle) {
        this.sigle = sigle;
    }

    public String getFax() {
        return fax;
    }

    public void setFax(String fax) {
        this.fax = fax;
    }

    public Double getLongitude() {
        return longitude;
    }

    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }

    public Double getLatitude() {
        return latitude;
    }

    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }

    public String getContactNom() {
        return contactNom;
    }

    public void setContactNom(String contactNom) {
        this.contactNom = contactNom;
    }

    public String getContactTelephone() {
        return contactTelephone;
    }

    public void setContactTelephone(String contactTelephone) {
        this.contactTelephone = contactTelephone;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }
}
