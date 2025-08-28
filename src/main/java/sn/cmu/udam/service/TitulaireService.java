package sn.cmu.udam.service;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.cmu.udam.domain.Titulaire;
import sn.cmu.udam.service.dto.TitulaireDTO;
import sn.cmu.udam.service.mapper.TitulaireMapper;
import sn.cmu.udam.repository.TitulaireRepository;
import java.util.stream.Collectors;

/**
 * Service Implementation for managing {@link Titulaire}.
 */
@Service
@Transactional
public class TitulaireService {

    private final Logger log = LoggerFactory.getLogger(TitulaireService.class);

    private final TitulaireRepository titulaireRepository;

    private final TitulaireMapper titulaireMapper;


public TitulaireService(TitulaireRepository titulaireRepository,TitulaireMapper titulaireMapper) {
        this.titulaireRepository = titulaireRepository;
        this.titulaireMapper = titulaireMapper;
    }

    /**
     * Save a titulaire.
     *
     * @param titulaire the entity to save.
     * @return the persisted entity.
     */
  public TitulaireDTO save(TitulaireDTO titulaireDTO) {
    log.debug("Request to save titulaire : {}", titulaireDTO);
    Titulaire titulaire = titulaireMapper.toEntity(titulaireDTO);
    titulaire = titulaireRepository.save(titulaire);
    return titulaireMapper.toDto(titulaire);
}


/**
     * Partially update a titulaire.
     *
     * @param titulaire the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<Titulaire> partialUpdate(Titulaire titulaire) {
        log.debug("Request to partially update Titulaire : {}", titulaire);

        return titulaireRepository
            .findById(titulaire.getId())
            .map(
                existingTitulaire -> {
                    if (titulaire.getCode() != null) {
                        existingTitulaire.setCode(titulaire.getCode());
                    }

                    return existingTitulaire;
                }
            )
            .map(titulaireRepository::save);
    }

    /**
     * Get all the titulaires.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<Titulaire> findAll(Pageable pageable) {
        log.debug("Request to get all Titulaires");
        return titulaireRepository.findAll(pageable);
    }

    @Transactional(readOnly = true)
    public Optional<TitulaireDTO> findByName(String nom, String prenom, String telephone) {
        log.debug("Request to get  Titulaires by name , prenom and tel" , nom , prenom, telephone);
        return titulaireRepository.findByMotCles(nom,prenom,telephone).stream().findFirst().map(titulaireMapper::toDto);
    }

    @Transactional(readOnly = true)
    public List<TitulaireDTO> nbreTitulaire() {
        return titulaireRepository.nbreTitulaire().stream()
            .map(titulaireMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     * Get one titulaire by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<Titulaire> findOne(Long id) {
        log.debug("Request to get Titulaire : {}", id);
        return titulaireRepository.findById(id);
    }

    /**
     * Delete the titulaire by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        log.debug("Request to delete Titulaire : {}", id);
        titulaireRepository.deleteById(id);
    }
}
