package sn.cmu.udam.domain;

import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.time.Instant;

@Entity
@Table(name = "prestation_exclue_convention")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class PrestationExclueConvention implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Column(name = "convention_id")
    private Long conventionId;
    @NotNull
    @Column(name = "paquet_id")
    private Long paquetId;

    @NotNull
    @Column(name = "prestation_id")
    private Long prestationId;

    @Column(name = "user_insert_id")
    private Long userInsertId;

    @Column(name = "user_update_id")
    private Long userUpdateId;

    @Column(name = "date_insert")
    private Instant dateInsert;

    @Column(name = "date_update")
    private Instant dateUpdate;



    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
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

    public PrestationExclueConvention() {
    }

    public PrestationExclueConvention(Long conventionId, Long piaquetId, Long prestationId, Long userInsertId, Long userUpdateId, Instant dateInsert, Instant dateUpdate) {

        this.conventionId = conventionId;
        this.paquetId = paquetId;
        this.prestationId = prestationId;
        this.userInsertId = userInsertId;
        this.userUpdateId = userUpdateId;
        this.dateInsert = dateInsert;
        this.dateUpdate = dateUpdate;
    }
}
