package sn.cmu.udam.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import sn.cmu.udam.domain.Forfait;
import sn.cmu.udam.domain.ForfaitPrestation;

/**
 * Spring Data SQL repository for the ForfaitPrestation entity.
 */
@SuppressWarnings("unused")
@Repository
public interface ForfaitPrestationRepository extends JpaRepository<ForfaitPrestation, Long> {
    @Query("SELECT fp FROM ForfaitPrestation fp WHERE fp.forfait.id= ?1 and fp.etat = 1")
    public List<ForfaitPrestation> getPrestationByForfait(Long forfaitId);

    @Query("SELECT fp FROM ForfaitPrestation fp WHERE fp.id= ?1 and fp.etat = 1")
    public List<ForfaitPrestation> getForfaitPrestationById(Long id);


    @Query("SELECT fp FROM ForfaitPrestation fp WHERE fp.forfait.id= ?1")
    public List<ForfaitPrestation> getPrestationsupByForfait(Long forfaitId);

    @Query("SELECT fp FROM ForfaitPrestation fp WHERE fp.forfait.id= ?1 and fp.etat = 1")
    public Page<ForfaitPrestation> getPrestationByForfaitDetails(Long forfaitId, Pageable pageable);

    @Query("SELECT fp FROM ForfaitPrestation fp WHERE fp.forfait.typeStructureId= ?1 and fp.etat = 1")
    public Page<ForfaitPrestation> getPrestationByTypeStructure(Long typeStructureId, Pageable pageable);

    @Query("SELECT fp FROM ForfaitPrestation fp WHERE fp.id IN ?1 ")
    public List<ForfaitPrestation> getForfaitPrestationByIds(List<Long> forfaitPrestationIds);







   /* @Query(
        "SELECT DISTINCT fp FROM ForfaitPrestation fp JOIN PrestationConvention soc ON (soc.forfaitPrestationId.id = fp.id) JOIN Convention c ON (c.id = soc.convention.id) WHERE c.structurePrestataireId= ?1 and c.structureId = ?2"
    )
    public List<ForfaitPrestation> getServiceIDForfait(Long prestataireID, Long structureID);*/
}
