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
import sn.cmu.udam.domain.PaquetSoin;
import sn.cmu.udam.repository.PaquetSoinRepository;
import sn.cmu.udam.service.dto.PaquetSoinDTO;
import sn.cmu.udam.service.dto.PaquetSoinTBDTO;
import sn.cmu.udam.service.mapper.PaquetSoinMapper;

/**
 * Service Implementation for managing {@link PaquetSoin}.
 */
@Service
@Transactional
public class PaquetSoinService {

    private final Logger log = LoggerFactory.getLogger(PaquetSoinService.class);

    private final PaquetSoinRepository paquetSoinRepository;

    private final PaquetSoinMapper paquetSoinMapper;

    public PaquetSoinService(PaquetSoinRepository paquetSoinRepository, PaquetSoinMapper paquetSoinMapper) {
        this.paquetSoinRepository = paquetSoinRepository;
        this.paquetSoinMapper = paquetSoinMapper;
    }

    /**
     * Save a paquetSoin.
     *
     * @param paquetSoinDTO the entity to save.
     * @return the persisted entity.
     */
    public PaquetSoinDTO save(PaquetSoinDTO paquetSoinDTO) {
        log.debug("Request to save PaquetSoin : {}", paquetSoinDTO);
        PaquetSoin paquetSoin = paquetSoinMapper.toEntity(paquetSoinDTO);
        paquetSoin = paquetSoinRepository.save(paquetSoin);
        return paquetSoinMapper.toDto(paquetSoin);
    }

    /**
     * Partially update a paquetSoin.
     *
     * @param paquetSoinDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<PaquetSoinDTO> partialUpdate(PaquetSoinDTO paquetSoinDTO) {
        log.debug("Request to partially update PaquetSoin : {}", paquetSoinDTO);

        return paquetSoinRepository
            .findById(paquetSoinDTO.getId())
            .map(
                existingPaquetSoin -> {
                    paquetSoinMapper.partialUpdate(existingPaquetSoin, paquetSoinDTO);
                    return existingPaquetSoin;
                }
            )
            .map(paquetSoinRepository::save)
            .map(paquetSoinMapper::toDto);
    }

    /**
     * Get all the paquetSoins.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<PaquetSoinDTO> findAll(Pageable pageable) {
        log.debug("Request to get all PaquetSoins");
        return paquetSoinRepository.findAll(pageable).map(paquetSoinMapper::toDto);
    }

    /**
     * Get one paquetSoin by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<PaquetSoinDTO> findOne(Long id) {
        log.debug("Request to get PaquetSoin : {}", id);
        return paquetSoinRepository.findById(id).map(paquetSoinMapper::toDto);
    }

    /**
     * Delete the paquetSoin by id.
     *
     * @param id the id of the entity.
     */

    public void delete(Long id) {
        log.debug("Request to delete PaquetSoin : {}", id);
        paquetSoinRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public Page<PaquetSoinDTO> findByMotCles(
        Long structureId,
        String motCles,
        Pageable pageable
    ) {
        log.debug("Request to get list PaquetSoins By motCles ");

        return paquetSoinRepository
            .findByMotCles(structureId, motCles, pageable)
            .map(paquetSoinMapper::toDto);
    }


    /**
     * Get one paquetSoins by structure and code.
     *
     * @param typeStructureId the id of the structure.
     * @param code the code of the paquetSoins.
     * @return the entity.
     */
   @Transactional(readOnly = true)
    public Optional<PaquetSoinDTO> findByCode(Long typeStructureId, String code) {
        log.debug("Request to get paquetSoins : {}-{}", typeStructureId, code);
        return paquetSoinRepository.findByCode(typeStructureId, code)
            .map(paquetSoinMapper::toDto);
    }

@Transactional(readOnly = true)
public List<PaquetSoinDTO> findListPaquetSoinByTypeStructure(Long structureId) {
    log.debug("Request to get paquetSoins : {}", structureId);
    return paquetSoinRepository.findListPaquetSoinByTypeStructure(structureId).stream()
        .map(paquetSoinMapper::toDto)
        .collect(Collectors.toCollection(LinkedList::new));
}
    /**
     * Get one paquetSoin by structure and libelle.
     *
     * @param typeStructureId the id of the structure.
     * @param libelle the libelle of the paquetSoin.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<PaquetSoinDTO> findByLibelle(Long typeStructureId, String libelle) {
        log.debug("Request to get paquetSoins : {}-{}", typeStructureId, libelle);
        return paquetSoinRepository.findByLibelle(typeStructureId, libelle)
            .map(paquetSoinMapper::toDto);
    }

    /**
     * Get one paquetSoin by structure and code.
     *
     * @param typeStructureId the id of the structure.
     * @param paquetSoinId the id of the paquetSoin.
     * @param code the code of the paquetSoin.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<PaquetSoinDTO> findByCodeBeforeUpdate(Long typeStructureId, Long paquetSoinId,  String code) {
        log.debug("Request to get paquetSoins Before Update : {}-{}-{}", typeStructureId, paquetSoinId, code);
        return paquetSoinRepository.findByCodeBeforeUpdate(typeStructureId, paquetSoinId, code)
            .map(paquetSoinMapper::toDto);
    }

    /**
     * Get one paquetSoin by structure and libelle.
     *
     * @param typeStructureId the id of the structure.
     * @param paquetSoinId the id of the paquetSoin.
     * @param libelle the libelle of the paquetSoin.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<PaquetSoinDTO> findByLibelleBeforeUpdate(Long typeStructureId, Long paquetSoinId, String libelle) {
        log.debug("Request to get paquetSoins Before Update : {}-{}-{}", typeStructureId, paquetSoinId, libelle);
        return paquetSoinRepository.findByLibelleBeforeUpdate(typeStructureId, paquetSoinId, libelle)
            .map(paquetSoinMapper::toDto);
    }


    /**
     * Get  get PaquetSoin  by PaquetSoinIds.
     *
     * @param PaquetSoinIds the ids of the ServiceOffert
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<PaquetSoinDTO> getPaquetSoinByIds(List<Long> PaquetSoinIds) {
        log.debug("Request to get PaquetSoin  by PaquetSoinIds : {}", PaquetSoinIds);
        return paquetSoinRepository.getPaquetSoinByIds(PaquetSoinIds).stream()
            .map(paquetSoinMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }



    /**
     * Get  get paquetSoin  by paquetSoinIds.
     *
     * @param paquetSoinIds the ids of the paquetSoin
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<PaquetSoinDTO> getPaquetSoinsByIds(List<Long> paquetSoinIds) {
        log.debug("Request to get PaquetSoin  by paquetSoinIds : {}", paquetSoinIds);
        return paquetSoinRepository.getPaquetSoinByIds(paquetSoinIds).stream()
            .map(paquetSoinMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }



    /**
     * Get all the paquetSoin.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<PaquetSoinDTO> findPaquetSoinByTypeStructure(Long typeStructureId, Pageable pageable) {
        log.debug("Request to get all paquetSoin");
        return paquetSoinRepository.findPaquetSoinByTypeStructure(typeStructureId,pageable).map(paquetSoinMapper::toDto);

    }

      /**
     * Get all the paquetSoin.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<PaquetSoinDTO> findPaquetSoinByStructure(Long structureId, Pageable pageable) {
        log.debug("Request to get all paquetSoin");
        return paquetSoinRepository.findPaquetSoinByStructure(structureId,pageable).map(paquetSoinMapper::toDto);

    }

    
      /**
     * Get all the paquetSoin.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<PaquetSoinTBDTO> findPaquetSoinByStructureTB(Long structureId, Pageable pageable) {
        log.debug("Request to get all paquetSoin");
        return paquetSoinRepository.findPaquetSoinByStructureTB(structureId,pageable);
    }


}
