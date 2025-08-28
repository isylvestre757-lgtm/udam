package sn.cmu.udam.service;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.cmu.udam.domain.Historique;
import sn.cmu.udam.repository.HistoriqueRepository;
import sn.cmu.udam.service.dto.HistoriqueDTO;
import sn.cmu.udam.service.mapper.HistoriqueMapper;

/**
 * Service Implementation for managing {@link Historique}.
 */
@Service
@Transactional
public class HistoriqueService {

    private final Logger log = LoggerFactory.getLogger(HistoriqueService.class);

    private final HistoriqueRepository historiqueRepository;

    private final HistoriqueMapper historiqueMapper;

    public HistoriqueService(HistoriqueRepository historiqueRepository, HistoriqueMapper historiqueMapper) {
        this.historiqueRepository = historiqueRepository;
        this.historiqueMapper = historiqueMapper;
    }

    /**
     * Save a historique.
     *
     * @param historiqueDTO the entity to save.
     * @return the persisted entity.
     */
    public HistoriqueDTO save(HistoriqueDTO historiqueDTO) {
        log.debug("Request to save Historique : {}", historiqueDTO);
        Historique historique = historiqueMapper.toEntity(historiqueDTO);
        historique = historiqueRepository.save(historique);
        return historiqueMapper.toDto(historique);
    }

    /**
     * Partially update a historique.
     *
     * @param historiqueDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<HistoriqueDTO> partialUpdate(HistoriqueDTO historiqueDTO) {
        log.debug("Request to partially update Historique : {}", historiqueDTO);

        return historiqueRepository
            .findById(historiqueDTO.getId())
            .map(
                existingHistorique -> {
                    historiqueMapper.partialUpdate(existingHistorique, historiqueDTO);
                    return existingHistorique;
                }
            )
            .map(historiqueRepository::save)
            .map(historiqueMapper::toDto);
    }

    /**
     * Get all the historiques.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<HistoriqueDTO> findAll(Pageable pageable) {
        log.debug("Request to get all Historiques");
        return historiqueRepository.findAll(pageable).map(historiqueMapper::toDto);
    }

    /**
     * Get one historique by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<HistoriqueDTO> findOne(Long id) {
        log.debug("Request to get Historique : {}", id);
        return historiqueRepository.findById(id).map(historiqueMapper::toDto);
    }

    /**
     * Delete the historique by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        log.debug("Request to delete Historique : {}", id);
        historiqueRepository.deleteById(id);
    }



    /**
     * Get all the Historique By beneficiaireId.
     *
     * @param beneficiaireId
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<HistoriqueDTO> findByBeneficiaireId(Long beneficiaireId) {
        return historiqueRepository
            .findHistoriqueByBeneficiaireId(beneficiaireId)
            .stream()
            .map(historiqueMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }
}
