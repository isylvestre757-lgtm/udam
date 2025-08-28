package sn.cmu.udam.service.dto;

import java.util.List;

public class ConventionWithPrestationExclueDto {
    private InfosConventionDto infosConventionDto ;
    private List<PrestationExclueConventionDTO> prestationExclueConventionDTOList;

    public InfosConventionDto getInfosConventionDto() {
        return infosConventionDto;
    }

    public void setInfosConventionDto(InfosConventionDto infosConventionDto) {
        this.infosConventionDto = infosConventionDto;
    }

    public List<PrestationExclueConventionDTO> getPrestationExclueConventionDTOList() {
        return prestationExclueConventionDTOList;
    }

    public void setPrestationExclueConventionDTOList(List<PrestationExclueConventionDTO> prestationExclueConventionDTOList) {
        this.prestationExclueConventionDTOList = prestationExclueConventionDTOList;
    }


}
