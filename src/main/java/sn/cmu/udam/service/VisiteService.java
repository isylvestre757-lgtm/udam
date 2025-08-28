package sn.cmu.udam.service;

import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.cmu.udam.domain.Visite;
import sn.cmu.udam.repository.VisiteRepository;
import sn.cmu.udam.service.dto.VisiteDTO;
import sn.cmu.udam.service.mapper.VisiteMapper;

/**
 * Service Implementation for managing {@link Visite}.
 */
@Service
@Transactional
public class VisiteService {

    private final Logger log = LoggerFactory.getLogger(VisiteService.class);

    private final VisiteRepository visiteRepository;

    private final VisiteMapper visiteMapper;

    public VisiteService(VisiteRepository visiteRepository, VisiteMapper visiteMapper) {
        this.visiteRepository = visiteRepository;
        this.visiteMapper = visiteMapper;
    }

    /**
     * Save a visite.
     *
     * @param visiteDTO the entity to save.
     * @return the persisted entity.
     */
    public VisiteDTO save(VisiteDTO visiteDTO) {
        log.debug("Request to save Visite : {}", visiteDTO);
        Visite visite = visiteMapper.toEntity(visiteDTO);
        visite = visiteRepository.save(visite);
        return visiteMapper.toDto(visite);
    }

    /**
     * Partially update a visite.
     *
     * @param visiteDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<VisiteDTO> partialUpdate(VisiteDTO visiteDTO) {
        log.debug("Request to partially update Visite : {}", visiteDTO);

        return visiteRepository
            .findById(visiteDTO.getId())
            .map(
                existingVisite -> {
                    visiteMapper.partialUpdate(existingVisite, visiteDTO);
                    return existingVisite;
                }
            )
            .map(visiteRepository::save)
            .map(visiteMapper::toDto);
    }

    /**
     * Get all the visites.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<VisiteDTO> findAll(Pageable pageable) {
        log.debug("Request to get all Visites");
        return visiteRepository.findAll(pageable).map(visiteMapper::toDto);
    }

    /**
     * Get one visite by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<VisiteDTO> findOne(Long id) {
        log.debug("Request to get Visite : {}", id);
        return visiteRepository.findById(id).map(visiteMapper::toDto);
    }

    /**
     * Delete the visite by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        log.debug("Request to delete Visite : {}", id);
        visiteRepository.deleteById(id);
    }
}
