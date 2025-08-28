package sn.cmu.udam.service;

import sn.cmu.udam.domain.Parrain;
import sn.cmu.udam.repository.ParrainRepository;
import sn.cmu.udam.service.dto.ParrainDTO;
import sn.cmu.udam.service.mapper.ParrainMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

/**
 * Service Implementation for managing Parrain.
 */
@Service
@Transactional
public class ParrainService {

    private final Logger log = LoggerFactory.getLogger(ParrainService.class);

    private final ParrainRepository parrainRepository;

    private final ParrainMapper parrainMapper;

    public ParrainService(ParrainRepository parrainRepository, ParrainMapper parrainMapper) {
        this.parrainRepository = parrainRepository;
        this.parrainMapper = parrainMapper;
    }

    /**
     * Save a parrain.
     *
     * @param parrainDTO the entity to save
     * @return the persisted entity
     */
    public ParrainDTO save(ParrainDTO parrainDTO) {
        log.debug("Request to save Parrain : {}", parrainDTO);
        Parrain parrain = parrainMapper.toEntity(parrainDTO);
        parrain = parrainRepository.save(parrain);
        return parrainMapper.toDto(parrain);
    }

    /**
     * Get all the parrains.
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<ParrainDTO> findAll(Pageable pageable) {
        log.debug("Request to get all Parrains");
        return parrainRepository.findAll(pageable)
            .map(parrainMapper::toDto);
    }


    /**
     * Get one parrain by id.
     *
     * @param id the id of the entity
     * @return the entity
     */
    @Transactional(readOnly = true)
    public Optional<ParrainDTO> findOne(Long id) {
        log.debug("Request to get Parrain : {}", id);
        return parrainRepository.findById(id)
            .map(parrainMapper::toDto);
    }

    /**
     * Delete the parrain by id.
     *
     * @param id the id of the entity
     */
    public void delete(Long id) {
        log.debug("Request to delete Parrain : {}", id);        parrainRepository.deleteById(id);
    }
}
