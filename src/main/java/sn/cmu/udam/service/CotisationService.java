package sn.cmu.udam.service;

import org.springframework.data.domain.PageRequest;
import java.time.LocalDate;
import java.util.*;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.cmu.udam.domain.Cotisation;
import sn.cmu.udam.repository.CotisationRepository;
import sn.cmu.udam.service.dto.CotisationDTO;
import sn.cmu.udam.service.mapper.CotisationMapper;
import java.util.stream.Collectors;

/**
 * Service Implementation for managing {@link Cotisation}.
 */
@Service
@Transactional
public class CotisationService {

    private final Logger log = LoggerFactory.getLogger(CotisationService.class);

    private final CotisationRepository cotisationRepository;

    private final CotisationMapper cotisationMapper;

    public CotisationService(CotisationRepository cotisationRepository, CotisationMapper cotisationMapper) {
        this.cotisationRepository = cotisationRepository;
        this.cotisationMapper = cotisationMapper;
    }

    /**
     * Save a cotisation.
     *
     * @param cotisationDTO the entity to save.
     * @return the persisted entity.
     */
    public CotisationDTO save(CotisationDTO cotisationDTO) {
        log.debug("Request to save Cotisation : {}", cotisationDTO);
        Cotisation cotisation = cotisationMapper.toEntity(cotisationDTO);
        cotisation = cotisationRepository.save(cotisation);
        return cotisationMapper.toDto(cotisation);

    }

    /**
     * Partially update a cotisation.
     *
     * @param cotisationDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<CotisationDTO> partialUpdate(CotisationDTO cotisationDTO) {
        log.debug("Request to partially update Cotisation : {}", cotisationDTO);

        return cotisationRepository
                .findById(cotisationDTO.getId())
                .map(
                        existingCotisation -> {
                            cotisationMapper.partialUpdate(existingCotisation, cotisationDTO);
                            return existingCotisation;
                        })
                .map(cotisationRepository::save)
                .map(cotisationMapper::toDto);
    }

    /**
     * Get one cotisation by titulaireId,assureId,structureId
     *
     * @param titulaireId,assureId,structureId
     */
    public Page<CotisationDTO> getLastCotisation(Long structureId, Long adhesionId, Long beneficiaireId,
            Pageable pageable) {
        return cotisationRepository
                .getLastCotisation(structureId, adhesionId, beneficiaireId, pageable)
                .map(cotisationMapper::toDto);
    }

    /**
     * Get all the cotisations.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<CotisationDTO> findAll(Pageable pageable) {
        log.debug("Request to get all Cotisations");
        return cotisationRepository.findAll(pageable).map(cotisationMapper::toDto);
    }

    /**
     * Get all the cotisations valides.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<CotisationDTO> getCotisationValid(Long structureId, LocalDate today, Long adhesionId,
            Pageable pageable) {
        log.debug("Request to get all Cotisations");
        return cotisationRepository.getCotisationValid(structureId, today, adhesionId, pageable)
                .map(cotisationMapper::toDto);

    }

    /**
     * Get all the cotisations valides actifs.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<CotisationDTO> getCotisationValidActif(Long structureId, LocalDate today, Long adhesionId,
                                                  Pageable pageable) {
        log.debug("Request to get all Cotisations");
        return cotisationRepository.getCotisationValidActif(structureId, today, adhesionId, pageable)
            .map(cotisationMapper::toDto);

    }

    /**
     * Get all the cotisations valides.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<CotisationDTO> getAllCotisationValid(Long structureId, LocalDate today,
            Pageable pageable) {
        log.debug("Request to get all Cotisations");
        return cotisationRepository.getAllCotisationValid(structureId, today, pageable)
                .map(cotisationMapper::toDto);

    }

    /**
     * Get one cotisation by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<CotisationDTO> findOne(Long id) {
        log.debug("Request to get Cotisation : {}", id);
        return cotisationRepository.findById(id).map(cotisationMapper::toDto);
    }

    /**
     * Get all the cotisations By Structure.
     *
     * @param structureId
     * @return MntTotal
     */
    public Double getNbreCotisation(Long structureId) {
        log.debug("Request to get MntTotal of Cotisations By structure and mot-cles : {}", structureId);
        return cotisationRepository.getNbreCotisation(structureId);
    }

    @Transactional(readOnly = true)
    public List<CotisationDTO> nbreCotisations(Long structureId) {
        return cotisationRepository.nbreCotisations(structureId).stream()
            .map(cotisationMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     * Delete the cotisation by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        log.debug("Request to delete Cotisation : {}", id);
        cotisationRepository.deleteById(id);
    }

    
    /**
     * Find total Beneficiare à jour.
     *
     * @param dateJour the id of the entity
     */
    public Long findTotalBenficiaireAjour(LocalDate dateJour,Long structureID) {
        log.debug("Find total Beneficiare à jour : {}", dateJour);        
        return cotisationRepository.findTotalBenficiaireAjour(dateJour,structureID);
    }

 /**
     * Find total Renouvellement.
     *
     * @param dateJour,structureID
     */
    public Long findTotalRenouvellement(LocalDate dateJour,Long structureID) {
        log.debug("Find total Beneficiare à jour : {}", dateJour);        
        return cotisationRepository.findTotalRenouvellement(dateJour,structureID);
    }

      /**
     * Get all the cotisations By Structure and motCles.
     *
     * @param structureId 
     * @return MntTotal
     */
    public List<CotisationDTO> getMntCotisationsPercues(Long structureId, LocalDate  dateDebutExercice, LocalDate  dateFinExercice) {
        log.debug("Request to get MntTotal of Cotisations Percues By structure and mot-cles : {}", structureId, dateFinExercice);  
        return cotisationRepository.getMntCotisationsPercues(structureId, dateDebutExercice, dateFinExercice)
        .stream()
        .map(cotisationMapper::toDto)
        .collect(Collectors.toCollection(LinkedList::new));
    }


     /**
     * Get all the cotisations By Structure and motCles.
     *
     * @param structureId 
     * @return MntTotal
     */
    public List<CotisationDTO> getMntCotisationsPercuesAvance(Long structureId, LocalDate  dateFinExercice) {
        log.debug("Request to get MntTotal of Cotisations Percues Avance By structure and dateFinExercice : {}", structureId, dateFinExercice);  
        return cotisationRepository.getMntCotisationsPercuesAvance(structureId, dateFinExercice)
        .stream()
        .map(cotisationMapper::toDto)
        .collect(Collectors.toCollection(LinkedList::new));
    }

     /**
     * Get all the cotisations By Structure and motCles.
     *
     * @param structureId,motCles,dateDebut,dateFin,pageable
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<CotisationDTO> getCotisationsPercues(Long structureId, LocalDate  dateDebutExercice, LocalDate  dateFinExercice, Pageable pageable) {
        log.debug("Request to get All of Cotisations Percues By structure and mot-cles");
        return cotisationRepository.getCotisationsPercues(structureId, dateDebutExercice, dateFinExercice, pageable)
            .map(cotisationMapper::toDto);
    }


}
