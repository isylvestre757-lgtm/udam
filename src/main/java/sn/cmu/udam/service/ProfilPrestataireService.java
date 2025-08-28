package sn.cmu.udam.service;

import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.cmu.udam.domain.ProfilPrestataire;
import sn.cmu.udam.repository.ProfilPrestataireRepository;
import sn.cmu.udam.service.dto.ProfilPrestataireDTO;
import sn.cmu.udam.service.mapper.ProfilPrestataireMapper;

/**
 * Service Implementation for managing {@link ProfilPrestataire}.
 */
@Service
@Transactional
public class ProfilPrestataireService {

    private final Logger log = LoggerFactory.getLogger(ProfilPrestataireService.class);

    private final ProfilPrestataireRepository profilPrestataireRepository;

    private final ProfilPrestataireMapper profilPrestataireMapper;

    public ProfilPrestataireService(
        ProfilPrestataireRepository profilPrestataireRepository,
        ProfilPrestataireMapper profilPrestataireMapper
    ) {
        this.profilPrestataireRepository = profilPrestataireRepository;
        this.profilPrestataireMapper = profilPrestataireMapper;
    }

    /**
     * Save a profilPrestataire.
     *
     * @param profilPrestataireDTO the entity to save.
     * @return the persisted entity.
     */
    public ProfilPrestataireDTO save(ProfilPrestataireDTO profilPrestataireDTO) {
        log.debug("Request to save ProfilPrestataire : {}", profilPrestataireDTO);
        ProfilPrestataire profilPrestataire = profilPrestataireMapper.toEntity(profilPrestataireDTO);
        profilPrestataire = profilPrestataireRepository.save(profilPrestataire);
        return profilPrestataireMapper.toDto(profilPrestataire);
    }

    /**
     * Partially update a profilPrestataire.
     *
     * @param profilPrestataireDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<ProfilPrestataireDTO> partialUpdate(ProfilPrestataireDTO profilPrestataireDTO) {
        log.debug("Request to partially update ProfilPrestataire : {}", profilPrestataireDTO);

        return profilPrestataireRepository
            .findById(profilPrestataireDTO.getId())
            .map(
                existingProfilPrestataire -> {
                    profilPrestataireMapper.partialUpdate(existingProfilPrestataire, profilPrestataireDTO);
                    return existingProfilPrestataire;
                }
            )
            .map(profilPrestataireRepository::save)
            .map(profilPrestataireMapper::toDto);
    }

    /**
     * Get all the profilPrestataires.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<ProfilPrestataireDTO> findAll(Pageable pageable) {
        log.debug("Request to get all ProfilPrestataires");
        return profilPrestataireRepository.findAll(pageable).map(profilPrestataireMapper::toDto);
    }

    /**
     * Get one profilPrestataire by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<ProfilPrestataireDTO> findOne(Long id) {
        log.debug("Request to get ProfilPrestataire : {}", id);
        return profilPrestataireRepository.findById(id).map(profilPrestataireMapper::toDto);
    }

    /**
     * Delete the profilPrestataire by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        log.debug("Request to delete ProfilPrestataire : {}", id);
        profilPrestataireRepository.deleteById(id);
    }
}
