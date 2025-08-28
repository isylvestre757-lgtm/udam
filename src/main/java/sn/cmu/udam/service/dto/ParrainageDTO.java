package sn.cmu.udam.service.dto;
import java.io.Serializable;
import java.time.Instant;
import java.util.List;
import java.util.Objects;

import sn.cmu.udam.domain.enumeration.EtatParrainage;

import javax.persistence.Column;

/**
 * A DTO for the Parrainage entity.
 */
public class ParrainageDTO implements Serializable {

    private Long id;

    private Double montantAdhesion;

    private Double montantCotisation;

    private String moyenPaiement;

    private String numeroTransaction;

    private Integer nombreBeneficiaire;

    private Instant dateParrainage;

    private String codeMutuelle;

    private String typeBeneficiaireId;

    private String typeAdhesionId;

    private String prenomContact;

    private String nomContact;
    private String telephoneContact;
    private String adresseContact;

    private String reference;


    private Boolean paimentAdhesion;
    private EtatParrainage etatParrainage;


    private ParrainDTO parrain;

    private  Long idRegion;
    private  Long idDepartement;

    private  Long structureId;

    List<BeneficiaireSunuDTO> beneficiaireSunus;

    List<BeneficiaireDTO> beneficiaires;

    public List<BeneficiaireSunuDTO> getBeneficiaireSunus() {
		return beneficiaireSunus;
	}

	public void setBeneficiaireSunus(List<BeneficiaireSunuDTO> beneficiaireSunus) {
		this.beneficiaireSunus = beneficiaireSunus;
	}

	public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTypeBeneficiaireId() {
        return typeBeneficiaireId;
    }

    public void setTypeBeneficiaireId(String typeBeneficiaireId) {
        this.typeBeneficiaireId = typeBeneficiaireId;
    }

    public String getTypeAdhesionId() {
        return typeAdhesionId;
    }

    public void setTypeAdhesionId(String typeAdhesionId) {
        this.typeAdhesionId = typeAdhesionId;
    }

    public String getPrenomContact() {
        return prenomContact;
    }

    public void setPrenomContact(String prenomContact) {
        this.prenomContact = prenomContact;
    }

    public String getNomContact() {
        return nomContact;
    }

    public void setNomContact(String nomContact) {
        this.nomContact = nomContact;
    }

    public String getTelephoneContact() {
        return telephoneContact;
    }

    public void setTelephoneContact(String telephoneContact) {
        this.telephoneContact = telephoneContact;
    }

    public String getAdresseContact() {
        return adresseContact;
    }

    public void setAdresseContact(String adresseContact) {
        this.adresseContact = adresseContact;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public Double getMontantAdhesion() {
        return montantAdhesion;
    }

    public void setMontantAdhesion(Double montantAdhesion) {
        this.montantAdhesion = montantAdhesion;
    }

    public Double getMontantCotisation() {
        return montantCotisation;
    }

    public void setMontantCotisation(Double montantCotisation) {
        this.montantCotisation = montantCotisation;
    }

    public String getMoyenPaiement() {
        return moyenPaiement;
    }

    public void setMoyenPaiement(String moyenPaiement) {
        this.moyenPaiement = moyenPaiement;
    }

    public String getNumeroTransaction() {
        return numeroTransaction;
    }

    public void setNumeroTransaction(String numeroTransaction) {
        this.numeroTransaction = numeroTransaction;
    }

    public Integer getNombreBeneficiaire() {
        return nombreBeneficiaire;
    }

    public void setNombreBeneficiaire(Integer nombreBeneficiaire) {
        this.nombreBeneficiaire = nombreBeneficiaire;
    }

    public Instant getDateParrainage() {
        return dateParrainage;
    }

    public void setDateParrainage(Instant dateParrainage) {
        this.dateParrainage = dateParrainage;
    }

    public String getCodeMutuelle() {
        return codeMutuelle;
    }

    public void setCodeMutuelle(String codeMutuelle) {
        this.codeMutuelle = codeMutuelle;
    }

    public EtatParrainage getEtatParrainage() {
        return etatParrainage;
    }

    public void setEtatParrainage(EtatParrainage etatParrainage) {
        this.etatParrainage = etatParrainage;
    }



    public ParrainDTO getParrain() {
		return parrain;
	}

	public void setParrain(ParrainDTO parrain) {
		this.parrain = parrain;
	}

    public Long getIdRegion() {
        return idRegion;
    }
    public void setIdRegion(Long idRegion) {
        this.idRegion = idRegion;
    }

    public Long getIdDepartement() {
        return idDepartement;

    }

    public void setIdDepartement(Long idDepartement) {
        this.idDepartement = idDepartement;
    }

    public void setStructureId(Long structureId) {
        this.structureId = structureId;
    }

    public Long getStructureId() {
        return structureId;
    }

    public List<BeneficiaireDTO> getBeneficiaires() {
        return beneficiaires;
    }

    public void setBeneficiaires(List<BeneficiaireDTO> beneficiaires) {
        this.beneficiaires = beneficiaires;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        ParrainageDTO parrainageDTO = (ParrainageDTO) o;
        if (parrainageDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), parrainageDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "ParrainageDTO{" +
            "id=" + getId() +
            ", montantAdhesion=" + getMontantAdhesion() +
            ", montantCotisation=" + getMontantCotisation() +
            ", moyenPaiement='" + getMoyenPaiement() + "'" +
            ", numeroTransaction='" + getNumeroTransaction() + "'" +
            ", nombreBeneficiaire=" + getNombreBeneficiaire() +
            ", dateParrainage='" + getDateParrainage() + "'" +
            ", codeMutuelle='" + getCodeMutuelle() + "'" +
            ", etatParrainage='" + getEtatParrainage() + "'" +
            ", parrain=" + getParrain() +
            "}";
    }
}
