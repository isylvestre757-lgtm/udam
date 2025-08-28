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
import sn.cmu.udam.repository.TarificationForfaitaireRepository;
import sn.cmu.udam.service.TarificationForfaitaireService;
import sn.cmu.udam.service.dto.TarificationForfaitaireDTO;
import sn.cmu.udam.web.rest.errors.BadRequestAlertException;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link sn.cmu.udam.domain.TarificationForfaitaire}.
 */
@RestController
@RequestMapping("/api")
public class TarificationForfaitaireResource {

    private final Logger log = LoggerFactory.getLogger(TarificationForfaitaireResource.class);

    private static final String ENTITY_NAME = "udamTarificationForfaitaire";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final TarificationForfaitaireService tarificationForfaitaireService;

    private final TarificationForfaitaireRepository tarificationForfaitaireRepository;

    public TarificationForfaitaireResource(
        TarificationForfaitaireService tarificationForfaitaireService,
        TarificationForfaitaireRepository tarificationForfaitaireRepository
    ) {
        this.tarificationForfaitaireService = tarificationForfaitaireService;
        this.tarificationForfaitaireRepository = tarificationForfaitaireRepository;
    }

    /**
     * {@code POST  /tarification-forfaitaires} : Create a new tarificationForfaitaire.
     *
     * @param tarificationForfaitaireDTO the tarificationForfaitaireDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new tarificationForfaitaireDTO, or with status {@code 400 (Bad Request)} if the tarificationForfaitaire has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("/tarification-forfaitaires")
    public ResponseEntity<TarificationForfaitaireDTO> createTarificationForfaitaire(
        @RequestBody TarificationForfaitaireDTO tarificationForfaitaireDTO
    ) throws URISyntaxException {
        log.debug("REST request to save TarificationForfaitaire : {}", tarificationForfaitaireDTO);
        if (tarificationForfaitaireDTO.getId() != null) {
            throw new BadRequestAlertException("A new tarificationForfaitaire cannot already have an ID", ENTITY_NAME, "idexists");
        }
        TarificationForfaitaireDTO result = tarificationForfaitaireService.save(tarificationForfaitaireDTO);
        return ResponseEntity
            .created(new URI("/api/tarification-forfaitaires/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * {@code PUT  /tarification-forfaitaires/:id} : Updates an existing tarificationForfaitaire.
     *
     * @param id the id of the tarificationForfaitaireDTO to save.
     * @param tarificationForfaitaireDTO the tarificationForfaitaireDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated tarificationForfaitaireDTO,
     * or with status {@code 400 (Bad Request)} if the tarificationForfaitaireDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the tarificationForfaitaireDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/tarification-forfaitaires/{id}")
    public ResponseEntity<TarificationForfaitaireDTO> updateTarificationForfaitaire(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody TarificationForfaitaireDTO tarificationForfaitaireDTO
    ) throws URISyntaxException {
        log.debug("REST request to update TarificationForfaitaire : {}, {}", id, tarificationForfaitaireDTO);
        if (tarificationForfaitaireDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, tarificationForfaitaireDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!tarificationForfaitaireRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        TarificationForfaitaireDTO result = tarificationForfaitaireService.save(tarificationForfaitaireDTO);
        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, tarificationForfaitaireDTO.getId().toString()))
            .body(result);
    }

    /**
     * {@code PATCH  /tarification-forfaitaires/:id} : Partial updates given fields of an existing tarificationForfaitaire, field will ignore if it is null
     *
     * @param id the id of the tarificationForfaitaireDTO to save.
     * @param tarificationForfaitaireDTO the tarificationForfaitaireDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated tarificationForfaitaireDTO,
     * or with status {@code 400 (Bad Request)} if the tarificationForfaitaireDTO is not valid,
     * or with status {@code 404 (Not Found)} if the tarificationForfaitaireDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the tarificationForfaitaireDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/tarification-forfaitaires/{id}", consumes = "application/merge-patch+json")
    public ResponseEntity<TarificationForfaitaireDTO> partialUpdateTarificationForfaitaire(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody TarificationForfaitaireDTO tarificationForfaitaireDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update TarificationForfaitaire partially : {}, {}", id, tarificationForfaitaireDTO);
        if (tarificationForfaitaireDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, tarificationForfaitaireDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!tarificationForfaitaireRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<TarificationForfaitaireDTO> result = tarificationForfaitaireService.partialUpdate(tarificationForfaitaireDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, tarificationForfaitaireDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /tarification-forfaitaires} : get all the tarificationForfaitaires.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of tarificationForfaitaires in body.
     */
    @GetMapping("/tarification-forfaitaires")
    public ResponseEntity<List<TarificationForfaitaireDTO>> getAllTarificationForfaitaires(Pageable pageable) {
        log.debug("REST request to get a page of TarificationForfaitaires");
        Page<TarificationForfaitaireDTO> page = tarificationForfaitaireService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /tarification-forfaitaires/:id} : get the "id" tarificationForfaitaire.
     *
     * @param id the id of the tarificationForfaitaireDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the tarificationForfaitaireDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/tarification-forfaitaires/{id}")
    public ResponseEntity<TarificationForfaitaireDTO> getTarificationForfaitaire(@PathVariable Long id) {
        log.debug("REST request to get TarificationForfaitaire : {}", id);
        Optional<TarificationForfaitaireDTO> tarificationForfaitaireDTO = tarificationForfaitaireService.findOne(id);
        return ResponseUtil.wrapOrNotFound(tarificationForfaitaireDTO);
    }

    /**
     * {@code DELETE  /tarification-forfaitaires/:id} : delete the "id" tarificationForfaitaire.
     *
     * @param id the id of the tarificationForfaitaireDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/tarification-forfaitaires/{id}")
    public ResponseEntity<Void> deleteTarificationForfaitaire(@PathVariable Long id) {
        log.debug("REST request to delete TarificationForfaitaire : {}", id);
        tarificationForfaitaireService.delete(id);
        return ResponseEntity
            .noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
