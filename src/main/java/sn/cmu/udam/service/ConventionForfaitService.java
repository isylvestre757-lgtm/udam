package sn.cmu.udam.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.cmu.udam.domain.Forfait;
import sn.cmu.udam.domain.ConventionForfait;
import sn.cmu.udam.repository.ConventionForfaitRepository;
import sn.cmu.udam.service.dto.ConventionForfaitDTO;
import sn.cmu.udam.service.mapper.ConventionForfaitMapper;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service Implementation for managing {@link Forfait}.
 */
@Service
@Transactional
public class ConventionForfaitService {

    private final Logger log = LoggerFactory.getLogger(ConventionForfaitService.class);

    private final ConventionForfaitRepository conventionForfaitRepository;

    private final ConventionForfaitMapper conventionForfaitMapper;

    public ConventionForfaitService(
       ConventionForfaitRepository conventionForfaitRepository,
       ConventionForfaitMapper conventionForfaitMapper) {
        this.conventionForfaitRepository = conventionForfaitRepository;
        this.conventionForfaitMapper = conventionForfaitMapper;
    }

    /**
     * Save a conventionForfait.
     *
     * @param conventionForfaitDTO the entity to save.
     * @return the persisted entity.
     */
    public ConventionForfaitDTO save(ConventionForfaitDTO conventionForfaitDTO) {
        log.debug("Request to save conventionForfait : {}", conventionForfaitDTO);
        ConventionForfait conventionForfait = conventionForfaitMapper.toEntity(conventionForfaitDTO);
        conventionForfait = conventionForfaitRepository.save(conventionForfait);
        return conventionForfaitMapper.toDto(conventionForfait);
    }


    /**
     * Get all the Forfait by convention.
     *
     * @param conventionId the id of the convention
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<ConventionForfaitDTO> getForfaitByConventionDetails(Long conventionId, Pageable pageable) {
        log.debug("Request to get Page of ServiceOffert by Forfait : {}", conventionId);
        return conventionForfaitRepository
            .getForfaitByConventionDetails(conventionId, pageable).
            map(conventionForfaitMapper::toDto);
    }

    /**
     * Partially update a conventionForfait.
     *
     * @param conventionForfaitDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<ConventionForfaitDTO> partialUpdate(ConventionForfaitDTO conventionForfaitDTO) {
        log.debug("Request to partially update conventionForfait : {}", conventionForfaitDTO);

        return conventionForfaitRepository
            .findById(conventionForfaitDTO.getId())
            .map(
                existingConventionForfait -> {
                    conventionForfaitMapper.partialUpdate(existingConventionForfait, conventionForfaitDTO);
                    return existingConventionForfait;
                }
            )
            .map(conventionForfaitRepository::save)
            .map(conventionForfaitMapper::toDto);
    }

    /**
     * Get all the conventionForfaits.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<ConventionForfaitDTO> findAll(Pageable pageable) {
        log.debug("Request to get all conventionForfaits");
        return conventionForfaitRepository.findAll(pageable).map(conventionForfaitMapper::toDto);
    }


    /**
     * Get one conventionForfait by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<ConventionForfaitDTO> findOne(Long id) {
        log.debug("Request to get conventionForfait : {}", id);
        return conventionForfaitRepository.findById(id).map(conventionForfaitMapper::toDto);
    }

    /**
     * Delete the conventionForfait by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        log.debug("Request to delete conventionForfait : {}", id);
        conventionForfaitRepository.deleteById(id);
    }


    /**
     * Get all the  Forfait  by convention.
     *
     * @param conventionId the id of the Forfait
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<ConventionForfaitDTO> getForfaitsupByConvention(Long conventionId) {
        log.debug("Request to get List of  Forfait  by convention : {}", conventionId);
        return conventionForfaitRepository
            .getForfaitsupByConvention(conventionId)
            .stream()
            .map(conventionForfaitMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     * Get all the  Forfait  by convention.
     *
     * @param conventionId the id of the Forfait
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<ConventionForfaitDTO> getForfaitByConvention(Long conventionId) {
        log.debug("Request to get List of  Forfait  by convention : {}", conventionId);
        return conventionForfaitRepository
            .getForfaitByConvention(conventionId)
            .stream()
            .map(conventionForfaitMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }



    /**
     * Get all the Forfait by Forfait.
     *
     * @param ForfaitId the id of the Forfait
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<ConventionForfaitDTO> getForfaitByForfaitDetails(Long ForfaitId, Pageable pageable) {
        log.debug("Request to get Page of Forfait by Forfait : {}", ForfaitId);
        return conventionForfaitRepository
            .getForfaitByConventionDetails(ForfaitId, pageable).map(conventionForfaitMapper::toDto);
    }


    /**
     * Get all the serviceOffertConventions by ForfaitId.
     *
     * @param ForfaitId the id of the Forfait
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<ConventionForfaitDTO> getConventionForfaitByForfait(Long ForfaitId ) {
        log.debug("Request to get List of ServiceOffert by Forfait : {}", ForfaitId);
        return conventionForfaitRepository.getConventionForfaitByForfait(ForfaitId).stream()
            .map(conventionForfaitMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }


    /**
     * Get all the Forfait by Forfait.
     *
     * @param prestataireID the id of the Prestataire
     * @param structureID the id of the Structure
     * @return the list of entities
     */
   /* @Transactional(readOnly = true)
    public List<ConventionForfaitDTO> getServiceIDForfait(Long prestataireID, Long structureID) {
        log.debug("Request to get List of Forfait by prestataire and structure : {} {}", prestataireID, structureID);
        return conventionForfaitRepository
            .getServiceIDForfait(prestataireID, structureID)
            .stream()
            .map(conventionForfaitMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }*/

    /**
     * Get all the Forfait by Structure.
     *
     * @param structureId the id of the structure
     * @return the list of entities
     */
  /*  @Transactional(readOnly = true)
    public Page<ConventionForfaitDTO> getForfaitByStructure(Long structureId, Pageable pageable) {
        log.debug("Request to get List of Forfait by structure : {}", structureId);
        return conventionForfaitRepository
            .getForfaitByStructure(structureId, pageable)
            .map(conventionForfaitMapper::toDto);
    }*/


}
