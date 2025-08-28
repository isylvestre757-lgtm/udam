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
import sn.cmu.udam.repository.RelationRepository;
import sn.cmu.udam.service.RelationService;
import sn.cmu.udam.service.dto.RelationDTO;
import sn.cmu.udam.web.rest.errors.BadRequestAlertException;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link sn.cmu.udam.domain.Relation}.
 */
@RestController
@RequestMapping("/api")
public class RelationResource {

    private final Logger log = LoggerFactory.getLogger(RelationResource.class);

    private static final String ENTITY_NAME = "udamRelation";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final RelationService relationService;

    private final RelationRepository relationRepository;

    public RelationResource(RelationService relationService, RelationRepository relationRepository) {
        this.relationService = relationService;
        this.relationRepository = relationRepository;
    }

    /**
     * {@code POST  /relations} : Create a new relation.
     *
     * @param relationDTO the relationDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new relationDTO, or with status {@code 400 (Bad Request)} if the relation has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("/relations")
    public ResponseEntity<RelationDTO> createRelation(@RequestBody RelationDTO relationDTO) throws URISyntaxException {
        log.debug("REST request to save Relation : {}", relationDTO);
        if (relationDTO.getId() != null) {
            throw new BadRequestAlertException("A new relation cannot already have an ID", ENTITY_NAME, "idexists");
        }
        RelationDTO result = relationService.save(relationDTO);
        return ResponseEntity
            .created(new URI("/api/relations/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * {@code PUT  /relations/:id} : Updates an existing relation.
     *
     * @param id the id of the relationDTO to save.
     * @param relationDTO the relationDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated relationDTO,
     * or with status {@code 400 (Bad Request)} if the relationDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the relationDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/relations/{id}")
    public ResponseEntity<RelationDTO> updateRelation(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody RelationDTO relationDTO
    ) throws URISyntaxException {
        log.debug("REST request to update Relation : {}, {}", id, relationDTO);
        if (relationDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, relationDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!relationRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        RelationDTO result = relationService.save(relationDTO);
        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, relationDTO.getId().toString()))
            .body(result);
    }

    /**
     * {@code PATCH  /relations/:id} : Partial updates given fields of an existing relation, field will ignore if it is null
     *
     * @param id the id of the relationDTO to save.
     * @param relationDTO the relationDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated relationDTO,
     * or with status {@code 400 (Bad Request)} if the relationDTO is not valid,
     * or with status {@code 404 (Not Found)} if the relationDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the relationDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/relations/{id}", consumes = "application/merge-patch+json")
    public ResponseEntity<RelationDTO> partialUpdateRelation(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody RelationDTO relationDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update Relation partially : {}, {}", id, relationDTO);
        if (relationDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, relationDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!relationRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<RelationDTO> result = relationService.partialUpdate(relationDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, relationDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /relations} : get all the relations.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of relations in body.
     */
    @GetMapping("/relations")
    public ResponseEntity<List<RelationDTO>> getAllRelations(Pageable pageable) {
        log.debug("REST request to get a page of Relations");
        Page<RelationDTO> page = relationService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /relations/:id} : get the "id" relation.
     *
     * @param id the id of the relationDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the relationDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/relations/{id}")
    public ResponseEntity<RelationDTO> getRelation(@PathVariable Long id) {
        log.debug("REST request to get Relation : {}", id);
        Optional<RelationDTO> relationDTO = relationService.findOne(id);
        return ResponseUtil.wrapOrNotFound(relationDTO);
    }

    @GetMapping("/relations/synchronisation")
    public List<RelationDTO> getNbreRelation() {
        List<RelationDTO> relationDTO = relationService.nbreRelation();
        return relationDTO;
    }

    /**
     * {@code DELETE  /relations/:id} : delete the "id" relation.
     *
     * @param id the id of the relationDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/relations/{id}")
    public ResponseEntity<Void> deleteRelation(@PathVariable Long id) {
        log.debug("REST request to delete Relation : {}", id);
        relationService.delete(id);
        return ResponseEntity
            .noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
