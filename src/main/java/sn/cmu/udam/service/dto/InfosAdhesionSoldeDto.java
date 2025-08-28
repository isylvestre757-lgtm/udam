package sn.cmu.udam.service.dto;

import java.time.LocalDate;
import java.util.List;

import com.fasterxml.jackson.annotation.*;
import org.springframework.format.annotation.DateTimeFormat;

import sn.cmu.udam.domain.enumeration.Genre;
import sn.cmu.udam.domain.enumeration.TypePiece;

import java.io.Serializable;

/**
 * A DTO for the PersonnePhysique entity.
 */
public class InfosAdhesionSoldeDto implements Serializable {

    public InfosAdhesionSoldeDto() {

    }

    public InfosAdhesionSoldeDto(
        LocalDate dateAdhesion,
        Long idAssure,
        String prenom,
        String nom,
        LocalDate dateNaissance,
        String lieuNaissance,
        String adresse,
        String telephone,
        String piece,
        TypePiece typePiece,
        String immatriculation,
        String codeAssure,
        String email,
        Genre genre,
        Long typeBeneficiaireId,
        String typeBeneficiaire,
        Long typeStructureId,
        LocalDate dateDebutCotisation,
        LocalDate dateFinCotisation,
        Long structureAffiliationId
    ){
        this.dateAdhesion = dateAdhesion;
        this.idAssure = idAssure;
        this.prenom = prenom;
        this.nom = nom;
        this.dateNaissance = dateNaissance;
        this.lieuNaissance = lieuNaissance;
        this.adresse = adresse;
        this.telephone = telephone;
        this.piece = piece;
        this.typePiece = typePiece;
        this.immatriculation = immatriculation;
        this.codeAssure = codeAssure;
        this.email = email;
        this.genre = genre;
        this.typeBeneficiaireId = typeBeneficiaireId;
        this.typeBeneficiaire = typeBeneficiaire;
        this.typeStructureId = typeStructureId;
        this.dateDebutCotisation = dateDebutCotisation;
        this.dateFinCotisation = dateFinCotisation;
        this.structureAffiliationId = structureAffiliationId;
    }


    private LocalDate dateAdhesion;

    private Long idAssure;

    private String codeAssure;

    private String prenom;

    private String nom;

    /* @DateTimeFormat(iso = DateTimeFormat.ISO.TIME)
    @JsonFormat(pattern = "YYYY-MM-dd HH:mm") */
    private LocalDate dateNaissance;

    private String lieuNaissance;

    private String adresse;

    private String telephone;

    private String piece;

    private TypePiece typePiece;

    private String immatriculation;

    private String email;

    private Genre genre;

    private Long typeBeneficiaireId;

    private String typeBeneficiaire;

    private Long typeStructureId;

    private String regime;

    @DateTimeFormat(iso = DateTimeFormat.ISO.TIME)
    @JsonFormat(pattern = "YYYY-MM-dd HH:mm")
    private LocalDate dateDebutCotisation;

    @DateTimeFormat(iso = DateTimeFormat.ISO.TIME)
    @JsonFormat(pattern = "YYYY-MM-dd HH:mm")
    private LocalDate dateFinCotisation;

    private Long structureAffiliationId;

    private String structureAffiliation;

    List<UniteprestationPrestationDTO> sops;

    //List<ServicesByTypeBeneficiaireDto>  pstbsDTO;

    String modeIdentification;
    Long idEnrollement;

    public Long getIdAssure() {
        return idAssure;
    }

    public void setIdAssure(Long idAssure) {
        this.idAssure = idAssure;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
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

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getPiece() {
        return piece;
    }

    public void setPiece(String piece) {
        this.piece = piece;
    }

    public TypePiece getTypePiece() {
        return typePiece;
    }

    public void setTypePiece(TypePiece typePiece) {
        this.typePiece = typePiece;
    }

    public String getImmatriculation() {
        return immatriculation;
    }

    public void setImmatriculation(String immatriculation) {
        this.immatriculation = immatriculation;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Genre getGenre() {
        return genre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    public Long getTypeBeneficiaireId() {
        return typeBeneficiaireId;
    }

    public void setTypeBeneficiaireId(Long typeBeneficiaireId) {
        this.typeBeneficiaireId = typeBeneficiaireId;
    }

    public String getTypeBeneficiaire() {
        return typeBeneficiaire;
    }

    public void setTypeBeneficiaire(String typeBeneficiaire) {
        this.typeBeneficiaire = typeBeneficiaire;
    }

    public LocalDate getDateFinCotisation() {
        return dateFinCotisation;
    }

    public void setDateFinCotisation(LocalDate dateFinCotisation) {
        this.dateFinCotisation = dateFinCotisation;
    }

    public Long getStructureAffiliationId() {
        return structureAffiliationId;
    }

    public void setStructureAffiliationId(Long structureAffiliationId) {
        this.structureAffiliationId = structureAffiliationId;
    }

    public String getStructureAffiliation() {
        return structureAffiliation;
    }

    public void setStructureAffiliation(String structureAffiliation) {
        this.structureAffiliation = structureAffiliation;
    }

    public List<UniteprestationPrestationDTO> getSops() {
        return sops;
    }

    public void setSops(List<UniteprestationPrestationDTO> sops) {
        this.sops = sops;
    }

   /*  public List<ServicesByTypeBeneficiaireDto> getPstbsDTO() {
        return pstbsDTO;
    }

    public void setPstbsDTO(List<ServicesByTypeBeneficiaireDto> pstbsDTO) {
        this.pstbsDTO = pstbsDTO;
    } */

    public String getModeIdentification() {
        return modeIdentification;
    }

    public void setModeIdentification(String modeIdentification) {
        this.modeIdentification = modeIdentification;
    }

    public Long getIdEnrollement() {
        return idEnrollement;
    }

    public void setIdEnrollement(Long idEnrollement) {
        this.idEnrollement = idEnrollement;
    }

    public String getCodeAssure() {
        return codeAssure;
    }

    public void setCodeAssure(String codeAssure) {
        this.codeAssure = codeAssure;
    }

    public String getRegime() {
        return regime;
    }

    public void setRegime(String regime) {
        this.regime = regime;
    }

    public LocalDate getDateDebutCotisation() {
        return dateDebutCotisation;
    }

    public void setDateDebutCotisation(LocalDate dateDebutCotisation) {
        this.dateDebutCotisation = dateDebutCotisation;
    }

    public Long getTypeStructureId() {
        return typeStructureId;
    }

    public void setTypeStructureId(Long typeStructureId) {
        this.typeStructureId = typeStructureId;
    }

    public LocalDate getDateAdhesion() {
        return dateAdhesion;
    }

    public void setDateAdhesion(LocalDate dateAdhesion) {
        this.dateAdhesion = dateAdhesion;
    }













}
