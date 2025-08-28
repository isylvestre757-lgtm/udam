package sn.cmu.udam.web.rest;

import java.net.URI;
import java.net.URISyntaxException;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import sn.cmu.udam.repository.AccountCotisationRepository;
import sn.cmu.udam.service.AccountCotisationService;
import sn.cmu.udam.service.dto.*;

import sn.cmu.udam.service.AdhesionService;
import sn.cmu.udam.web.rest.errors.BadRequestAlertException;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link sn.cmu.udam.domain.AccountCotisation}.
 */
@RestController
@RequestMapping("/api")
public class AccountCotisationResource {

private final Logger log = LoggerFactory.getLogger(AccountCotisationResource.class);

private static final String ENTITY_NAME = "udamAccountCotisation";

@Value("${jhipster.clientApp.name}")
private String applicationName;

private final AccountCotisationService accountCotisationService;

private final AccountCotisationRepository accountCotisationRepository;

private final AdhesionService adhesionService;

public AccountCotisationResource(
    AccountCotisationService accountCotisationService,
    AccountCotisationRepository accountCotisationRepository,
    AdhesionService adhesionService
) {
    this.accountCotisationService = accountCotisationService;
    this.accountCotisationRepository = accountCotisationRepository;
    this.adhesionService = adhesionService;
}

/**
 * {@code POST  /account-cotisations} : Create a new accountCotisation.
 *
 * @param accountCotisationDTO the accountCotisationDTO to create.
 * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new accountCotisationDTO, or with status {@code 400 (Bad Request)} if the accountCotisation has already an ID.
 * @throws URISyntaxException if the Location URI syntax is incorrect.
 */
@PostMapping("/account-cotisations")
public ResponseEntity<AccountCotisationDTO> createAccountCotisation(@RequestBody AccountCotisationDTO accountCotisationDTO)
    throws URISyntaxException {
    log.debug("REST request to save AccountCotisation : {}", accountCotisationDTO);
    if (accountCotisationDTO.getId() != null) {
        throw new BadRequestAlertException("A new accountCotisation cannot already have an ID", ENTITY_NAME, "idexists");
    }
    AccountCotisationDTO result = accountCotisationService.save(accountCotisationDTO);
    return ResponseEntity
        .created(new URI("/api/account-cotisations/" + result.getId()))
        .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
        .body(result);
}

/**
 * {@code PUT  /account-cotisations/:id} : Updates an existing accountCotisation.
 *
 * @param id                   the id of the accountCotisationDTO to save.
 * @param accountCotisationDTO the accountCotisationDTO to update.
 * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated accountCotisationDTO,
 * or with status {@code 400 (Bad Request)} if the accountCotisationDTO is not valid,
 * or with status {@code 500 (Internal Server Error)} if the accountCotisationDTO couldn't be updated.
 * @throws URISyntaxException if the Location URI syntax is incorrect.
 */
@PutMapping("/account-cotisations/{id}")
public ResponseEntity<AccountCotisationDTO> updateAccountCotisation(
    @PathVariable(value = "id", required = false) final Long id,
    @RequestBody AccountCotisationDTO accountCotisationDTO
) throws URISyntaxException {
    log.debug("REST request to update AccountCotisation : {}, {}", id, accountCotisationDTO);
    if (accountCotisationDTO.getId() == null) {
        throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
    }
    if (!Objects.equals(id, accountCotisationDTO.getId())) {
        throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
    }

    if (!accountCotisationRepository.existsById(id)) {
        throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
    }

    AccountCotisationDTO result = accountCotisationService.save(accountCotisationDTO);
    return ResponseEntity
        .ok()
        .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, accountCotisationDTO.getId().toString()))
        .body(result);
}

/**
 * {@code PATCH  /account-cotisations/:id} : Partial updates given fields of an existing accountCotisation, field will ignore if it is null
 *
 * @param id                   the id of the accountCotisationDTO to save.
 * @param accountCotisationDTO the accountCotisationDTO to update.
 * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated accountCotisationDTO,
 * or with status {@code 400 (Bad Request)} if the accountCotisationDTO is not valid,
 * or with status {@code 404 (Not Found)} if the accountCotisationDTO is not found,
 * or with status {@code 500 (Internal Server Error)} if the accountCotisationDTO couldn't be updated.
 * @throws URISyntaxException if the Location URI syntax is incorrect.
 */
@PatchMapping(value = "/account-cotisations/{id}", consumes = "application/merge-patch+json")
public ResponseEntity<AccountCotisationDTO> partialUpdateAccountCotisation(
    @PathVariable(value = "id", required = false) final Long id,
    @RequestBody AccountCotisationDTO accountCotisationDTO
) throws URISyntaxException {
    log.debug("REST request to partial update AccountCotisation partially : {}, {}", id, accountCotisationDTO);
    if (accountCotisationDTO.getId() == null) {
        throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
    }
    if (!Objects.equals(id, accountCotisationDTO.getId())) {
        throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
    }

    if (!accountCotisationRepository.existsById(id)) {
        throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
    }

    Optional<AccountCotisationDTO> result = accountCotisationService.partialUpdate(accountCotisationDTO);

    return ResponseUtil.wrapOrNotFound(
        result,
        HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, accountCotisationDTO.getId().toString())
    );
}

/**
 * {@code GET  /account-cotisations} : get all the accountCotisations.
 *
 * @param pageable the pagination information.
 * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of accountCotisations in body.
 */
@GetMapping("/account-cotisations")
public ResponseEntity<List<AccountCotisationDTO>> getAllAccountCotisations(Pageable pageable) {
    log.debug("REST request to get a page of AccountCotisations");
    Page<AccountCotisationDTO> page = accountCotisationService.findAll(pageable);
    HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
    return ResponseEntity.ok().headers(headers).body(page.getContent());
}

/**
 * {@code GET  /account-cotisations/:id} : get the "id" accountCotisation.
 *
 * @param id the id of the accountCotisationDTO to retrieve.
 * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the accountCotisationDTO, or with status {@code 404 (Not Found)}.
 */
@GetMapping("/account-cotisations/{id}")
public ResponseEntity<AccountCotisationDTO> getAccountCotisation(@PathVariable Long id) {
    log.debug("REST request to get AccountCotisation : {}", id);
    Optional<AccountCotisationDTO> accountCotisationDTO = accountCotisationService.findOne(id);
    return ResponseUtil.wrapOrNotFound(accountCotisationDTO);
}

/**
 * {@code DELETE  /account-cotisations/:id} : delete the "id" accountCotisation.
 *
 * @param id the id of the accountCotisationDTO to delete.
 * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
 */
@DeleteMapping("/account-cotisations/{id}")
public ResponseEntity<Void> deleteAccountCotisation(@PathVariable Long id) {
    log.debug("REST request to delete AccountCotisation : {}", id);
    accountCotisationService.delete(id);
    return ResponseEntity
        .noContent()
        .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
        .build();
}


/**
 * POST  /account-cotisations/create : Create a new accountCotisation.
 *
 * @param groupeAcompteDTO the accountCotisationDTO to create
 * @return the ResponseEntity with status 201 (Created) and with body the new accountCotisationDTO, or with status 400 (Bad Request) if the accountCotisation has already an ID
 * @throws URISyntaxException if the Location URI syntax is incorrect
 */
@PostMapping("/account-cotisations/create")
public ResponseEntity<AdhesionDTO> createAcompte(@RequestBody AdhesionAcompteDto adhesionAcompteDTO) throws URISyntaxException {
    log.debug("REST request to create AccountCotisation : {}", adhesionAcompteDTO);
    //   log.debug("REST voir id  : {}", adhesionAcompteDTO.getAdhesion().getId());

    Optional<AdhesionDTO> adhesionDTO = adhesionService.findOne(adhesionAcompteDTO.getAdhesion().getId());
    if (adhesionDTO.isPresent()) {
        // Insertion dans la table accountCotisation
        ZonedDateTime dateEnregistrement = ZonedDateTime.now();
        AccountCotisationDTO acompteDTO = new AccountCotisationDTO();
        acompteDTO.setAdhesion(adhesionDTO.get());
        acompteDTO.setDateEnregistrement(dateEnregistrement);
        acompteDTO.setMontant(adhesionAcompteDTO.getMontant());
        //  acompteDTO.setEtat("EN COURS");
        accountCotisationService.save(acompteDTO);

        // Mise à jour de l'accompte du groupe
        double nouveauAcompte = adhesionAcompteDTO.getMontant();
        if (adhesionDTO.get().getMontantAcompte() != null) {
            nouveauAcompte = adhesionAcompteDTO.getMontant() + adhesionDTO.get().getMontantAcompte();
        }

        adhesionDTO.get().setMontantAcompte(nouveauAcompte);
        adhesionService.save(adhesionDTO.get());
        adhesionAcompteDTO.setAdhesion(adhesionDTO.get());
    }

    return ResponseEntity.created(new URI("/api/account-cotisations/create/" + adhesionAcompteDTO.getAdhesion().getId()))
        .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, adhesionAcompteDTO.getAdhesion().getId().toString()))
        .body(adhesionAcompteDTO.getAdhesion());

}

/**
 * POST  /account-cotisations/cancel : Cancel accountCotisation.
 *
 * @param groupeDTOBody the groupeDTO to cancel
 * @return the ResponseEntity with status 201 (Created)
 * @throws URISyntaxException if the Location URI syntax is incorrect
 */
@PutMapping("/account-cotisations/cancel")
public ResponseEntity<AdhesionDTO> cancelAcompte(@RequestBody AdhesionDTO adhesionDTOBody) throws URISyntaxException {
    log.debug("REST request to cancel AccountCotisation : {}", adhesionDTOBody);
    Optional<AdhesionDTO> adhesionDTO = adhesionService.findOne(adhesionDTOBody.getId());
    if (adhesionDTO.isPresent()) {
        // Changement de l'etat dans la table accountCotisation
        accountCotisationService.cancelAcompte(adhesionDTO.get().getId());

        // Changer le montant du groupe à 0
        adhesionDTO.get().setMontantAcompte(0.0);
        adhesionService.save(adhesionDTO.get());
        adhesionDTOBody.setMontantAcompte(0.0);
    }

    return ResponseEntity.created(new URI("/api/account-cotisations/cancel/" + adhesionDTOBody.getId()))
        .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, adhesionDTOBody.getId().toString()))
        .body(adhesionDTOBody);

}

}
