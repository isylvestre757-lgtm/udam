package sn.cmu.udam.service.dto;

import javax.persistence.Lob;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link sn.cmu.udam.domain.DocumentAdministratif} entity.
 */
public class DocumentAdministratifDTO implements Serializable {

    private Long id;

    private Instant dateCreation;

    private Instant dateSuppression;

    @NotNull
    private Long proprietaireId;

    @NotNull
    private String nomDocument;

    private String typeEntite;

    private String typeDocument;

    @Lob
    private byte[] fichier;

    private String fichierContentType;

    private Boolean etatDocument;

    private Long idUserInsertDocument;

    private Long idUserDeleteDocument;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Instant getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(Instant dateCreation) {
        this.dateCreation = dateCreation;
    }

    public Instant getDateSuppression() {
        return dateSuppression;
    }

    public void setDateSuppression(Instant dateSuppression) {
        this.dateSuppression = dateSuppression;
    }

    public Long getProprietaireId() {
        return proprietaireId;
    }

    public void setProprietaireId(Long proprietaireId) {
        this.proprietaireId = proprietaireId;
    }

    public String getNomDocument() {
        return nomDocument;
    }

    public void setNomDocument(String nomDocument) {
        this.nomDocument = nomDocument;
    }

    public String getTypeEntite() {
        return typeEntite;
    }

    public void setTypeEntite(String typeEntite) {
        this.typeEntite = typeEntite;
    }

    public String getTypeDocument() {
        return typeDocument;
    }

    public void setTypeDocument(String typeDocument) {
        this.typeDocument = typeDocument;
    }

    public byte[] getFichier() {
        return fichier;
    }

    public void setFichier(byte[] fichier) {
        this.fichier = fichier;
    }

    public String getFichierContentType() {
        return fichierContentType;
    }

    public void setFichierContentType(String fichierContentType) {
        this.fichierContentType = fichierContentType;
    }

    public Boolean getEtatDocument() {
        return etatDocument;
    }

    public void setEtatDocument(Boolean etatDocument) {
        this.etatDocument = etatDocument;
    }

    public Long getIdUserInsertDocument() {
        return this.idUserInsertDocument;
    }

    public void setIdUserInsertDocument(Long idUserInsertDocument) {
        this.idUserInsertDocument = idUserInsertDocument;
    }

    public Long getIdUserDeleteDocument() {
        return this.idUserDeleteDocument;
    }

    public void setIdUserDeleteDocument(Long idUserDeleteDocument) {
        this.idUserDeleteDocument = idUserDeleteDocument;
    }



    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DocumentAdministratifDTO)) {
            return false;
        }

        DocumentAdministratifDTO documentAdministratifDTO = (DocumentAdministratifDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, documentAdministratifDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "DocumentAdministratifDTO{" +
            "id=" + getId() +
            ", dateCreation='" + getDateCreation() + "'" +
            ", proprietaireId=" + getProprietaireId() +
            ", nomDocument='" + getNomDocument() + "'" +
            ", typeEntite='" + getTypeEntite() + "'" +
            ", typeDocument='" + getTypeDocument() + "'" +
            ", fichier='" + getFichier() + "'" +
            ", etatDocument='" + getEtatDocument() + "'" +
            ", idUserDeleteDocument='" + getIdUserDeleteDocument() + "'" +

            "}";
    }
}
