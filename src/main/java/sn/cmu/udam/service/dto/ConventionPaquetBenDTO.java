package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Objects;


/**
 * A DTO for the {@link sn.cmu.udam.domain.ConventionPaquetBen} entity.
 */
public class ConventionPaquetBenDTO implements Serializable {
    private Long id;

    private LocalDate dateCreation;

    private Instant dateSuppression;

    private Boolean etat;

    private String code;

    private String libelle;

    private Double montant;

    private Double ticketModerateur;

    private Double tiersPayant;

    private Long taux;

    private Boolean statut;

    private Long structureId;


    private Long userUpdateId;

    private Instant dateInsert;

    private Long userInsertId;

    private Long userDeleteId;

    private ConventionDTO convention;

   // private PaquetDTO paquet;

    private Long paquetBenId;

    private  Long idTB;

    public Long getIdTB() {
        return idTB;
    }

    public void setIdTB(Long idTB) {
        this.idTB = idTB;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(LocalDate dateCreation) {
        this.dateCreation = dateCreation;
    }

    public Instant getDateSuppression() {
        return dateSuppression;
    }

    public void setDateSuppression(Instant dateSuppression) {
        this.dateSuppression = dateSuppression;
    }

    public Long getUserInsertId() {
        return userInsertId;
    }

    public void setUserInsertId(Long userInsertId) {
        this.userInsertId = userInsertId;
    }

    public Long getUserDeleteId() {
        return userDeleteId;
    }

    public void setUserDeleteId(Long userDeleteId) {
        this.userDeleteId = userDeleteId;
    }

    public Boolean getEtat() {
        return etat;
    }

    public void setEtat(Boolean etat) {
        this.etat = etat;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    /* public PaquetDTO getpaquet() {
        return paquet;
    }

    public void setPaquet(PaquetDTO paquet) {
        this.paquet = paquet;
    }*/

    public Long getPaquetBenId() {
        return paquetBenId;
    }

    public void setPaquetBenId(Long paquetBenId) {
        this.paquetBenId = paquetBenId;
    }

    public ConventionDTO getConvention() {
        return convention;
    }

    public void setConvention(ConventionDTO convention) {
        this.convention = convention;
    }

    public Double getMontant() {
        return montant;
    }

    public void setMontant(Double montant) {
        this.montant = montant;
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

    public Long getTaux() {
        return taux;
    }

    public void setTaux(Long taux) {
        this.taux = taux;
    }

    public Boolean getStatut() {
        return statut;
    }

    public void setStatut(Boolean statut) {
        this.statut = statut;
    }

    public Long getStructureId() {
        return structureId;
    }

    public void setStructureId(Long structureId) {
        this.structureId = structureId;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ConventionPaquetBenDTO)) {
            return false;
        }

        ConventionPaquetBenDTO typeBeneficiairePaquetDTO = (ConventionPaquetBenDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, typeBeneficiairePaquetDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore


    @Override
    public String toString() {
        return "ConventionPaquetBenDTO{" +
            "id=" + id +
            ", dateCreation=" + dateCreation +
            ", dateSuppression=" + dateSuppression +
            ", etat=" + etat +
            ", code='" + code + '\'' +
            ", libelle='" + libelle + '\'' +
            ", montant=" + montant +
            ", ticketModerateur=" + ticketModerateur +
            ", tiersPayant=" + tiersPayant +
            ", taux=" + taux +
            ", statut=" + statut +
            ", structureId=" + structureId +
            ", userUpdateId=" + userUpdateId +
            ", dateInsert=" + dateInsert +
            ", userInsertId=" + userInsertId +
            ", userDeleteId=" + userDeleteId +
            ", convention=" + convention +
            ", paquetBenId=" + paquetBenId +
            '}';
    }
}
