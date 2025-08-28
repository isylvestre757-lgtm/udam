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
import sn.cmu.udam.repository.ProfilPrestataireRepository;
import sn.cmu.udam.service.ProfilPrestataireService;
import sn.cmu.udam.service.dto.ProfilPrestataireDTO;
import sn.cmu.udam.web.rest.errors.BadRequestAlertException;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link sn.cmu.udam.domain.ProfilPrestataire}.
 */
@RestController
@RequestMapping("/api")
public class ProfilPrestataireResource {

    private final Logger log = LoggerFactory.getLogger(ProfilPrestataireResource.class);

    private static final String ENTITY_NAME = "udamProfilPrestataire";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final ProfilPrestataireService profilPrestataireService;

    private final ProfilPrestataireRepository profilPrestataireRepository;

    public ProfilPrestataireResource(
        ProfilPrestataireService profilPrestataireService,
        ProfilPrestataireRepository profilPrestataireRepository
    ) {
        this.profilPrestataireService = profilPrestataireService;
        this.profilPrestataireRepository = profilPrestataireRepository;
    }

    /**
     * {@code POST  /profil-prestataires} : Create a new profilPrestataire.
     *
     * @param profilPrestataireDTO the profilPrestataireDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new profilPrestataireDTO, or with status {@code 400 (Bad Request)} if the profilPrestataire has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("/profil-prestataires")
    public ResponseEntity<ProfilPrestataireDTO> createProfilPrestataire(@RequestBody ProfilPrestataireDTO profilPrestataireDTO)
        throws URISyntaxException {
        log.debug("REST request to save ProfilPrestataire : {}", profilPrestataireDTO);
        if (profilPrestataireDTO.getId() != null) {
            throw new BadRequestAlertException("A new profilPrestataire cannot already have an ID", ENTITY_NAME, "idexists");
        }
        ProfilPrestataireDTO result = profilPrestataireService.save(profilPrestataireDTO);
        return ResponseEntity
            .created(new URI("/api/profil-prestataires/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * {@code PUT  /profil-prestataires/:id} : Updates an existing profilPrestataire.
     *
     * @param id the id of the profilPrestataireDTO to save.
     * @param profilPrestataireDTO the profilPrestataireDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated profilPrestataireDTO,
     * or with status {@code 400 (Bad Request)} if the profilPrestataireDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the profilPrestataireDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/profil-prestataires/{id}")
    public ResponseEntity<ProfilPrestataireDTO> updateProfilPrestataire(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody ProfilPrestataireDTO profilPrestataireDTO
    ) throws URISyntaxException {
        log.debug("REST request to update ProfilPrestataire : {}, {}", id, profilPrestataireDTO);
        if (profilPrestataireDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, profilPrestataireDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!profilPrestataireRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        ProfilPrestataireDTO result = profilPrestataireService.save(profilPrestataireDTO);
        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, profilPrestataireDTO.getId().toString()))
            .body(result);
    }

    /**
     * {@code PATCH  /profil-prestataires/:id} : Partial updates given fields of an existing profilPrestataire, field will ignore if it is null
     *
     * @param id the id of the profilPrestataireDTO to save.
     * @param profilPrestataireDTO the profilPrestataireDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated profilPrestataireDTO,
     * or with status {@code 400 (Bad Request)} if the profilPrestataireDTO is not valid,
     * or with status {@code 404 (Not Found)} if the profilPrestataireDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the profilPrestataireDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/profil-prestataires/{id}", consumes = "application/merge-patch+json")
    public ResponseEntity<ProfilPrestataireDTO> partialUpdateProfilPrestataire(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody ProfilPrestataireDTO profilPrestataireDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update ProfilPrestataire partially : {}, {}", id, profilPrestataireDTO);
        if (profilPrestataireDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, profilPrestataireDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!profilPrestataireRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<ProfilPrestataireDTO> result = profilPrestataireService.partialUpdate(profilPrestataireDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, profilPrestataireDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /profil-prestataires} : get all the profilPrestataires.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of profilPrestataires in body.
     */
    @GetMapping("/profil-prestataires")
    public ResponseEntity<List<ProfilPrestataireDTO>> getAllProfilPrestataires(Pageable pageable) {
        log.debug("REST request to get a page of ProfilPrestataires");
        Page<ProfilPrestataireDTO> page = profilPrestataireService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /profil-prestataires/:id} : get the "id" profilPrestataire.
     *
     * @param id the id of the profilPrestataireDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the profilPrestataireDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/profil-prestataires/{id}")
    public ResponseEntity<ProfilPrestataireDTO> getProfilPrestataire(@PathVariable Long id) {
        log.debug("REST request to get ProfilPrestataire : {}", id);
        Optional<ProfilPrestataireDTO> profilPrestataireDTO = profilPrestataireService.findOne(id);
        return ResponseUtil.wrapOrNotFound(profilPrestataireDTO);
    }

    /**
     * {@code DELETE  /profil-prestataires/:id} : delete the "id" profilPrestataire.
     *
     * @param id the id of the profilPrestataireDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/profil-prestataires/{id}")
    public ResponseEntity<Void> deleteProfilPrestataire(@PathVariable Long id) {
        log.debug("REST request to delete ProfilPrestataire : {}", id);
        profilPrestataireService.delete(id);
        return ResponseEntity
            .noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
