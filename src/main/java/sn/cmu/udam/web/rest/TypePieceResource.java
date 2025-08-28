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
import sn.cmu.udam.repository.TypePieceRepository;
import sn.cmu.udam.service.TypePieceService;
import sn.cmu.udam.service.dto.TypePieceDTO;
import sn.cmu.udam.web.rest.errors.BadRequestAlertException;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link sn.cmu.udam.domain.TypePiece}.
 */
@RestController
@RequestMapping("/api")
public class TypePieceResource {

    private final Logger log = LoggerFactory.getLogger(TypePieceResource.class);

    private static final String ENTITY_NAME = "udamTypePiece";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final TypePieceService typePieceService;

    private final TypePieceRepository typePieceRepository;

    public TypePieceResource(TypePieceService typePieceService, TypePieceRepository typePieceRepository) {
        this.typePieceService = typePieceService;
        this.typePieceRepository = typePieceRepository;
    }

    /**
     * {@code POST  /type-pieces} : Create a new typePiece.
     *
     * @param typePieceDTO the typePieceDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new typePieceDTO, or with status {@code 400 (Bad Request)} if the typePiece has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("/type-pieces")
    public ResponseEntity<TypePieceDTO> createTypePiece(@RequestBody TypePieceDTO typePieceDTO) throws URISyntaxException {
        log.debug("REST request to save TypePiece : {}", typePieceDTO);
        if (typePieceDTO.getId() != null) {
            throw new BadRequestAlertException("A new typePiece cannot already have an ID", ENTITY_NAME, "idexists");
        }
        TypePieceDTO result = typePieceService.save(typePieceDTO);
        return ResponseEntity
            .created(new URI("/api/type-pieces/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * {@code PUT  /type-pieces/:id} : Updates an existing typePiece.
     *
     * @param id the id of the typePieceDTO to save.
     * @param typePieceDTO the typePieceDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated typePieceDTO,
     * or with status {@code 400 (Bad Request)} if the typePieceDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the typePieceDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/type-pieces/{id}")
    public ResponseEntity<TypePieceDTO> updateTypePiece(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody TypePieceDTO typePieceDTO
    ) throws URISyntaxException {
        log.debug("REST request to update TypePiece : {}, {}", id, typePieceDTO);
        if (typePieceDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, typePieceDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!typePieceRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        TypePieceDTO result = typePieceService.save(typePieceDTO);
        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, typePieceDTO.getId().toString()))
            .body(result);
    }

    /**
     * {@code PATCH  /type-pieces/:id} : Partial updates given fields of an existing typePiece, field will ignore if it is null
     *
     * @param id the id of the typePieceDTO to save.
     * @param typePieceDTO the typePieceDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated typePieceDTO,
     * or with status {@code 400 (Bad Request)} if the typePieceDTO is not valid,
     * or with status {@code 404 (Not Found)} if the typePieceDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the typePieceDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/type-pieces/{id}", consumes = "application/merge-patch+json")
    public ResponseEntity<TypePieceDTO> partialUpdateTypePiece(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody TypePieceDTO typePieceDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update TypePiece partially : {}, {}", id, typePieceDTO);
        if (typePieceDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, typePieceDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!typePieceRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<TypePieceDTO> result = typePieceService.partialUpdate(typePieceDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, typePieceDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /type-pieces} : get all the typePieces.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of typePieces in body.
     */
    @GetMapping("/type-pieces")
    public ResponseEntity<List<TypePieceDTO>> getAllTypePieces(Pageable pageable) {
        log.debug("REST request to get a page of TypePieces");
        Page<TypePieceDTO> page = typePieceService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /type-pieces/:id} : get the "id" typePiece.
     *
     * @param id the id of the typePieceDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the typePieceDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/type-pieces/{id}")
    public ResponseEntity<TypePieceDTO> getTypePiece(@PathVariable Long id) {
        log.debug("REST request to get TypePiece : {}", id);
        Optional<TypePieceDTO> typePieceDTO = typePieceService.findOne(id);
        return ResponseUtil.wrapOrNotFound(typePieceDTO);
    }

    /**
     * {@code DELETE  /type-pieces/:id} : delete the "id" typePiece.
     *
     * @param id the id of the typePieceDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/type-pieces/{id}")
    public ResponseEntity<Void> deleteTypePiece(@PathVariable Long id) {
        log.debug("REST request to delete TypePiece : {}", id);
        typePieceService.delete(id);
        return ResponseEntity
            .noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
