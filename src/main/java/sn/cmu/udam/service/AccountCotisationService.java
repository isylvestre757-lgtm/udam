package sn.cmu.udam.service;

import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.cmu.udam.domain.AccountCotisation;
import sn.cmu.udam.repository.AccountCotisationRepository;
import sn.cmu.udam.service.dto.AccountCotisationDTO;
import sn.cmu.udam.service.mapper.AccountCotisationMapper;

/**
 * Service Implementation for managing {@link AccountCotisation}.
 */
@Service
@Transactional
public class AccountCotisationService {

    private final Logger log = LoggerFactory.getLogger(AccountCotisationService.class);

    private final AccountCotisationRepository accountCotisationRepository;

    private final AccountCotisationMapper accountCotisationMapper;

    public AccountCotisationService(
        AccountCotisationRepository accountCotisationRepository,
        AccountCotisationMapper accountCotisationMapper
    ) {
        this.accountCotisationRepository = accountCotisationRepository;
        this.accountCotisationMapper = accountCotisationMapper;
    }

    /**
     * Save a accountCotisation.
     *
     * @param accountCotisationDTO the entity to save.
     * @return the persisted entity.
     */
    public AccountCotisationDTO save(AccountCotisationDTO accountCotisationDTO) {
        log.debug("Request to save AccountCotisation : {}", accountCotisationDTO);
        AccountCotisation accountCotisation = accountCotisationMapper.toEntity(accountCotisationDTO);
        accountCotisation = accountCotisationRepository.save(accountCotisation);
        return accountCotisationMapper.toDto(accountCotisation);
    }

    /**
     * Partially update a accountCotisation.
     *
     * @param accountCotisationDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<AccountCotisationDTO> partialUpdate(AccountCotisationDTO accountCotisationDTO) {
        log.debug("Request to partially update AccountCotisation : {}", accountCotisationDTO);

        return accountCotisationRepository
            .findById(accountCotisationDTO.getId())
            .map(
                existingAccountCotisation -> {
                    accountCotisationMapper.partialUpdate(existingAccountCotisation, accountCotisationDTO);
                    return existingAccountCotisation;
                }
            )
            .map(accountCotisationRepository::save)
            .map(accountCotisationMapper::toDto);
    }

    /**
     * Get all the accountCotisations.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<AccountCotisationDTO> findAll(Pageable pageable) {
        log.debug("Request to get all AccountCotisations");
        return accountCotisationRepository.findAll(pageable).map(accountCotisationMapper::toDto);
    }

    /**
     * Get one accountCotisation by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<AccountCotisationDTO> findOne(Long id) {
        log.debug("Request to get AccountCotisation : {}", id);
        return accountCotisationRepository.findById(id).map(accountCotisationMapper::toDto);
    }

    /**
     * Delete the accountCotisation by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        log.debug("Request to delete AccountCotisation : {}", id);
        accountCotisationRepository.deleteById(id);
    }

/**
 * cancel accountCotisation by idGroupe
 *
 * @param groupeId
 */
@Transactional()
public void cancelAcompte(Long adhesionId) {
    log.debug("Request to cancel AccountCotisation by idGroupe : {}", adhesionId);
    accountCotisationRepository.cancelAcompte(adhesionId);
}
}
