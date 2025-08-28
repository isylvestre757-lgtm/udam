package sn.cmu.udam.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;
import sn.cmu.udam.domain.Forfait;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.query.Param;
import sn.cmu.udam.domain.Forfait;

import java.util.List;
import java.util.Optional;

/**
 * Spring Data SQL repository for the Forfait entity.
 */
@SuppressWarnings("unused")
@Repository
public interface ForfaitRepository extends JpaRepository<Forfait, Long> {
    @Query("SELECT f FROM Forfait f WHERE f.etat=1")
    Page<Forfait> findForfaitsActif(Pageable pageable);

    @Query("SELECT f FROM Forfait f WHERE f.etat=1 and f.structureId =?1 ")
    Page<Forfait> findForfaitsActifs(Long structureId, Pageable pageable);

    @Query("SELECT f FROM Forfait f WHERE f.etat=1 and f.structureId =?1 ")
    Page<Forfait> findForfaitByStructure(Long structureId, Pageable pageable);

    @Query("SELECT forfait FROM Forfait forfait WHERE forfait.etat = 1  and forfait.typeStructureId = ?1 and forfait.code= ?2")
    public Optional<Forfait> findByCode(Long typeStructureId, String code);

    @Query("SELECT forfait FROM Forfait forfait WHERE forfait.etat = 1  and forfait.typeStructureId = ?1 and forfait.libelle= ?2")
    public Optional<Forfait> findByLibelle(Long typeStructureId, String libelle);

    @Query("SELECT forfait FROM Forfait forfait WHERE forfait.id IN ?1 ")
    public List<Forfait> getForfaitByIds(List<Long> forfaitIds);

    @Query("SELECT forfait FROM Forfait forfait WHERE forfait.etat = true  and forfait.typeStructureId = ?1 and forfait.id <> ?2 and forfait.code= ?3")
    public Optional<Forfait> findByCodeBeforeUpdate(Long typeStructureId, Long forfaitId, String code);

    @Query("SELECT forfait FROM Forfait forfait WHERE forfait.libelle like ?1 ")
    public List<Forfait> getForfaitsByLibelle(String libelle);

}
