
package sn.cmu.udam.service.dto;

    import java.time.LocalDate;
    import java.util.Date;
    import sn.cmu.udam.domain.enumeration.Sexe;
    import sn.cmu.udam.domain.TypeBeneficiaire;

    public class BeneficiaireAjourDTO {

    private String code;
    private String nom;
    private String prenom;
    private String adresse;
    private LocalDate dateNaissance;
    private String lieuNaissance;
    private Sexe sexe;
    private String typePiece;
    private String numeroPiece;
    private LocalDate dateDebutc;
    private LocalDate dateFinc;
    private Long regionId;
    private Long departementId;
    private TypeBeneficiaire typeBeneficiaire;

    public BeneficiaireAjourDTO(String code, String nom, String prenom, String adresse, LocalDate dateNaissance, String lieuNaissance, Sexe sexe, String typePiece, String numeroPiece, LocalDate dateDebutc, LocalDate dateFinc, TypeBeneficiaire typeBeneficiaire) {
        this.code = code;
        this.nom = nom;
        this.prenom = prenom;
        this.adresse = adresse;
        this.dateNaissance = dateNaissance;
        this.lieuNaissance = lieuNaissance;
        this.sexe = sexe;
        this.typePiece = typePiece;
        this.numeroPiece = numeroPiece;
        this.dateDebutc = dateDebutc;
        this.dateFinc = dateFinc;
        this.typeBeneficiaire = typeBeneficiaire;
    }

    // Getters and setters (optional)...


    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public LocalDate getDateNaissance() {
        return dateNaissance;
    }

    public void setDateNaissance(LocalDate dateNaissance) {
        this.dateNaissance = dateNaissance;
    }

    public String getLieuNaissance() {
        return lieuNaissance;
    }

    public void setLieuNaissance(String lieuNaissance) {
        this.lieuNaissance = lieuNaissance;
    }

    public Sexe getSexe() {
        return sexe;
    }

    public void setSexe(Sexe sexe) {
        this.sexe = sexe;
    }

    public String getTypePiece() {
        return typePiece;
    }

    public void setTypePiece(String typePiece) {
        this.typePiece = typePiece;
    }

    public String getNumeroPiece() {
        return numeroPiece;
    }

    public void setNumeroPiece(String numeroPiece) {
        this.numeroPiece = numeroPiece;
    }

    public LocalDate getDateDebutc() {
        return dateDebutc;
    }

    public void setDateDebutc(LocalDate dateDebutc) {
        this.dateDebutc = dateDebutc;
    }

    public LocalDate getDateFinc() {
        return dateFinc;
    }

    public void setDateFinc(LocalDate dateFinc) {
        this.dateFinc = dateFinc;
    }

    public TypeBeneficiaire getTypeBeneficiaire() {
        return typeBeneficiaire;
    }

    public void setTypeBeneficiaire(TypeBeneficiaire typeBeneficiaire) {
        this.typeBeneficiaire = typeBeneficiaire;
    }

    public Long getRegionId() {
        return regionId;
    }
    public void setRegionId(Long regionId) {
        this.regionId = regionId;
    }
    public Long getDepartementId() {
        return departementId;
    }
    public void setDepartementId(Long departementId) {
        this.departementId = departementId;
    }
    
}
