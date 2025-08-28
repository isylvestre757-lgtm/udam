package sn.cmu.udam.service;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.cmu.udam.domain.Relation;
import sn.cmu.udam.repository.RelationRepository;
import sn.cmu.udam.service.dto.RelationDTO;
import java.util.stream.Collectors;
import sn.cmu.udam.service.mapper.RelationMapper;

/**
 * Service Implementation for managing {@link Relation}.
 */
@Service
@Transactional
public class RelationService {

    private final Logger log = LoggerFactory.getLogger(RelationService.class);

    private final RelationRepository relationRepository;

    private final RelationMapper relationMapper;

    public RelationService(RelationRepository relationRepository, RelationMapper relationMapper) {
        this.relationRepository = relationRepository;
        this.relationMapper = relationMapper;
    }

    /**
     * Save a relation.
     *
     * @param relationDTO the entity to save.
     * @return the persisted entity.
     */
    public RelationDTO save(RelationDTO relationDTO) {
        log.debug("Request to save Relation : {}", relationDTO);
        Relation relation = relationMapper.toEntity(relationDTO);
        relation = relationRepository.save(relation);
        return relationMapper.toDto(relation);
    }

    /**
     * Partially update a relation.
     *
     * @param relationDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<RelationDTO> partialUpdate(RelationDTO relationDTO) {
        log.debug("Request to partially update Relation : {}", relationDTO);

        return relationRepository
            .findById(relationDTO.getId())
            .map(
                existingRelation -> {
                    relationMapper.partialUpdate(existingRelation, relationDTO);
                    return existingRelation;
                }
            )
            .map(relationRepository::save)
            .map(relationMapper::toDto);
    }

    /**
     * Get all the relations.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<RelationDTO> findAll(Pageable pageable) {
        log.debug("Request to get all Relations");
        return relationRepository.findAll(pageable).map(relationMapper::toDto);
    }

    /**
     * Get one relation by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<RelationDTO> findOne(Long id) {
        log.debug("Request to get Relation : {}", id);
        return relationRepository.findById(id).map(relationMapper::toDto);
    }

    public Optional<RelationDTO> findByCode(String code){

        log.debug("Request to get Relation : {}", code);
        return relationRepository.findByCode(code).map(relationMapper::toDto);

    }

    public Optional<RelationDTO> findByLibelle(String libelle){

        log.debug("Request to get Relation : {}", libelle);
        return relationRepository.findByLibelle(libelle).map(relationMapper::toDto);

    }

    @Transactional(readOnly = true)
    public List<RelationDTO> nbreRelation() {
        return relationRepository.nbreRelation().stream()
            .map(relationMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }


/**
     * Delete the relation by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        log.debug("Request to delete Relation : {}", id);
        relationRepository.deleteById(id);
    }
}
