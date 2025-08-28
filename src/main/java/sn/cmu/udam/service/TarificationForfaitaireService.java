package sn.cmu.udam.service;

import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.cmu.udam.domain.TarificationForfaitaire;
import sn.cmu.udam.repository.TarificationForfaitaireRepository;
import sn.cmu.udam.service.dto.TarificationForfaitaireDTO;
import sn.cmu.udam.service.mapper.TarificationForfaitaireMapper;

/**
 * Service Implementation for managing {@link TarificationForfaitaire}.
 */
@Service
@Transactional
public class TarificationForfaitaireService {

    private final Logger log = LoggerFactory.getLogger(TarificationForfaitaireService.class);

    private final TarificationForfaitaireRepository tarificationForfaitaireRepository;

    private final TarificationForfaitaireMapper tarificationForfaitaireMapper;

    public TarificationForfaitaireService(
        TarificationForfaitaireRepository tarificationForfaitaireRepository,
        TarificationForfaitaireMapper tarificationForfaitaireMapper
    ) {
        this.tarificationForfaitaireRepository = tarificationForfaitaireRepository;
        this.tarificationForfaitaireMapper = tarificationForfaitaireMapper;
    }

    /**
     * Save a tarificationForfaitaire.
     *
     * @param tarificationForfaitaireDTO the entity to save.
     * @return the persisted entity.
     */
    public TarificationForfaitaireDTO save(TarificationForfaitaireDTO tarificationForfaitaireDTO) {
        log.debug("Request to save TarificationForfaitaire : {}", tarificationForfaitaireDTO);
        TarificationForfaitaire tarificationForfaitaire = tarificationForfaitaireMapper.toEntity(tarificationForfaitaireDTO);
        tarificationForfaitaire = tarificationForfaitaireRepository.save(tarificationForfaitaire);
        return tarificationForfaitaireMapper.toDto(tarificationForfaitaire);
    }

    /**
     * Partially update a tarificationForfaitaire.
     *
     * @param tarificationForfaitaireDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<TarificationForfaitaireDTO> partialUpdate(TarificationForfaitaireDTO tarificationForfaitaireDTO) {
        log.debug("Request to partially update TarificationForfaitaire : {}", tarificationForfaitaireDTO);

        return tarificationForfaitaireRepository
            .findById(tarificationForfaitaireDTO.getId())
            .map(
                existingTarificationForfaitaire -> {
                    tarificationForfaitaireMapper.partialUpdate(existingTarificationForfaitaire, tarificationForfaitaireDTO);
                    return existingTarificationForfaitaire;
                }
            )
            .map(tarificationForfaitaireRepository::save)
            .map(tarificationForfaitaireMapper::toDto);
    }

    /**
     * Get all the tarificationForfaitaires.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<TarificationForfaitaireDTO> findAll(Pageable pageable) {
        log.debug("Request to get all TarificationForfaitaires");
        return tarificationForfaitaireRepository.findAll(pageable).map(tarificationForfaitaireMapper::toDto);
    }

    /**
     * Get one tarificationForfaitaire by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<TarificationForfaitaireDTO> findOne(Long id) {
        log.debug("Request to get TarificationForfaitaire : {}", id);
        return tarificationForfaitaireRepository.findById(id).map(tarificationForfaitaireMapper::toDto);
    }

    /**
     * Delete the tarificationForfaitaire by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        log.debug("Request to delete TarificationForfaitaire : {}", id);
        tarificationForfaitaireRepository.deleteById(id);
    }
}
