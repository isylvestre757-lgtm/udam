package sn.cmu.udam.service.dto;

import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.time.Instant;

public class PrestationExclueConventionDTO implements Serializable {


    private Long id;

    @NotNull

    private Long conventionId;
    @NotNull

    private Long paquetId;

    @NotNull

    private Long prestationId;


    private Long userInsertId;


    private Long userUpdateId;


    private Instant dateInsert;


    private Instant dateUpdate;



    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getConventionId() {
        return conventionId;
    }

    public void setConventionId(Long conventionId) {
        this.conventionId = conventionId;
    }

    public Long getPaquetId() {
        return paquetId;
    }

    public void setPaquetId(Long paquetId) {
        this.paquetId = paquetId;
    }

    public Long getPrestationId() {
        return prestationId;
    }

    public void setPrestationId(Long prestationId) {
        this.prestationId = prestationId;
    }

    public Long getUserInsertId() {
        return userInsertId;
    }

    public void setUserInsertId(Long userInsertId) {
        this.userInsertId = userInsertId;
    }

    public Long getUserUpdateId() {
        return userUpdateId;
    }

    public void setUserUpdateId(Long userUpdateId) {
        this.userUpdateId = userUpdateId;
    }

    public Instant getDateInsert() {
        return dateInsert;
    }

    public void setDateInsert(Instant dateInsert) {
        this.dateInsert = dateInsert;
    }

    public Instant getDateUpdate() {
        return dateUpdate;
    }

    public void setDateUpdate(Instant dateUpdate) {
        this.dateUpdate = dateUpdate;
    }




}
