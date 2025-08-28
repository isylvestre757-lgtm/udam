package sn.cmu.udam.service.dto;

import javax.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the PyramideSanitaire entity.
 */
public class PyramideSanitaireDTO implements Serializable {

    private Long id;

    @NotNull
    private String code;

    @NotNull
    private String libelle;

    private String contactNom;

    private String contactTelephone;

    private String contactEmail;

    private String adresseStructure;

    private String telephoneStructure;

    private String emailStructure;

    private TableValeurDTO niveau;

    private PyramideSanitaireDTO pyramideSanitaire;

    private LocaliteDTO region;

    private LocaliteDTO departement;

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

    public String getAdresseStructure() {
        return adresseStructure;
    }

    public void setAdresseStructure(String adresseStructure) {
        this.adresseStructure = adresseStructure;
    }

    public String getTelephoneStructure() {
        return telephoneStructure;
    }

    public void setTelephoneStructure(String telephoneStructure) {
        this.telephoneStructure = telephoneStructure;
    }

    public String getEmailStructure() {
        return emailStructure;
    }

    public void setEmailStructure(String emailStructure) {
        this.emailStructure = emailStructure;
    }



    public TableValeurDTO getNiveau() {
		return niveau;
	}

	public void setNiveau(TableValeurDTO niveau) {
		this.niveau = niveau;
	}

	public PyramideSanitaireDTO getPyramideSanitaire() {
		return pyramideSanitaire;
	}

	public void setPyramideSanitaire(PyramideSanitaireDTO pyramideSanitaire) {
		this.pyramideSanitaire = pyramideSanitaire;
	}

	public LocaliteDTO getRegion() {
		return region;
	}

	public void setRegion(LocaliteDTO region) {
		this.region = region;
	}

	public LocaliteDTO getDepartement() {
		return departement;
	}

	public void setDepartement(LocaliteDTO departement) {
		this.departement = departement;
	}

	@Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        PyramideSanitaireDTO pyramideSanitaireDTO = (PyramideSanitaireDTO) o;
        if (pyramideSanitaireDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), pyramideSanitaireDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "PyramideSanitaireDTO{" +
            "id=" + getId() +
            ", code='" + getCode() + "'" +
            ", libelle='" + getLibelle() + "'" +
            ", contactNom='" + getContactNom() + "'" +
            ", contactTelephone='" + getContactTelephone() + "'" +
            ", contactEmail='" + getContactEmail() + "'" +
            ", adresseStructure='" + getAdresseStructure() + "'" +
            ", telephoneStructure='" + getTelephoneStructure() + "'" +
            ", emailStructure='" + getEmailStructure() + "'" +
            ", niveau=" + getNiveau() +
            ", pyramideSanitaire=" + getPyramideSanitaire() +
            ", region=" + getRegion() +
            ", departement=" + getDepartement() +
            "}";
    }
}
