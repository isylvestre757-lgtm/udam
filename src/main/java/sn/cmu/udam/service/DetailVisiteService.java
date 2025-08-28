package sn.cmu.udam.service;

import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.cmu.udam.domain.DetailVisite;
import sn.cmu.udam.repository.DetailVisiteRepository;
import sn.cmu.udam.service.dto.DetailVisiteDTO;
import sn.cmu.udam.service.mapper.DetailVisiteMapper;

/**
 * Service Implementation for managing {@link DetailVisite}.
 */
@Service
@Transactional
public class DetailVisiteService {

    private final Logger log = LoggerFactory.getLogger(DetailVisiteService.class);

    private final DetailVisiteRepository detailVisiteRepository;

    private final DetailVisiteMapper detailVisiteMapper;

    public DetailVisiteService(DetailVisiteRepository detailVisiteRepository, DetailVisiteMapper detailVisiteMapper) {
        this.detailVisiteRepository = detailVisiteRepository;
        this.detailVisiteMapper = detailVisiteMapper;
    }

    /**
     * Save a detailVisite.
     *
     * @param detailVisiteDTO the entity to save.
     * @return the persisted entity.
     */
    public DetailVisiteDTO save(DetailVisiteDTO detailVisiteDTO) {
        log.debug("Request to save DetailVisite : {}", detailVisiteDTO);
        DetailVisite detailVisite = detailVisiteMapper.toEntity(detailVisiteDTO);
        detailVisite = detailVisiteRepository.save(detailVisite);
        return detailVisiteMapper.toDto(detailVisite);
    }

    /**
     * Partially update a detailVisite.
     *
     * @param detailVisiteDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<DetailVisiteDTO> partialUpdate(DetailVisiteDTO detailVisiteDTO) {
        log.debug("Request to partially update DetailVisite : {}", detailVisiteDTO);

        return detailVisiteRepository
            .findById(detailVisiteDTO.getId())
            .map(
                existingDetailVisite -> {
                    detailVisiteMapper.partialUpdate(existingDetailVisite, detailVisiteDTO);
                    return existingDetailVisite;
                }
            )
            .map(detailVisiteRepository::save)
            .map(detailVisiteMapper::toDto);
    }

    /**
     * Get all the detailVisites.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<DetailVisiteDTO> findAll(Pageable pageable) {
        log.debug("Request to get all DetailVisites");
        return detailVisiteRepository.findAll(pageable).map(detailVisiteMapper::toDto);
    }

    /**
     * Get one detailVisite by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<DetailVisiteDTO> findOne(Long id) {
        log.debug("Request to get DetailVisite : {}", id);
        return detailVisiteRepository.findById(id).map(detailVisiteMapper::toDto);
    }

    /**
     * Delete the detailVisite by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        log.debug("Request to delete DetailVisite : {}", id);
        detailVisiteRepository.deleteById(id);
    }
}
