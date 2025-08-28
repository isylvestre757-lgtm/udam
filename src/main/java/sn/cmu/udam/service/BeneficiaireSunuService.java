package sn.cmu.udam.service;

import sn.cmu.udam.domain.BeneficiaireSunu;
import sn.cmu.udam.repository.BeneficiaireSunuRepository;
import sn.cmu.udam.service.dto.BeneficiaireSunuDTO;
import sn.cmu.udam.service.mapper.BeneficiaireSunuMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.cmu.udam.repository.BeneficiaireSunuRepository;

import java.util.Optional;

/**
 * Service Implementation for managing BeneficiaireSunu.
 */
@Service
@Transactional
public class BeneficiaireSunuService {

    private final Logger log = LoggerFactory.getLogger(BeneficiaireSunuService.class);

    private final BeneficiaireSunuRepository beneficiaireSunuRepository;

    private final BeneficiaireSunuMapper beneficiaireSunuMapper;

    public BeneficiaireSunuService(BeneficiaireSunuRepository beneficiaireSunuRepository, BeneficiaireSunuMapper beneficiaireSunuMapper) {
        this.beneficiaireSunuRepository = beneficiaireSunuRepository;
        this.beneficiaireSunuMapper = beneficiaireSunuMapper;
    }

    /**
     * Save a beneficiaireSunu.
     *
     * @param beneficiaireSunuDTO the entity to save
     * @return the persisted entity
     */
    public BeneficiaireSunuDTO save(BeneficiaireSunuDTO beneficiaireSunuDTO) {
        log.debug("Request to save BeneficiaireSunu : {}", beneficiaireSunuDTO);
        BeneficiaireSunu beneficiaireSunu = beneficiaireSunuMapper.toEntity(beneficiaireSunuDTO);
        beneficiaireSunu = beneficiaireSunuRepository.save(beneficiaireSunu);
        return beneficiaireSunuMapper.toDto(beneficiaireSunu);
    }

    /**
     * Get all the beneficiaireSunus.
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<BeneficiaireSunuDTO> findAll(Pageable pageable) {
        log.debug("Request to get all BeneficiaireSunus");
        return beneficiaireSunuRepository.findAll(pageable)
            .map(beneficiaireSunuMapper::toDto);
    }


    /**
     * Get one beneficiaireSunu by id.
     *
     * @param id the id of the entity
     * @return the entity
     */
    @Transactional(readOnly = true)
    public Optional<BeneficiaireSunuDTO> findOne(Long id) {
        log.debug("Request to get BeneficiaireSunu : {}", id);
        return beneficiaireSunuRepository.findById(id)
            .map(beneficiaireSunuMapper::toDto);
    }

    /**
     * Delete the beneficiaireSunu by id.
     *
     * @param id the id of the entity
     */
    public void delete(Long id) {
        log.debug("Request to delete BeneficiaireSunu : {}", id);        beneficiaireSunuRepository.deleteById(id);
    }

    /**
     * Get all the parrainages.
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<BeneficiaireSunuDTO> getAllBeneficiaireByParainage(Long parrainageId,Pageable pageable) {
        log.debug("Request to get all Parrainages");
        return beneficiaireSunuRepository.getAllBeneficiaireByParainage(parrainageId,pageable)
            .map(beneficiaireSunuMapper::toDto);
    }

}
