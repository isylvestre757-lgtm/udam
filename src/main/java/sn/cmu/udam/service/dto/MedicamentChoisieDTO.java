package sn.cmu.udam.service.dto;

import java.io.Serializable;

public class MedicamentChoisieDTO implements Serializable {

    public MedicamentAvecTauxDTO medicament;
    public Double montant;
    public Double qte;
    public String posologie;
    public Double partClient;
    public Double partAssureur;

    public MedicamentAvecTauxDTO getMedicament() {
        return this.medicament;
    }

    public void setMedicament(MedicamentAvecTauxDTO medicament) {
        this.medicament = medicament;
    }

    public Double getMontant() {
        return this.montant;
    }

    public void setMontant(Double montant) {
        this.montant = montant;
    }

    public Double getQte() {
        return this.qte;
    }

    public void setQte(Double qte) {
        this.qte = qte;
    }

    public String getPosologie() {
        return this.posologie;
    }

    public void setPosologie(String posologie) {
        this.posologie = posologie;
    }

    public Double getPartClient() {
        return this.partClient;
    }

    public void setPartClient(Double partClient) {
        this.partClient = partClient;
    }

    public Double getPartAssureur() {
        return this.partAssureur;
    }

    public void setPartAssureur(Double partAssureur) {
        this.partAssureur = partAssureur;
    }

    public MedicamentChoisieDTO() {}

    public MedicamentChoisieDTO(
        MedicamentAvecTauxDTO medicament,
        Double montant,
        Double qte,
        String posologie,
        Double partClient,
        Double partAssureur
    ) {
        this.medicament = medicament;
        this.montant = montant;
        this.qte = qte;
        this.posologie = posologie;
        this.partClient = partClient;
        this.partAssureur = partAssureur;
    }
}
