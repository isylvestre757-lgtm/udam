package sn.cmu.udam.web.rest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import sn.cmu.udam.repository.DocumentAdministratifRepository;
import sn.cmu.udam.security.SecurityUtils;
import sn.cmu.udam.service.DocumentAdministratifService;
import sn.cmu.udam.service.dto.DocumentAdministratifDTO;
import sn.cmu.udam.web.rest.errors.BadRequestAlertException;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Instant;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * REST controller for managing {@link sn.cmu.udam.domain.DocumentAdministratif}.
 */
@RestController
@RequestMapping("/api")
public class DocumentAdministratifResource {

    private final Logger log = LoggerFactory.getLogger(DocumentAdministratifResource.class);

    private static final String ENTITY_NAME = "gestamoDocumentAdministratif";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final DocumentAdministratifService documentAdministratifService;

    private final DocumentAdministratifRepository documentAdministratifRepository;

    public DocumentAdministratifResource(
        DocumentAdministratifService documentAdministratifService,
        DocumentAdministratifRepository documentAdministratifRepository
    ) {
        this.documentAdministratifService = documentAdministratifService;
        this.documentAdministratifRepository = documentAdministratifRepository;
    }

    /**
     * {@code POST  /document-administratifs} : Create a new documentAdministratif.
     *
     * @param documentAdministratifDTO the documentAdministratifDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new documentAdministratifDTO, or with status {@code 400 (Bad Request)} if the documentAdministratif has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("/document-administratifs")
    public ResponseEntity<DocumentAdministratifDTO> createDocumentAdministratif(
        @Valid @RequestBody DocumentAdministratifDTO documentAdministratifDTO
    ) throws URISyntaxException {
        log.debug("REST request to save DocumentAdministratif : {}", documentAdministratifDTO);
        if (documentAdministratifDTO.getId() != null) {
            throw new BadRequestAlertException("A new documentAdministratif cannot already have an ID", ENTITY_NAME, "idexists");
        }
        Instant dateCreation = Instant.now();
        documentAdministratifDTO.setDateCreation(dateCreation);
        documentAdministratifDTO.setIdUserInsertDocument(SecurityUtils.getCurrentUserId());
        documentAdministratifDTO.setEtatDocument(true);
        DocumentAdministratifDTO result = documentAdministratifService.save(documentAdministratifDTO);
        return ResponseEntity
            .created(new URI("/api/document-administratifs/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, false, ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * {@code PUT  /document-administratifs/:id} : Updates an existing documentAdministratif.
     *
     * @param id the id of the documentAdministratifDTO to save.
     * @param documentAdministratifDTO the documentAdministratifDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated documentAdministratifDTO,
     * or with status {@code 400 (Bad Request)} if the documentAdministratifDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the documentAdministratifDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/document-administratifs/{id}")
    public ResponseEntity<DocumentAdministratifDTO> updateDocumentAdministratif(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody DocumentAdministratifDTO documentAdministratifDTO
    ) throws URISyntaxException {
        log.debug("REST request to update DocumentAdministratif : {}, {}", id, documentAdministratifDTO);
        if (documentAdministratifDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, documentAdministratifDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!documentAdministratifRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        DocumentAdministratifDTO result = documentAdministratifService.save(documentAdministratifDTO);
        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, documentAdministratifDTO.getId().toString()))
            .body(result);
    }

    /**
     * {@code PATCH  /document-administratifs/:id} : Partial updates given fields of an existing documentAdministratif, field will ignore if it is null
     *
     * @param id the id of the documentAdministratifDTO to save.
     * @param documentAdministratifDTO the documentAdministratifDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated documentAdministratifDTO,
     * or with status {@code 400 (Bad Request)} if the documentAdministratifDTO is not valid,
     * or with status {@code 404 (Not Found)} if the documentAdministratifDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the documentAdministratifDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/document-administratifs/{id}", consumes = "application/merge-patch+json")
    public ResponseEntity<DocumentAdministratifDTO> partialUpdateDocumentAdministratif(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody DocumentAdministratifDTO documentAdministratifDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update DocumentAdministratif partially : {}, {}", id, documentAdministratifDTO);
        if (documentAdministratifDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, documentAdministratifDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!documentAdministratifRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<DocumentAdministratifDTO> result = documentAdministratifService.partialUpdate(documentAdministratifDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, documentAdministratifDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /document-administratifs} : get all the documentAdministratifs.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of documentAdministratifs in body.
     */
    @GetMapping("/document-administratifs")
    public ResponseEntity<List<DocumentAdministratifDTO>> getAllDocumentAdministratifs(Pageable pageable) {
        log.debug("REST request to get a page of DocumentAdministratifs");
        Page<DocumentAdministratifDTO> page = documentAdministratifService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /document-administratifs/:id} : get the "id" documentAdministratif.
     *
     * @param id the id of the documentAdministratifDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the documentAdministratifDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/document-administratifs/{id}")
    public ResponseEntity<DocumentAdministratifDTO> getDocumentAdministratif(@PathVariable Long id) {
        log.debug("REST request to get DocumentAdministratif : {}", id);
        Optional<DocumentAdministratifDTO> documentAdministratifDTO = documentAdministratifService.findOne(id);
        return ResponseUtil.wrapOrNotFound(documentAdministratifDTO);
    }

    /**
     * {@code DELETE  /document-administratifs/:id} : delete the "id" documentAdministratif.
     *
     * @param id the id of the documentAdministratifDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/document-administratifs/{id}")
    public ResponseEntity<Void> deleteDocumentAdministratif(@PathVariable Long id) {
        log.debug("REST request to delete DocumentAdministratif : {}", id);
        Optional<DocumentAdministratifDTO> documentAdministratifDTO = documentAdministratifService.findOne(id);
        if (documentAdministratifDTO.isPresent()) {
            Instant dateSuppression = Instant.now();
            documentAdministratifDTO.get().setDateSuppression(dateSuppression);
            documentAdministratifDTO.get().setIdUserDeleteDocument(SecurityUtils.getCurrentUserId());
            documentAdministratifDTO.get().setEtatDocument(false);
            documentAdministratifService.save(documentAdministratifDTO.get());
        }

        return ResponseEntity
            .noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, false, ENTITY_NAME, id.toString()))
            .build();
    }

    /**
     * {@code GET  /document-administratifs/proprietaire}
     *
     * @param id the id of the proprietaire.
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the list of documentAdministratifDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/document-administratifs/proprietaire")
    public ResponseEntity<List<DocumentAdministratifDTO>> getDocumentAdministratifByProprietaire(Long id, String typeEntite, Pageable pageable) {
        log.debug("REST request to get DocumentAdministratif By Proprietaire: {}", id);
        Page<DocumentAdministratifDTO> page = documentAdministratifService.findByProprietaireId(id, typeEntite, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }
}
