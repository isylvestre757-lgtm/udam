package sn.cmu.udam.service;

import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.cmu.udam.domain.DetailConvention;
import sn.cmu.udam.repository.DetailConventionRepository;
import sn.cmu.udam.service.dto.DetailConventionDTO;
import sn.cmu.udam.service.mapper.DetailConventionMapper;

/**
 * Service Implementation for managing {@link DetailConvention}.
 */
@Service
@Transactional
public class DetailConventionService {

    private final Logger log = LoggerFactory.getLogger(DetailConventionService.class);

    private final DetailConventionRepository detailConventionRepository;

    private final DetailConventionMapper detailConventionMapper;

    public DetailConventionService(DetailConventionRepository detailConventionRepository, DetailConventionMapper detailConventionMapper) {
        this.detailConventionRepository = detailConventionRepository;
        this.detailConventionMapper = detailConventionMapper;
    }

    /**
     * Save a detailConvention.
     *
     * @param detailConventionDTO the entity to save.
     * @return the persisted entity.
     */
    public DetailConventionDTO save(DetailConventionDTO detailConventionDTO) {
        log.debug("Request to save DetailConvention : {}", detailConventionDTO);
        DetailConvention detailConvention = detailConventionMapper.toEntity(detailConventionDTO);
        detailConvention = detailConventionRepository.save(detailConvention);
        return detailConventionMapper.toDto(detailConvention);
    }

    /**
     * Partially update a detailConvention.
     *
     * @param detailConventionDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<DetailConventionDTO> partialUpdate(DetailConventionDTO detailConventionDTO) {
        log.debug("Request to partially update DetailConvention : {}", detailConventionDTO);

        return detailConventionRepository
            .findById(detailConventionDTO.getId())
            .map(
                existingDetailConvention -> {
                    detailConventionMapper.partialUpdate(existingDetailConvention, detailConventionDTO);
                    return existingDetailConvention;
                }
            )
            .map(detailConventionRepository::save)
            .map(detailConventionMapper::toDto);
    }

    /**
     * Get all the detailConventions.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<DetailConventionDTO> findAll(Pageable pageable) {
        log.debug("Request to get all DetailConventions");
        return detailConventionRepository.findAll(pageable).map(detailConventionMapper::toDto);
    }

    /**
     * Get one detailConvention by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<DetailConventionDTO> findOne(Long id) {
        log.debug("Request to get DetailConvention : {}", id);
        return detailConventionRepository.findById(id).map(detailConventionMapper::toDto);
    }

    /**
     * Delete the detailConvention by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        log.debug("Request to delete DetailConvention : {}", id);
        detailConventionRepository.deleteById(id);
    }
}
