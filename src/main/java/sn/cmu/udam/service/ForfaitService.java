package sn.cmu.udam.service;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.cmu.udam.domain.Forfait;
import sn.cmu.udam.repository.ForfaitRepository;
import sn.cmu.udam.service.dto.ForfaitDTO;
import sn.cmu.udam.service.mapper.ForfaitMapper;

/**
 * Service Implementation for managing {@link Forfait}.
 */
@Service
@Transactional
public class ForfaitService {

    private final Logger log = LoggerFactory.getLogger(ForfaitService.class);

    private final ForfaitRepository forfaitRepository;

    private final ForfaitMapper forfaitMapper;

    public ForfaitService(ForfaitRepository forfaitRepository, ForfaitMapper forfaitMapper) {
        this.forfaitRepository = forfaitRepository;
        this.forfaitMapper = forfaitMapper;
    }

    /**
     * Save a forfait.
     *
     * @param forfaitDTO the entity to save.
     * @return the persisted entity.
     */
    public ForfaitDTO save(ForfaitDTO forfaitDTO) {
        log.debug("Request to save Forfait : {}", forfaitDTO);
        Forfait forfait = forfaitMapper.toEntity(forfaitDTO);
        forfait = forfaitRepository.save(forfait);
        return forfaitMapper.toDto(forfait);
    }

    /**
     * Partially update a forfait.
     *
     * @param forfaitDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<ForfaitDTO> partialUpdate(ForfaitDTO forfaitDTO) {
        log.debug("Request to partially update Forfait : {}", forfaitDTO);

        return forfaitRepository
            .findById(forfaitDTO.getId())
            .map(
                existingForfait -> {
                    forfaitMapper.partialUpdate(existingForfait, forfaitDTO);
                    return existingForfait;
                }
            )
            .map(forfaitRepository::save)
            .map(forfaitMapper::toDto);
    }

    // /**
    //  * Get all the forfait.
    //  *
    //  * @param pageable the pagination information.
    //  * @return the list of entities.
    //  */
    // @Transactional(readOnly = true)
    // public Page<ForfaitDTO> findAll(Pageable pageable) {
    //     log.debug("Request to get all Forfait");
    //     return forfaitRepository.findAll(pageable).map(forfaitMapper::toDto);
    // }

     /**
     * Get all the forfait.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<ForfaitDTO> findAll(Pageable pageable) {
        log.debug("Request to get all Forfait");
        return forfaitRepository.findForfaitsActif(pageable).map(forfaitMapper::toDto);
    }

    /**
     * Get all the forfait.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<ForfaitDTO> findAlls(Long structureId, Pageable pageable) {
        log.debug("Request to get all Forfait");
        return forfaitRepository.findForfaitsActifs(structureId,pageable).map(forfaitMapper::toDto);

    }

    /**
     * Get all the forfait.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<ForfaitDTO> findForfaitByStructure(Long structureId, Pageable pageable) {
        log.debug("Request to get all Forfait");
        return forfaitRepository.findForfaitByStructure(structureId,pageable).map(forfaitMapper::toDto);

    }




    /**
     * Get one forfait by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<ForfaitDTO> findOne(Long id) {
        log.debug("Request to get Forfait : {}", id);
        return forfaitRepository.findById(id).map(forfaitMapper::toDto);
    }

    /**
     * Delete the forfait by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        log.debug("Request to delete Forfait : {}", id);
        forfaitRepository.deleteById(id);
    }


    /**
     * Get one forfaits by structure and code.
     *
     * @param typeStructureId the id of the structure.
     * @param code the code of the forfaits.
     * @return the entity.
     */
   @Transactional(readOnly = true)
   public Optional<ForfaitDTO> findByCode(Long typeStructureId, String code) {
       log.debug("Request to get forfaits : {}-{}", typeStructureId, code);
       return forfaitRepository.findByCode(typeStructureId, code)
           .map(forfaitMapper::toDto);
   }

   /**
     * Get one forfaits by structure and Libelle.
     *
     * @param typeStructureId the id of the structure.
     * @param libelle the libelle of the forfaits.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<ForfaitDTO> findByLibelle(Long typeStructureId, String libelle) {
        log.debug("Request to get forfaits : {}-{}", typeStructureId, libelle);
        return forfaitRepository.findByLibelle(typeStructureId, libelle)
            .map(forfaitMapper::toDto);
    }


     /* Get  get forfait  by forfaitIds.
     *
     * @param forfaitIds the ids of the forfait
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<ForfaitDTO> getForfaitsByIds(List<Long> forfaitIds) {
        log.debug("Request to get forfait  by forfaitIds : {}", forfaitIds);
        return forfaitRepository.getForfaitByIds(forfaitIds).stream()
            .map(forfaitMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     * Get one forfait by structure and code.
     *
     * @param typeStructureId the id of the structure.
     * @param forfaitId the id of the forfait.
     * @param code the code of the forfait.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<ForfaitDTO> findByCodeBeforeUpdate(Long typeStructureId, Long forfaitId,  String code) {
        log.debug("Request to get forfaits Before Update : {}-{}-{}", typeStructureId, forfaitId, code);
        return forfaitRepository.findByCodeBeforeUpdate(typeStructureId, forfaitId, code)
            .map(forfaitMapper::toDto);
    }

     /**
     * Get all forfait by libelle.
     *
     * @param libelle  the libelle of the forfait
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<ForfaitDTO> getForfaitsByLibelle(String libelle) {
        log.debug("Request to get List of Forfaits by Libelle");
        return forfaitRepository.getForfaitsByLibelle(libelle+"%").stream()
            .map(forfaitMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }


    // /**
    //  * Get all forfait by libelle.
    //  *
    //  * @param libelle  the libelle of the forfait
    //  * @return the list of entities
    //  */
    // @Transactional(readOnly = true)
    // public List<ForfaitDTO> getForfaitConventionne(Long conventionId) {
    //     log.debug("Request to get List of Forfaits by Convention");
    //     return forfaitRepository.getForfaitConventionne(conventionId).stream()
    //         .map(forfaitMapper::toDto)
    //         .collect(Collectors.toCollection(LinkedList::new));
    // }

    

}
