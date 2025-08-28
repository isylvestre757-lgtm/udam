package sn.cmu.udam.service;

import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.cmu.udam.domain.TypeCotisation;
import sn.cmu.udam.repository.TypeCotisationRepository;
import sn.cmu.udam.service.dto.TypeCotisationDTO;
import sn.cmu.udam.service.mapper.TypeCotisationMapper;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Service Implementation for managing {@link TypeCotisation}.
 */
@Service
@Transactional
public class TypeCotisationService {

    private final Logger log = LoggerFactory.getLogger(TypeCotisationService.class);

    private final TypeCotisationRepository typeCotisationRepository;

    private final TypeCotisationMapper typeCotisationMapper;

    public TypeCotisationService(TypeCotisationRepository typeCotisationRepository, TypeCotisationMapper typeCotisationMapper) {
        this.typeCotisationRepository = typeCotisationRepository;
        this.typeCotisationMapper = typeCotisationMapper;
    }

    /**
     * Save a typeCotisation.
     *
     * @param typeCotisationDTO the entity to save.
     * @return the persisted entity.
     */
    public TypeCotisationDTO save(TypeCotisationDTO typeCotisationDTO) {
        log.debug("Request to save TypeCotisation : {}", typeCotisationDTO);
        TypeCotisation typeCotisation = typeCotisationMapper.toEntity(typeCotisationDTO);
        typeCotisation = typeCotisationRepository.save(typeCotisation);
        return typeCotisationMapper.toDto(typeCotisation);
    }

    /**
     * Partially update a typeCotisation.
     *
     * @param typeCotisationDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<TypeCotisationDTO> partialUpdate(TypeCotisationDTO typeCotisationDTO) {
        log.debug("Request to partially update TypeCotisation : {}", typeCotisationDTO);

        return typeCotisationRepository
            .findById(typeCotisationDTO.getId())
            .map(
                existingTypeCotisation -> {
                    typeCotisationMapper.partialUpdate(existingTypeCotisation, typeCotisationDTO);
                    return existingTypeCotisation;
                }
            )
            .map(typeCotisationRepository::save)
            .map(typeCotisationMapper::toDto);
    }

    /**
     * Get all the typeCotisations.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<TypeCotisationDTO> findAll(Pageable pageable) {
        log.debug("Request to get all TypeCotisations");
        return typeCotisationRepository.findAll(pageable).map(typeCotisationMapper::toDto);
    }

    /**
     * Get one typeCotisation by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<TypeCotisationDTO> findOne(Long id) {
        log.debug("Request to get TypeCotisation : {}", id);
        return typeCotisationRepository.findById(id).map(typeCotisationMapper::toDto);
    }


    @Transactional(readOnly = true)
    public Optional<TypeCotisationDTO> findOneByCode(String id) {
        log.debug("Request to get TypeCotisation : {}", id);
        return typeCotisationRepository.findByCode(id).map(typeCotisationMapper::toDto);
    }

    @Transactional(readOnly = true)
    public List<TypeCotisationDTO> nbreTCotisations() {
        return typeCotisationRepository.nbreTCotisations().stream()
            .map(typeCotisationMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     * Delete the typeCotisation by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        log.debug("Request to delete TypeCotisation : {}", id);
        typeCotisationRepository.deleteById(id);
    }
}
