package sn.cmu.udam.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;


/**
 * A DTO for the {@link sn.cmu.udam.domain.Groupe} entity.
 */
public class GroupeDTO implements Serializable {

    private Long id;

    private String description;

    private String denomination;

    private Double montantAcompte;

    private Double montantAdhesion;

    private Boolean etat;

    private Integer nbrMembre;

    private Long userInsertId;

    private Long userUpdateId;

    private Instant dateInsert;

    private Instant dateUpdate;

    private Long structureId;


    private TypeGroupeDTO typeGroupe;

    private TypeBeneficiaireDTO typeBeneficiaire;


public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDenomination() {
        return denomination;
    }

    public void setDenomination(String denomination) {
        this.denomination = denomination;
    }

    public Double getMontantAcompte() {
        return montantAcompte;
    }

    public void setMontantAcompte(Double montantAcompte) {
        this.montantAcompte = montantAcompte;
    }

    public Double getMontantAdhesion() {
        return montantAdhesion;
    }

    public void setMontantAdhesion(Double montantAdhesion) {
        this.montantAdhesion = montantAdhesion;
    }

    public Boolean getEtat() {
            return etat;
        }

    public void setEtat(Boolean etat) {
        this.etat = etat;
    }

    public Integer getNbrMembre() {
        return nbrMembre;
    }

    public void setNbrMembre(Integer nbrMembre) {
        this.nbrMembre = nbrMembre;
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

    public Long getStructureId() {
        return structureId;
    }

    public void setStructureId(Long structureId) {
        this.structureId = structureId;
    }

    public TypeGroupeDTO getTypeGroupe() {
            return typeGroupe;
        }

    public void setTypeGroupe(TypeGroupeDTO typeGroupe) {
        this.typeGroupe = typeGroupe;
    }

    public TypeBeneficiaireDTO getTypeBeneficiaire() {
        return typeBeneficiaire;
    }

    public void setTypeBeneficiaire(TypeBeneficiaireDTO typeBeneficiaire) {
        this.typeBeneficiaire = typeBeneficiaire;
    }

@Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof GroupeDTO)) {
            return false;
        }

        GroupeDTO groupeDTO = (GroupeDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, groupeDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "GroupeDTO{" +
            "id=" + getId() +
            ", description='" + getDescription() + "'" +
            ", denomination='" + getDenomination() + "'" +
            ", montantAcompte=" + getMontantAcompte() +
            ", etat='" + getEtat() + "'" +
            ", nbrMembre=" + getNbrMembre() +
            ", userInsertId=" + getUserInsertId() +
            ", userUpdateId=" + getUserUpdateId() +
            ", dateInsert='" + getDateInsert() + "'" +
            ", dateUpdate='" + getDateUpdate() + "'" +
            ", typeGroupe=" + getTypeGroupe() +
            "}";
    }
}
