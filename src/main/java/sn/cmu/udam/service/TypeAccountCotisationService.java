package sn.cmu.udam.service;

import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.cmu.udam.domain.TypeAccountCotisation;
import sn.cmu.udam.repository.TypeAccountCotisationRepository;

/**
 * Service Implementation for managing {@link TypeAccountCotisation}.
 */
@Service
@Transactional
public class TypeAccountCotisationService {

    private final Logger log = LoggerFactory.getLogger(TypeAccountCotisationService.class);

    private final TypeAccountCotisationRepository typeAccountCotisationRepository;

    public TypeAccountCotisationService(TypeAccountCotisationRepository typeAccountCotisationRepository) {
        this.typeAccountCotisationRepository = typeAccountCotisationRepository;
    }

    /**
     * Save a typeAccountCotisation.
     *
     * @param typeAccountCotisation the entity to save.
     * @return the persisted entity.
     */
    public TypeAccountCotisation save(TypeAccountCotisation typeAccountCotisation) {
        log.debug("Request to save TypeAccountCotisation : {}", typeAccountCotisation);
        return typeAccountCotisationRepository.save(typeAccountCotisation);
    }

    /**
     * Partially update a typeAccountCotisation.
     *
     * @param typeAccountCotisation the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<TypeAccountCotisation> partialUpdate(TypeAccountCotisation typeAccountCotisation) {
        log.debug("Request to partially update TypeAccountCotisation : {}", typeAccountCotisation);

        return typeAccountCotisationRepository
            .findById(typeAccountCotisation.getId())
            .map(
                existingTypeAccountCotisation -> {
                    if (typeAccountCotisation.getCode() != null) {
                        existingTypeAccountCotisation.setCode(typeAccountCotisation.getCode());
                    }
                    if (typeAccountCotisation.getLibelle() != null) {
                        existingTypeAccountCotisation.setLibelle(typeAccountCotisation.getLibelle());
                    }

                    return existingTypeAccountCotisation;
                }
            )
            .map(typeAccountCotisationRepository::save);
    }

    /**
     * Get all the typeAccountCotisations.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<TypeAccountCotisation> findAll(Pageable pageable) {
        log.debug("Request to get all TypeAccountCotisations");
        return typeAccountCotisationRepository.findAll(pageable);
    }

    /**
     * Get one typeAccountCotisation by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<TypeAccountCotisation> findOne(Long id) {
        log.debug("Request to get TypeAccountCotisation : {}", id);
        return typeAccountCotisationRepository.findById(id);
    }

    /**
     * Delete the typeAccountCotisation by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        log.debug("Request to delete TypeAccountCotisation : {}", id);
        typeAccountCotisationRepository.deleteById(id);
    }
}
