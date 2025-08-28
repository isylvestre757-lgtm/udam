package sn.cmu.udam.service.dto.offline;

public class CotisationOffline {

    private Long id;
    private String date_cotisation;
    private String date_debut;
    private String date_fin;
    private String date_insert;
    private String date_update;
    private Integer delai_observation;
    private Integer ecriture_comptable;
    private Integer est_paye;
    private Long montant;
    private Integer nbre_jours;
    private Integer renouvellement;
    private String statut;
    private Long structure_id;
    private Long user_insert_id;
    private Long user_update_id;
    private Long adhesion_id;
    private Long beneficiaire_id;
    private Long type_beneficiaire_id;
    private Long type_cotisation_id;
    private Long cotisation_id;
    private Integer synchronise;
    private Long operation_id;

    public Long getOperation_id() {
        return operation_id;
    }

    public void setOperation_id(Long operation_id) {
        this.operation_id = operation_id;
    }

    public CotisationOffline() {
    }

    public CotisationOffline(Long id, String dateCotisation, String dateDebut, String dateFin, String dateInsert,
            String dateUpdate, Integer delaiObservation, Integer ecritureComptable, Integer estPaye, Long montant,
            Integer nbreJours, Integer renouvellement, String statut, Long structureId, Long userInsertId,
            Long userUpdateId, Long adhesionId, Long beneficiaireId, Long typeBeneficiaireId, Long typeCotisationId,
            Long cotisationId, Integer synchronise) {
        this.id = id;
        this.date_cotisation = dateCotisation;
        this.date_debut = dateDebut;
        this.date_fin = dateFin;
        this.date_insert = dateInsert;
        this.date_update = dateUpdate;
        this.delai_observation = delaiObservation;
        this.ecriture_comptable = ecritureComptable;
        this.est_paye = estPaye;
        this.montant = montant;
        this.nbre_jours = nbreJours;
        this.renouvellement = renouvellement;
        this.statut = statut;
        this.structure_id = structureId;
        this.user_insert_id = userInsertId;
        this.user_update_id = userUpdateId;
        this.adhesion_id = adhesionId;
        this.beneficiaire_id = beneficiaireId;
        this.type_beneficiaire_id = typeBeneficiaireId;
        this.type_cotisation_id = typeCotisationId;
        this.cotisation_id = cotisationId;
        this.synchronise = synchronise;
    }

    @Override
    public String toString() {
        return "CotisationOffline{" +
            "id=" + id +
            ", dateCotisation='" + date_cotisation + '\'' +
            ", dateDebut='" + date_debut + '\'' +
            ", dateFin='" + date_fin + '\'' +
            ", dateInsert='" + date_insert + '\'' +
            ", dateUpdate='" + date_update + '\'' +
            ", delaiObservation=" + delai_observation +
            ", ecritureComptable=" + ecriture_comptable +
            ", estPaye=" + est_paye +
            ", montant=" + montant +
            ", nbreJours=" + nbre_jours +
            ", renouvellement=" + renouvellement +
            ", statut='" + statut + '\'' +
            ", structureId=" + structure_id +
            ", userInsertId=" + user_insert_id +
            ", userUpdateId=" + user_update_id +
            ", adhesionId=" + adhesion_id +
            ", beneficiaireId=" + beneficiaire_id +
            ", typeBeneficiaireId=" + type_beneficiaire_id +
            ", typeCotisationId=" + type_cotisation_id +
            ", cotisationId=" + cotisation_id +
            ", synchronise=" + synchronise +
            '}';
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDate_cotisation() {
        return date_cotisation;
    }

    public void setDate_cotisation(String date_cotisation) {
        this.date_cotisation = date_cotisation;
    }

    public String getDate_debut() {
        return date_debut;
    }

    public void setDate_debut(String date_debut) {
        this.date_debut = date_debut;
    }

    public String getDate_fin() {
        return date_fin;
    }

    public void setDate_fin(String date_fin) {
        this.date_fin = date_fin;
    }

    public String getDate_insert() {
        return date_insert;
    }

    public void setDate_insert(String date_insert) {
        this.date_insert = date_insert;
    }

    public String getDate_update() {
        return date_update;
    }

    public void setDate_update(String date_update) {
        this.date_update = date_update;
    }

    public Integer getDelai_observation() {
        return delai_observation;
    }

    public void setDelai_observation(Integer delai_observation) {
        this.delai_observation = delai_observation;
    }

    public Integer getEcriture_comptable() {
        return ecriture_comptable;
    }

    public void setEcriture_comptable(Integer ecriture_comptable) {
        this.ecriture_comptable = ecriture_comptable;
    }

    public Integer getEst_paye() {
        return est_paye;
    }

    public void setEst_paye(Integer est_paye) {
        this.est_paye = est_paye;
    }

    public Long getMontant() {
        return montant;
    }

    public void setMontant(Long montant) {
        this.montant = montant;
    }

    public Integer getNbre_jours() {
        return nbre_jours;
    }

    public void setNbre_jours(Integer nbre_jours) {
        this.nbre_jours = nbre_jours;
    }

    public Integer getRenouvellement() {
        return renouvellement;
    }

    public void setRenouvellement(Integer renouvellement) {
        this.renouvellement = renouvellement;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Long getStructure_id() {
        return structure_id;
    }

    public void setStructure_id(Long structure_id) {
        this.structure_id = structure_id;
    }

    public Long getUser_insert_id() {
        return user_insert_id;
    }

    public void setUser_insert_id(Long user_insert_id) {
        this.user_insert_id = user_insert_id;
    }

    public Long getUser_update_id() {
        return user_update_id;
    }

    public void setUser_update_id(Long user_update_id) {
        this.user_update_id = user_update_id;
    }

    public Long getAdhesion_id() {
        return adhesion_id;
    }

    public void setAdhesion_id(Long adhesion_id) {
        this.adhesion_id = adhesion_id;
    }

    public Long getBeneficiaire_id() {
        return beneficiaire_id;
    }

    public void setBeneficiaire_id(Long beneficiaire_id) {
        this.beneficiaire_id = beneficiaire_id;
    }

    public Long getType_beneficiaire_id() {
        return type_beneficiaire_id;
    }

    public void setType_beneficiaire_id(Long type_beneficiaire_id) {
        this.type_beneficiaire_id = type_beneficiaire_id;
    }

    public Long getType_cotisation_id() {
        return type_cotisation_id;
    }

    public void setType_cotisation_id(Long type_cotisation_id) {
        this.type_cotisation_id = type_cotisation_id;
    }

    public Long getCotisation_id() {
        return cotisation_id;
    }

    public void setCotisation_id(Long cotisation_id) {
        this.cotisation_id = cotisation_id;
    }

    public Integer getSynchronise() {
        return synchronise;
    }

    public void setSynchronise(Integer  synchronise) {
        this.synchronise = synchronise;
    }
}
