package sn.cmu.udam.service.dto;
import java.time.LocalDate;
import java.io.Serializable;

/**
 * A DTO for the Cotisation entity.
 */
public class CotisationPercueDto implements Serializable {
 
    private Double montant;

    private LocalDate dateDebut;

    private LocalDate dateFin;

    private int nbreMois;

    private BeneficiaireDTO beneficiaire;

    private TypeBeneficiaireDTO typeBeneficiaire;

    public Double getMontant() {
        return montant;
    }

    public void setMontant(Double montant) {
        this.montant = montant;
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

    public int getNbreMois() {
        return nbreMois;
    }

    public void setNbreMois(int nbreMois) {
        this.nbreMois = nbreMois;
    }

  

    public TypeBeneficiaireDTO getTypeBeneficiaire() {
        return typeBeneficiaire;
    }

    public void setTypeBeneficiaire(TypeBeneficiaireDTO typeBeneficiaire) {
        this.typeBeneficiaire = typeBeneficiaire;
    }

    public BeneficiaireDTO getBeneficiaire() {
        return beneficiaire;
    }

    public void setBeneficiaire(BeneficiaireDTO beneficiaire) {
        this.beneficiaire = beneficiaire;
    }

    

    
}
