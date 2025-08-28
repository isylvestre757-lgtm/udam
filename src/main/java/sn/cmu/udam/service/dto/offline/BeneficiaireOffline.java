package sn.cmu.udam.service.dto.offline;

public class BeneficiaireOffline {

    private Long id;
    private String activite_principal;
    private Long adherent;
    private String adresse;
    private Long aligner;
    private String autre_relation;
    private String code;

    private String date_debutc;
    private String date_finc;
    private String date_insert;
    private String date_naissance;
    private String  email;
    private String etat;
    private String lieu_naissance;
    private String nom;
    private String numero_piece;
    private String photo;
    private String photo_content_type;
    private String prenom;
    private String sexe;
    private String  structure_id;
    private String telephone;
    private String tranche_age;
    private String type_piece;
    private String adhesion_id;
    private String type_beneficiaire_id;
    private String titulaire_id;
    private String commune;
    private String statut;
    private String beneficiaire_id;
    private String synchronise;
    private String relation;
    private Long id_off_line;
    private String titulaire_adherent;

    public String getTitulaire_adherent() {
        return titulaire_adherent;
    }

    public void setTitulaire_adherent(String titulaire_adherent) {
        this.titulaire_adherent = titulaire_adherent;
    }

    public String getRelation() {
        return relation;
    }

    public void setRelation(String relation) {
        this.relation = relation;
    }

    public BeneficiaireOffline() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getActivite_principal() {
        return activite_principal;
    }

    public void setActivite_principal(String activite_principal) {
        this.activite_principal = activite_principal;
    }

    public Long getAdherent() {
        return adherent;
    }

    public void setAdherent(Long adherent) {
        this.adherent = adherent;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public Long getAligner() {
        return aligner;
    }

    public void setAligner(Long aligner) {
        this.aligner = aligner;
    }

    public String getAutre_relation() {
        return autre_relation;
    }

    public void setAutre_relation(String autre_relation) {
        this.autre_relation = autre_relation;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getDate_debutc() {
        return date_debutc;
    }

    public void setDate_debutc(String date_debutc) {
        this.date_debutc = date_debutc;
    }

    public String getDate_finc() {
        return date_finc;
    }

    public void setDate_finc(String date_finc) {
        this.date_finc = date_finc;
    }

    public String getDate_insert() {
        return date_insert;
    }

    public void setDate_insert(String date_insert) {
        this.date_insert = date_insert;
    }

    public String getDate_naissance() {
        return date_naissance;
    }

    public void setDate_naissance(String date_naissance) {
        this.date_naissance = date_naissance;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEtat() {
        return etat;
    }

    public void setEtat(String etat) {
        this.etat = etat;
    }

    public String getLieu_naissance() {
        return lieu_naissance;
    }

    public void setLieu_naissance(String lieu_naissance) {
        this.lieu_naissance = lieu_naissance;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getNumero_piece() {
        return numero_piece;
    }

    public void setNumero_piece(String numero_piece) {
        this.numero_piece = numero_piece;
    }

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public String getPhoto_content_type() {
        return photo_content_type;
    }

    public void setPhoto_content_type(String photo_content_type) {
        this.photo_content_type = photo_content_type;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getSexe() {
        return sexe;
    }

    public void setSexe(String sexe) {
        this.sexe = sexe;
    }

    public String getStructure_id() {
        return structure_id;
    }

    public void setStructure_id(String structure_id) {
        this.structure_id = structure_id;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getTranche_age() {
        return tranche_age;
    }

    public void setTranche_age(String tranche_age) {
        this.tranche_age = tranche_age;
    }

    public String getType_piece() {
        return type_piece;
    }

    public void setType_piece(String type_piece) {
        this.type_piece = type_piece;
    }

    public String getAdhesion_id() {
        return adhesion_id;
    }

    public void setAdhesion_id(String adhesion_id) {
        this.adhesion_id = adhesion_id;
    }

    public String getType_beneficiaire_id() {
        return type_beneficiaire_id;
    }

    public void setType_beneficiaire_id(String type_beneficiaire_id) {
        this.type_beneficiaire_id = type_beneficiaire_id;
    }

    public String getTitulaire_id() {
        return titulaire_id;
    }

    public void setTitulaire_id(String titulaire_id) {
        this.titulaire_id = titulaire_id;
    }

    public String getCommune() {
        return commune;
    }

    public void setCommune(String commune) {
        this.commune = commune;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public String getBeneficiaire_id() {
        return beneficiaire_id;
    }

    public void setBeneficiaire_id(String beneficiaire_id) {
        this.beneficiaire_id = beneficiaire_id;
    }

    public String getSynchronise() {
        return synchronise;
    }

    public void setSynchronise(String synchronise) {
        this.synchronise = synchronise;
    }


    public Long getId_off_line() {
        return id_off_line;
    }

    public void setId_off_line(Long id_off_line) {
        this.id_off_line = id_off_line;
    }
    

    @Override
    public String toString() {
        return "BeneficiaireOffline{" +
            "id=" + id +
            ", activite_principal='" + activite_principal + '\'' +
            ", adherent=" + adherent +
            ", adresse='" + adresse + '\'' +
            ", aligner='" + aligner + '\'' +
            ", autre_relation='" + autre_relation + '\'' +
            ", code='" + code + '\'' +
            ", date_debutc='" + date_debutc + '\'' +
            ", date_finc='" + date_finc + '\'' +
            ", date_insert='" + date_insert + '\'' +
            ", date_naissance='" + date_naissance + '\'' +
            ", email='" + email + '\'' +
            ", etat='" + etat + '\'' +
            ", lieu_naissance='" + lieu_naissance + '\'' +
            ", nom='" + nom + '\'' +
            ", numero_piece='" + numero_piece + '\'' +
            ", photo='" + photo + '\'' +
            ", photo_content_type='" + photo_content_type + '\'' +
            ", prenom='" + prenom + '\'' +
            ", sexe='" + sexe + '\'' +
            ", structure_id='" + structure_id + '\'' +
            ", telephone='" + telephone + '\'' +
            ", tranche_age='" + tranche_age + '\'' +
            ", type_piece='" + type_piece + '\'' +
            ", adhesion_id='" + adhesion_id + '\'' +
            ", type_beneficiaire_id='" + type_beneficiaire_id + '\'' +
            ", titulaire_id='" + titulaire_id + '\'' +
            ", commune='" + commune + '\'' +
            ", statut='" + statut + '\'' +
            ", beneficiaire_id='" + beneficiaire_id + '\'' +
            ", synchronise='" + synchronise + '\'' +
            '}';
    }

}
