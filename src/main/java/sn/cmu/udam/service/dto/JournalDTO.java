package sn.cmu.udam.service.dto;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the Journal entity.
 */
public class JournalDTO implements Serializable {

    private Long id;

    private String intitule;

    private CompteDTO compte;

    private TypeJournalDTO typeJournal;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getIntitule() {
        return intitule;
    }

    public void setIntitule(String intitule) {
        this.intitule = intitule;
    }





    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        JournalDTO journalDTO = (JournalDTO) o;
        if (journalDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), journalDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "JournalDTO{" +
            "id=" + getId() +
            ", intitule='" + getIntitule() + "'" +
            ", compte=" + getCompte() +
            ", typeJournal=" + getTypeJournal() +
            "}";
    }

    public TypeJournalDTO getTypeJournal() {
        return typeJournal;
    }

    public void setTypeJournal(TypeJournalDTO typeJournal) {
        this.typeJournal = typeJournal;
    }

    public CompteDTO getCompte() {
        return compte;
    }

    public void setCompte(CompteDTO compte) {
        this.compte = compte;
    }
}
