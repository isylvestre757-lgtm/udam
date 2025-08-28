package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.util.List;

/**
 * A DTO for the CriteresRechercheForfaitMedicamentDto.
 */
public class CriteresRechercheForfaitMedicamentDto implements Serializable {
    List<Long> forfaitMedicamentIds;

    public List<Long> getForfaitMedicamentIds() {
        return forfaitMedicamentIds;
    }

    public void setForfaitMedicamentIds(List<Long> forfaitMedicamentIds) {
        this.forfaitMedicamentIds = forfaitMedicamentIds;
    }


    @Override
    public String toString() {
        return "CriteresRechercheForfaitMedicamentDto{" +
            "forfaitMedicamentIds=" + forfaitMedicamentIds +
            '}';
    }
}
