package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.util.List;

/**
 * A DTO for the CriteresRechercheServiceOffertDto.
 */
public class CriteresRecherchePaquetSoinDto implements Serializable {
    List<Long> paquetSoinIds;

    public List<Long> getPaquetSoinIds() {
        return paquetSoinIds;
    }

    public void setPaquetSoinIds(List<Long> paquetSoinIds) {
        this.paquetSoinIds = paquetSoinIds;
    }

    @Override
    public String toString() {
        return "CriteresRecherchePaquetSoinDto{" +
            "paquetSoinIds=" + paquetSoinIds +
            '}';
    }
}
