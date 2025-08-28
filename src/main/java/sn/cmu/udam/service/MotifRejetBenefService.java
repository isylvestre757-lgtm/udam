package sn.cmu.udam.service;

import sn.cmu.udam.domain.MotifRejetBenef;
import sn.cmu.udam.repository.MotifRejetBenefRepository;
import sn.cmu.udam.service.dto.MotifRejetBenefDTO;
import sn.cmu.udam.service.mapper.MotifRejetBenefMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

/**
 * Service Implementation for managing MotifRejetBenef.
 */
@Service
@Transactional
public class MotifRejetBenefService {

    private final Logger log = LoggerFactory.getLogger(MotifRejetBenefService.class);

    private final MotifRejetBenefRepository motifRejetBenefRepository;

    private final MotifRejetBenefMapper motifRejetBenefMapper;

    public MotifRejetBenefService(MotifRejetBenefRepository motifRejetBenefRepository, MotifRejetBenefMapper motifRejetBenefMapper) {
        this.motifRejetBenefRepository = motifRejetBenefRepository;
        this.motifRejetBenefMapper = motifRejetBenefMapper;
    }

    /**
     * Save a motifRejetBenef.
     *
     * @param motifRejetBenefDTO the entity to save
     * @return the persisted entity
     */
    public MotifRejetBenefDTO save(MotifRejetBenefDTO motifRejetBenefDTO) {
        log.debug("Request to save MotifRejetBenef : {}", motifRejetBenefDTO);
        MotifRejetBenef motifRejetBenef = motifRejetBenefMapper.toEntity(motifRejetBenefDTO);
        motifRejetBenef = motifRejetBenefRepository.save(motifRejetBenef);
        return motifRejetBenefMapper.toDto(motifRejetBenef);
    }

    /**
     * Get all the motifRejetBenefs.
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<MotifRejetBenefDTO> findAll(Pageable pageable) {
        log.debug("Request to get all MotifRejetBenefs");
        return motifRejetBenefRepository.findAll(pageable)
            .map(motifRejetBenefMapper::toDto);
    }


    /**
     * Get one motifRejetBenef by id.
     *
     * @param id the id of the entity
     * @return the entity
     */
    @Transactional(readOnly = true)
    public Optional<MotifRejetBenefDTO> findOne(Long id) {
        log.debug("Request to get MotifRejetBenef : {}", id);
        return motifRejetBenefRepository.findById(id)
            .map(motifRejetBenefMapper::toDto);
    }

    /**
     * Delete the motifRejetBenef by id.
     *
     * @param id the id of the entity
     */
    public void delete(Long id) {
        log.debug("Request to delete MotifRejetBenef : {}", id);        motifRejetBenefRepository.deleteById(id);
    }
}
