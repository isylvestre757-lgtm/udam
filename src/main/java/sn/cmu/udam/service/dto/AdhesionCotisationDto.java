package sn.cmu.udam.service.dto;

import java.time.LocalDate;

public class AdhesionCotisationDto {

    private Long idadhesion;
    private Long idCotisation;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private LocalDate dateDebutc;
    private LocalDate dateFinc;

    public AdhesionCotisationDto() {
    }

    public AdhesionCotisationDto(Long idadhesion, LocalDate dateDebutc, LocalDate dateFinc, Long idCotisation,
            LocalDate dateDebut, LocalDate dateFin) {
        this.idadhesion = idadhesion;
        this.idCotisation = idCotisation;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.dateDebutc = dateDebutc;
        this.dateFinc = dateFinc;
    }

    public Long getIdadhesion() {
        return this.idadhesion;
    }

    public void setIdadhesion(Long idadhesion) {
        this.idadhesion = idadhesion;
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

    public LocalDate getDateDebutc() {
        return this.dateDebutc;
    }

    public void setDateDebutc(LocalDate dateDebutc) {
        this.dateDebutc = dateDebutc;
    }

    public LocalDate getDateFinc() {
        return this.dateFinc;
    }

    public void setDateFinc(LocalDate dateFinc) {
        this.dateFinc = dateFinc;
    }

    @Override
    public String toString() {
        return "{" +
                " idadhesion='" + getIdadhesion() + "'" +
                ", idCotisation='" + getIdCotisation() + "'" +
                ", dateDebut='" + getDateDebut() + "'" +
                ", dateFin='" + getDateFin() + "'" +
                ", dateDebutc='" + getDateDebutc() + "'" +
                ", dateFinc='" + getDateFinc() + "'" +
                "}";
    }

}
