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
import sn.cmu.udam.repository.TypeCotisationRepository;
import sn.cmu.udam.service.TypeCotisationService;
import sn.cmu.udam.service.dto.TypeCotisationDTO;
import sn.cmu.udam.web.rest.errors.BadRequestAlertException;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link sn.cmu.udam.domain.TypeCotisation}.
 */
@RestController
@RequestMapping("/api")
public class TypeCotisationResource {

    private final Logger log = LoggerFactory.getLogger(TypeCotisationResource.class);

    private static final String ENTITY_NAME = "udamTypeCotisation";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final TypeCotisationService typeCotisationService;

    private final TypeCotisationRepository typeCotisationRepository;

    public TypeCotisationResource(TypeCotisationService typeCotisationService, TypeCotisationRepository typeCotisationRepository) {
        this.typeCotisationService = typeCotisationService;
        this.typeCotisationRepository = typeCotisationRepository;
    }

    /**
     * {@code POST  /type-cotisations} : Create a new typeCotisation.
     *
     * @param typeCotisationDTO the typeCotisationDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new typeCotisationDTO, or with status {@code 400 (Bad Request)} if the typeCotisation has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("/type-cotisations")
    public ResponseEntity<TypeCotisationDTO> createTypeCotisation(@RequestBody TypeCotisationDTO typeCotisationDTO) throws URISyntaxException {
        log.debug("REST request to save TypeCotisation : {}", typeCotisationDTO);
        if (typeCotisationDTO.getId() != null) {
            throw new BadRequestAlertException("A new typeCotisation cannot already have an ID", ENTITY_NAME, "idexists");
        }
        TypeCotisationDTO result = typeCotisationService.save(typeCotisationDTO);
        return ResponseEntity
            .created(new URI("/api/type-cotisations/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * {@code PUT  /type-cotisations/:id} : Updates an existing typeCotisation.
     *
     * @param id the id of the typeCotisationDTO to save.
     * @param typeCotisationDTO the typeCotisationDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated typeCotisationDTO,
     * or with status {@code 400 (Bad Request)} if the typeCotisationDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the typeCotisationDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/type-cotisations/{id}")
    public ResponseEntity<TypeCotisationDTO> updateTypeCotisation(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody TypeCotisationDTO typeCotisationDTO
    ) throws URISyntaxException {
        log.debug("REST request to update TypeCotisation : {}, {}", id, typeCotisationDTO);
        if (typeCotisationDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, typeCotisationDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!typeCotisationRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        TypeCotisationDTO result = typeCotisationService.save(typeCotisationDTO);
        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, typeCotisationDTO.getId().toString()))
            .body(result);
    }

    /**
     * {@code PATCH  /type-cotisations/:id} : Partial updates given fields of an existing typeCotisation, field will ignore if it is null
     *
     * @param id the id of the typeCotisationDTO to save.
     * @param typeCotisationDTO the typeCotisationDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated typeCotisationDTO,
     * or with status {@code 400 (Bad Request)} if the typeCotisationDTO is not valid,
     * or with status {@code 404 (Not Found)} if the typeCotisationDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the typeCotisationDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/type-cotisations/{id}", consumes = "application/merge-patch+json")
    public ResponseEntity<TypeCotisationDTO> partialUpdateTypeCotisation(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody TypeCotisationDTO typeCotisationDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update TypeCotisation partially : {}, {}", id, typeCotisationDTO);
        if (typeCotisationDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, typeCotisationDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!typeCotisationRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<TypeCotisationDTO> result = typeCotisationService.partialUpdate(typeCotisationDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, typeCotisationDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /type-cotisations} : get all the typeCotisations.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of typeCotisations in body.
     */
    @GetMapping("/type-cotisations")
    public ResponseEntity<List<TypeCotisationDTO>> getAllTypeCotisations(Pageable pageable) {
        log.debug("REST request to get a page of TypeCotisations");
        Page<TypeCotisationDTO> page = typeCotisationService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /type-cotisations/:id} : get the "id" typeCotisation.
     *
     * @param id the id of the typeCotisationDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the typeCotisationDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/type-cotisations/{id}")
    public ResponseEntity<TypeCotisationDTO> getTypeCotisation(@PathVariable Long id) {
        log.debug("REST request to get TypeCotisation : {}", id);
        Optional<TypeCotisationDTO> typeCotisationDTO = typeCotisationService.findOne(id);
        return ResponseUtil.wrapOrNotFound(typeCotisationDTO);
    }


    @GetMapping("/type-cotisations/synchronisation")
    public List<TypeCotisationDTO> getTypeCotisation() {
        List<TypeCotisationDTO> typeCotisationDTO = typeCotisationService.nbreTCotisations();
        return typeCotisationDTO;
    }

/**
     * {@code DELETE  /type-cotisations/:id} : delete the "id" typeCotisation.
     *
     * @param id the id of the typeCotisationDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/type-cotisations/{id}")
    public ResponseEntity<Void> deleteTypeCotisation(@PathVariable Long id) {
        log.debug("REST request to delete TypeCotisation : {}", id);
        typeCotisationService.delete(id);
        return ResponseEntity
            .noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
