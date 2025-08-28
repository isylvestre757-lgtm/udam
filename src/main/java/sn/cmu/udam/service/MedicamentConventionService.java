package sn.cmu.udam.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.cmu.udam.domain.MedicamentConvention;
import sn.cmu.udam.repository.MedicamentConventionRepository;
import sn.cmu.udam.service.dto.MedicamentConventionDTO;
import sn.cmu.udam.service.mapper.ForfaitMedicamentMapper;
import sn.cmu.udam.service.mapper.MedicamentConventionMapper;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service Implementation for managing MedicamentConvention.
 */
@Service
@Transactional
public class MedicamentConventionService {

    private final Logger log = LoggerFactory.getLogger(MedicamentConventionService.class);

    private final MedicamentConventionRepository medicamentConventionRepository;

    private final MedicamentConventionMapper medicamentConventionMapper;

    private final ForfaitMedicamentMapper forfaitMedicamentMapper;

    public MedicamentConventionService(
        MedicamentConventionRepository medicamentConventionRepository,
        MedicamentConventionMapper medicamentConventionMapper,
        ForfaitMedicamentMapper forfaitMedicamentMapper) {
        this.medicamentConventionRepository = medicamentConventionRepository;
        this.medicamentConventionMapper = medicamentConventionMapper;
        this.forfaitMedicamentMapper = forfaitMedicamentMapper;
    }

    /**
     * Save a medicamentConvention.
     *
     * @param medicamentConventionDTO the entity to save
     * @return the persisted entity
     */
    public MedicamentConventionDTO save(MedicamentConventionDTO medicamentConventionDTO) {
        log.debug("Request to save MedicamentConvention : {}", medicamentConventionDTO);
        MedicamentConvention medicamentConvention = medicamentConventionMapper.toEntity(medicamentConventionDTO);
        medicamentConvention = medicamentConventionRepository.save(medicamentConvention);
        return medicamentConventionMapper.toDto(medicamentConvention);
    }

    /**
     * Get all the medicamentConventions.
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<MedicamentConventionDTO> findAll(Pageable pageable) {
        log.debug("Request to get all MedicamentConventions");
        return medicamentConventionRepository.findAll(pageable)
            .map(medicamentConventionMapper::toDto);
    }





    /**
     * Get one medicamentConvention by id.
     *
     * @param id the id of the entity
     * @return the entity
     */
    @Transactional(readOnly = true)
    public Optional<MedicamentConventionDTO> findOne(Long id) {
        log.debug("Request to get MedicamentConvention : {}", id);
        return medicamentConventionRepository.findById(id)
            .map(medicamentConventionMapper::toDto);
    }

    /**
     * Delete the medicamentConvention by id.
     *
     * @param id the id of the entity
     */
    public void delete(Long id) {
        log.debug("Request to delete MedicamentConvention : {}", id);
        medicamentConventionRepository.deleteById(id);
    }

    /**
     * Get page of Medicament by conventionId.
     *
     * @param conventionId the id of the Forfait
     * @return the page of entities
     */
    @Transactional(readOnly = true)
    public Page<MedicamentConventionDTO> getMedicamentByConventionDetails(Long conventionId, Pageable pageable) {
        log.debug("Request to get List of Medicament by Convention : {}", conventionId);
        return medicamentConventionRepository.getMedicamentByConventionDetails(conventionId, pageable)
            .map(medicamentConventionMapper::toDto);
        //.map(medicamentConventionMapper::toDto);
    }

    /**
     * Get all the Medicament by Convention.
     *
     * @param conventionId the id of the Convention
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<MedicamentConventionDTO> getMedicamentByConventions(Long conventionId) {
        log.debug("Request to get List of Medicament by Conventions : {}", conventionId);
        return medicamentConventionRepository.getMedicamentByConventions(conventionId).stream()
            .map(medicamentConventionMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }
    /**
     * Get all the ForfaitMedicament by Convention and ServicesIDs.
     *
     * @param conventionId the id of the Convention and ServicesIDs
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<MedicamentConventionDTO> getForfaitMedicamentByConvention(Long conventionId) {
        log.debug("Request to get List of ForfaitMedicament by Conventions and servicesIDs : {}",conventionId);
        return medicamentConventionRepository.getForfaitMedicamentByConvention(conventionId).stream()
            .map(medicamentConventionMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }









    /**
     * Get all the ServiceOffert by Convention.
     *
     * @param conventionId the id of the Convention
     * @return the list of entities
     */
  /*  @Transactional(readOnly = true)
    public List<Long> getServiceOffertByConvention(Long conventionId) {
        log.debug("Request to get List of ServiceOffert by Conventions : {}", conventionId);
        return medicamentConventionRepository.getListIdServiceOffertsByConvention(conventionId) ;
    }*/


}
