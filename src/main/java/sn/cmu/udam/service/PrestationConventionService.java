package sn.cmu.udam.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.cmu.udam.domain.PrestationConvention;
import sn.cmu.udam.repository.PrestationConventionRepository;
import sn.cmu.udam.service.dto.PrestationConventionDTO;
import sn.cmu.udam.service.mapper.ForfaitPrestationMapper;
import sn.cmu.udam.service.mapper.PrestationConventionMapper;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service Implementation for managing PrestationConvention.
 */
@Service
@Transactional
public class PrestationConventionService {

    private final Logger log = LoggerFactory.getLogger(PrestationConventionService.class);

    private final PrestationConventionRepository prestationConventionRepository;

    private final PrestationConventionMapper prestationConventionMapper;

    private final ForfaitPrestationMapper forfaitPrestationMapper;

    public PrestationConventionService(PrestationConventionRepository prestationConventionRepository,
                                       PrestationConventionMapper prestationConventionMapper,
                                       ForfaitPrestationMapper forfaitPrestationMapper) {
        this.prestationConventionRepository = prestationConventionRepository;
        this.prestationConventionMapper = prestationConventionMapper;
        this.forfaitPrestationMapper = forfaitPrestationMapper;
    }

    /**
     * Save a prestationConvention.
     *
     * @param prestationConventionDTO the entity to save
     * @return the persisted entity
     */
    public PrestationConventionDTO save(PrestationConventionDTO prestationConventionDTO) {
        log.debug("Request to save prestationConvention : {}", prestationConventionDTO);
        PrestationConvention prestationConvention = prestationConventionMapper.toEntity(prestationConventionDTO);
        prestationConvention = prestationConventionRepository.save(prestationConvention);
        return prestationConventionMapper.toDto(prestationConvention);
    }

    /**
     * Get all the prestationConventions.
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<PrestationConventionDTO> findAll(Pageable pageable) {
        log.debug("Request to get all prestationConventions");
        return prestationConventionRepository.findAll(pageable)
            .map(prestationConventionMapper::toDto);
    }





    /**
     * Get one prestationConvention by id.
     *
     * @param id the id of the entity
     * @return the entity
     */
    @Transactional(readOnly = true)
    public Optional<PrestationConventionDTO> findOne(Long id) {
        log.debug("Request to get prestationConvention : {}", id);
        return prestationConventionRepository.findById(id)
            .map(prestationConventionMapper::toDto);
    }

    /**
     * Delete the prestationConvention by id.
     *
     * @param id the id of the entity
     */
    public void delete(Long id) {
        log.debug("Request to delete prestationConvention : {}", id);        prestationConventionRepository.deleteById(id);
    }

    /**
     * Get page of Prestation by conventionId.
     *
     * @param conventionId the id of the Forfait
     * @return the page of entities
     */
    @Transactional(readOnly = true)
    public Page<PrestationConventionDTO> getPrestationByConventionDetails(Long conventionId, Pageable pageable) {
        log.debug("Request to get List of Prestation by Convention : {}", conventionId);
        return prestationConventionRepository.getPrestationByConventionDetails(conventionId, pageable)
            .map(prestationConventionMapper::toDto);
        //.map(prestationConventionMapper::toDto);
    }

    /**
     * Get all the Prestation by Convention.
     *
     * @param conventionId the id of the Convention
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<PrestationConventionDTO> getPrestationByConventions(Long conventionId) {
        log.debug("Request to get List of Prestation by Conventions : {}", conventionId);
        return prestationConventionRepository.getPrestationByConventions(conventionId).stream()
            .map(prestationConventionMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }
    /**
     * Get all the ForfaitsPrestation by Convention and ServicesIDs.
     *
     * @param conventionId the id of the Convention and ServicesIDs
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<PrestationConventionDTO> getForfaitPrestationByConvention(Long conventionId) {
        log.debug("Request to get List of ForfaitPrestation by Conventions and servicesIDs : {}",conventionId);
        return prestationConventionRepository.getForfaitPrestationByConvention(conventionId).stream()
            .map(prestationConventionMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }









    /**
     * Get all the Prestation by Convention.
     *
     * @param conventionId the id of the Convention
     * @return the list of entities
     */
  /*  @Transactional(readOnly = true)
    public List<Long> getPrestationByConvention(Long conventionId) {
        log.debug("Request to get List of Prestation by Conventions : {}", conventionId);
        return prestationConventionRepository.getListIdPrestationsByConvention(conventionId) ;
    }*/


}
