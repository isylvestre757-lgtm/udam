package sn.cmu.udam.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.io.Serializable;
import java.time.Instant;
import javax.persistence.*;
import javax.validation.constraints.*;

/**
 * A DocumentAdministratif.
 */
@Entity
@Table(name = "document_administratif")
public class DocumentAdministratif implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "date_creation")
    private Instant dateCreation;

    @Column(name = "date_suppression")
    private Instant dateSuppression;

    @NotNull
    @Column(name = "proprietaire_id", nullable = false)
    private Long proprietaireId;

    @NotNull
    @Column(name = "nom_document", nullable = false)
    private String nomDocument;

    @Column(name = "type_entite")
    private String typeEntite;

    @Column(name = "type_document")
    private String typeDocument;

    @Lob
    @Column(name = "fichier")
    private byte[] fichier;

    @Column(name = "fichier_content_type")
    private String fichierContentType;

    @Column(name = "etat_document")
    private Boolean etatDocument;

    @Column(name = "id_user_insert_document")
    private Long idUserInsertDocument;


    @Column(name = "id_user_delete_document")
    private Long idUserDeleteDocument;



    // jhipster-needle-entity-add-field - JHipster will add fields here
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public DocumentAdministratif id(Long id) {
        this.id = id;
        return this;
    }

    public Instant getDateCreation() {
        return this.dateCreation;
    }

    public DocumentAdministratif dateCreation(Instant dateCreation) {
        this.dateCreation = dateCreation;
        return this;
    }

    public void setDateCreation(Instant dateCreation) {
        this.dateCreation = dateCreation;
    }

    public Instant getDateSuppression() {
        return this.dateSuppression;
    }

    public DocumentAdministratif dateSuppression(Instant dateSuppression) {
        this.dateSuppression = dateSuppression;
        return this;
    }

    public void setDateSuppression(Instant dateSuppression) {
        this.dateSuppression = dateSuppression;
    }

    public Long getProprietaireId() {
        return this.proprietaireId;
    }

    public DocumentAdministratif proprietaireId(Long proprietaireId) {
        this.proprietaireId = proprietaireId;
        return this;
    }

    public void setProprietaireId(Long proprietaireId) {
        this.proprietaireId = proprietaireId;
    }

    public String getNomDocument() {
        return this.nomDocument;
    }

    public DocumentAdministratif nomDocument(String nomDocument) {
        this.nomDocument = nomDocument;
        return this;
    }

    public void setNomDocument(String nomDocument) {
        this.nomDocument = nomDocument;
    }

    public String getTypeEntite() {
        return this.typeEntite;
    }

    public DocumentAdministratif typeEntite(String typeEntite) {
        this.typeEntite = typeEntite;
        return this;
    }

    public void setTypeEntite(String typeEntite) {
        this.typeEntite = typeEntite;
    }

    public String getTypeDocument() {
        return this.typeDocument;
    }

    public DocumentAdministratif typeDocument(String typeDocument) {
        this.typeDocument = typeDocument;
        return this;
    }

    public void setTypeDocument(String typeDocument) {
        this.typeDocument = typeDocument;
    }
    public byte[] getFichier() {
        return this.fichier;
    }

    public DocumentAdministratif fichier(byte[] fichier) {
        this.fichier = fichier;
        return this;
    }

    public void setFichier(byte[] fichier) {
        this.fichier = fichier;
    }

    public String getFichierContentType() {
        return this.fichierContentType;
    }

    public DocumentAdministratif fichierContentType(String fichierContentType) {
        this.fichierContentType = fichierContentType;
        return this;
    }

    public void setFichierContentType(String fichierContentType) {
        this.fichierContentType = fichierContentType;
    }


    public Boolean getEtatDocument() {
        return this.etatDocument;
    }

    public DocumentAdministratif etatDocument(Boolean etatDocument) {
        this.etatDocument = etatDocument;
        return this;
    }

    public void setEtatDocument(Boolean etatDocument) {
        this.etatDocument = etatDocument;
    }

    public Long getIdUserInsertDocument() {
        return this.idUserInsertDocument;
    }

    public DocumentAdministratif idUserInsertDocument(Long idUserInsertDocument) {
        this.idUserInsertDocument = idUserInsertDocument;
        return this;
    }

    public void setIdUserInsertDocument(Long idUserInsertDocument) {
        this.idUserInsertDocument = idUserInsertDocument;
    }

    public Long getIdUserDeleteDocument() {
        return this.idUserDeleteDocument;
    }

    public DocumentAdministratif idUserDeleteDocument(Long idUserDeleteDocument) {
        this.idUserDeleteDocument = idUserDeleteDocument;
        return this;
    }

    public void setIdUserDeleteDocument(Long idUserDeleteDocument) {
        this.idUserDeleteDocument = idUserDeleteDocument;
    }


    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DocumentAdministratif)) {
            return false;
        }
        return id != null && id.equals(((DocumentAdministratif) o).id);
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "DocumentAdministratif{" +
            "id=" + getId() +
            ", dateCreation='" + getDateCreation() + "'" +
            ", proprietaireId=" + getProprietaireId() +
            ", nomDocument='" + getNomDocument() + "'" +
            ", typeEntite='" + getTypeEntite() + "'" +
            ", typeDocument='" + getTypeDocument() + "'" +
            ", etatDocument='" + getEtatDocument() + "'" +
            ", idUserDeleteDocument='" + getIdUserDeleteDocument() + "'" +
            "}";
    }
}
