package sn.cmu.udam.service.dto;

import java.io.Serializable;

/**
 * A DTO for the Adhesion entity.
 */
public class GroupeAcompteDto implements Serializable {

    private GroupeDTO groupe;

    private double montant;

    public GroupeDTO getGroupe() {
        return groupe;
    }

    public void setGroupe(GroupeDTO groupe) {
        this.groupe = groupe;
    }

    public double getMontant() {
        return montant;
    }

    public void setMontant(double montant) {
        this.montant = montant;
    }

    @Override
    public String toString() {
        return "GroupeAcompteDto [groupe=" + groupe + ", montant=" + montant + "]";
    }



}
