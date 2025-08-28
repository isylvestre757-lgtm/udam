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
import sn.cmu.udam.repository.ConventionForfaitRepository;
import sn.cmu.udam.security.jwt.TokenProvider;
import sn.cmu.udam.service.ConventionForfaitService;
import sn.cmu.udam.service.dto.ConventionForfaitDTO;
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
 * REST controller for managing {@link sn.cmu.udam.domain.ConventionForfait}.
 */
@RestController
@RequestMapping("/api")
public class ConventionForfaitResource {
private final Logger log = LoggerFactory.getLogger(ConventionForfaitResource.class);

private static final String ENTITY_NAME = "gestudamConventionForfait";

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

private final ConventionForfaitService conventionForfaitService;

private final ConventionForfaitRepository conventionForfaitRepository;

public ConventionForfaitResource(
    ConventionForfaitService conventionForfaitService,
    ConventionForfaitRepository conventionForfaitRepository
) {
    this.conventionForfaitService = conventionForfaitService;
    this.conventionForfaitRepository = conventionForfaitRepository;
}

/**
 * {@code POST  /convention-forfaits} : Create a new conventionForfait.
 *
 * @param conventionForfaitDTO the conventionForfaitDTO to create.
 * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new conventionForfaitDTO, or with status {@code 400 (Bad Request)} if the conventionForfait has already an ID.
 * @throws URISyntaxException if the Location URI syntax is incorrect.
 */
@PostMapping("/convention-forfaits")
public ResponseEntity<ConventionForfaitDTO> createConventionForfait(
    @RequestBody ConventionForfaitDTO conventionForfaitDTO
) throws URISyntaxException {
    log.debug("REST request to save ConventionForfait : {}", conventionForfaitDTO);
    if (conventionForfaitDTO.getId() != null) {
        throw new BadRequestAlertException("A new conventionForfait cannot already have an ID", ENTITY_NAME, "idexists");
    }
    ConventionForfaitDTO result = conventionForfaitService.save(conventionForfaitDTO);
    return ResponseEntity
        .created(new URI("/api/convention-forfaits/" + result.getId()))
        .headers(HeaderUtil.createEntityCreationAlert(applicationName, false, ENTITY_NAME, result.getId().toString()))
        .body(result);
}

/**
 * {@code PUT  /convention-forfaits/:id} : Updates an existing conventionForfait.
 *
 * @param id                   the id of the conventionForfaitDTO to save.
 * @param conventionForfaitDTO the conventionForfaitDTO to update.
 * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated conventionForfaitDTO,
 * or with status {@code 400 (Bad Request)} if the conventionForfaitDTO is not valid,
 * or with status {@code 500 (Internal Server Error)} if the conventionForfaitDTO couldn't be updated.
 * @throws URISyntaxException if the Location URI syntax is incorrect.
 */
@PutMapping("/convention-forfaits/{id}")
public ResponseEntity<ConventionForfaitDTO> updateConventionForfait(
    @PathVariable(value = "id", required = false) final Long id,
    @RequestBody ConventionForfaitDTO conventionForfaitDTO
) throws URISyntaxException {
    log.debug("REST request to update ConventionForfait : {}, {}", id, conventionForfaitDTO);
    if (conventionForfaitDTO.getId() == null) {
        throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
    }
    if (!Objects.equals(id, conventionForfaitDTO.getId())) {
        throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
    }

    if (!conventionForfaitRepository.existsById(id)) {
        throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
    }

    ConventionForfaitDTO result = conventionForfaitService.save(conventionForfaitDTO);
    return ResponseEntity
        .ok()
        .headers(HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, conventionForfaitDTO.getId().toString()))
        .body(result);
}

/**
 * {@code PATCH  /convention-forfaits/:id} : Partial updates given fields of an existing conventionForfait, field will ignore if it is null
 *
 * @param id                   the id of the conventionForfaitDTO to save.
 * @param conventionForfaitDTO the conventionForfaitDTO to update.
 * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated conventionForfaitDTO,
 * or with status {@code 400 (Bad Request)} if the conventionForfaitDTO is not valid,
 * or with status {@code 404 (Not Found)} if the conventionForfaitDTO is not found,
 * or with status {@code 500 (Internal Server Error)} if the conventionForfaitDTO couldn't be updated.
 * @throws URISyntaxException if the Location URI syntax is incorrect.
 */
@PatchMapping(value = "/convention-forfaits/{id}", consumes = "application/merge-patch+json")
public ResponseEntity<ConventionForfaitDTO> partialUpdateconventionForfait(
    @PathVariable(value = "id", required = false) final Long id,
    @RequestBody ConventionForfaitDTO conventionForfaitDTO
) throws URISyntaxException {
    log.debug("REST request to partial update conventionForfait partially : {}, {}", id, conventionForfaitDTO);
    if (conventionForfaitDTO.getId() == null) {
        throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
    }
    if (!Objects.equals(id, conventionForfaitDTO.getId())) {
        throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
    }

    if (!conventionForfaitRepository.existsById(id)) {
        throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
    }

    Optional<ConventionForfaitDTO> result = conventionForfaitService.partialUpdate(conventionForfaitDTO);

    return ResponseUtil.wrapOrNotFound(
        result,
        HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, conventionForfaitDTO.getId().toString())
    );
}

/**
 * {@code GET  /convention-forfaits} : get all the conventionForfaits.
 *
 * @param pageable the pagination information.
 * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of conventionForfaits in body.
 */
@GetMapping("/convention-forfaits")
public ResponseEntity<List<ConventionForfaitDTO>> getAllconventionForfaits(Pageable pageable) {
    log.debug("REST request to get a page of conventionForfaits");
    Page<ConventionForfaitDTO> page = conventionForfaitService.findAll(pageable);
    HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
    return ResponseEntity.ok().headers(headers).body(page.getContent());
}

/**
 * {@code GET  /convention-forfaits/:id} : get the "id" conventionForfait.
 *
 * @param id the id of the conventionForfaitDTO to retrieve.
 * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the conventionForfaitDTO, or with status {@code 404 (Not Found)}.
 */
@GetMapping("/convention-forfaits/{id}")
public ResponseEntity<ConventionForfaitDTO> getconventionForfait(@PathVariable Long id) {
    log.debug("REST request to get conventionForfait : {}", id);
    Optional<ConventionForfaitDTO> conventionForfaitDTO = conventionForfaitService.findOne(id);
    return ResponseUtil.wrapOrNotFound(conventionForfaitDTO);
}

/**
 * {@code DELETE  /convention-forfaits/:id} : delete the "id" conventionForfait.
 *
 * @param id the id of the conventionForfaitDTO to delete.
 * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
 */
@DeleteMapping("/convention-forfaits/{id}")
public ResponseEntity<Void> deleteconventionForfait(@PathVariable Long id) {
    log.debug("REST request to delete conventionForfait : {}", id);
    conventionForfaitService.delete(id);
    return ResponseEntity
        .noContent()
        .headers(HeaderUtil.createEntityDeletionAlert(applicationName, false, ENTITY_NAME, id.toString()))
        .build();
}


/**
 * GET  /convention-forfaits/convention : get all the Forfaits by convention.
 *
 * @param conventionId
 * @return the ResponseEntity with status 200 (OK) and the list of Forfait in body
 */
@GetMapping("/convention-forfaits/convention")
public List<ConventionForfaitDTO> getForfaitByconvention(@RequestParam(value = "conventionId") Long conventionId) {
    log.debug("REST request to get List of Forfait by convention : {}", conventionId);
    return conventionForfaitService.getForfaitByConvention(conventionId);
}


/**
 * GET  /convention-forfaits/convention/details : get page of Forfaits by convention.
 *
 * @param conventionId
 * @return the ResponseEntity with status 200 (OK) and the page of Forfait in body
 */
@GetMapping("/convention-forfaits/convention/details")
public ResponseEntity<List<ConventionForfaitDTO>> getForfaitByconvention(
    @RequestParam(value = "conventionId") Long conventionId,
    Pageable pageable
) {
    log.debug("REST request to get Page of Forfait by convention : {}", conventionId);
    Page<ConventionForfaitDTO> page = conventionForfaitService.getForfaitByConventionDetails(conventionId, pageable);
    HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
    return ResponseEntity.ok().headers(headers).body(page.getContent());
}


}
