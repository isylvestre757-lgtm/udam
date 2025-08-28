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
import sn.cmu.udam.repository.TypeBeneficiaireForfaitRepository;
import sn.cmu.udam.security.jwt.TokenProvider;
import sn.cmu.udam.service.TypeBeneficiaireForfaitService;
import sn.cmu.udam.service.dto.TypeBeneficiaireForfaitDTO;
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
 * REST controller for managing {@link sn.cmu.udam.domain.TypeBeneficiaireForfait}.
 */
@RestController
@RequestMapping("/api")
public class TypeBeneficiaireForfaitResource {
    private final Logger log = LoggerFactory.getLogger(TypeBeneficiaireForfaitResource.class);

    private static final String ENTITY_NAME = "gestudamTypeBeneficiaireForfait";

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

    private final TypeBeneficiaireForfaitService typeBeneficiaireForfaitService;

    private final TypeBeneficiaireForfaitRepository typeBeneficiaireForfaitRepository;

    public TypeBeneficiaireForfaitResource(
        TypeBeneficiaireForfaitService typeBeneficiaireForfaitService,
        TypeBeneficiaireForfaitRepository typeBeneficiaireForfaitRepository
    ) {
        this.typeBeneficiaireForfaitService = typeBeneficiaireForfaitService;
        this.typeBeneficiaireForfaitRepository = typeBeneficiaireForfaitRepository;
    }

    /**
     * {@code POST  /type-beneficiaire-forfaits} : Create a new typeBeneficiaireForfait.
     *
     * @param TypeBeneficiaireForfaitDTO the TypeBeneficiaireForfaitDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new TypeBeneficiaireForfaitDTO, or with status {@code 400 (Bad Request)} if the typeBeneficiaireForfait has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("/type-beneficiaire-forfaits")
    public ResponseEntity<TypeBeneficiaireForfaitDTO> createTypeBeneficiaireForfait(
        @RequestBody TypeBeneficiaireForfaitDTO TypeBeneficiaireForfaitDTO
    ) throws URISyntaxException {
        log.debug("REST request to save typeBeneficiaireForfait : {}", TypeBeneficiaireForfaitDTO);
        if (TypeBeneficiaireForfaitDTO.getId() != null) {
            throw new BadRequestAlertException("A new typeBeneficiaireForfait cannot already have an ID", ENTITY_NAME, "idexists");
        }
        TypeBeneficiaireForfaitDTO result = typeBeneficiaireForfaitService.save(TypeBeneficiaireForfaitDTO);
        return ResponseEntity
            .created(new URI("/api/type-beneficiaire-forfaits/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, false, ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * {@code PUT  /type-beneficiaire-forfaits/:id} : Updates an existing typeBeneficiaireForfait.
     *
     * @param id the id of the TypeBeneficiaireForfaitDTO to save.
     * @param TypeBeneficiaireForfaitDTO the TypeBeneficiaireForfaitDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated TypeBeneficiaireForfaitDTO,
     * or with status {@code 400 (Bad Request)} if the TypeBeneficiaireForfaitDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the TypeBeneficiaireForfaitDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/type-beneficiaire-forfaits/{id}")
    public ResponseEntity<TypeBeneficiaireForfaitDTO> updateTypeBeneficiaireForfait(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody TypeBeneficiaireForfaitDTO TypeBeneficiaireForfaitDTO
    ) throws URISyntaxException {
        log.debug("REST request to update typeBeneficiaireForfait : {}, {}", id, TypeBeneficiaireForfaitDTO);
        if (TypeBeneficiaireForfaitDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, TypeBeneficiaireForfaitDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!typeBeneficiaireForfaitRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        TypeBeneficiaireForfaitDTO result = typeBeneficiaireForfaitService.save(TypeBeneficiaireForfaitDTO);
        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, TypeBeneficiaireForfaitDTO.getId().toString()))
            .body(result);
    }

    /**
     * {@code PATCH  /type-beneficiaire-forfaits/:id} : Partial updates given fields of an existing typeBeneficiaireForfait, field will ignore if it is null
     *
     * @param id the id of the TypeBeneficiaireForfaitDTO to save.
     * @param TypeBeneficiaireForfaitDTO the TypeBeneficiaireForfaitDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated TypeBeneficiaireForfaitDTO,
     * or with status {@code 400 (Bad Request)} if the TypeBeneficiaireForfaitDTO is not valid,
     * or with status {@code 404 (Not Found)} if the TypeBeneficiaireForfaitDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the TypeBeneficiaireForfaitDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/type-beneficiaire-forfaits/{id}", consumes = "application/merge-patch+json")
    public ResponseEntity<TypeBeneficiaireForfaitDTO> partialUpdateTypeBeneficiaireForfait(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody TypeBeneficiaireForfaitDTO TypeBeneficiaireForfaitDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update typeBeneficiaireForfait partially : {}, {}", id, TypeBeneficiaireForfaitDTO);
        if (TypeBeneficiaireForfaitDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, TypeBeneficiaireForfaitDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!typeBeneficiaireForfaitRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<TypeBeneficiaireForfaitDTO> result = typeBeneficiaireForfaitService.partialUpdate(TypeBeneficiaireForfaitDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, TypeBeneficiaireForfaitDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /type-beneficiaire-forfaits} : get all the typeBeneficiaireForfaits.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of typeBeneficiaireForfaits in body.
     */
    @GetMapping("/type-beneficiaire-forfaits")
    public ResponseEntity<List<TypeBeneficiaireForfaitDTO>> getAllTypeBeneficiaireForfaits(Pageable pageable) {
        log.debug("REST request to get a page of typeBeneficiaireForfaits");
        Page<TypeBeneficiaireForfaitDTO> page = typeBeneficiaireForfaitService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /type-beneficiaire-forfaits/:id} : get the "id" typeBeneficiaireForfait.
     *
     * @param id the id of the TypeBeneficiaireForfaitDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the TypeBeneficiaireForfaitDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/type-beneficiaire-forfaits/{id}")
    public ResponseEntity<TypeBeneficiaireForfaitDTO> getTypeBeneficiaireForfait(@PathVariable Long id) {
        log.debug("REST request to get typeBeneficiaireForfait : {}", id);
        Optional<TypeBeneficiaireForfaitDTO> TypeBeneficiaireForfaitDTO = typeBeneficiaireForfaitService.findOne(id);
        return ResponseUtil.wrapOrNotFound(TypeBeneficiaireForfaitDTO);
    }

    /**
     * {@code DELETE  /type-beneficiaire-forfaits/:id} : delete the "id" typeBeneficiaireForfait.
     *
     * @param id the id of the TypeBeneficiaireForfaitDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/type-beneficiaire-forfaits/{id}")
    public ResponseEntity<Void> deleteTypeBeneficiaireForfait(@PathVariable Long id) {
        log.debug("REST request to delete typeBeneficiaireForfait : {}", id);
        typeBeneficiaireForfaitService.delete(id);
        return ResponseEntity
            .noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, false, ENTITY_NAME, id.toString()))
            .build();
    }


    /**
     * GET  /type-beneficiaire-forfaits/type-beneficiaire : get all the Forfaits by type-beneficiaire.
     *
     * @param typeBeneficiaireId
     * @return the ResponseEntity with status 200 (OK) and the list of Forfait in body
     */
    @GetMapping("/type-beneficiaire-forfaits/type-beneficiaire")
    public List<TypeBeneficiaireForfaitDTO> getForfaitByTypeBeneficiaire(@RequestParam(value = "typeBeneficiaireId") Long typeBeneficiaireId) {
        log.debug("REST request to get List of Forfait by type-beneficiaire : {}", typeBeneficiaireId);
        return typeBeneficiaireForfaitService.getForfaitByTypeBeneficiaire(typeBeneficiaireId);
    }


    /**
     * GET  /type-beneficiaire-forfaits/type-beneficiaire/details : get page of Forfaits by typeBeneficiaire.
     *
     * @param typeBeneficiaireId
     * @return the ResponseEntity with status 200 (OK) and the page of Forfait in body
     */
    @GetMapping("/type-beneficiaire-forfaits/type-beneficiaire/details")
    public ResponseEntity<List<TypeBeneficiaireForfaitDTO>> getForfaitByTypeBeneficiaire(
        @RequestParam(value = "typeBeneficiaireId") Long typeBeneficiaireId,
        Pageable pageable
    ) {
        log.debug("REST request to get Page of Forfait by typeBeneficiaire : {}", typeBeneficiaireId);
        Page<TypeBeneficiaireForfaitDTO> page = typeBeneficiaireForfaitService.getForfaitByTypeBeneficiaireDetails(typeBeneficiaireId, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }


}
