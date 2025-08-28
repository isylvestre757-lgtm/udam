package sn.cmu.udam.web.rest;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import javax.validation.Valid;
import javax.validation.constraints.NotNull;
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
import sn.cmu.udam.domain.TypeAccountCotisation;
import sn.cmu.udam.repository.TypeAccountCotisationRepository;
import sn.cmu.udam.service.TypeAccountCotisationService;
import sn.cmu.udam.web.rest.errors.BadRequestAlertException;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link sn.cmu.udam.domain.TypeAccountCotisation}.
 */
@RestController
@RequestMapping("/api")
public class TypeAccountCotisationResource {

    private final Logger log = LoggerFactory.getLogger(TypeAccountCotisationResource.class);

    private static final String ENTITY_NAME = "udamTypeAccountCotisation";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final TypeAccountCotisationService typeAccountCotisationService;

    private final TypeAccountCotisationRepository typeAccountCotisationRepository;

    public TypeAccountCotisationResource(
        TypeAccountCotisationService typeAccountCotisationService,
        TypeAccountCotisationRepository typeAccountCotisationRepository
    ) {
        this.typeAccountCotisationService = typeAccountCotisationService;
        this.typeAccountCotisationRepository = typeAccountCotisationRepository;
    }

    /**
     * {@code POST  /type-account-cotisations} : Create a new typeAccountCotisation.
     *
     * @param typeAccountCotisation the typeAccountCotisation to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new typeAccountCotisation, or with status {@code 400 (Bad Request)} if the typeAccountCotisation has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("/type-account-cotisations")
    public ResponseEntity<TypeAccountCotisation> createTypeAccountCotisation(
        @Valid @RequestBody TypeAccountCotisation typeAccountCotisation
    ) throws URISyntaxException {
        log.debug("REST request to save TypeAccountCotisation : {}", typeAccountCotisation);
        if (typeAccountCotisation.getId() != null) {
            throw new BadRequestAlertException("A new typeAccountCotisation cannot already have an ID", ENTITY_NAME, "idexists");
        }
        TypeAccountCotisation result = typeAccountCotisationService.save(typeAccountCotisation);
        return ResponseEntity
            .created(new URI("/api/type-account-cotisations/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * {@code PUT  /type-account-cotisations/:id} : Updates an existing typeAccountCotisation.
     *
     * @param id the id of the typeAccountCotisation to save.
     * @param typeAccountCotisation the typeAccountCotisation to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated typeAccountCotisation,
     * or with status {@code 400 (Bad Request)} if the typeAccountCotisation is not valid,
     * or with status {@code 500 (Internal Server Error)} if the typeAccountCotisation couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/type-account-cotisations/{id}")
    public ResponseEntity<TypeAccountCotisation> updateTypeAccountCotisation(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody TypeAccountCotisation typeAccountCotisation
    ) throws URISyntaxException {
        log.debug("REST request to update TypeAccountCotisation : {}, {}", id, typeAccountCotisation);
        if (typeAccountCotisation.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, typeAccountCotisation.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!typeAccountCotisationRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        TypeAccountCotisation result = typeAccountCotisationService.save(typeAccountCotisation);
        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, typeAccountCotisation.getId().toString()))
            .body(result);
    }

    /**
     * {@code PATCH  /type-account-cotisations/:id} : Partial updates given fields of an existing typeAccountCotisation, field will ignore if it is null
     *
     * @param id the id of the typeAccountCotisation to save.
     * @param typeAccountCotisation the typeAccountCotisation to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated typeAccountCotisation,
     * or with status {@code 400 (Bad Request)} if the typeAccountCotisation is not valid,
     * or with status {@code 404 (Not Found)} if the typeAccountCotisation is not found,
     * or with status {@code 500 (Internal Server Error)} if the typeAccountCotisation couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/type-account-cotisations/{id}", consumes = "application/merge-patch+json")
    public ResponseEntity<TypeAccountCotisation> partialUpdateTypeAccountCotisation(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody TypeAccountCotisation typeAccountCotisation
    ) throws URISyntaxException {
        log.debug("REST request to partial update TypeAccountCotisation partially : {}, {}", id, typeAccountCotisation);
        if (typeAccountCotisation.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, typeAccountCotisation.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!typeAccountCotisationRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<TypeAccountCotisation> result = typeAccountCotisationService.partialUpdate(typeAccountCotisation);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, typeAccountCotisation.getId().toString())
        );
    }

    /**
     * {@code GET  /type-account-cotisations} : get all the typeAccountCotisations.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of typeAccountCotisations in body.
     */
    @GetMapping("/type-account-cotisations")
    public ResponseEntity<List<TypeAccountCotisation>> getAllTypeAccountCotisations(Pageable pageable) {
        log.debug("REST request to get a page of TypeAccountCotisations");
        Page<TypeAccountCotisation> page = typeAccountCotisationService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /type-account-cotisations/:id} : get the "id" typeAccountCotisation.
     *
     * @param id the id of the typeAccountCotisation to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the typeAccountCotisation, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/type-account-cotisations/{id}")
    public ResponseEntity<TypeAccountCotisation> getTypeAccountCotisation(@PathVariable Long id) {
        log.debug("REST request to get TypeAccountCotisation : {}", id);
        Optional<TypeAccountCotisation> typeAccountCotisation = typeAccountCotisationService.findOne(id);
        return ResponseUtil.wrapOrNotFound(typeAccountCotisation);
    }

    /**
     * {@code DELETE  /type-account-cotisations/:id} : delete the "id" typeAccountCotisation.
     *
     * @param id the id of the typeAccountCotisation to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/type-account-cotisations/{id}")
    public ResponseEntity<Void> deleteTypeAccountCotisation(@PathVariable Long id) {
        log.debug("REST request to delete TypeAccountCotisation : {}", id);
        typeAccountCotisationService.delete(id);
        return ResponseEntity
            .noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
