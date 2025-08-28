package sn.cmu.udam.service.dto;

import sn.cmu.udam.service.ForfaitService;

import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Date;
import java.util.Objects;
import java.util.Arrays;


/**
* A DTO for the {@link sn.cmu.udam.domain.Forfait} entity.
*/
public class InfosForfaitDTO implements Serializable {

    private Long id;

    private String code;

    private String libelle;

    private Double montant;

    private Double ticketModerateur;

    private Double tiersPayant;

    private Long taux;

    private Boolean etat;

    private Boolean statut;

    @NotNull
    private Long structureId;

    @NotNull
    private Long typeStructureId;

    private Long userInsertId;

    private Long userUpdateId;

    private Instant dateInsert;

    private Instant dateUpdate;

    private ForfaitMedicamentDTO[] medicamentsChoisis;
    private InfosForfaitMedicamentDTO[] infosForfaitMedicament;

    private ForfaitPrestationDTO[] prestationsChoisis;
    private InfosForfaitPrestationDTO[] infosForfaitPrestation;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getStructureId() {
        return structureId;
    }

    public void setStructureId(Long structureId) {
        this.structureId = structureId;
    }

    public Long getTypeStructureId() {
        return typeStructureId;
    }

    public void setTypeStructureId(Long typeStructureId) {
        this.typeStructureId = typeStructureId;
    }

    public Long getUserInsertId() {
        return userInsertId;
    }

    public void setUserInsertId(Long userInsertId) {
        this.userInsertId = userInsertId;
    }

    public Long getUserUpdateId() {
        return userUpdateId;
    }

    public void setUserUpdateId(Long userUpdateId) {
        this.userUpdateId = userUpdateId;
    }

    public Instant getDateInsert() {
        return dateInsert;
    }

    public void setDateInsert(Instant dateInsert) {
        this.dateInsert = dateInsert;
    }

    public Instant getDateUpdate() {
        return dateUpdate;
    }

    public void setDateUpdate(Instant dateUpdate) {
        this.dateUpdate = dateUpdate;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public Double getMontant() {
        return montant;
    }

    public void setMontant(Double montant) {
        this.montant = montant;
    }


    public Boolean getEtat() {
        return etat;
    }

    public void setEtat(Boolean etat) {
        this.etat = etat;
    }

    public Boolean getStatut() {
        return statut;
    }

    public void setStatut(Boolean statut) {
        this.statut = statut;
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

    /**
    * @return the taux
    */
    public Long getTaux() {
        return taux;
    }

    /**
    * @param taux the taux to set
    */
    public void setTaux(Long taux) {
        this.taux = taux;
    }

    public ForfaitMedicamentDTO[] getMedicamentsChoisis() {
        return this.medicamentsChoisis;
    }

    public void setMedicamentsChoisis(ForfaitMedicamentDTO[] medicamentsChoisis) {
        this.medicamentsChoisis = medicamentsChoisis;
    }

    public ForfaitPrestationDTO[] getPrestationsChoisis() {
        return this.prestationsChoisis;
    }

    public void sePrestationsChoisis(ForfaitPrestationDTO[] prestationsChoisis) {
        this.prestationsChoisis = prestationsChoisis;
    }

    public InfosForfaitMedicamentDTO[] getInfosForfaitMedicament() {
        return this.infosForfaitMedicament;
    }

    public void setInfosForfaitMedicament(InfosForfaitMedicamentDTO[] infosForfaitMedicament) {
        this.infosForfaitMedicament = infosForfaitMedicament;
    }

    public InfosForfaitPrestationDTO[] getInfosForfaitPrestation() {
        return this.infosForfaitPrestation;
    }

    public void setInfosForfaitPrestation(InfosForfaitPrestationDTO[] infosForfaitPrestation) {
        this.infosForfaitPrestation = infosForfaitPrestation;
    }


    //apres modif

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof InfosForfaitDTO)) {
            return false;
        }

        InfosForfaitDTO forfaitDTO = (InfosForfaitDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, forfaitDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "InfosForfaitDTO{" +
            "id=" + getId() +
            ", typeStructureId=" + getTypeStructureId() +
            ", StructureId=" + getStructureId() +
            ", userInsertId=" + getUserInsertId() +
            ", userUpdateId=" + getUserUpdateId() +
            ", dateInsert='" + getDateInsert() + "'" +
            ", dateUpdate='" + getDateUpdate() + "'" +
            ", libelle='" + getLibelle() + "'" +
            ", code='" + getCode() + "'" +
            ", etat='" + getEtat() + "'" +
            ", statut='" + getStatut() + "'" +
            ", taux=" + taux +
            ", ticketModerateur=" + getTicketModerateur() +
            ", tiersPayant=" + getTiersPayant() +
            ", medicamentsChoisis ='" + Arrays.toString(medicamentsChoisis) + "'" +
            ", infosForfaitMedicament=" + Arrays.toString(infosForfaitMedicament) +
            ", prestationsChoisis ='" + Arrays.toString(prestationsChoisis) + "'" +
            ", infosForfaitPrestation=" + Arrays.toString(infosForfaitPrestation) +
            "}";
    }

}
