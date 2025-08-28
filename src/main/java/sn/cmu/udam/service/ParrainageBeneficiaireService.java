package sn.cmu.udam.service;

import sn.cmu.udam.domain.ParrainageBeneficiaire;
import sn.cmu.udam.repository.ParrainageBeneficiaireRepository;
import sn.cmu.udam.service.dto.ParrainageBeneficiaireDTO;
import sn.cmu.udam.service.mapper.ParrainageBeneficiaireMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

/**
 * Service Implementation for managing ParrainageBeneficiaire.
 */
@Service
@Transactional
public class ParrainageBeneficiaireService {

    private final Logger log = LoggerFactory.getLogger(ParrainageBeneficiaireService.class);

    private final ParrainageBeneficiaireRepository parrainageBeneficiaireRepository;

    private final ParrainageBeneficiaireMapper parrainageBeneficiaireMapper;

    public ParrainageBeneficiaireService(ParrainageBeneficiaireRepository parrainageBeneficiaireRepository, ParrainageBeneficiaireMapper parrainageBeneficiaireMapper) {
        this.parrainageBeneficiaireRepository = parrainageBeneficiaireRepository;
        this.parrainageBeneficiaireMapper = parrainageBeneficiaireMapper;
    }

    /**
     * Save a parrainageBeneficiaire.
     *
     * @param parrainageBeneficiaireDTO the entity to save
     * @return the persisted entity
     */
    public ParrainageBeneficiaireDTO save(ParrainageBeneficiaireDTO parrainageBeneficiaireDTO) {
        log.debug("Request to save ParrainageBeneficiaire : {}", parrainageBeneficiaireDTO);
        ParrainageBeneficiaire parrainageBeneficiaire = parrainageBeneficiaireMapper.toEntity(parrainageBeneficiaireDTO);
        parrainageBeneficiaire = parrainageBeneficiaireRepository.save(parrainageBeneficiaire);
        return parrainageBeneficiaireMapper.toDto(parrainageBeneficiaire);
    }

    /**
     * Get all the parrainageBeneficiaires.
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<ParrainageBeneficiaireDTO> findAll(Pageable pageable) {
        log.debug("Request to get all ParrainageBeneficiaires");
        return parrainageBeneficiaireRepository.findAll(pageable)
            .map(parrainageBeneficiaireMapper::toDto);
    }


    /**
     * Get one parrainageBeneficiaire by id.
     *
     * @param id the id of the entity
     * @return the entity
     */
    @Transactional(readOnly = true)
    public Optional<ParrainageBeneficiaireDTO> findOne(Long id) {
        log.debug("Request to get ParrainageBeneficiaire : {}", id);
        return parrainageBeneficiaireRepository.findById(id)
            .map(parrainageBeneficiaireMapper::toDto);
    }

    /**
     * Delete the parrainageBeneficiaire by id.
     *
     * @param id the id of the entity
     */
    public void delete(Long id) {
        log.debug("Request to delete ParrainageBeneficiaire : {}", id);        parrainageBeneficiaireRepository.deleteById(id);
    }

      /**
     * Get all the parrainageBeneficiaires By code Structure.
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<ParrainageBeneficiaireDTO> findParrainBenefByStructure(String codeStructure,Pageable pageable) {
        log.debug("Request to get all ParrainageBeneficiaires");
        return parrainageBeneficiaireRepository.findParrainBenefByStructure(codeStructure,pageable)
            .map(parrainageBeneficiaireMapper::toDto);
    }

/**
     * Get  the parrainageBeneficiaires By structureId and parrainageId .
     *
     * @param codeStructure code de la strcuture mutuelle
     * @param beneficiaireSunuId id de la strcuture mutuelle
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Optional<ParrainageBeneficiaireDTO> findParrainageByBeneficiaireAndStructure(String codeStructure,Long beneficiaireSunuId) {
        log.debug("Request to get all ParrainageBeneficiaires");
        return parrainageBeneficiaireRepository.findParrainageByBeneficiaireAndStructure(codeStructure,beneficiaireSunuId)
            .map(parrainageBeneficiaireMapper::toDto);
    }


}
