package sn.cmu.udam.service.dto;
import java.time.LocalDate;
import javax.validation.constraints.*;
import java.io.Serializable;

/**
 * A DTO for the Adhesion entity.
 */
public class CotisationDueDto implements Serializable {

    private Long idAdhesion;

    @NotNull
    private Long structureId;

    @NotNull
    private LocalDate dateDerniereCotisation;

    private String typeBeneficiaire;

    private Double partBeneficiaire;

    private String codeAssure;

    private String nomAssure;

    private String prenomAssure;

    private int nbreMois;

    private LocalDate dateDebut;

    private LocalDate dateFin;

    public CotisationDueDto(Long idAdhesion, @NotNull Long structureId, @NotNull LocalDate dateDerniereCotisation,
            String typeBeneficiaire, Double partBeneficiaire, String codeAssure, String nomAssure,
            String prenomAssure) {
        this.idAdhesion = idAdhesion;
        this.structureId = structureId;
        this.dateDerniereCotisation = dateDerniereCotisation;
        this.typeBeneficiaire = typeBeneficiaire;
        this.partBeneficiaire = partBeneficiaire;
        this.codeAssure = codeAssure;
        this.nomAssure = nomAssure;
        this.prenomAssure = prenomAssure;
    }

    public CotisationDueDto() {
	}

	public Long getIdAdhesion() {
        return idAdhesion;
    }

    public void setIdAdhesion(Long idAdhesion) {
        this.idAdhesion = idAdhesion;
    }

    public Long getStructureId() {
        return structureId;
    }

    public void setStructureId(Long structureId) {
        this.structureId = structureId;
    }

    public LocalDate getDateDerniereCotisation() {
        return dateDerniereCotisation;
    }

    public void setDateDerniereCotisation(LocalDate dateDerniereCotisation) {
        this.dateDerniereCotisation = dateDerniereCotisation;
    }

    public String getTypeBeneficiaire() {
        return typeBeneficiaire;
    }

    public void setTypeBeneficiaire(String typeBeneficiaire) {
        this.typeBeneficiaire = typeBeneficiaire;
    }

    public Double getPartBeneficiaire() {
        return partBeneficiaire;
    }

    public void setPartBeneficiaire(Double partBeneficiaire) {
        this.partBeneficiaire = partBeneficiaire;
    }

    public String getCodeAssure() {
        return codeAssure;
    }

    public void setCodeAssure(String codeAssure) {
        this.codeAssure = codeAssure;
    }

    public String getNomAssure() {
        return nomAssure;
    }

    public void setNomAssure(String nomAssure) {
        this.nomAssure = nomAssure;
    }

    public String getPrenomAssure() {
        return prenomAssure;
    }

    public void setPrenomAssure(String prenomAssure) {
        this.prenomAssure = prenomAssure;
    }

    public int getNbreMois() {
        return nbreMois;
    }

    public void setNbreMois(int nbreMois) {
        this.nbreMois = nbreMois;
    }

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(LocalDate dateDebut) {
        this.dateDebut = dateDebut;
    }

    public LocalDate getDateFin() {
        return dateFin;
    }

    public void setDateFin(LocalDate dateFin) {
        this.dateFin = dateFin;
    }


}
