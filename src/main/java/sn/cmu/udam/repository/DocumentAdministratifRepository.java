package sn.cmu.udam.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import sn.cmu.udam.domain.DocumentAdministratif;

/**
 * Spring Data SQL repository for the DocumentAdministratif entity.
 */
@SuppressWarnings("unused")
@Repository
public interface DocumentAdministratifRepository extends JpaRepository<DocumentAdministratif, Long> {

    @Query("SELECT documentAdministratif FROM DocumentAdministratif documentAdministratif  where documentAdministratif.proprietaireId= ?1  and documentAdministratif.typeEntite= ?2 and etatDocument = true ")
    public Page<DocumentAdministratif> findByProprietaireId(Long proprietaireId, String typeEntite, Pageable pageable);
}
