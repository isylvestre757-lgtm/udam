package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.util.List;

/**
 * A DTO for the IdLibelleRegimeListDto.
 */
public class IdLibelleRegimeListDto implements Serializable {

    private List<IdLibelleRegimeDto> regimes;

    public List<IdLibelleRegimeDto> getRegimes() {
        return regimes;
    }

    public void setRegimes(List<IdLibelleRegimeDto> regimes) {
        this.regimes = regimes;
    }

    @Override
    public String toString() {
        return "IdLibelleRegimeListDto [regimes=" + regimes + "]";
    }



}
