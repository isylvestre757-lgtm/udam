package sn.cmu.udam.web.rest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import sn.cmu.udam.config.ApplicationProperties;
import sn.cmu.udam.repository.ConventionPaquetBenRepository;
import sn.cmu.udam.security.jwt.TokenProvider;
import sn.cmu.udam.service.ConventionPaquetBenService;
import sn.cmu.udam.service.TypeBeneficiaireService;
import sn.cmu.udam.service.dto.ConventionPaquetBenDTO;
import sn.cmu.udam.service.dto.TypeBeneficiaireDTO;
import sn.cmu.udam.web.rest.errors.BadRequestAlertException;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

import javax.servlet.http.HttpServletRequest;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * REST controller for managing {@link sn.cmu.udam.domain.ConventionPaquetBen}.
 */
@RestController
@RequestMapping("/api")
public class ConventionPaquetBenResource {
    private final Logger log = LoggerFactory.getLogger(ConventionPaquetBenResource.class);

    private static final String ENTITY_NAME = "gestudamConventionPaquetBen";

    private static final String URL_ADMIN = "http://localhost:8081/";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    @Autowired
    private HttpServletRequest request;

    @Autowired
    private ApplicationProperties applicationProperties;

    @Autowired
    private TokenProvider tokenProvider;

    public static final String AUTHORIZATION_HEADER = "Authorization";

    private final ConventionPaquetBenService conventionPaquetBenService;

    private final ConventionPaquetBenRepository conventionPaquetBenRepository;
    private final TypeBeneficiaireService typeBeneficiaireService;

    public ConventionPaquetBenResource(
        ConventionPaquetBenService conventionPaquetBenService,
        ConventionPaquetBenRepository conventionPaquetBenRepository,
        TypeBeneficiaireService typeBeneficiaireService) {
        this.conventionPaquetBenService = conventionPaquetBenService;
        this.conventionPaquetBenRepository = conventionPaquetBenRepository;
        this.typeBeneficiaireService = typeBeneficiaireService;
    }

    /**
     * {@code POST  /convention-paquetBens} : Create a new conventionPaquetBen.
     *
     * @param conventionPaquetBenDTO the conventionPaquetBenDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new conventionPaquetBenDTO, or with status {@code 400 (Bad Request)} if the conventionPaquetBen has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("/convention-paquetBens")
    public ResponseEntity<ConventionPaquetBenDTO> createConventionPaquetBen(
        @RequestBody ConventionPaquetBenDTO conventionPaquetBenDTO
    ) throws URISyntaxException {
        log.debug("REST request to save ConventionPaquetBen : {}", conventionPaquetBenDTO);
        if (conventionPaquetBenDTO.getId() != null) {
            throw new BadRequestAlertException("A new conventionPaquetBen cannot already have an ID", ENTITY_NAME, "idexists");
        }
        ConventionPaquetBenDTO result = conventionPaquetBenService.save(conventionPaquetBenDTO);
        return ResponseEntity
            .created(new URI("/api/convention-paquetBens/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, false, ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * {@code PUT  /convention-paquetBens/:id} : Updates an existing conventionPaquetBen.
     *
     * @param id the id of the conventionPaquetBenDTO to save.
     * @param conventionPaquetBenDTO the conventionPaquetBenDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated conventionPaquetBenDTO,
     * or with status {@code 400 (Bad Request)} if the conventionPaquetBenDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the conventionPaquetBenDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/convention-paquetBens/{id}")
    public ResponseEntity<ConventionPaquetBenDTO> updateConventionPaquetBen(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody ConventionPaquetBenDTO conventionPaquetBenDTO
    ) throws URISyntaxException {
        log.debug("REST request to update ConventionPaquetBen : {}, {}", id, conventionPaquetBenDTO);
        if (conventionPaquetBenDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, conventionPaquetBenDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!conventionPaquetBenRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        ConventionPaquetBenDTO result = conventionPaquetBenService.save(conventionPaquetBenDTO);
        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, conventionPaquetBenDTO.getId().toString()))
            .body(result);
    }

    /**
     * {@code PATCH  /convention-paquetBens/:id} : Partial updates given fields of an existing conventionPaquetBen, field will ignore if it is null
     *
     * @param id the id of the conventionPaquetBenDTO to save.
     * @param conventionPaquetBenDTO the conventionPaquetBenDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated conventionPaquetBenDTO,
     * or with status {@code 400 (Bad Request)} if the conventionPaquetBenDTO is not valid,
     * or with status {@code 404 (Not Found)} if the conventionPaquetBenDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the conventionPaquetBenDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/convention-paquetBens/{id}", consumes = "application/merge-patch+json")
    public ResponseEntity<ConventionPaquetBenDTO> partialUpdateconventionPaquetBen(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody ConventionPaquetBenDTO conventionPaquetBenDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update conventionPaquetBen partially : {}, {}", id, conventionPaquetBenDTO);
        if (conventionPaquetBenDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, conventionPaquetBenDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!conventionPaquetBenRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<ConventionPaquetBenDTO> result = conventionPaquetBenService.partialUpdate(conventionPaquetBenDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, conventionPaquetBenDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /convention-paquetBens} : get all the conventionPaquetBens.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of conventionPaquetBens in body.
     */
    @GetMapping("/convention-paquetBens")
    public ResponseEntity<List<ConventionPaquetBenDTO>> getAllconventionPaquetBens(Pageable pageable) {
        log.debug("REST request to get a page of conventionPaquetBens");
        Page<ConventionPaquetBenDTO> page = conventionPaquetBenService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /convention-paquetBens/:id} : get the "id" conventionPaquetBen.
     *
     * @param id the id of the conventionPaquetBenDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the conventionPaquetBenDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/convention-paquetBens/{id}")
    public ResponseEntity<ConventionPaquetBenDTO> getconventionPaquetBen(@PathVariable Long id) {
        log.debug("REST request to get conventionPaquetBen : {}", id);
        Optional<ConventionPaquetBenDTO> conventionPaquetBenDTO = conventionPaquetBenService.findOne(id);
        return ResponseUtil.wrapOrNotFound(conventionPaquetBenDTO);
    }

    /**
     * {@code DELETE  /convention-paquetBens/:id} : delete the "id" conventionPaquetBen.
     *
     * @param id the id of the conventionPaquetBenDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/convention-paquetBens/{id}")
    public ResponseEntity<Void> deleteconventionPaquetBen(@PathVariable Long id) {
        log.debug("REST request to delete conventionPaquetBen : {}", id);
        conventionPaquetBenService.delete(id);
        return ResponseEntity
            .noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, false, ENTITY_NAME, id.toString()))
            .build();
    }


    /**
     * GET  /convention-paquetBens/convention : get all the PaquetBens by convention.
     *
     * @param conventionId
     * @return the ResponseEntity with status 200 (OK) and the list of PaquetBen in body
     */
    @GetMapping("/convention-paquetBens/convention")
    public List<ConventionPaquetBenDTO> getPaquetBenByconvention(@RequestParam(value = "conventionId") Long conventionId) {
        log.debug("REST request to get List of PaquetBen by convention : {}", conventionId);
        return conventionPaquetBenService.getPaquetBenByConvention(conventionId);
    }


    /**
     * GET  /convention-paquetBens/convention/details : get page of paquetBens by convention.
     *
     * @param conventionId
     * @return the ResponseEntity with status 200 (OK) and the page of paquetBen in body
     */
    @GetMapping("/convention-paquetBens/convention/details")
    public ResponseEntity<List<ConventionPaquetBenDTO>> getPaquetBenByconvention(
        @RequestParam(value = "conventionId") Long conventionId,
        Pageable pageable
    ) {
        log.debug("REST request to get Page of paquetBen by convention : {}", conventionId);
        Page<ConventionPaquetBenDTO> page = conventionPaquetBenService.getPaquetBenByConventionDetails(conventionId, pageable);



        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }


}
