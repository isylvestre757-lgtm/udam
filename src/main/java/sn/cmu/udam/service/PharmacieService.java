package sn.cmu.udam.service;

import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.cmu.udam.domain.Pharmacie;
import sn.cmu.udam.repository.PharmacieRepository;
import sn.cmu.udam.service.dto.PharmacieDTO;
import sn.cmu.udam.service.mapper.PharmacieMapper;

/**
 * Service Implementation for managing {@link Pharmacie}.
 */
@Service
@Transactional
public class PharmacieService {

    private final Logger log = LoggerFactory.getLogger(PharmacieService.class);

    private final PharmacieRepository pharmacieRepository;

    private final PharmacieMapper pharmacieMapper;

    public PharmacieService(PharmacieRepository pharmacieRepository, PharmacieMapper pharmacieMapper) {
        this.pharmacieRepository = pharmacieRepository;
        this.pharmacieMapper = pharmacieMapper;
    }

    /**
     * Save a pharmacie.
     *
     * @param pharmacieDTO the entity to save.
     * @return the persisted entity.
     */
    public PharmacieDTO save(PharmacieDTO pharmacieDTO) {
        log.debug("Request to save Pharmacie : {}", pharmacieDTO);
        Pharmacie pharmacie = pharmacieMapper.toEntity(pharmacieDTO);
        pharmacie = pharmacieRepository.save(pharmacie);
        return pharmacieMapper.toDto(pharmacie);
    }

    /**
     * Partially update a pharmacie.
     *
     * @param pharmacieDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<PharmacieDTO> partialUpdate(PharmacieDTO pharmacieDTO) {
        log.debug("Request to partially update Pharmacie : {}", pharmacieDTO);

        return pharmacieRepository
            .findById(pharmacieDTO.getId())
            .map(
                existingPharmacie -> {
                    pharmacieMapper.partialUpdate(existingPharmacie, pharmacieDTO);
                    return existingPharmacie;
                }
            )
            .map(pharmacieRepository::save)
            .map(pharmacieMapper::toDto);
    }

    /**
     * Get all the pharmacies.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<PharmacieDTO> findAll(Pageable pageable) {
        log.debug("Request to get all Pharmacies");
        return pharmacieRepository.findAll(pageable).map(pharmacieMapper::toDto);
    }

    /**
     * Get one pharmacie by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<PharmacieDTO> findOne(Long id) {
        log.debug("Request to get Pharmacie : {}", id);
        return pharmacieRepository.findById(id).map(pharmacieMapper::toDto);
    }

    /**
     * Delete the pharmacie by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        log.debug("Request to delete Pharmacie : {}", id);
        pharmacieRepository.deleteById(id);
    }
}
