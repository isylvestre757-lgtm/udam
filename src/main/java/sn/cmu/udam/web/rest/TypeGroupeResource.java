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
import sn.cmu.udam.repository.TypeGroupeRepository;
import sn.cmu.udam.service.TypeGroupeService;
import sn.cmu.udam.service.dto.TypeGroupeDTO;
import sn.cmu.udam.web.rest.errors.BadRequestAlertException;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link sn.cmu.udam.domain.TypeGroupe}.
 */
@RestController
@RequestMapping("/api")
public class TypeGroupeResource {

    private final Logger log = LoggerFactory.getLogger(TypeGroupeResource.class);

    private static final String ENTITY_NAME = "udamTypeGroupe";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final TypeGroupeService typeGroupeService;

    private final TypeGroupeRepository typeGroupeRepository;

    public TypeGroupeResource(TypeGroupeService typeGroupeService, TypeGroupeRepository typeGroupeRepository) {
        this.typeGroupeService = typeGroupeService;
        this.typeGroupeRepository = typeGroupeRepository;
    }

    /**
     * {@code POST  /type-groupes} : Create a new typeGroupe.
     *
     * @param typeGroupeDTO the typeGroupeDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new typeGroupeDTO, or with status {@code 400 (Bad Request)} if the typeGroupe has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("/type-groupes")
    public ResponseEntity<TypeGroupeDTO> createTypeGroupe(@RequestBody TypeGroupeDTO typeGroupeDTO) throws URISyntaxException {
        log.debug("REST request to save TypeGroupe : {}", typeGroupeDTO);
        if (typeGroupeDTO.getId() != null) {
            throw new BadRequestAlertException("A new typeGroupe cannot already have an ID", ENTITY_NAME, " id existe deja ");
        }
        if (typeGroupeDTO.getDroitAdhesion() != 1000) {
            throw new BadRequestAlertException("A new typeGroupe cannot already have an ID", ENTITY_NAME, "Le montant d'adhesion est de 1000 FCFA");
        }
       // if (typeGroupeDTO.getLibelle() !=null &&  typeGroupeDTO.getCode() != null) {
          //  throw new BadRequestAlertException("le couple  ('"+typeGroupeDTO.getCode()+"', '"+typeGroupeDTO.getLibelle()+"' ) existe deja ",ENTITY_NAME, "le couple  ('"+typeGroupeDTO.getCode()+"', '"+typeGroupeDTO.getLibelle()+"' ) existe deja ");
       // }
        TypeGroupeDTO result = typeGroupeService.save(typeGroupeDTO);
        return ResponseEntity
            .created(new URI("/api/type-groupes/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * {@code PUT  /type-groupes/:id} : Updates an existing typeGroupe.
     *
     * @param id the id of the typeGroupeDTO to save.
     * @param typeGroupeDTO the typeGroupeDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated typeGroupeDTO,
     * or with status {@code 400 (Bad Request)} if the typeGroupeDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the typeGroupeDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/type-groupes/{id}")
    public ResponseEntity<TypeGroupeDTO> updateTypeGroupe(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody TypeGroupeDTO typeGroupeDTO
    ) throws URISyntaxException {
        log.debug("REST request to update TypeGroupe : {}, {}", id, typeGroupeDTO);
        if (typeGroupeDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, " Votre identifiant est null");
        }
        if (typeGroupeDTO.getDroitAdhesion() != 1000) {
            throw new BadRequestAlertException("A new typeGroupe cannot already have an ID", ENTITY_NAME, "Le montant d'adhesion est de 1000 FCFA");
        }
        if (!Objects.equals(id, typeGroupeDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "id n'est pas valide");
        }


        if (!typeGroupeRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        TypeGroupeDTO result = typeGroupeService.save(typeGroupeDTO);
        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, typeGroupeDTO.getId().toString()))
            .body(result);
    }

    /**
     * {@code PATCH  /type-groupes/:id} : Partial updates given fields of an existing typeGroupe, field will ignore if it is null
     *
     * @param id the id of the typeGroupeDTO to save.
     * @param typeGroupeDTO the typeGroupeDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated typeGroupeDTO,
     * or with status {@code 400 (Bad Request)} if the typeGroupeDTO is not valid,
     * or with status {@code 404 (Not Found)} if the typeGroupeDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the typeGroupeDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/type-groupes/{id}", consumes = "application/merge-patch+json")
    public ResponseEntity<TypeGroupeDTO> partialUpdateTypeGroupe(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody TypeGroupeDTO typeGroupeDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update TypeGroupe partially : {}, {}", id, typeGroupeDTO);
        if (typeGroupeDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, typeGroupeDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!typeGroupeRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<TypeGroupeDTO> result = typeGroupeService.partialUpdate(typeGroupeDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, typeGroupeDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /type-groupes} : get all the typeGroupes.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of typeGroupes in body.
     */
    @GetMapping("/type-groupes")
    public ResponseEntity<List<TypeGroupeDTO>> getAllTypeGroupes(Pageable pageable) {
        log.debug("REST request to get a page of TypeGroupes");
        Page<TypeGroupeDTO> page = typeGroupeService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /type-groupes/:id} : get the "id" typeGroupe.
     *
     * @param id the id of the typeGroupeDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the typeGroupeDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/type-groupes/{id}")
    public ResponseEntity<TypeGroupeDTO> getTypeGroupe(@PathVariable Long id) {
        log.debug("REST request to get TypeGroupe : {}", id);
        Optional<TypeGroupeDTO> typeGroupeDTO = typeGroupeService.findOne(id);
        return ResponseUtil.wrapOrNotFound(typeGroupeDTO);
    }

    /**
     * {@code DELETE  /type-groupes/:id} : delete the "id" typeGroupe.
     *
     * @param id the id of the typeGroupeDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/type-groupes/{id}")
    public ResponseEntity<Void> deleteTypeGroupe(@PathVariable Long id) {
        log.debug("REST request to delete TypeGroupe : {}", id);
        typeGroupeService.delete(id);
        return ResponseEntity
            .noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }

/**
 * {@code GET  /type-groupe/search} : get all the PaquetSoin.
 *
 * @param pageable the pagination information.
 * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of type-groupe in body.
 */
@GetMapping("/type-groupes/search")
public ResponseEntity<List<TypeGroupeDTO>> getTypeGroupeByMotCles(
    Long structureId,
    String motCles,
    Pageable pageable
) {
    log.debug("REST request to get a page of TypeGroupe By Strucure Id {}: ");
    // Epuration des critères de recherches
    motCles = motCles.trim();
    Page<TypeGroupeDTO> page = typeGroupeService.findByMotCles(
        structureId,
        motCles,
        pageable
    );
    HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
    return ResponseEntity.ok().headers(headers).body(page.getContent());
}


}
