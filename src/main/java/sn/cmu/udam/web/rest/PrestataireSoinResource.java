package sn.cmu.udam.web.rest;

import java.net.URI;
import java.net.URISyntaxException;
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
import sn.cmu.udam.repository.PrestataireSoinRepository;
import sn.cmu.udam.service.PrestataireSoinService;
import sn.cmu.udam.service.dto.PrestataireSoinDTO;
import sn.cmu.udam.web.rest.errors.BadRequestAlertException;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link sn.cmu.udam.domain.PrestataireSoin}.
 */
@RestController
@RequestMapping("/api")
public class PrestataireSoinResource {

    private final Logger log = LoggerFactory.getLogger(PrestataireSoinResource.class);

    private static final String ENTITY_NAME = "udamPrestataireSoin";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final PrestataireSoinService prestataireSoinService;

    private final PrestataireSoinRepository prestataireSoinRepository;

    public PrestataireSoinResource(PrestataireSoinService prestataireSoinService, PrestataireSoinRepository prestataireSoinRepository) {
        this.prestataireSoinService = prestataireSoinService;
        this.prestataireSoinRepository = prestataireSoinRepository;
    }

    /**
     * {@code POST  /prestataire-soins} : Create a new prestataireSoin.
     *
     * @param prestataireSoinDTO the prestataireSoinDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new prestataireSoinDTO, or with status {@code 400 (Bad Request)} if the prestataireSoin has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("/prestataire-soins")
    public ResponseEntity<PrestataireSoinDTO> createPrestataireSoin(@RequestBody PrestataireSoinDTO prestataireSoinDTO)
        throws URISyntaxException {
        log.debug("REST request to save PrestataireSoin : {}", prestataireSoinDTO);
        if (prestataireSoinDTO.getId() != null) {
            throw new BadRequestAlertException("A new prestataireSoin cannot already have an ID", ENTITY_NAME, "idexists");
        }
        PrestataireSoinDTO result = prestataireSoinService.save(prestataireSoinDTO);
        return ResponseEntity
            .created(new URI("/api/prestataire-soins/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * {@code PUT  /prestataire-soins/:id} : Updates an existing prestataireSoin.
     *
     * @param id the id of the prestataireSoinDTO to save.
     * @param prestataireSoinDTO the prestataireSoinDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated prestataireSoinDTO,
     * or with status {@code 400 (Bad Request)} if the prestataireSoinDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the prestataireSoinDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/prestataire-soins/{id}")
    public ResponseEntity<PrestataireSoinDTO> updatePrestataireSoin(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody PrestataireSoinDTO prestataireSoinDTO
    ) throws URISyntaxException {
        log.debug("REST request to update PrestataireSoin : {}, {}", id, prestataireSoinDTO);
        if (prestataireSoinDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, prestataireSoinDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!prestataireSoinRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        PrestataireSoinDTO result = prestataireSoinService.save(prestataireSoinDTO);
        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, prestataireSoinDTO.getId().toString()))
            .body(result);
    }

    /**
     * {@code PATCH  /prestataire-soins/:id} : Partial updates given fields of an existing prestataireSoin, field will ignore if it is null
     *
     * @param id the id of the prestataireSoinDTO to save.
     * @param prestataireSoinDTO the prestataireSoinDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated prestataireSoinDTO,
     * or with status {@code 400 (Bad Request)} if the prestataireSoinDTO is not valid,
     * or with status {@code 404 (Not Found)} if the prestataireSoinDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the prestataireSoinDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/prestataire-soins/{id}", consumes = "application/merge-patch+json")
    public ResponseEntity<PrestataireSoinDTO> partialUpdatePrestataireSoin(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody PrestataireSoinDTO prestataireSoinDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update PrestataireSoin partially : {}, {}", id, prestataireSoinDTO);
        if (prestataireSoinDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, prestataireSoinDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!prestataireSoinRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<PrestataireSoinDTO> result = prestataireSoinService.partialUpdate(prestataireSoinDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, prestataireSoinDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /prestataire-soins} : get all the prestataireSoins.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of prestataireSoins in body.
     */
    @GetMapping("/prestataire-soins")
    public ResponseEntity<List<PrestataireSoinDTO>> getAllPrestataireSoins(Pageable pageable) {
        log.debug("REST request to get a page of PrestataireSoins");
        Page<PrestataireSoinDTO> page = prestataireSoinService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /prestataire-soins/:id} : get the "id" prestataireSoin.
     *
     * @param id the id of the prestataireSoinDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the prestataireSoinDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/prestataire-soins/{id}")
    public ResponseEntity<PrestataireSoinDTO> getPrestataireSoin(@PathVariable Long id) {
        log.debug("REST request to get PrestataireSoin : {}", id);
        Optional<PrestataireSoinDTO> prestataireSoinDTO = prestataireSoinService.findOne(id);
        return ResponseUtil.wrapOrNotFound(prestataireSoinDTO);
    }

    /**
     * {@code DELETE  /prestataire-soins/:id} : delete the "id" prestataireSoin.
     *
     * @param id the id of the prestataireSoinDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/prestataire-soins/{id}")
    public ResponseEntity<Void> deletePrestataireSoin(@PathVariable Long id) {
        log.debug("REST request to delete PrestataireSoin : {}", id);
        prestataireSoinService.delete(id);
        return ResponseEntity
            .noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
