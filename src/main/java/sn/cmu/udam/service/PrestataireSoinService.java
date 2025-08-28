package sn.cmu.udam.service;

import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.cmu.udam.domain.PrestataireSoin;
import sn.cmu.udam.repository.PrestataireSoinRepository;
import sn.cmu.udam.service.dto.PrestataireSoinDTO;
import sn.cmu.udam.service.mapper.PrestataireSoinMapper;

/**
 * Service Implementation for managing {@link PrestataireSoin}.
 */
@Service
@Transactional
public class PrestataireSoinService {

    private final Logger log = LoggerFactory.getLogger(PrestataireSoinService.class);

    private final PrestataireSoinRepository prestataireSoinRepository;

    private final PrestataireSoinMapper prestataireSoinMapper;

    public PrestataireSoinService(PrestataireSoinRepository prestataireSoinRepository, PrestataireSoinMapper prestataireSoinMapper) {
        this.prestataireSoinRepository = prestataireSoinRepository;
        this.prestataireSoinMapper = prestataireSoinMapper;
    }

    /**
     * Save a prestataireSoin.
     *
     * @param prestataireSoinDTO the entity to save.
     * @return the persisted entity.
     */
    public PrestataireSoinDTO save(PrestataireSoinDTO prestataireSoinDTO) {
        log.debug("Request to save PrestataireSoin : {}", prestataireSoinDTO);
        PrestataireSoin prestataireSoin = prestataireSoinMapper.toEntity(prestataireSoinDTO);
        prestataireSoin = prestataireSoinRepository.save(prestataireSoin);
        return prestataireSoinMapper.toDto(prestataireSoin);
    }

    /**
     * Partially update a prestataireSoin.
     *
     * @param prestataireSoinDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<PrestataireSoinDTO> partialUpdate(PrestataireSoinDTO prestataireSoinDTO) {
        log.debug("Request to partially update PrestataireSoin : {}", prestataireSoinDTO);

        return prestataireSoinRepository
            .findById(prestataireSoinDTO.getId())
            .map(
                existingPrestataireSoin -> {
                    prestataireSoinMapper.partialUpdate(existingPrestataireSoin, prestataireSoinDTO);
                    return existingPrestataireSoin;
                }
            )
            .map(prestataireSoinRepository::save)
            .map(prestataireSoinMapper::toDto);
    }

    /**
     * Get all the prestataireSoins.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<PrestataireSoinDTO> findAll(Pageable pageable) {
        log.debug("Request to get all PrestataireSoins");
        return prestataireSoinRepository.findAll(pageable).map(prestataireSoinMapper::toDto);
    }

    /**
     * Get one prestataireSoin by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<PrestataireSoinDTO> findOne(Long id) {
        log.debug("Request to get PrestataireSoin : {}", id);
        return prestataireSoinRepository.findById(id).map(prestataireSoinMapper::toDto);
    }

    /**
     * Delete the prestataireSoin by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        log.debug("Request to delete PrestataireSoin : {}", id);
        prestataireSoinRepository.deleteById(id);
    }
}
