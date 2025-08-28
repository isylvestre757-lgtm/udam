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
import sn.cmu.udam.repository.VisiteRepository;
import sn.cmu.udam.service.VisiteService;
import sn.cmu.udam.service.dto.VisiteDTO;
import sn.cmu.udam.web.rest.errors.BadRequestAlertException;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link sn.cmu.udam.domain.Visite}.
 */
@RestController
@RequestMapping("/api")
public class VisiteResource {

    private final Logger log = LoggerFactory.getLogger(VisiteResource.class);

    private static final String ENTITY_NAME = "udamVisite";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final VisiteService visiteService;

    private final VisiteRepository visiteRepository;

    public VisiteResource(VisiteService visiteService, VisiteRepository visiteRepository) {
        this.visiteService = visiteService;
        this.visiteRepository = visiteRepository;
    }

    /**
     * {@code POST  /visites} : Create a new visite.
     *
     * @param visiteDTO the visiteDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new visiteDTO, or with status {@code 400 (Bad Request)} if the visite has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("/visites")
    public ResponseEntity<VisiteDTO> createVisite(@RequestBody VisiteDTO visiteDTO) throws URISyntaxException {
        log.debug("REST request to save Visite : {}", visiteDTO);
        if (visiteDTO.getId() != null) {
            throw new BadRequestAlertException("A new visite cannot already have an ID", ENTITY_NAME, "idexists");
        }
        VisiteDTO result = visiteService.save(visiteDTO);
        return ResponseEntity
            .created(new URI("/api/visites/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * {@code PUT  /visites/:id} : Updates an existing visite.
     *
     * @param id the id of the visiteDTO to save.
     * @param visiteDTO the visiteDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated visiteDTO,
     * or with status {@code 400 (Bad Request)} if the visiteDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the visiteDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/visites/{id}")
    public ResponseEntity<VisiteDTO> updateVisite(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody VisiteDTO visiteDTO
    ) throws URISyntaxException {
        log.debug("REST request to update Visite : {}, {}", id, visiteDTO);
        if (visiteDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, visiteDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!visiteRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        VisiteDTO result = visiteService.save(visiteDTO);
        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, visiteDTO.getId().toString()))
            .body(result);
    }

    /**
     * {@code PATCH  /visites/:id} : Partial updates given fields of an existing visite, field will ignore if it is null
     *
     * @param id the id of the visiteDTO to save.
     * @param visiteDTO the visiteDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated visiteDTO,
     * or with status {@code 400 (Bad Request)} if the visiteDTO is not valid,
     * or with status {@code 404 (Not Found)} if the visiteDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the visiteDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/visites/{id}", consumes = "application/merge-patch+json")
    public ResponseEntity<VisiteDTO> partialUpdateVisite(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody VisiteDTO visiteDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update Visite partially : {}, {}", id, visiteDTO);
        if (visiteDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, visiteDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!visiteRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<VisiteDTO> result = visiteService.partialUpdate(visiteDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, visiteDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /visites} : get all the visites.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of visites in body.
     */
    @GetMapping("/visites")
    public ResponseEntity<List<VisiteDTO>> getAllVisites(Pageable pageable) {
        log.debug("REST request to get a page of Visites");
        Page<VisiteDTO> page = visiteService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /visites/:id} : get the "id" visite.
     *
     * @param id the id of the visiteDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the visiteDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/visites/{id}")
    public ResponseEntity<VisiteDTO> getVisite(@PathVariable Long id) {
        log.debug("REST request to get Visite : {}", id);
        Optional<VisiteDTO> visiteDTO = visiteService.findOne(id);
        return ResponseUtil.wrapOrNotFound(visiteDTO);
    }

    /**
     * {@code DELETE  /visites/:id} : delete the "id" visite.
     *
     * @param id the id of the visiteDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/visites/{id}")
    public ResponseEntity<Void> deleteVisite(@PathVariable Long id) {
        log.debug("REST request to delete Visite : {}", id);
        visiteService.delete(id);
        return ResponseEntity
            .noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
