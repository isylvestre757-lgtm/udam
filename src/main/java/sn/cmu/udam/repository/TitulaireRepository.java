package sn.cmu.udam.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;
import sn.cmu.udam.domain.PaquetSoin;
import sn.cmu.udam.domain.Titulaire;

import java.util.List;
import java.util.Optional;

/**
 * Spring Data SQL repository for the Titulaire entity.
 */
@SuppressWarnings("unused")
@Repository
public interface TitulaireRepository extends JpaRepository<Titulaire, Long> {

    @Query(
        "SELECT distinct titulaire FROM Titulaire as titulaire WHERE  titulaire.nom like %?1%  and titulaire.prenom like %?2% and titulaire.telephone like %?3% order by titulaire.id DESC"
    )
    public List<Titulaire> findByMotCles(
        String nom,
        String prenom,
        String telephone
    );

    @Query("SELECT tit FROM Titulaire tit")
    public List<Titulaire> nbreTitulaire();


}
