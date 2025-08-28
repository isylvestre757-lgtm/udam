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
import sn.cmu.udam.domain.Intervalle;
import sn.cmu.udam.repository.IntervalleRepository;
import sn.cmu.udam.service.dto.IntervalleDTO;
import sn.cmu.udam.service.mapper.IntervalleMapper;

/**
 * Service Implementation for managing {@link Intervalle}.
 */
@Service
@Transactional
public class IntervalleService {

    private final Logger log = LoggerFactory.getLogger(IntervalleService.class);

    private final IntervalleRepository intervalleRepository;

    private final IntervalleMapper intervalleMapper;

    public IntervalleService(IntervalleRepository intervalleRepository, IntervalleMapper intervalleMapper) {
        this.intervalleRepository = intervalleRepository;
        this.intervalleMapper = intervalleMapper;
    }

    /**
     * Save a intervalle.
     *
     * @param intervalleDTO the entity to save.
     * @return the persisted entity.
     */
    public IntervalleDTO save(IntervalleDTO intervalleDTO) {
        log.debug("Request to save Intervalle : {}", intervalleDTO);
        Intervalle intervalle = intervalleMapper.toEntity(intervalleDTO);
        intervalle = intervalleRepository.save(intervalle);
        return intervalleMapper.toDto(intervalle);
    }

    /**
     * Partially update a intervalle.
     *
     * @param intervalleDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<IntervalleDTO> partialUpdate(IntervalleDTO intervalleDTO) {
        log.debug("Request to partially update Intervalle : {}", intervalleDTO);

        return intervalleRepository
            .findById(intervalleDTO.getId())
            .map(
                existingIntervalle -> {
                    intervalleMapper.partialUpdate(existingIntervalle, intervalleDTO);
                    return existingIntervalle;
                }
            )
            .map(intervalleRepository::save)
            .map(intervalleMapper::toDto);
    }

    /**
     * Get all the intervalles.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<IntervalleDTO> findAll(Pageable pageable) {
        log.debug("Request to get all Intervalles");
        return intervalleRepository.findAll(pageable).map(intervalleMapper::toDto);
    }

    //////////////////by Ndickou////////////////
    /**
     * Get one journal by compteId.
     *
     * @param compteId the id of the entity
     * @return the entity
     */
    @Transactional(readOnly = true)
    public Page<IntervalleDTO> findAllbytc(Pageable pageable, Long structureId) {
        return intervalleRepository.findAllbytc(pageable, structureId).map(intervalleMapper::toDto);
    }

    /**
     * Get one journal by compteId.
     *
     * @param compteId the id of the entity
     * @return the entity
     */
    @Transactional(readOnly = true)
    public Page<IntervalleDTO> findListBytc(Pageable pageable, Long structureId, String typeCotisation) {
        return intervalleRepository.findListBytc(pageable, structureId, typeCotisation).map(intervalleMapper::toDto);
    }

    /**
     * Get one intervalle by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    /*  @Transactional(readOnly = true)
    public Optional<IntervalleDTO> findBynbmembre(Long structureId,Long nbmembre) {
        log.debug("Request to get Intervalle : {}", id);
        return intervalleRepository.findBynbmembre(structureId,nbmembre).map(intervalleMapper::toDto);
    }*/

    ////////////////////// fin by ndickou /////////////////

    /**
     * Get one intervalle by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<IntervalleDTO> findOne(Long id) {
        log.debug("Request to get Intervalle : {}", id);
        return intervalleRepository.findById(id).map(intervalleMapper::toDto);
    }

    /**
     * Delete the intervalle by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        log.debug("Request to delete Intervalle : {}", id);
        intervalleRepository.deleteById(id);
    }

    /**
     * Get all the intervalles.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<IntervalleDTO> findIntervalle(Long structureId, Pageable pageable) {
        log.debug("Request to get all intervalles");
        return intervalleRepository.findIntervalle(structureId, pageable).map(intervalleMapper::toDto);
    }

    /**
     * Get all the intervalles.
     *
     * @param structureId the structure
     * @param typeCotisationId
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<IntervalleDTO> findByTypeCotisation(Long structureId, Long typeCotisationId) {
        return intervalleRepository
            .findByTypeCotisation(structureId, typeCotisationId)
            .stream()
            .map(intervalleMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }
}
