package sn.cmu.udam.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.cmu.udam.domain.ForfaitMedicament;
import sn.cmu.udam.repository.ForfaitMedicamentRepository;
import sn.cmu.udam.service.dto.ForfaitMedicamentDTO;
import sn.cmu.udam.service.mapper.ForfaitMedicamentMapper;


import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service Implementation for managing ForfaitMedicament.
 */
@Service
@Transactional
public class ForfaitMedicamentService {

    private final Logger log = LoggerFactory.getLogger(ForfaitMedicamentService.class);

    private final ForfaitMedicamentRepository forfaitMedicamentRepository;

    private final ForfaitMedicamentMapper forfaitMedicamentMapper;

    public ForfaitMedicamentService(ForfaitMedicamentRepository forfaitMedicamentRepository, ForfaitMedicamentMapper forfaitMedicamentMapper) {
        this.forfaitMedicamentRepository = forfaitMedicamentRepository;
        this.forfaitMedicamentMapper = forfaitMedicamentMapper;
    }

    /**
     * Save a forfaitMedicament.
     *
     * @param forfaitMedicamentDTO the entity to save
     * @return the persisted entity
     */
    public ForfaitMedicamentDTO save(ForfaitMedicamentDTO forfaitMedicamentDTO) {
        log.debug("Request to save ForfaitMedicament : {}", forfaitMedicamentDTO);
        ForfaitMedicament forfaitMedicament = forfaitMedicamentMapper.toEntity(forfaitMedicamentDTO);
        forfaitMedicament = forfaitMedicamentRepository.save(forfaitMedicament);
        return forfaitMedicamentMapper.toDto(forfaitMedicament);
    }

    /**
     * Get all the forfaitMedicaments.
     *
      * @param forfaitMedicamentDTO the entity to save
     * @return the persisted entity
     */
    public Optional<ForfaitMedicamentDTO> partialUpdate(ForfaitMedicamentDTO forfaitMedicamentDTO) {
        log.debug("Request to partially update ForfaitMedicament : {}", forfaitMedicamentDTO);

        return forfaitMedicamentRepository
            .findById(forfaitMedicamentDTO.getId())
            .map(
                existingForfaitMedicament -> {
                    forfaitMedicamentMapper.partialUpdate(existingForfaitMedicament, forfaitMedicamentDTO);
                    return existingForfaitMedicament;
                }
            )
            .map(forfaitMedicamentRepository::save)
            .map(forfaitMedicamentMapper::toDto);
    }

    /**
     * Get all the forfaitMedicaments.
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<ForfaitMedicamentDTO> findAll(Pageable pageable) {
        log.debug("Request to get all ForfaitMedicaments");
        return forfaitMedicamentRepository.findAll(pageable)
            .map(forfaitMedicamentMapper::toDto);
    }

    /**
     * Get one forfaitMedicament by id.
     *
     * @param id the id of the entity
     * @return the entity
     */
    @Transactional(readOnly = true)
    public Optional<ForfaitMedicamentDTO> findOne(Long id) {
        log.debug("Request to get ForfaitMedicament : {}", id);
        return forfaitMedicamentRepository.findById(id)
            .map(forfaitMedicamentMapper::toDto);
    }

    /**
     * Delete the forfaitMedicament by id.
     *
     * @param id the id of the entity
     */
    public void delete(Long id) {
        log.debug("Request to delete ForfaitMedicament : {}", id);
        forfaitMedicamentRepository.deleteById(id);
    }


     /**
     * Get all the Medicament by Forfait.
     *
     * @param forfaitId the id of the Forfait
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<ForfaitMedicamentDTO> getMedicamentByForfaitDetails(Long forfaitId, Pageable pageable) {
        log.debug("Request to get Page of Medicament by Forfait : {}", forfaitId);
        return forfaitMedicamentRepository
            .getMedicamentByForfaitDetails(forfaitId, pageable).map(forfaitMedicamentMapper::toDto);
    }


    /**
     * Get all the Medicament by Forfait.
     *
     * @param id the id of the Forfait
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<ForfaitMedicamentDTO> getForfaitMedicamentByid(Long id) {
        log.debug("Request to get List of Medicament by id : {}", id);
        return forfaitMedicamentRepository
            .getForfaitMedicamentById(id)
            .stream()
            .map(forfaitMedicamentMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     * Get  get forfaitMedicament  by forfaitMedicamentIds.
     *
     * @param forfaitMedicamentIds the ids of the forfait
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<ForfaitMedicamentDTO> getForfaitMedicamentByIds(List<Long> forfaitMedicamentIds) {
        log.debug("Request to get Forfait  by forfaitIds : {}", forfaitMedicamentIds);
        return forfaitMedicamentRepository.getForfaitMedicamentByIds(forfaitMedicamentIds).stream()
            .map(forfaitMedicamentMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }


     /**
     * Get all the Medicament by Forfait.
     *
     * @param forfaitId the id of the Forfait
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<ForfaitMedicamentDTO> getMedicamentByForfait(Long forfaitId) {
        log.debug("Request to get List of Medicament by Forfait : {}", forfaitId);
        return forfaitMedicamentRepository
            .getMedicamentByForfait(forfaitId)
            .stream()
            .map(forfaitMedicamentMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

}
