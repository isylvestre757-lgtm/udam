package sn.cmu.udam.repository;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;
import sn.cmu.udam.domain.Intervalle;

/**
 * Spring Data SQL repository for the Intervalle entity.
 */
@SuppressWarnings("unused")
@Repository
public interface IntervalleRepository extends JpaRepository<Intervalle, Long> {
    @Query("SELECT intervalle FROM Intervalle as intervalle WHERE  intervalle.structureId = ?1")
    public Page<Intervalle> findIntervalle(Long structureId, Pageable pageable);

    ///////////////by ndickou/////////////////////////
    @Query("SELECT i FROM Intervalle i WHERE i.structureId=?1 GROUP BY i.typeCotisation.id")
    public Page<Intervalle> findAllbytc(Pageable pageable, Long structureId);

    @Query("SELECT i FROM Intervalle i INNER JOIN i.typeCotisation tc ON tc.id=i.typeCotisation.id  WHERE i.structureId=?1 AND tc.code=?2 ")
    public Page<Intervalle> findListBytc(Pageable pageable, Long structureId, String typeCotisation);

    // @Query("SELECT i FROM Intervalle i WHERE i.structureId=?1 AND i.nbrMembreMax?2 ")
    // public Optional<Intervalle> findBynbmembre(Long structureId,Long nbmembre);

    /////////////////////// fin by ndickou//////////////////////////////

    ///////////////by ndickou/////////////////////////
    @Query("SELECT i FROM Intervalle i WHERE i.structureId=?1 and  i.typeCotisation.id =?2")
    public List<Intervalle> findByTypeCotisation(Long structureId, Long typeCotisationId);
}
