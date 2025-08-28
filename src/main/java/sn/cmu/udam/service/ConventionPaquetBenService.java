package sn.cmu.udam.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.cmu.udam.domain.PaquetSoin;
import sn.cmu.udam.domain.ConventionPaquetBen;
import sn.cmu.udam.repository.ConventionPaquetBenRepository;
import sn.cmu.udam.service.dto.ConventionPaquetBenDTO;
import sn.cmu.udam.service.mapper.ConventionPaquetBenMapper;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service Implementation for managing {@link PaquetBen}.
 */
@Service
@Transactional
public class ConventionPaquetBenService {

    private final Logger log = LoggerFactory.getLogger(ConventionPaquetBenService.class);

    private final ConventionPaquetBenRepository conventionPaquetBenRepository;

    private final ConventionPaquetBenMapper conventionPaquetBenMapper;

    public ConventionPaquetBenService(
       ConventionPaquetBenRepository conventionPaquetBenRepository,
       ConventionPaquetBenMapper conventionPaquetBenMapper) {
        this.conventionPaquetBenRepository = conventionPaquetBenRepository;
        this.conventionPaquetBenMapper = conventionPaquetBenMapper;
    }

    /**
     * Save a conventionPaquetBen.
     *
     * @param conventionPaquetBenDTO the entity to save.
     * @return the persisted entity.
     */
    public ConventionPaquetBenDTO save(ConventionPaquetBenDTO conventionPaquetBenDTO) {
        log.debug("Request to save conventionPaquetBen : {}", conventionPaquetBenDTO);
        ConventionPaquetBen conventionPaquetBen = conventionPaquetBenMapper.toEntity(conventionPaquetBenDTO);
        conventionPaquetBen = conventionPaquetBenRepository.save(conventionPaquetBen);
        return conventionPaquetBenMapper.toDto(conventionPaquetBen);
    }


    /**
     * Get all the PaquetBen by convention.
     *
     * @param conventionId the id of the convention
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<ConventionPaquetBenDTO> getPaquetBenByConventionDetails(Long conventionId, Pageable pageable) {
        log.debug("Request to get Page of ServiceOffert by PaquetBen : {}", conventionId);
        return conventionPaquetBenRepository
            .getPaquetBenByConventionDetails(conventionId, pageable).
            map(conventionPaquetBenMapper::toDto);
    }

    /**
     * Partially update a conventionPaquetBen.
     *
     * @param conventionPaquetBenDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<ConventionPaquetBenDTO> partialUpdate(ConventionPaquetBenDTO conventionPaquetBenDTO) {
        log.debug("Request to partially update conventionPaquetBen : {}", conventionPaquetBenDTO);

        return conventionPaquetBenRepository
            .findById(conventionPaquetBenDTO.getId())
            .map(
                existingConventionPaquetBen -> {
                    conventionPaquetBenMapper.partialUpdate(existingConventionPaquetBen, conventionPaquetBenDTO);
                    return existingConventionPaquetBen;
                }
            )
            .map(conventionPaquetBenRepository::save)
            .map(conventionPaquetBenMapper::toDto);
    }

    /**
     * Get all the conventionPaquetBens.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<ConventionPaquetBenDTO> findAll(Pageable pageable) {
        log.debug("Request to get all conventionPaquetBens");
        return conventionPaquetBenRepository.findAll(pageable).map(conventionPaquetBenMapper::toDto);
    }


    /**
     * Get one conventionPaquetBen by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<ConventionPaquetBenDTO> findOne(Long id) {
        log.debug("Request to get conventionPaquetBen : {}", id);
        return conventionPaquetBenRepository.findById(id).map(conventionPaquetBenMapper::toDto);
    }

    /**
     * Delete the conventionPaquetBen by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        log.debug("Request to delete conventionPaquetBen : {}", id);
        conventionPaquetBenRepository.deleteById(id);
    }


    /**
     * Get all the  PaquetBen  by convention.
     *
     * @param conventionId the id of the PaquetBen
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<ConventionPaquetBenDTO> getPaquetBensupByConvention(Long conventionId) {
        log.debug("Request to get List of  PaquetBen  by convention : {}", conventionId);
        return conventionPaquetBenRepository
            .getPaquetBensupByConvention(conventionId)
            .stream()
            .map(conventionPaquetBenMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     * Get all the  PaquetBen  by convention.
     *
     * @param conventionId the id of the PaquetBen
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<ConventionPaquetBenDTO> getPaquetBenByConvention(Long conventionId) {
        log.debug("Request to get List of  PaquetBen  by convention : {}", conventionId);
        return conventionPaquetBenRepository
            .getPaquetBenByConvention(conventionId)
            .stream()
            .map(conventionPaquetBenMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }



    /**
     * Get all the PaquetBen by PaquetBen.
     *
     * @param PaquetBenId the id of the PaquetBen
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<ConventionPaquetBenDTO> getPaquetBenByPaquetBenDetails(Long PaquetBenId, Pageable pageable) {
        log.debug("Request to get Page of PaquetBen by PaquetBen : {}", PaquetBenId);
        return conventionPaquetBenRepository
            .getPaquetBenByConventionDetails(PaquetBenId, pageable).map(conventionPaquetBenMapper::toDto);
    }


    /**
     * Get all the serviceOffertConventions by PaquetBenId.
     *
     * @param PaquetBenId the id of the PaquetBen
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<ConventionPaquetBenDTO> getConventionPaquetBenByPaquetBen(Long PaquetBenId ) {
        log.debug("Request to get List of ServiceOffert by PaquetBen : {}", PaquetBenId);
        return conventionPaquetBenRepository.getConventionPaquetBenByPaquetBen(PaquetBenId).stream()
            .map(conventionPaquetBenMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }


    /**
     * Get all the PaquetBen by PaquetBen.
     *
     * @param prestataireID the id of the Prestataire
     * @param structureID the id of the Structure
     * @return the list of entities
     */
   /* @Transactional(readOnly = true)
    public List<ConventionPaquetBenDTO> getServiceIDPaquetBen(Long prestataireID, Long structureID) {
        log.debug("Request to get List of PaquetBen by prestataire and structure : {} {}", prestataireID, structureID);
        return conventionPaquetBenRepository
            .getServiceIDPaquetBen(prestataireID, structureID)
            .stream()
            .map(conventionPaquetBenMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }*/

    /**
     * Get all the PaquetBen by Structure.
     *
     * @param structureId the id of the structure
     * @return the list of entities
     */
  /*  @Transactional(readOnly = true)
    public Page<ConventionPaquetBenDTO> getPaquetBenByStructure(Long structureId, Pageable pageable) {
        log.debug("Request to get List of PaquetBen by structure : {}", structureId);
        return conventionPaquetBenRepository
            .getPaquetBenByStructure(structureId, pageable)
            .map(conventionPaquetBenMapper::toDto);
    }*/


}
