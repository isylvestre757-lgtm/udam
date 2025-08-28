package sn.cmu.udam.repository;

import sn.cmu.udam.domain.Parrainage;
import sn.cmu.udam.domain.enumeration.EtatParrainage;

import java.time.Instant;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


/**
 * Spring Data  repository for the Parrainage entity.
 */
@SuppressWarnings("unused")
@Repository
public interface ParrainageRepository extends JpaRepository<Parrainage, Long> {


	@Query(value= "SELECT p FROM Parrainage p WHERE p.etatParrainage=:etatParrainage AND ( p.parrain.nom LIKE %:nomPrenomParrain% OR p.parrain.prenom LIKE %:nomPrenomParrain% ) AND p.dateParrainage BETWEEN :fromDate AND :toDate ")
    Page<Parrainage> findAllByParams(@Param("etatParrainage") EtatParrainage etatParrainage ,@Param("nomPrenomParrain") String nomPrenomParrain, @Param("fromDate") Instant fromDate, @Param("toDate") Instant toDate ,Pageable pageable);

    @Query(value= "SELECT p FROM Parrainage p WHERE p.etatParrainage=:etatParrainage AND p.codeMutuelle =:codeMutuelle AND ( p.parrain.nom LIKE %:nomPrenomParrain% OR p.parrain.prenom LIKE %:nomPrenomParrain% ) AND p.dateParrainage BETWEEN :fromDate AND :toDate ")
    Page<Parrainage> findAllByParamsByStructure(@Param("etatParrainage") EtatParrainage etatParrainage ,@Param("nomPrenomParrain") String nomPrenomParrain, @Param("fromDate") Instant fromDate, @Param("toDate") Instant toDate ,@Param("codeMutuelle") String codeMutuelle, Pageable pageable);

	@Query(value= "SELECT p FROM Parrainage p WHERE p.etatParrainage=:etatParrainage")
    Page<Parrainage> findAllByEtat(@Param("etatParrainage") EtatParrainage etatParrainage,Pageable pageable);

    @Query(value= "SELECT p FROM Parrainage p WHERE p.etatParrainage=:etatParrainage AND p.codeMutuelle =:codeMutuelle")
    Page<Parrainage> findAllByEtatByCodeStructure(@Param("etatParrainage") EtatParrainage etatParrainage,@Param("codeMutuelle") String codeMutuelle,Pageable pageable);


}
