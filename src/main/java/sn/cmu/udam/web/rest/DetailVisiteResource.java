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
import sn.cmu.udam.repository.DetailVisiteRepository;
import sn.cmu.udam.service.DetailVisiteService;
import sn.cmu.udam.service.dto.DetailVisiteDTO;
import sn.cmu.udam.web.rest.errors.BadRequestAlertException;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link sn.cmu.udam.domain.DetailVisite}.
 */
@RestController
@RequestMapping("/api")
public class DetailVisiteResource {

    private final Logger log = LoggerFactory.getLogger(DetailVisiteResource.class);

    private static final String ENTITY_NAME = "udamDetailVisite";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final DetailVisiteService detailVisiteService;

    private final DetailVisiteRepository detailVisiteRepository;

    public DetailVisiteResource(DetailVisiteService detailVisiteService, DetailVisiteRepository detailVisiteRepository) {
        this.detailVisiteService = detailVisiteService;
        this.detailVisiteRepository = detailVisiteRepository;
    }

    /**
     * {@code POST  /detail-visites} : Create a new detailVisite.
     *
     * @param detailVisiteDTO the detailVisiteDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new detailVisiteDTO, or with status {@code 400 (Bad Request)} if the detailVisite has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("/detail-visites")
    public ResponseEntity<DetailVisiteDTO> createDetailVisite(@RequestBody DetailVisiteDTO detailVisiteDTO) throws URISyntaxException {
        log.debug("REST request to save DetailVisite : {}", detailVisiteDTO);
        if (detailVisiteDTO.getId() != null) {
            throw new BadRequestAlertException("A new detailVisite cannot already have an ID", ENTITY_NAME, "idexists");
        }
        DetailVisiteDTO result = detailVisiteService.save(detailVisiteDTO);
        return ResponseEntity
            .created(new URI("/api/detail-visites/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * {@code PUT  /detail-visites/:id} : Updates an existing detailVisite.
     *
     * @param id the id of the detailVisiteDTO to save.
     * @param detailVisiteDTO the detailVisiteDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated detailVisiteDTO,
     * or with status {@code 400 (Bad Request)} if the detailVisiteDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the detailVisiteDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/detail-visites/{id}")
    public ResponseEntity<DetailVisiteDTO> updateDetailVisite(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody DetailVisiteDTO detailVisiteDTO
    ) throws URISyntaxException {
        log.debug("REST request to update DetailVisite : {}, {}", id, detailVisiteDTO);
        if (detailVisiteDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, detailVisiteDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!detailVisiteRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        DetailVisiteDTO result = detailVisiteService.save(detailVisiteDTO);
        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, detailVisiteDTO.getId().toString()))
            .body(result);
    }

    /**
     * {@code PATCH  /detail-visites/:id} : Partial updates given fields of an existing detailVisite, field will ignore if it is null
     *
     * @param id the id of the detailVisiteDTO to save.
     * @param detailVisiteDTO the detailVisiteDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated detailVisiteDTO,
     * or with status {@code 400 (Bad Request)} if the detailVisiteDTO is not valid,
     * or with status {@code 404 (Not Found)} if the detailVisiteDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the detailVisiteDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/detail-visites/{id}", consumes = "application/merge-patch+json")
    public ResponseEntity<DetailVisiteDTO> partialUpdateDetailVisite(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody DetailVisiteDTO detailVisiteDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update DetailVisite partially : {}, {}", id, detailVisiteDTO);
        if (detailVisiteDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, detailVisiteDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!detailVisiteRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<DetailVisiteDTO> result = detailVisiteService.partialUpdate(detailVisiteDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, detailVisiteDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /detail-visites} : get all the detailVisites.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of detailVisites in body.
     */
    @GetMapping("/detail-visites")
    public ResponseEntity<List<DetailVisiteDTO>> getAllDetailVisites(Pageable pageable) {
        log.debug("REST request to get a page of DetailVisites");
        Page<DetailVisiteDTO> page = detailVisiteService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /detail-visites/:id} : get the "id" detailVisite.
     *
     * @param id the id of the detailVisiteDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the detailVisiteDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/detail-visites/{id}")
    public ResponseEntity<DetailVisiteDTO> getDetailVisite(@PathVariable Long id) {
        log.debug("REST request to get DetailVisite : {}", id);
        Optional<DetailVisiteDTO> detailVisiteDTO = detailVisiteService.findOne(id);
        return ResponseUtil.wrapOrNotFound(detailVisiteDTO);
    }

    /**
     * {@code DELETE  /detail-visites/:id} : delete the "id" detailVisite.
     *
     * @param id the id of the detailVisiteDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/detail-visites/{id}")
    public ResponseEntity<Void> deleteDetailVisite(@PathVariable Long id) {
        log.debug("REST request to delete DetailVisite : {}", id);
        detailVisiteService.delete(id);
        return ResponseEntity
            .noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
