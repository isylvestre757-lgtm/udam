package sn.cmu.udam.service;

import sn.cmu.udam.domain.BeneficiaireRejet;
import sn.cmu.udam.repository.BeneficiaireRejetRepository;
import sn.cmu.udam.service.dto.BeneficiaireRejetDTO;
import sn.cmu.udam.service.mapper.BeneficiaireRejetMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

/**
 * Service Implementation for managing BeneficiaireRejet.
 */
@Service
@Transactional
public class BeneficiaireRejetService {

    private final Logger log = LoggerFactory.getLogger(BeneficiaireRejetService.class);

    private final BeneficiaireRejetRepository beneficiaireRejetRepository;

    private final BeneficiaireRejetMapper beneficiaireRejetMapper;

    public BeneficiaireRejetService(BeneficiaireRejetRepository beneficiaireRejetRepository, BeneficiaireRejetMapper beneficiaireRejetMapper) {
        this.beneficiaireRejetRepository = beneficiaireRejetRepository;
        this.beneficiaireRejetMapper = beneficiaireRejetMapper;
    }

    /**
     * Save a beneficiaireRejet.
     *
     * @param beneficiaireRejetDTO the entity to save
     * @return the persisted entity
     */
    public BeneficiaireRejetDTO save(BeneficiaireRejetDTO beneficiaireRejetDTO) {
        log.debug("Request to save BeneficiaireRejet : {}", beneficiaireRejetDTO);
        BeneficiaireRejet beneficiaireRejet = beneficiaireRejetMapper.toEntity(beneficiaireRejetDTO);
        beneficiaireRejet = beneficiaireRejetRepository.save(beneficiaireRejet);
        return beneficiaireRejetMapper.toDto(beneficiaireRejet);
    }

    /**
     * Get all the beneficiaireRejets.
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<BeneficiaireRejetDTO> findAll(Pageable pageable) {
        log.debug("Request to get all BeneficiaireRejets");
        return beneficiaireRejetRepository.findAll(pageable)
            .map(beneficiaireRejetMapper::toDto);
    }


    /**
     * Get one beneficiaireRejet by id.
     *
     * @param id the id of the entity
     * @return the entity
     */
    @Transactional(readOnly = true)
    public Optional<BeneficiaireRejetDTO> findOne(Long id) {
        log.debug("Request to get BeneficiaireRejet : {}", id);
        return beneficiaireRejetRepository.findById(id)
            .map(beneficiaireRejetMapper::toDto);
    }

    
    /**
     * Get one beneficiaire by id.
     *
     * @param id the id of the entity
     * @return the entity
     */
    @Transactional(readOnly = true)
    public Optional<BeneficiaireRejetDTO> findBybeneficiaireId(Long id) {
        log.debug("Request to get BeneficiaireRejet : {}", id);
        return beneficiaireRejetRepository.findBybeneficiaireId(id)
            .map(beneficiaireRejetMapper::toDto);
    }

    /**
     * Delete the beneficiaireRejet by id.
     *
     * @param id the id of the entity
     */
    public void delete(Long id) {
        log.debug("Request to delete BeneficiaireRejet : {}", id);        beneficiaireRejetRepository.deleteById(id);
    }
}
