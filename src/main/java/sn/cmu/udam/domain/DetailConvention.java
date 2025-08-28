package sn.cmu.udam.domain;

import java.io.Serializable;
import javax.persistence.*;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A DetailConvention.
 */
@Entity
@Table(name = "detail_convention")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class DetailConvention implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Convention convention;

    // jhipster-needle-entity-add-field - JHipster will add fields here
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public DetailConvention id(Long id) {
        this.id = id;
        return this;
    }

    public Convention getConvention() {
        return this.convention;
    }

    public DetailConvention convention(Convention convention) {
        this.setConvention(convention);
        return this;
    }

    public void setConvention(Convention convention) {
        this.convention = convention;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DetailConvention)) {
            return false;
        }
        return id != null && id.equals(((DetailConvention) o).id);
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "DetailConvention{" +
            "id=" + getId() +
            "}";
    }
}
