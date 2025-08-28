package sn.cmu.udam.service.dto;

import java.util.List;

/**
 * A DTO for the PrestationsListDto entity.
 */
public class InfosAdhesionsCotisationsListDto  {

    private  List<InfosAdhesionsCotisationDto> infosAdhesionsCotisation;

    public List<InfosAdhesionsCotisationDto> getInfosAdhesionsCotisation() {
        return infosAdhesionsCotisation;
    }

    public void setInfosAdhesionsCotisation(List<InfosAdhesionsCotisationDto> infosAdhesionsCotisation) {
        this.infosAdhesionsCotisation = infosAdhesionsCotisation;
    }



}
