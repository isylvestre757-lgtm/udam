package sn.cmu.udam.service;

import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.cmu.udam.domain.TypeTraitement;
import sn.cmu.udam.repository.TypeTraitementRepository;
import sn.cmu.udam.service.dto.TypeTraitementDTO;
import sn.cmu.udam.service.mapper.TypeTraitementMapper;

/**
 * Service Implementation for managing {@link TypeTraitement}.
 */
@Service
@Transactional
public class TypeTraitementService {

    private final Logger log = LoggerFactory.getLogger(TypeTraitementService.class);

    private final TypeTraitementRepository typeTraitementRepository;

    private final TypeTraitementMapper typeTraitementMapper;

    public TypeTraitementService(TypeTraitementRepository typeTraitementRepository, TypeTraitementMapper typeTraitementMapper) {
        this.typeTraitementRepository = typeTraitementRepository;
        this.typeTraitementMapper = typeTraitementMapper;
    }

    /**
     * Save a typeTraitement.
     *
     * @param typeTraitementDTO the entity to save.
     * @return the persisted entity.
     */
    public TypeTraitementDTO save(TypeTraitementDTO typeTraitementDTO) {
        log.debug("Request to save TypeTraitement : {}", typeTraitementDTO);
        TypeTraitement typeTraitement = typeTraitementMapper.toEntity(typeTraitementDTO);
        typeTraitement = typeTraitementRepository.save(typeTraitement);
        return typeTraitementMapper.toDto(typeTraitement);
    }

    /**
     * Partially update a typeTraitement.
     *
     * @param typeTraitementDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<TypeTraitementDTO> partialUpdate(TypeTraitementDTO typeTraitementDTO) {
        log.debug("Request to partially update TypeTraitement : {}", typeTraitementDTO);

        return typeTraitementRepository
            .findById(typeTraitementDTO.getId())
            .map(
                existingTypeTraitement -> {
                    typeTraitementMapper.partialUpdate(existingTypeTraitement, typeTraitementDTO);
                    return existingTypeTraitement;
                }
            )
            .map(typeTraitementRepository::save)
            .map(typeTraitementMapper::toDto);
    }

    /**
     * Get all the typeTraitements.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<TypeTraitementDTO> findAll(Pageable pageable) {
        log.debug("Request to get all TypeTraitements");
        return typeTraitementRepository.findAll(pageable).map(typeTraitementMapper::toDto);
    }

    /**
     * Get one typeTraitement by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<TypeTraitementDTO> findOne(Long id) {
        log.debug("Request to get TypeTraitement : {}", id);
        return typeTraitementRepository.findById(id).map(typeTraitementMapper::toDto);
    }

    /**
     * Delete the typeTraitement by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        log.debug("Request to delete TypeTraitement : {}", id);
        typeTraitementRepository.deleteById(id);
    }
}
