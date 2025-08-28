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
import sn.cmu.udam.repository.TypeTraitementRepository;
import sn.cmu.udam.service.TypeTraitementService;
import sn.cmu.udam.service.dto.TypeTraitementDTO;
import sn.cmu.udam.web.rest.errors.BadRequestAlertException;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link sn.cmu.udam.domain.TypeTraitement}.
 */
@RestController
@RequestMapping("/api")
public class TypeTraitementResource {

    private final Logger log = LoggerFactory.getLogger(TypeTraitementResource.class);

    private static final String ENTITY_NAME = "udamTypeTraitement";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final TypeTraitementService typeTraitementService;

    private final TypeTraitementRepository typeTraitementRepository;

    public TypeTraitementResource(TypeTraitementService typeTraitementService, TypeTraitementRepository typeTraitementRepository) {
        this.typeTraitementService = typeTraitementService;
        this.typeTraitementRepository = typeTraitementRepository;
    }

    /**
     * {@code POST  /type-traitements} : Create a new typeTraitement.
     *
     * @param typeTraitementDTO the typeTraitementDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new typeTraitementDTO, or with status {@code 400 (Bad Request)} if the typeTraitement has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("/type-traitements")
    public ResponseEntity<TypeTraitementDTO> createTypeTraitement(@RequestBody TypeTraitementDTO typeTraitementDTO)
        throws URISyntaxException {
        log.debug("REST request to save TypeTraitement : {}", typeTraitementDTO);
        if (typeTraitementDTO.getId() != null) {
            throw new BadRequestAlertException("A new typeTraitement cannot already have an ID", ENTITY_NAME, "idexists");
        }
        TypeTraitementDTO result = typeTraitementService.save(typeTraitementDTO);
        return ResponseEntity
            .created(new URI("/api/type-traitements/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * {@code PUT  /type-traitements/:id} : Updates an existing typeTraitement.
     *
     * @param id the id of the typeTraitementDTO to save.
     * @param typeTraitementDTO the typeTraitementDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated typeTraitementDTO,
     * or with status {@code 400 (Bad Request)} if the typeTraitementDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the typeTraitementDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/type-traitements/{id}")
    public ResponseEntity<TypeTraitementDTO> updateTypeTraitement(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody TypeTraitementDTO typeTraitementDTO
    ) throws URISyntaxException {
        log.debug("REST request to update TypeTraitement : {}, {}", id, typeTraitementDTO);
        if (typeTraitementDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, typeTraitementDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!typeTraitementRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        TypeTraitementDTO result = typeTraitementService.save(typeTraitementDTO);
        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, typeTraitementDTO.getId().toString()))
            .body(result);
    }

    /**
     * {@code PATCH  /type-traitements/:id} : Partial updates given fields of an existing typeTraitement, field will ignore if it is null
     *
     * @param id the id of the typeTraitementDTO to save.
     * @param typeTraitementDTO the typeTraitementDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated typeTraitementDTO,
     * or with status {@code 400 (Bad Request)} if the typeTraitementDTO is not valid,
     * or with status {@code 404 (Not Found)} if the typeTraitementDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the typeTraitementDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/type-traitements/{id}", consumes = "application/merge-patch+json")
    public ResponseEntity<TypeTraitementDTO> partialUpdateTypeTraitement(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody TypeTraitementDTO typeTraitementDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update TypeTraitement partially : {}, {}", id, typeTraitementDTO);
        if (typeTraitementDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, typeTraitementDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!typeTraitementRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<TypeTraitementDTO> result = typeTraitementService.partialUpdate(typeTraitementDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, typeTraitementDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /type-traitements} : get all the typeTraitements.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of typeTraitements in body.
     */
    @GetMapping("/type-traitements")
    public ResponseEntity<List<TypeTraitementDTO>> getAllTypeTraitements(Pageable pageable) {
        log.debug("REST request to get a page of TypeTraitements");
        Page<TypeTraitementDTO> page = typeTraitementService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /type-traitements/:id} : get the "id" typeTraitement.
     *
     * @param id the id of the typeTraitementDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the typeTraitementDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/type-traitements/{id}")
    public ResponseEntity<TypeTraitementDTO> getTypeTraitement(@PathVariable Long id) {
        log.debug("REST request to get TypeTraitement : {}", id);
        Optional<TypeTraitementDTO> typeTraitementDTO = typeTraitementService.findOne(id);
        return ResponseUtil.wrapOrNotFound(typeTraitementDTO);
    }

    /**
     * {@code DELETE  /type-traitements/:id} : delete the "id" typeTraitement.
     *
     * @param id the id of the typeTraitementDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/type-traitements/{id}")
    public ResponseEntity<Void> deleteTypeTraitement(@PathVariable Long id) {
        log.debug("REST request to delete TypeTraitement : {}", id);
        typeTraitementService.delete(id);
        return ResponseEntity
            .noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
