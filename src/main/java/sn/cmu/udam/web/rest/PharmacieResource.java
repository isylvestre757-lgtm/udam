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
import sn.cmu.udam.repository.PharmacieRepository;
import sn.cmu.udam.service.PharmacieService;
import sn.cmu.udam.service.dto.PharmacieDTO;
import sn.cmu.udam.web.rest.errors.BadRequestAlertException;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link sn.cmu.udam.domain.Pharmacie}.
 */
@RestController
@RequestMapping("/api")
public class PharmacieResource {

    private final Logger log = LoggerFactory.getLogger(PharmacieResource.class);

    private static final String ENTITY_NAME = "udamPharmacie";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final PharmacieService pharmacieService;

    private final PharmacieRepository pharmacieRepository;

    public PharmacieResource(PharmacieService pharmacieService, PharmacieRepository pharmacieRepository) {
        this.pharmacieService = pharmacieService;
        this.pharmacieRepository = pharmacieRepository;
    }

    /**
     * {@code POST  /pharmacies} : Create a new pharmacie.
     *
     * @param pharmacieDTO the pharmacieDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new pharmacieDTO, or with status {@code 400 (Bad Request)} if the pharmacie has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("/pharmacies")
    public ResponseEntity<PharmacieDTO> createPharmacie(@RequestBody PharmacieDTO pharmacieDTO) throws URISyntaxException {
        log.debug("REST request to save Pharmacie : {}", pharmacieDTO);
        if (pharmacieDTO.getId() != null) {
            throw new BadRequestAlertException("A new pharmacie cannot already have an ID", ENTITY_NAME, "idexists");
        }
        PharmacieDTO result = pharmacieService.save(pharmacieDTO);
        return ResponseEntity
            .created(new URI("/api/pharmacies/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * {@code PUT  /pharmacies/:id} : Updates an existing pharmacie.
     *
     * @param id the id of the pharmacieDTO to save.
     * @param pharmacieDTO the pharmacieDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated pharmacieDTO,
     * or with status {@code 400 (Bad Request)} if the pharmacieDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the pharmacieDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/pharmacies/{id}")
    public ResponseEntity<PharmacieDTO> updatePharmacie(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody PharmacieDTO pharmacieDTO
    ) throws URISyntaxException {
        log.debug("REST request to update Pharmacie : {}, {}", id, pharmacieDTO);
        if (pharmacieDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, pharmacieDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!pharmacieRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        PharmacieDTO result = pharmacieService.save(pharmacieDTO);
        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, pharmacieDTO.getId().toString()))
            .body(result);
    }

    /**
     * {@code PATCH  /pharmacies/:id} : Partial updates given fields of an existing pharmacie, field will ignore if it is null
     *
     * @param id the id of the pharmacieDTO to save.
     * @param pharmacieDTO the pharmacieDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated pharmacieDTO,
     * or with status {@code 400 (Bad Request)} if the pharmacieDTO is not valid,
     * or with status {@code 404 (Not Found)} if the pharmacieDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the pharmacieDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/pharmacies/{id}", consumes = "application/merge-patch+json")
    public ResponseEntity<PharmacieDTO> partialUpdatePharmacie(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody PharmacieDTO pharmacieDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update Pharmacie partially : {}, {}", id, pharmacieDTO);
        if (pharmacieDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, pharmacieDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!pharmacieRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<PharmacieDTO> result = pharmacieService.partialUpdate(pharmacieDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, pharmacieDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /pharmacies} : get all the pharmacies.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of pharmacies in body.
     */
    @GetMapping("/pharmacies")
    public ResponseEntity<List<PharmacieDTO>> getAllPharmacies(Pageable pageable) {
        log.debug("REST request to get a page of Pharmacies");
        Page<PharmacieDTO> page = pharmacieService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /pharmacies/:id} : get the "id" pharmacie.
     *
     * @param id the id of the pharmacieDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the pharmacieDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/pharmacies/{id}")
    public ResponseEntity<PharmacieDTO> getPharmacie(@PathVariable Long id) {
        log.debug("REST request to get Pharmacie : {}", id);
        Optional<PharmacieDTO> pharmacieDTO = pharmacieService.findOne(id);
        return ResponseUtil.wrapOrNotFound(pharmacieDTO);
    }

    /**
     * {@code DELETE  /pharmacies/:id} : delete the "id" pharmacie.
     *
     * @param id the id of the pharmacieDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/pharmacies/{id}")
    public ResponseEntity<Void> deletePharmacie(@PathVariable Long id) {
        log.debug("REST request to delete Pharmacie : {}", id);
        pharmacieService.delete(id);
        return ResponseEntity
            .noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
