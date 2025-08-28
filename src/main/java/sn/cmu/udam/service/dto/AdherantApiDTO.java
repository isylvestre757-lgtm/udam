package sn.cmu.udam.service.dto;

public class AdherantApiDTO {

 private String mois;
 private Long nombre;

    public AdherantApiDTO(String mois, Long nombre){
        this.mois = mois;
        this.nombre = nombre;
    }
    /**
     * @return the mois
     */
    public String getMois() {
        return mois;
    }

    /**
     * @param mois the mois to set
     */
    public void setMois(String mois) {
        this.mois = mois;
    }

    /**
     * @return the nombre
     */
    public Long getNombre() {
        return nombre;
    }

    /**
     * @param nombre the nombre to set
     */
    public void setNombre(Long nombre) {
        this.nombre = nombre;
    }



}
