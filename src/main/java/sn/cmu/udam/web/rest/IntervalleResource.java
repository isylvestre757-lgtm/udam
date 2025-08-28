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
import sn.cmu.udam.repository.IntervalleRepository;
import sn.cmu.udam.service.IntervalleService;
import sn.cmu.udam.service.dto.IntervalleDTO;
import sn.cmu.udam.web.rest.errors.BadRequestAlertException;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link sn.cmu.udam.domain.Intervalle}.
 */
@RestController
@RequestMapping("/api")
public class IntervalleResource {

    private final Logger log = LoggerFactory.getLogger(IntervalleResource.class);

    private static final String ENTITY_NAME = "udamIntervalle";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final IntervalleService intervalleService;

    private final IntervalleRepository intervalleRepository;

    public IntervalleResource(IntervalleService intervalleService, IntervalleRepository intervalleRepository) {
        this.intervalleService = intervalleService;
        this.intervalleRepository = intervalleRepository;
    }

    /**
     * {@code POST  /intervalles} : Create a new intervalle.
     *
     * @param intervalleDTO the intervalleDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new intervalleDTO, or with status {@code 400 (Bad Request)} if the intervalle has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("/intervalles")
    public ResponseEntity<IntervalleDTO> createIntervalle(@RequestBody IntervalleDTO intervalleDTO) throws URISyntaxException {
        log.debug("REST request to save Intervalle : {}", intervalleDTO);
        if (intervalleDTO.getId() != null) {
            throw new BadRequestAlertException("A new intervalle cannot already have an ID", ENTITY_NAME, "idexists");
        }
        IntervalleDTO result = intervalleService.save(intervalleDTO);
        return ResponseEntity
            .created(new URI("/api/intervalles/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * {@code PUT  /intervalles/:id} : Updates an existing intervalle.
     *
     * @param id the id of the intervalleDTO to save.
     * @param intervalleDTO the intervalleDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated intervalleDTO,
     * or with status {@code 400 (Bad Request)} if the intervalleDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the intervalleDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/intervalles/{id}")
    public ResponseEntity<IntervalleDTO> updateIntervalle(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody IntervalleDTO intervalleDTO
    ) throws URISyntaxException {
        log.debug("REST request to update Intervalle : {}, {}", id, intervalleDTO);
        if (intervalleDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, intervalleDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!intervalleRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        IntervalleDTO result = intervalleService.save(intervalleDTO);
        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, intervalleDTO.getId().toString()))
            .body(result);
    }

    /**
     * {@code PATCH  /intervalles/:id} : Partial updates given fields of an existing intervalle, field will ignore if it is null
     *
     * @param id the id of the intervalleDTO to save.
     * @param intervalleDTO the intervalleDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated intervalleDTO,
     * or with status {@code 400 (Bad Request)} if the intervalleDTO is not valid,
     * or with status {@code 404 (Not Found)} if the intervalleDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the intervalleDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/intervalles/{id}", consumes = "application/merge-patch+json")
    public ResponseEntity<IntervalleDTO> partialUpdateIntervalle(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody IntervalleDTO intervalleDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update Intervalle partially : {}, {}", id, intervalleDTO);
        if (intervalleDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, intervalleDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!intervalleRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<IntervalleDTO> result = intervalleService.partialUpdate(intervalleDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, intervalleDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /intervalles} : get all the intervalles.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of intervalles in body.
     */
    @GetMapping("/intervalles")
    public ResponseEntity<List<IntervalleDTO>> getAllIntervalles(Pageable pageable) {
        log.debug("REST request to get a page of Intervalles");
        Page<IntervalleDTO> page = intervalleService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    // by Ndickou

    /**
     * {@code GET  /intervalles} : get intervalles group by typeCotisation.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of intervalles in body.
     */
    @GetMapping("/intervallesbytc")
    public ResponseEntity<List<IntervalleDTO>> getIntervallesByTypeCotisation(Pageable pageable, Long structureId) {
        log.debug("REST request to get a page of Intervalles");
        Page<IntervalleDTO> page = intervalleService.findAllbytc(pageable, structureId);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /intervalles} : get intervalles  by typeCotisation=annuelle.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of intervalles in body.
     */
    @GetMapping("/intervallesListByTc")
    public ResponseEntity<List<IntervalleDTO>> getIntervallesListByTypeCotisation(
        Pageable pageable,
        Long structureId,
        String typeCotisation
    ) {
        log.debug("REST request to get a page of Intervalles");
        Page<IntervalleDTO> page = intervalleService.findListBytc(pageable, structureId, typeCotisation);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /intervalles} : get intervalles  by typeCotisation=annuelle.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of intervalles in body.
     */
    /* @GetMapping("/intervallesBynbmembre")
    public ResponseEntity<List<IntervalleDTO>> getIntervallesListBynbmembre(Long structureId,Long nbmembre) {
        log.debug("REST request to get a page of Intervalles");
        Optional<IntervalleDTO> intervalleDTO = intervalleService.findBynbmembre(structureId,nbmembre);
        return ResponseUtil.wrapOrNotFound(intervalleDTO);
    }*/
    //// fin by Ndickou ///////

    /**
     * {@code GET  /intervalles/:id} : get the "id" intervalle.
     *
     * @param id the id of the intervalleDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the intervalleDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/intervalles/{id}")
    public ResponseEntity<IntervalleDTO> getIntervalle(@PathVariable Long id) {
        log.debug("REST request to get Intervalle : {}", id);
        Optional<IntervalleDTO> intervalleDTO = intervalleService.findOne(id);
        return ResponseUtil.wrapOrNotFound(intervalleDTO);
    }

    /**
     * {@code DELETE  /intervalles/:id} : delete the "id" intervalle.
     *
     * @param id the id of the intervalleDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/intervalles/{id}")
    public ResponseEntity<Void> deleteIntervalle(@PathVariable Long id) {
        log.debug("REST request to delete Intervalle : {}", id);
        intervalleService.delete(id);
        return ResponseEntity
            .noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }

    /**
     * {@code GET  /adhesion/search} : get all the adhesion by PersonneMorale.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of adhesions by PersonneMorale in body.
     */
    @GetMapping("/intervalle-cotisation")
    public ResponseEntity<List<IntervalleDTO>> getIntervalle(Long structureId, Pageable pageable) {
        Page<IntervalleDTO> page = intervalleService.findIntervalle(structureId, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET /intervalles/cotisation} : get all the adhesion by PersonneMorale.
     *
     * @param typeCotisationId
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of adhesions by PersonneMorale in body.
     */
    @GetMapping("/intervalles/cotisation")
    public List<IntervalleDTO> getIntervalleCotisation(
        @RequestParam(value = "structureId") Long structureId,
        @RequestParam(value = "typeCotisationId") Long typeCotisationId
    ) {
        List<IntervalleDTO> page = intervalleService.findByTypeCotisation(structureId, typeCotisationId);
        return page;
    }
}
