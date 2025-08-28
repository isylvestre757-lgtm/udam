package sn.cmu.udam.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.cmu.udam.domain.ForfaitPrestation;
import sn.cmu.udam.repository.ForfaitPrestationRepository;
import sn.cmu.udam.service.dto.ForfaitPrestationDTO;
import sn.cmu.udam.service.mapper.ForfaitPrestationMapper;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service Implementation for managing ForfaitPrestation.
 */
@Service
@Transactional
public class ForfaitPrestationService {

    private final Logger log = LoggerFactory.getLogger(ForfaitPrestationService.class);

    private final ForfaitPrestationRepository forfaitPrestationRepository;

    private final ForfaitPrestationMapper forfaitPrestationMapper;

    public ForfaitPrestationService(ForfaitPrestationRepository forfaitPrestationRepository, ForfaitPrestationMapper forfaitPrestationMapper) {
        this.forfaitPrestationRepository = forfaitPrestationRepository;
        this.forfaitPrestationMapper = forfaitPrestationMapper;
    }

    /**
     * Save a forfaitPrestation.
     *
     * @param forfaitPrestationDTO the entity to save
     * @return the persisted entity
     */
    public ForfaitPrestationDTO save(ForfaitPrestationDTO forfaitPrestationDTO) {
        log.debug("Request to save ForfaitPrestation : {}", forfaitPrestationDTO);
        ForfaitPrestation forfaitPrestation = forfaitPrestationMapper.toEntity(forfaitPrestationDTO);
        forfaitPrestation = forfaitPrestationRepository.save(forfaitPrestation);
        return forfaitPrestationMapper.toDto(forfaitPrestation);
    }

    /**
     * Get all the forfaitPrestations.
     *
      * @param forfaitPrestationDTO the entity to save
     * @return the persisted entity
     */
    public Optional<ForfaitPrestationDTO> partialUpdate(ForfaitPrestationDTO forfaitPrestationDTO) {
        log.debug("Request to partially update ForfaitPrestation : {}", forfaitPrestationDTO);

        return forfaitPrestationRepository
            .findById(forfaitPrestationDTO.getId())
            .map(
                existingForfaitPrestation -> {
                    forfaitPrestationMapper.partialUpdate(existingForfaitPrestation, forfaitPrestationDTO);
                    return existingForfaitPrestation;
                }
            )
            .map(forfaitPrestationRepository::save)
            .map(forfaitPrestationMapper::toDto);
    }

    /**
     * Get all the forfaitPrestations.
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<ForfaitPrestationDTO> findAll(Pageable pageable) {
        log.debug("Request to get all ForfaitPrestations");
        return forfaitPrestationRepository.findAll(pageable)
            .map(forfaitPrestationMapper::toDto);
    }

    /**
     * Get one forfaitPrestation by id.
     *
     * @param id the id of the entity
     * @return the entity
     */
    @Transactional(readOnly = true)
    public Optional<ForfaitPrestationDTO> findOne(Long id) {
        log.debug("Request to get ForfaitPrestation : {}", id);
        return forfaitPrestationRepository.findById(id)
            .map(forfaitPrestationMapper::toDto);
    }

    /**
     * Delete the forfaitPrestation by id.
     *
     * @param id the id of the entity
     */
    public void delete(Long id) {
        log.debug("Request to delete ForfaitPrestation : {}", id);
        forfaitPrestationRepository.deleteById(id);
    }


     /**
     * Get all the Prestation by Forfait.
     *
     * @param forfaitId the id of the Forfait
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<ForfaitPrestationDTO> getPrestationByForfaitDetails(Long forfaitId, Pageable pageable) {
        log.debug("Request to get Page of Prestation by Forfait : {}", forfaitId);
        return forfaitPrestationRepository
            .getPrestationByForfaitDetails(forfaitId, pageable).map(forfaitPrestationMapper::toDto);
    }


    /**
     * Get all the Prestation by Forfait.
     *
     * @param id the id of the Forfait
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<ForfaitPrestationDTO> getForfaitPrestationByid(Long id) {
        log.debug("Request to get List of Prestation by id : {}", id);
        return forfaitPrestationRepository
            .getForfaitPrestationById(id)
            .stream()
            .map(forfaitPrestationMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     * Get  get forfaitPrestation  by forfaitPrestationIds.
     *
     * @param forfaitPrestationIds the ids of the forfait
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<ForfaitPrestationDTO> getForfaitPrestationByIds(List<Long> forfaitPrestationIds) {
        log.debug("Request to get Forfait  by forfaitIds : {}", forfaitPrestationIds);
        return forfaitPrestationRepository.getForfaitPrestationByIds(forfaitPrestationIds).stream()
            .map(forfaitPrestationMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

     /**
     * Get all the Prestation by Forfait.
     *
     * @param forfaitId the id of the Forfait
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<ForfaitPrestationDTO> getPrestationByForfait(Long forfaitId) {
        log.debug("Request to get List of Prestation by Forfait : {}", forfaitId);
        return forfaitPrestationRepository
            .getPrestationByForfait(forfaitId)
            .stream()
            .map(forfaitPrestationMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     * Get all the ServiceOffert by Structure.
     *
     * @param typeStructureId the id of the structure
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<ForfaitPrestationDTO> getPrestationByTypeStructure(Long typeStructureId, Pageable pageable) {
        log.debug("Request to get List of ServiceOffert by structure : {}", typeStructureId);
        return forfaitPrestationRepository
            .getPrestationByTypeStructure(typeStructureId, pageable)
            .map(forfaitPrestationMapper::toDto);
    }



}
