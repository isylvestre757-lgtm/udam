package sn.cmu.udam.service.dto;
import java.io.Serializable;

/**
 * A DTO for the CriteresRechercheFactureIndiv.
 */
public class CriteresRechercheFactureIndivDto implements Serializable {

    String typePiece;
    String piece;
    String ina;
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

    public String getIna() {
        return ina;
    }

    public void setIna(String ina) {
        this.ina = ina;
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
        return "CriteresRechercheFactureIndivDto [codeAssure=" + codeAssure + ", ina=" + ina + ", piece=" + piece
                + ", telephone=" + telephone + ", typePiece=" + typePiece + "]";
    }



}
