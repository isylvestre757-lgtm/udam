package sn.cmu.udam.service;

import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.cmu.udam.domain.Traitement;
import sn.cmu.udam.repository.TraitementRepository;
import sn.cmu.udam.service.dto.TraitementDTO;
import sn.cmu.udam.service.mapper.TraitementMapper;

/**
 * Service Implementation for managing {@link Traitement}.
 */
@Service
@Transactional
public class TraitementService {

    private final Logger log = LoggerFactory.getLogger(TraitementService.class);

    private final TraitementRepository traitementRepository;

    private final TraitementMapper traitementMapper;

    public TraitementService(TraitementRepository traitementRepository, TraitementMapper traitementMapper) {
        this.traitementRepository = traitementRepository;
        this.traitementMapper = traitementMapper;
    }

    /**
     * Save a traitement.
     *
     * @param traitementDTO the entity to save.
     * @return the persisted entity.
     */
    public TraitementDTO save(TraitementDTO traitementDTO) {
        log.debug("Request to save Traitement : {}", traitementDTO);
        Traitement traitement = traitementMapper.toEntity(traitementDTO);
        traitement = traitementRepository.save(traitement);
        return traitementMapper.toDto(traitement);
    }

    /**
     * Partially update a traitement.
     *
     * @param traitementDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<TraitementDTO> partialUpdate(TraitementDTO traitementDTO) {
        log.debug("Request to partially update Traitement : {}", traitementDTO);

        return traitementRepository
            .findById(traitementDTO.getId())
            .map(
                existingTraitement -> {
                    traitementMapper.partialUpdate(existingTraitement, traitementDTO);
                    return existingTraitement;
                }
            )
            .map(traitementRepository::save)
            .map(traitementMapper::toDto);
    }

    /**
     * Get all the traitements.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<TraitementDTO> findAll(Pageable pageable) {
        log.debug("Request to get all Traitements");
        return traitementRepository.findAll(pageable).map(traitementMapper::toDto);
    }

    /**
     * Get one traitement by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<TraitementDTO> findOne(Long id) {
        log.debug("Request to get Traitement : {}", id);
        return traitementRepository.findById(id).map(traitementMapper::toDto);
    }

    /**
     * Delete the traitement by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        log.debug("Request to delete Traitement : {}", id);
        traitementRepository.deleteById(id);
    }
}
