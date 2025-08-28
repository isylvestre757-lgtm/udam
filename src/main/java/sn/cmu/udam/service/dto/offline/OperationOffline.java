package sn.cmu.udam.service.dto.offline;

import sn.cmu.udam.service.dto.AdhesionDTO;

public class OperationOffline {

    private Long id;
    private Long operation_id;
    private Long adhesion_id;
    private String date;
    private String  montant;
    private String  moyen_paiement_id;
    private String  nature_operation_id;
    private String  observation;
    private String  sous_compte_id;
    private String  structure_id;
    private String  type_moyen_paiement_id;
    private String  type_moyen_paiement_select;
    private String  type_piece_id;
    private String  user_insert_id;
    private String  numero_piece;
    private String  date_cotisation;
    private String  duree;
    private String  synchronise;
    private String  type_operation;
    private AdhesionDTO adhesionDTO;

    public AdhesionDTO getAdhesionDTO() {
        return adhesionDTO;
    }

    public void setAdhesionDTO(AdhesionDTO adhesionDTO) {
        this.adhesionDTO = adhesionDTO;
    }

    public String getType_operation() {
        return type_operation;
    }

    public void setType_operation(String type_operation) {
        this.type_operation = type_operation;
    }

    public OperationOffline() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getOperation_id() {
        return operation_id;
    }

    public void setOperation_id(Long operation_id) {
        this.operation_id = operation_id;
    }

    public Long getAdhesion_id() {
        return adhesion_id;
    }

    public void setAdhesion_id(Long adhesion_id) {
        this.adhesion_id = adhesion_id;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getMontant() {
        return montant;
    }

    public void setMontant(String montant) {
        this.montant = montant;
    }

    public String getMoyen_paiement_id() {
        return moyen_paiement_id;
    }

    public void setMoyen_paiement_id(String moyen_paiement_id) {
        this.moyen_paiement_id = moyen_paiement_id;
    }

    public String getNature_operation_id() {
        return nature_operation_id;
    }

    public void setNature_operation_id(String nature_operation_id) {
        this.nature_operation_id = nature_operation_id;
    }

    public String getObservation() {
        return observation;
    }

    public void setObservation(String observation) {
        this.observation = observation;
    }

    public String getSous_compte_id() {
        return sous_compte_id;
    }

    public void setSous_compte_id(String sous_compte_id) {
        this.sous_compte_id = sous_compte_id;
    }

    public String getStructure_id() {
        return structure_id;
    }

    public void setStructure_id(String structure_id) {
        this.structure_id = structure_id;
    }

    public String getType_moyen_paiement_id() {
        return type_moyen_paiement_id;
    }

    public void setType_moyen_paiement_id(String type_moyen_paiement_id) {
        this.type_moyen_paiement_id = type_moyen_paiement_id;
    }

    public String getType_moyen_paiement_select() {
        return type_moyen_paiement_select;
    }

    public void setType_moyen_paiement_select(String type_moyen_paiement_select) {
        this.type_moyen_paiement_select = type_moyen_paiement_select;
    }

    public String getType_piece_id() {
        return type_piece_id;
    }

    public void setType_piece_id(String type_piece_id) {
        this.type_piece_id = type_piece_id;
    }

    public String getUser_insert_id() {
        return user_insert_id;
    }

    public void setUser_insert_id(String user_insert_id) {
        this.user_insert_id = user_insert_id;
    }

    public String getNumero_piece() {
        return numero_piece;
    }

    public void setNumero_piece(String numero_piece) {
        this.numero_piece = numero_piece;
    }

    public String getDate_cotisation() {
        return date_cotisation;
    }

    public void setDate_cotisation(String date_cotisation) {
        this.date_cotisation = date_cotisation;
    }

    public String getDuree() {
        return duree;
    }

    public void setDuree(String duree) {
        this.duree = duree;
    }

    public String getSynchronise() {
        return synchronise;
    }

    public void setSynchronise(String synchronise) {
        this.synchronise = synchronise;
    }

    @Override
    public String toString() {
        return "OperationOffline{" +
            "id=" + id +
            ", operation_id=" + operation_id +
            ", adhesion_id=" + adhesion_id +
            ", date='" + date + '\'' +
            ", montant='" + montant + '\'' +
            ", moyen_paiement_id='" + moyen_paiement_id + '\'' +
            ", nature_operation_id='" + nature_operation_id + '\'' +
            ", observation='" + observation + '\'' +
            ", sous_compte_id='" + sous_compte_id + '\'' +
            ", structure_id='" + structure_id + '\'' +
            ", type_moyen_paiement_id='" + type_moyen_paiement_id + '\'' +
            ", type_moyen_paiement_select='" + type_moyen_paiement_select + '\'' +
            ", type_piece_id='" + type_piece_id + '\'' +
            ", user_insert_id='" + user_insert_id + '\'' +
            ", numero_piece='" + numero_piece + '\'' +
            ", date_cotisation='" + date_cotisation + '\'' +
            ", duree='" + duree + '\'' +
            ", synchronise='" + synchronise + '\'' +
            '}';
    }
}
