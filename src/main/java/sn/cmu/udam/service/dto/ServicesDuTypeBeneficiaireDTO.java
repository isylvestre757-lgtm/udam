package sn.cmu.udam.service.dto;

/**
 * A DTO for the TypeBeneficaire and MedicamentDTO and PrestationDTO entities.
 */
public class ServicesDuTypeBeneficiaireDTO {

    public ServicesDuTypeBeneficiaireDTO(
        Long forfaitsId,
        Long prestationId,
        Long medicamentId,
        Double tauxCouverture,
        Double montantForfait,
        String libelleForfait
    ) {
        this.forfaitsId = forfaitsId;
        this.prestationId = prestationId;
        this.medicamentId = medicamentId;
        this.tauxCouverture = tauxCouverture;
        this.montantForfait = montantForfait;
        this.libelleForfait = libelleForfait;
    }

    public ServicesDuTypeBeneficiaireDTO(
        Long forfaitsId,
        Long prestationId,
        Long medicamentId,
        Double tauxCouverture,
        Double montantForfait,
        String libelleForfait,
        Double ticketModerateur,
        Double tiersPayant
    ) {
        this.forfaitsId = forfaitsId;
        this.prestationId = prestationId;
        this.medicamentId = medicamentId;
        this.tauxCouverture = tauxCouverture;
        this.montantForfait = montantForfait;
        this.libelleForfait = libelleForfait;
        this.ticketModerateur = ticketModerateur;
        this.tiersPayant = tiersPayant;
    }


    public ServicesDuTypeBeneficiaireDTO() {

    }
    private Long forfaitsId;
    private String libelleForfait;
    private String prestation;
    private String medicament;
    private Long prestationId;
    private Long medicamentId;
    private Double tauxCouverture;
    private Double montantForfait;
    private Double tiersPayant;
    private Double ticketModerateur;

    public Long getForfaitsId() {
        return forfaitsId;
    }

    public void setForfaitsId(Long forfaitsId) {
        this.forfaitsId = forfaitsId;
    }

    public String getLibelleForfait() {
        return libelleForfait;
    }

    public void setLibelleForfait(String libelleForfait) {
        this.libelleForfait = libelleForfait;
    }

    public Long getPrestationId() {
        return prestationId;
    }

    public void setPrestationId(Long prestationId) {
        this.prestationId = prestationId;
    }

    public Long getMedicamentId() {
        return medicamentId;
    }

    public void setMedicamentId(Long medicamentId) {
        this.medicamentId = medicamentId;
    }

    public Double getTauxCouverture() {
        return tauxCouverture;
    }

    public void setTauxCouverture(Double tauxCouverture) {
        this.tauxCouverture = tauxCouverture;
    }

    public Double getMontantForfait() {
        return montantForfait;
    }

    public void setMontantForfait(Double montantForfait) {
        this.montantForfait = montantForfait;
    }

    public String getMedicament() {
        return medicament;
    }

    public void setMedicament(String medicament) {
        this.medicament = medicament;
    }

    public String getPrestation() {
        return prestation;
    }

    public void setPrestation(String prestation) {
        this.prestation = prestation;
    }

    public Double getTicketModerateur() {
        return ticketModerateur;
    }

    public void setTicketModerateur(Double ticketModerateur) {
        this.ticketModerateur = ticketModerateur;
    }

    public Double getTiersPayant() {
        return tiersPayant;
    }

    public void setTiersPayant(Double tiersPayant) {
        this.tiersPayant = tiersPayant;
    }

}
