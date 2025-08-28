package sn.cmu.udam.service;

import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.cmu.udam.domain.TypeGroupe;
import sn.cmu.udam.repository.TypeGroupeRepository;
import sn.cmu.udam.service.dto.TypeGroupeDTO;
import sn.cmu.udam.service.mapper.TypeGroupeMapper;

/**
 * Service Implementation for managing {@link TypeGroupe}.
 */
@Service
@Transactional
public class TypeGroupeService {

    private final Logger log = LoggerFactory.getLogger(TypeGroupeService.class);

    private final TypeGroupeRepository typeGroupeRepository;

    private final TypeGroupeMapper typeGroupeMapper;

    public TypeGroupeService(TypeGroupeRepository typeGroupeRepository, TypeGroupeMapper typeGroupeMapper) {
        this.typeGroupeRepository = typeGroupeRepository;
        this.typeGroupeMapper = typeGroupeMapper;
    }

    /**
     * Save a typeGroupe.
     *
     * @param typeGroupeDTO the entity to save.
     * @return the persisted entity.
     */
    public TypeGroupeDTO save(TypeGroupeDTO typeGroupeDTO) {
        log.debug("Request to save TypeGroupe : {}", typeGroupeDTO);
        TypeGroupe typeGroupe = typeGroupeMapper.toEntity(typeGroupeDTO);
        typeGroupe = typeGroupeRepository.save(typeGroupe);
        return typeGroupeMapper.toDto(typeGroupe);
    }

    /**
     * Partially update a typeGroupe.
     *
     * @param typeGroupeDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<TypeGroupeDTO> partialUpdate(TypeGroupeDTO typeGroupeDTO) {
        log.debug("Request to partially update TypeGroupe : {}", typeGroupeDTO);

        return typeGroupeRepository
            .findById(typeGroupeDTO.getId())
            .map(
                existingTypeGroupe -> {
                    typeGroupeMapper.partialUpdate(existingTypeGroupe, typeGroupeDTO);
                    return existingTypeGroupe;
                }
            )
            .map(typeGroupeRepository::save)
            .map(typeGroupeMapper::toDto);
    }

    /**
     * Get all the typeGroupes.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<TypeGroupeDTO> findAll(Pageable pageable) {
        log.debug("Request to get all TypeGroupes");
        return typeGroupeRepository.findAll(pageable).map(typeGroupeMapper::toDto);
    }

    /**
     * Get one typeGroupe by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<TypeGroupeDTO> findOne(Long id) {
        log.debug("Request to get TypeGroupe : {}", id);
        return typeGroupeRepository.findById(id).map(typeGroupeMapper::toDto);
    }

    /**
     * Delete the typeGroupe by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        log.debug("Request to delete TypeGroupe : {}", id);
        typeGroupeRepository.deleteById(id);
    }

@Transactional(readOnly = true)
public Page<TypeGroupeDTO> findByMotCles(
    Long structureId,
    String motCles,
    Pageable pageable
) {
    log.debug("Request to get list type groupes By motCles ");

    return typeGroupeRepository
        .findByMotCles(structureId, motCles, pageable)
        .map(typeGroupeMapper::toDto);
}



}
