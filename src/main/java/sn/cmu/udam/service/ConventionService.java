package sn.cmu.udam.service;

import java.time.Instant;
import java.time.LocalDate;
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
import sn.cmu.udam.domain.Convention;
import sn.cmu.udam.repository.ConventionRepository;
import sn.cmu.udam.service.dto.ConventionDTO;
import sn.cmu.udam.service.dto.PaquetSoinDTO;
import sn.cmu.udam.service.mapper.ConventionMapper;

/**
 * Service Implementation for managing {@link Convention}.
 */
@Service
@Transactional
public class ConventionService {

    private final Logger log = LoggerFactory.getLogger(ConventionService.class);

    private final ConventionRepository conventionRepository;

    private final ConventionMapper conventionMapper;

    public ConventionService(ConventionRepository conventionRepository, ConventionMapper conventionMapper) {
        this.conventionRepository = conventionRepository;
        this.conventionMapper = conventionMapper;
    }

    /**
     * Save a convention.
     *
     * @param conventionDTO the entity to save.
     * @return the persisted entity.
     */
    public ConventionDTO save(ConventionDTO conventionDTO) {
        log.debug("Request to save Convention : {}", conventionDTO);
        Convention convention = conventionMapper.toEntity(conventionDTO);
        convention = conventionRepository.save(convention);
        return conventionMapper.toDto(convention);
    }

    /**
     * Partially update a convention.
     *
     * @param conventionDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<ConventionDTO> partialUpdate(ConventionDTO conventionDTO) {
        log.debug("Request to partially update Convention : {}", conventionDTO);

        return conventionRepository
            .findById(conventionDTO.getId())
            .map(
                existingConvention -> {
                    conventionMapper.partialUpdate(existingConvention, conventionDTO);
                    return existingConvention;
                }
            )
            .map(conventionRepository::save)
            .map(conventionMapper::toDto);
    }

    /**
     * Get all the conventions.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<ConventionDTO> findAll(Pageable pageable) {
        log.debug("Request to get all Conventions");
        return conventionRepository.findAll(pageable).map(conventionMapper::toDto);
    }

    /**
     * Get one convention by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<ConventionDTO> findOne(Long id) {
        log.debug("Request to get Convention : {}", id);
        return conventionRepository.findById(id).map(conventionMapper::toDto);
    }

    @Transactional(readOnly = true)
    public Page<ConventionDTO> findByMotCles(Long structureAssureurId, String motCles, Pageable pageable) {
        log.debug("Request to get list PaquetSoins By motCles ");
        return conventionRepository.findByMotCles(structureAssureurId, motCles, pageable).map(conventionMapper::toDto);
    }

    /**
     * Delete the convention by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        log.debug("Request to delete Convention : {}", id);
        conventionRepository.deleteById(id);
    }

    // ---------------------------------- Méthodes pour la facturation de l'UDAM au
    // niveau de SITFAC -----------------------------------------------------------
    // //

    /**
     * Get all the conventions By Prestataire.
     *
     * @param prestataireId
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<ConventionDTO> findByPrestataire(Long prestataireId) {
        log.debug("Request tto get All of Conventions By Prestataire");
        return conventionRepository
            .findByPrestataire(prestataireId)
            .stream()
            .map(conventionMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }


@Transactional(readOnly = true)
public List<ConventionDTO> findAllByAssureur(Long structureId) {
    log.debug("Request tto get All of Conventions By structure");
    return conventionRepository
        .findAllByAssureur(structureId)
        .stream()
        .map(conventionMapper::toDto)
        .collect(Collectors.toCollection(LinkedList::new));
}

    /**
     * Get all the conventions By Prestataire.
     *
     * @param prestataireId
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<ConventionDTO> findAllByPrestataire(Long prestataireId) {
        log.debug("RRRRequete pour lister toutes les Conventions lié à un Prestataire");
        return conventionRepository
            .findAllByPrestataire(prestataireId)
            .stream()
            .map(conventionMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     * Get the convention By Prestataire and AssureurInitiativeGratuite.
     *
     * @param prestataireId,assureurInitiativeGratuiteId
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Optional<ConventionDTO> findConventionInitiativeGratuiteByPrestataire(Long prestataireId, Long assureurInitiativeGratuiteId) {
        log.debug(
            "Request to get of Convention By Prestataire and AssureurInitiativeGratuite : {} - {}",
            prestataireId,
            assureurInitiativeGratuiteId
        );
        return conventionRepository
            .findConventionInitiativeGratuiteByPrestataire(prestataireId, assureurInitiativeGratuiteId)
            .map(conventionMapper::toDto);
    }

    /**
     * Get all the conventions.
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<ConventionDTO> findConventionsPrestataireAsureurs(Long prestataireId, Pageable pageable) {
        log.debug("Request to get all Conventions");
        return conventionRepository.findConventionsPrestataireAsureurs(prestataireId, pageable).map(conventionMapper::toDto);
    }

    // ---------------------------------- Méthodes pour la facturation de l'UDAM au
    // niveau de SITFAC FIN
    // ----------------------------------------------------------- //

    /**
     * Get findNbJour entre la date de fin et la date du jour.
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<ConventionDTO> findconvtermine(Long structureAssureurId, Pageable pageable) {
        log.debug("Request to get list PaquetSoins By motCles ");
        return conventionRepository.findconvtermine(structureAssureurId, pageable).map(conventionMapper::toDto);
    }

    /**
     * Get all the conventions By structureId.
     *
     * @param structureId
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<ConventionDTO> findByForfaitaire(Long structureId) {
        return conventionRepository
            .fofraitConvention(structureId)
            .stream()
            .map(conventionMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

/**
 * Get all the conventions By structureId.
 *
 * @param structureId
 * @return the list of entities
 */
@Transactional(readOnly = true)
public List<Long> findIdPrestataireByConvention(Long structureId) {
    return conventionRepository
        .findIdPrestataireByConvention(structureId);

}

    /**
     * Get all the conventions By structureId.
     *
     * @param structureId
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<ConventionDTO> findByActe(Long structureId) {
        return conventionRepository
            .acteConvention(structureId)
            .stream()
            .map(conventionMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

     /**
     * Get conv acte.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */

     @Transactional(readOnly = true) 
     public Long nbConvActe(Long structureId,Instant dateDebut,Instant dateFin) {
         log.debug("Request to get all Beneficiaires à jour");
         return conventionRepository.nbConvActe(structureId,dateDebut,dateFin);
     }

      /**
     * Get conv forfait.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */

     @Transactional(readOnly = true) 
     public Long nbConvForfait(Long structureId,Instant dateDebut,Instant dateFin) {
         log.debug("Request to get all Beneficiaires à jour");
         return conventionRepository.nbConvForfait(structureId,dateDebut,dateFin);
     }


    
}
