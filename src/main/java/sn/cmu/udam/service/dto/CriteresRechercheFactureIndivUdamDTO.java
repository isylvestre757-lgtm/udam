package sn.cmu.udam.service.dto;
import java.io.Serializable;

/**
 * A DTO for the CriteresRechercheFactureIndiv.
 */
public class CriteresRechercheFactureIndivUdamDTO implements Serializable {

    String typePiece;
    String piece;
    String sexe;
    String codeAssure;
    String telephone;

    public String getTypePiece() {
        return typePiece;
    }

    public void setTypePiece(String typePiece) {
        this.typePiece = typePiece;
    }

    public String getPiece() {
        return piece;
    }

    public void setPiece(String piece) {
        this.piece = piece;
    }

    public String getSexe() {
        return sexe;
    }

    public void setSexe(String sexe) {
        this.sexe = sexe;
    }

    public String getCodeAssure() {
        return codeAssure;
    }

    public void setCodeAssure(String codeAssure) {
        this.codeAssure = codeAssure;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    @Override
    public String toString() {
        return "CriteresRechercheFactureIndivUdamDTO [codeAssure=" + codeAssure + ", sexe=" + sexe + ", piece=" + piece
                + ", telephone=" + telephone + ", typePiece=" + typePiece + "]";
    }



}
