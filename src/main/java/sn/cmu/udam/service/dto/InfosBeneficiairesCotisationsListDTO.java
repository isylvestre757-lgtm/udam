package sn.cmu.udam.service.dto;

import java.util.List;

/**
 * A DTO for the PrestationsListDto entity.
 */
public class InfosBeneficiairesCotisationsListDTO  {

    private  List<InfosBeneficiairesCotisationDTO> infosAdhesionsCotisation;

    public List<InfosBeneficiairesCotisationDTO> getInfosAdhesionsCotisation() {
        return infosAdhesionsCotisation;
    }

    public void setInfosAdhesionsCotisation(List<InfosBeneficiairesCotisationDTO> infosAdhesionsCotisation) {
        this.infosAdhesionsCotisation = infosAdhesionsCotisation;
    }



}
