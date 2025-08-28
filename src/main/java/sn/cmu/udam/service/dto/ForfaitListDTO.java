package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * A DTO for the {@link sn.cmu.udam.domain.Forfait} entity.
 */
public class ForfaitListDTO implements Serializable {

    private List<ForfaitDTO> forfaits;

     public ForfaitListDTO() {
        forfaits = new ArrayList<ForfaitDTO>();
    }

    public List<ForfaitDTO> getForfaits() {
        return forfaits;
    }

    public void setForfaits(List<ForfaitDTO> forfaits) {
        this.forfaits = forfaits;
    }


    public String toString() {
        return "ForfaitListDTO{" +
                ", Forfaits : ='" + getForfaits() + "'" +
               '}';
    }
}
