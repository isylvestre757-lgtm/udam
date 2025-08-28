package sn.cmu.udam.service.dto;

public class InfosPayeBeneficiaireDTO {

    private Boolean estPayeAdhesion;

    private Boolean estPayeCotisation;

    public InfosPayeBeneficiaireDTO(){}

    public InfosPayeBeneficiaireDTO(Boolean estPayeAdhesion, Boolean estPayeCotisation) {
        this.estPayeAdhesion = estPayeAdhesion;
        this.estPayeCotisation = estPayeCotisation;
    }

    public Boolean getEstPayeAdhesion() {
        return estPayeAdhesion;
    }

    public void setEstPayeAdhesion(Boolean estPayeAdhesion) {
        this.estPayeAdhesion = estPayeAdhesion;
    }

    public Boolean getEstPayeCotisation() {
        return estPayeCotisation;
    }

    public void setEstPayeCotisation(Boolean estPayeCotisation) {
        this.estPayeCotisation = estPayeCotisation;
    }

    @Override
    public String toString() {
        return "InfosPayeBeneficiaireDTO [estPayeAdhesion=" + estPayeAdhesion + ", estPayeCotisation="
                + estPayeCotisation + "]";
    }

}
