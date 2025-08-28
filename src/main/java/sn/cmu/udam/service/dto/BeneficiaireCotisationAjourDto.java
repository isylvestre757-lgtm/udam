package sn.cmu.udam.service.dto;

import java.time.LocalDate;

import sn.cmu.udam.domain.enumeration.Sexe;

import java.io.Serializable;
import java.util.Date;

public class BeneficiaireCotisationAjourDto implements Serializable {

    private Long idBeneficiaire;
    private String codeBenef;
    private String prenom;
    private String nom;
    private LocalDate dateNaissance;
    private String lieuNaissance;
    private String adresse;
    private String telephone;
    private String numeroPiece;
    private String typePiece;
    private Boolean adherent;
    private Sexe sexe;
    private String typeBeneficiaire;
    private String etatCarte;
    private String commune;

    private Long idCotisation;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private Date dateAdhesion;



    private Double montantAdhesion;



    public BeneficiaireCotisationAjourDto() {
    }

    public BeneficiaireCotisationAjourDto(Long id, String codeBenef, String prenom, String nom, LocalDate dateNaissance, String lieuNaissance, String adresse, String telephone, String numeroPiece, String typePiece, Boolean adherent, Sexe sexe, String typeBeneficiaire, String etatCarte, Long idCotisation, LocalDate dateDebut, LocalDate dateFin, String commune, Date dateAdhesion, Double montantAdhesion) {
        this.idBeneficiaire = id;
        this.codeBenef = codeBenef;
        this.prenom = prenom;
        this.nom = nom;
        this.dateNaissance = dateNaissance;
        this.lieuNaissance = lieuNaissance;
        this.adresse = adresse;
        this.telephone = telephone;
        this.numeroPiece = numeroPiece;
        this.typePiece = typePiece;
        this.adherent = adherent;
        this.sexe = sexe;
        this.typeBeneficiaire = typeBeneficiaire;
        this.etatCarte = etatCarte;
        this.idCotisation = idCotisation;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.commune = commune;
        this.dateAdhesion = dateAdhesion;
        this.montantAdhesion = montantAdhesion;
    }

    public Double getMontantAdhesion() {
        return montantAdhesion;
    }

    public void setMontantAdhesion(Double montantAdhesion) {
        this.montantAdhesion = montantAdhesion;
    }

    public Date getDateAdhesion() {
        return dateAdhesion;
    }

    public void setDateAdhesion(Date dateAdhesion) {
        this.dateAdhesion = dateAdhesion;
    }

    public void setAdherent(Boolean adherent) {

        this.adherent = adherent;
    }


    public String getCommune() {
        return commune;
    }

    public void setCommune(String commune) {
        this.commune = commune;
    }

    public Long getIdBeneficiaire() {
        return idBeneficiaire;
    }

    public void setIdBeneficiaire(Long idBeneficiaire) {
        this.idBeneficiaire = idBeneficiaire;
    }

    public String getEtatCarte() {
        return etatCarte;
    }

    public void setEtatCarte(String etatCarte) {
        this.etatCarte = etatCarte;
    }

    public String getCodeBenef() {
        return this.codeBenef;
    }

    public void setCodeBenef(String codeBenef) {
        this.codeBenef = codeBenef;
    }

    public String getPrenom() {
        return this.prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public Long getIdCotisation() {
        return this.idCotisation;
    }

    public void setIdCotisation(Long idCotisation) {
        this.idCotisation = idCotisation;
    }

    public LocalDate getDateDebut() {
        return this.dateDebut;
    }

    public void setDateDebut(LocalDate dateDebut) {
        this.dateDebut = dateDebut;
    }

    public LocalDate getDateFin() {
        return this.dateFin;
    }

    public void setDateFin(LocalDate dateFin) {
        this.dateFin = dateFin;
    }

    public String getNom() {
        return this.nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public LocalDate getDateNaissance() {
        return this.dateNaissance;
    }

    public void setDateNaissance(LocalDate dateNaissance) {
        this.dateNaissance = dateNaissance;
    }

    public String getLieuNaissance() {
        return this.lieuNaissance;
    }

    public void setLieuNaissance(String lieuNaissance) {
        this.lieuNaissance = lieuNaissance;
    }

    public String getAdresse() {
        return this.adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getTelephone() {
        return this.telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getNumeroPiece() {
        return this.numeroPiece;
    }

    public void setNumeroPiece(String numeroPiece) {
        this.numeroPiece = numeroPiece;
    }

    public String getTypePiece() {
        return this.typePiece;
    }

    public void setTypePiece(String typePiece) {
        this.typePiece = typePiece;
    }

    public boolean isAdherent() {
        return this.adherent;
    }

    public boolean getAdherent() {
        return this.adherent;
    }

    public void setAdherent(boolean adherent) {
        this.adherent = adherent;
    }

    public Sexe getSexe() {
        return this.sexe;
    }

    public void setSexe(Sexe sexe) {
        this.sexe = sexe;
    }

    public String getTypeBeneficiaire() {
        return this.typeBeneficiaire;
    }

    public void setTypeBeneficiaire(String typeBeneficiaire) {
        this.typeBeneficiaire = typeBeneficiaire;
    }

    @Override
    public String toString() {
        return "BeneficiaireCotisationAjourDto{" +
            "id=" + idBeneficiaire +
            ", codeBenef='" + codeBenef + '\'' +
            ", prenom='" + prenom + '\'' +
            ", nom='" + nom + '\'' +
            ", dateNaissance=" + dateNaissance +
            ", lieuNaissance='" + lieuNaissance + '\'' +
            ", adresse='" + adresse + '\'' +
            ", telephone='" + telephone + '\'' +
            ", numeroPiece='" + numeroPiece + '\'' +
            ", typePiece='" + typePiece + '\'' +
            ", adherent=" + adherent +
            ", sexe=" + sexe +
            ", typeBeneficiaire='" + typeBeneficiaire + '\'' +
            ", etatCarte='" + etatCarte + '\'' +
            ", idCotisation=" + idCotisation +
            ", dateDebut=" + dateDebut +
            ", dateFin=" + dateFin +
            '}';
    }
}
