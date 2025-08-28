package sn.cmu.udam.service.dto;
import java.time.ZonedDateTime;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the Operation entity.
 */
public class OperationDTO implements Serializable {

    private Long id;

    private String code;

    private String numeroPiece;

    private Double montant;

    private ZonedDateTime dateHeureInsert;

    private Long userInsert;

    private Long moyenPaiementId;

    private Boolean estComptabilisee;

    private Boolean estAnnulee;

    private String libelle;

    private Long structureId;

    private NatureOperationDTO natureOperation;

    private TypeMoyenPaiementDTO typeMoyenPaiement;

    private CompteDTO sousComptePrinc;

    private CompteDTO sousCompteSecond;

    private TypePieceDTO typePiece;

    private JournalDTO journal;

    private ExerciceDTO exercice;

    private ZonedDateTime dateOperation;

    private ZonedDateTime dateAnnulation;

    private String observation;

    private MotifAnnulationOperationDTO motifAnnulationOperation;

    private Long sourceOperationId;

    private String typeMoyenPaiementSelected;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getNumeroPiece() {
        return numeroPiece;
    }

    public void setNumeroPiece(String numeroPiece) {
        this.numeroPiece = numeroPiece;
    }

    public Double getMontant() {
        return montant;
    }

    public void setMontant(Double montant) {
        this.montant = montant;
    }

    public ZonedDateTime getDateHeureInsert() {
        return dateHeureInsert;
    }

    public void setDateHeureInsert(ZonedDateTime dateHeureInsert) {
        this.dateHeureInsert = dateHeureInsert;
    }

    public Long getUserInsert() {
        return userInsert;
    }

    public void setUserInsert(Long userInsert) {
        this.userInsert = userInsert;
    }

    public Long getMoyenPaiementId() {
        return moyenPaiementId;
    }

    public void setMoyenPaiementId(Long moyenPaiementId) {
        this.moyenPaiementId = moyenPaiementId;
    }

    public Boolean isEstComptabilisee() {
        return estComptabilisee;
    }

    public void setEstComptabilisee(Boolean estComptabilisee) {
        this.estComptabilisee = estComptabilisee;
    }

    public Boolean isEstAnnulee() {
        return estAnnulee;
    }

    public void setEstAnnulee(Boolean estAnnulee) {
        this.estAnnulee = estAnnulee;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public Long getStructureId() {
        return structureId;
    }

    public void setStructureId(Long structureId) {
        this.structureId = structureId;
    }

    public ZonedDateTime getDateOperation() {
        return dateOperation;
    }

    public void setDateOperation(ZonedDateTime dateOperation) {
        this.dateOperation = dateOperation;
    }

    public ZonedDateTime getDateAnnulation() {
        return dateAnnulation;
    }

    public void setDateAnnulation(ZonedDateTime dateAnnulation) {
        this.dateAnnulation = dateAnnulation;
    }

    public String getObservation() {
        return observation;
    }

    public void setObservation(String observation) {
        this.observation = observation;
    }





    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        OperationDTO operationDTO = (OperationDTO) o;
        if (operationDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), operationDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "OperationDTO{" +
            "id=" + getId() +
            ", code='" + getCode() + "'" +
            ", numeroPiece='" + getNumeroPiece() + "'" +
            ", montant=" + getMontant() +
            ", dateHeureInsert='" + getDateHeureInsert() + "'" +
            ", userInsert=" + getUserInsert() +
            ", moyenPaiementId=" + getMoyenPaiementId() +
            ", estComptabilisee='" + isEstComptabilisee() + "'" +
            ", estAnnulee='" + isEstAnnulee() + "'" +
            ", libelle='" + getLibelle() + "'" +
            ", structureId=" + getStructureId() +
            ", dateOperation='" + getDateOperation() + "'" +
            ", dateAnnulation='" + getDateAnnulation() + "'" +
            ", observation='" + getObservation() + "'" +
            ", natureOperation=" + getNatureOperation() +
            ", typeMoyenPaiement=" + getTypeMoyenPaiement() +
            ", sousComptePrinc=" + getSousComptePrinc() +
            ", sousCompteSecond=" + getSousCompteSecond() +
            ", typePiece=" + getTypePiece() +
            ", journal=" + getJournal() +
            ", exercice=" + getExercice() +
            ", motifAnnulationOperation=" + getMotifAnnulationOperation() +
            ", sourceOperationId=" + getSourceOperationId() +
            "}";
    }

    public NatureOperationDTO getNatureOperation() {
        return natureOperation;
    }

    public void setNatureOperation(NatureOperationDTO natureOperation) {
        this.natureOperation = natureOperation;
    }

    public TypeMoyenPaiementDTO getTypeMoyenPaiement() {
        return typeMoyenPaiement;
    }

    public void setTypeMoyenPaiement(TypeMoyenPaiementDTO typeMoyenPaiement) {
        this.typeMoyenPaiement = typeMoyenPaiement;
    }

    public CompteDTO getSousComptePrinc() {
        return sousComptePrinc;
    }

    public void setSousComptePrinc(CompteDTO sousComptePrinc) {
        this.sousComptePrinc = sousComptePrinc;
    }

    public CompteDTO getSousCompteSecond() {
        return sousCompteSecond;
    }

    public void setSousCompteSecond(CompteDTO sousCompteSecond) {
        this.sousCompteSecond = sousCompteSecond;
    }

    public TypePieceDTO getTypePiece() {
        return typePiece;
    }

    public void setTypePiece(TypePieceDTO typePiece) {
        this.typePiece = typePiece;
    }

    public JournalDTO getJournal() {
        return journal;
    }

    public void setJournal(JournalDTO journal) {
        this.journal = journal;
    }

    public ExerciceDTO getExercice() {
        return exercice;
    }

    public void setExercice(ExerciceDTO exercice) {
        this.exercice = exercice;
    }

    public MotifAnnulationOperationDTO getMotifAnnulationOperation() {
        return motifAnnulationOperation;
    }

    public void setMotifAnnulationOperation(MotifAnnulationOperationDTO motifAnnulationOperation) {
        this.motifAnnulationOperation = motifAnnulationOperation;
    }

    public Boolean getEstComptabilisee() {
        return estComptabilisee;
    }

    public Boolean getEstAnnulee() {
        return estAnnulee;
    }

    public Long getSourceOperationId() {
        return sourceOperationId;
    }

    public void setSourceOperationId(Long sourceOperationId) {
        this.sourceOperationId = sourceOperationId;
    }

    public String getTypeMoyenPaiementSelected() {
        return typeMoyenPaiementSelected;
    }

    public void setTypeMoyenPaiementSelected(String typeMoyenPaiementSelected) {
        this.typeMoyenPaiementSelected = typeMoyenPaiementSelected;
    }


}
