package sn.cmu.udam.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.cmu.udam.domain.PaquetSoinUnitePrestation;
import sn.cmu.udam.repository.PaquetSoinUnitePrestationRepository;
import sn.cmu.udam.service.dto.PaquetSoinDTO;
import sn.cmu.udam.service.dto.PaquetSoinUnitePrestationDTO;
import sn.cmu.udam.service.mapper.PaquetSoinUnitePrestationMapper;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service Implementation for managing {@link PaquetSoinUnitePrestation}.
 */
@Service
@Transactional
public class PaquetSoinUnitePrestationService {

    private final Logger log = LoggerFactory.getLogger(PaquetSoinUnitePrestationService.class);

    private final PaquetSoinUnitePrestationRepository paquetSoinUnitePrestationRepository;

    private final PaquetSoinUnitePrestationMapper paquetSoinUnitePrestationMapper;

    public PaquetSoinUnitePrestationService(
        PaquetSoinUnitePrestationRepository paquetSoinUnitePrestationRepository,
        PaquetSoinUnitePrestationMapper paquetSoinUnitePrestationMapper
    ) {
        this.paquetSoinUnitePrestationRepository = paquetSoinUnitePrestationRepository;
        this.paquetSoinUnitePrestationMapper = paquetSoinUnitePrestationMapper;
    }


    public PaquetSoinUnitePrestationDTO save(PaquetSoinUnitePrestationDTO paquetSoinUnitePrestationDTO) {
        log.debug("Request to save PaquetSoinUnitePrestation : {}", paquetSoinUnitePrestationDTO);
        PaquetSoinUnitePrestation paquetSoinUnitePrestation = paquetSoinUnitePrestationMapper.toEntity(paquetSoinUnitePrestationDTO);
        paquetSoinUnitePrestation = paquetSoinUnitePrestationRepository.save(paquetSoinUnitePrestation);
        return paquetSoinUnitePrestationMapper.toDto(paquetSoinUnitePrestation);
    }


    public Optional<PaquetSoinUnitePrestationDTO> partialUpdate(PaquetSoinUnitePrestationDTO paquetSoinUnitePrestationDTO) {
        log.debug("Request to partially update PaquetSoinUnitePrestation : {}", paquetSoinUnitePrestationDTO);

        return paquetSoinUnitePrestationRepository
            .findById(paquetSoinUnitePrestationDTO.getId())
            .map(
                existingPaquetSoinUnitePrestation -> {
                    paquetSoinUnitePrestationMapper.partialUpdate(existingPaquetSoinUnitePrestation, paquetSoinUnitePrestationDTO);
                    return existingPaquetSoinUnitePrestation;
                }
            )
            .map(paquetSoinUnitePrestationRepository::save)
            .map(paquetSoinUnitePrestationMapper::toDto);
    }


    @Transactional(readOnly = true)
    public Page<PaquetSoinUnitePrestationDTO> findAll(Pageable pageable) {
        log.debug("Request to get all PaquetSoinUnitePrestations");
        return paquetSoinUnitePrestationRepository.findAll(pageable).map(paquetSoinUnitePrestationMapper::toDto);
    }


    @Transactional(readOnly = true)
    public Optional<PaquetSoinUnitePrestationDTO> findOne(Long id) {
        log.debug("Request to get PaquetSoinUnitePrestation : {}", id);
        return paquetSoinUnitePrestationRepository.findById(id).map(paquetSoinUnitePrestationMapper::toDto);
    }


    public void delete(Long id) {
        log.debug("Request to delete PaquetSoinUnitePrestation : {}", id);
        paquetSoinUnitePrestationRepository.deleteById(id);
    }

    /**
     * Get all the UnitePrestation by PaquetSoin.
     *
     * @param paquetSoinId the id of the PaquetSoin
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<PaquetSoinUnitePrestationDTO> getUnitePrestationByPaquetSoin(Long paquetSoinId) {
        log.debug("Request to get List of UnitePrestation by PaquetSoin : {}", paquetSoinId);
        return paquetSoinUnitePrestationRepository
            .getUnitePrestationByPaquetSoin(paquetSoinId)
            .stream()
            .map(paquetSoinUnitePrestationMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }


    /**
     * Get all the UnitePrestation by PaquetSoin.
     *
     * @param id the id of the PaquetSoin
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<PaquetSoinUnitePrestationDTO> getPaquetSoinUnitePrestationByid(Long id) {
        log.debug("Request to get List of UnitePrestation by id : {}", id);
        return paquetSoinUnitePrestationRepository
            .getPaquetSoinUnitePrestationById(id)
            .stream()
            .map(paquetSoinUnitePrestationMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }


    /**
     * Get all the UnitePrestation by Structure.
     *
     * @param structureId the id of the structure
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<PaquetSoinUnitePrestationDTO> getUnitePrestationByTypeStructure(Long structureId, Pageable pageable) {
        log.debug("Request to get List of UnitePrestation by structure : {}", structureId);
        return paquetSoinUnitePrestationRepository
            .getUnitePrestationByTypeStructure(structureId, pageable)
            .map(paquetSoinUnitePrestationMapper::toDto);
    }


    /**
     * Get all the UnitePrestation by PaquetSoin.
     *
     * @param paquetSoinId the id of the PaquetSoin
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<PaquetSoinUnitePrestationDTO> getUnitePrestationsupByPaquetSoin(Long paquetSoinId) {
        log.debug("Request to get List of UnitePrestation by PaquetSoin : {}", paquetSoinId);
        return paquetSoinUnitePrestationRepository
            .getUnitePrestationsupByPaquetSoin(paquetSoinId)
            .stream()
            .map(paquetSoinUnitePrestationMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

        /**
     * Get all the UnitePrestation by PaquetSoin.
     *
     * @param paquetSoinId the id of the PaquetSoin
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<PaquetSoinUnitePrestationDTO> getUnitePrestationByPaquetSoinDetails(Long paquetSoinId, Pageable pageable) {
        log.debug("Request to get Page of UnitePrestation by PaquetSoin : {}", paquetSoinId);
        return paquetSoinUnitePrestationRepository
            .getUnitePrestationByPaquetSoinDetails(paquetSoinId, pageable).map(paquetSoinUnitePrestationMapper::toDto);
    }
/*
    /**
     * Get all the UnitePrestation by PaquetSoin.
     *
     * @param prestataireID the id of the Prestataire
     * @param structureID the id of the Structure
     * @return the list of entities
     */
   /* @Transactional(readOnly = true)
    public List<PaquetSoinUnitePrestationDTO> getServiceIDPaquetSoin(Long prestataireID, Long structureID) {
        log.debug("Request to get List of UnitePrestation by prestataire and structure : {} {}", prestataireID, structureID);
        return paquetSoinUnitePrestationRepository
            .getServiceIDPaquetSoin(prestataireID, structureID)
            .stream()
            .map(paquetSoinUnitePrestationMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }*/

    /**
     * Get all the UnitePrestation by Structure.
     *
     * @param typeStructureId the id of the structure
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<PaquetSoinUnitePrestationDTO> getUnitePrestationByStructure(Long typeStructureId, Pageable pageable) {
        log.debug("Request to get List of UnitePrestation by structure : {}", typeStructureId);
        return paquetSoinUnitePrestationRepository
            .getUnitePrestationByTypeStructure(typeStructureId, pageable)
            .map(paquetSoinUnitePrestationMapper::toDto);
    }


    /**
     * Get  get paquetSoinService  by paquetSoinServiceIds.
     *
     * @param paquetSoinUnitePrestationIds the ids of the paquetSoin
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<PaquetSoinUnitePrestationDTO> getPaquetSoinUnitePrestationByIds(List<Long> paquetSoinUnitePrestationIds) {
        log.debug("Request to get PaquetSoin  by paquetSoinIds : {}", paquetSoinUnitePrestationIds);
        return paquetSoinUnitePrestationRepository.getPaquetSoinServiceByIds(paquetSoinUnitePrestationIds).stream()
            .map(paquetSoinUnitePrestationMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     * Get  get paquetSoinService  by paquetSoinServiceIds.
     *
     * @param paquetSoinUnitePrestationIds the ids of the paquetSoin
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<PaquetSoinUnitePrestationDTO> getPaquetSoinUnitePrestationByPaquetIds(List<Long> paquetBenIds) {
        log.debug("Request to get PaquetSoin Service offert  by paquetSoinIds : {}", paquetBenIds);
        return paquetSoinUnitePrestationRepository.getPaquetSoinUnitePrestationByPaquetIds(paquetBenIds).stream()
            .map(paquetSoinUnitePrestationMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }



    /**
     * Get all the UnitePrestation by pour la version offline.
     *
     * @param structureId the id of the PaquetSoin
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<Long> getUnitePrestationByStructure(Long structureId) {
        log.debug("Request to get List of UnitePrestation by structure : {}", structureId);
        return paquetSoinUnitePrestationRepository
            .getUnitePrestationsupByStructure(structureId);
    }
}
