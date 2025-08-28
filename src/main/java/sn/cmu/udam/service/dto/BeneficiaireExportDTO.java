package sn.cmu.udam.service.dto;

import sn.cmu.udam.domain.enumeration.Sexe;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Date;
import java.util.Objects;

public class BeneficiaireExportDTO implements Serializable {

    private Date dateAdhesion;

    private String code;
    private String typeBeneficiaire;


    private Boolean adherent;

    private String relation;
    private String prenom;

    private String nom;


    private Sexe sexe;

    private LocalDate dateNaissance;

    private String lieuNaissance;

    private  String commune;

    private String telephone;

    private String typePiece;

    private String numeroPiece;
    private boolean aligner;


    private String numRNU;



    private Double montantCotisation;

    private LocalDate dateDebutc;

    private LocalDate dateFinc;

    private String etatCarte;


    private Long regionId;
    private  Long departementId ;

    private String region;

    private  String departement;

    public String getCommune() {
        return commune;
    }

    public void setCommune(String commune) {
        this.commune = commune;
    }

    public Long getDepartementId() {
        return departementId;
    }

    public void setDepartementId(Long departementId) {
        this.departementId = departementId;
    }

    public Long getRegionId() {
        return regionId;
    }

    public void setRegionId(Long regionId) {
        this.regionId = regionId;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getDepartement() {
        return departement;
    }

    public void setDepartement(String departement) {
        this.departement = departement;
    }

    public boolean isAligner() {
        return aligner;
    }

    public void setAligner(boolean aligner) {
        this.aligner = aligner;
    }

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

    public String getTypeBeneficiaire() {
        return typeBeneficiaire;
    }

    public void setTypeBeneficiaire(String typeBeneficiaire) {
        this.typeBeneficiaire = typeBeneficiaire;
    }

    public String getNumRNU() {
        return numRNU;
    }

    public void setNumRNU(String numRNU) {
        this.numRNU = numRNU;
    }

    public Sexe getSexe() {
        return sexe;
    }

    public void setSexe(Sexe sexe) {
        this.sexe = sexe;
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


    public Date getDateAdhesion() {
        return dateAdhesion;
    }

    public void setDateAdhesion(Date dateAdhesion) {
        this.dateAdhesion = dateAdhesion;
    }

    public String getRelation() {
        return relation;
    }

    public void setRelation(String relation) {
        this.relation = relation;
    }



    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public Boolean getAdherent() {
        return adherent;
    }

    public void setAdherent(Boolean adherent) {
        this.adherent = adherent;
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

    public String getEtatCarte() {
        return etatCarte;
    }

    public void setEtatCarte(String etatCarte) {
        this.etatCarte = etatCarte;
    }

    public BeneficiaireExportDTO(String code, String nom, String prenom, String typeBeneficiaire, String numRNU, Sexe sexe, LocalDate dateNaissance, String lieuNaissance, String typePiece, String numeroPiece, Date dateAdhesion, String telephone, Boolean adherent, LocalDate dateDebutc, LocalDate dateFinc, String etatCarte , String commune, Double montantCotisation) {
        this.code = code;
        this.nom = nom;
        this.prenom = prenom;
        this.typeBeneficiaire = typeBeneficiaire;
        this.numRNU = numRNU;
        this.sexe = sexe;
        this.dateNaissance = dateNaissance;
        this.lieuNaissance = lieuNaissance;
        this.typePiece = typePiece;
        this.numeroPiece = numeroPiece;
        this.dateAdhesion = dateAdhesion;

        this.telephone = telephone;
        this.adherent = adherent;
        this.dateDebutc = dateDebutc;
        this.dateFinc = dateFinc;
        this.etatCarte = etatCarte;
        this.commune = commune ;
        this.montantCotisation = montantCotisation;
    }

    public Double getMontantCotisation() {
        return montantCotisation;
    }

    public void setMontantCotisation(Double montantCotisation) {
        this.montantCotisation = montantCotisation;
    }
}
