package sn.cmu.udam.web.rest;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import sn.cmu.udam.service.BeneficiaireSunuService;
import sn.cmu.udam.service.dto.BeneficiaireSunuDTO;
import sn.cmu.udam.web.rest.errors.BadRequestAlertException;
import sn.cmu.udam.web.rest.util.HeaderUtil;
import sn.cmu.udam.web.rest.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing BeneficiaireSunu.
 */
@RestController
@RequestMapping("/api")
public class BeneficiaireSunuResource {

    private final Logger log = LoggerFactory.getLogger(BeneficiaireSunuResource.class);

    private static final String ENTITY_NAME = "gestamBeneficiaireSunu";

    private final BeneficiaireSunuService beneficiaireSunuService;

    public BeneficiaireSunuResource(BeneficiaireSunuService beneficiaireSunuService) {
        this.beneficiaireSunuService = beneficiaireSunuService;
    }

    /**
     * POST  /beneficiaire-sunus : Create a new beneficiaireSunu.
     *
     * @param beneficiaireSunuDTO the beneficiaireSunuDTO to create
     * @return the ResponseEntity with status 201 (Created) and with body the new beneficiaireSunuDTO, or with status 400 (Bad Request) if the beneficiaireSunu has already an ID
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PostMapping("/beneficiaire-sunus")
    public ResponseEntity<BeneficiaireSunuDTO> createBeneficiaireSunu(@RequestBody BeneficiaireSunuDTO beneficiaireSunuDTO) throws URISyntaxException {
        log.debug("REST request to save BeneficiaireSunu : {}", beneficiaireSunuDTO);
        if (beneficiaireSunuDTO.getId() != null) {
            throw new BadRequestAlertException("A new beneficiaireSunu cannot already have an ID", ENTITY_NAME, "idexists");
        }
        BeneficiaireSunuDTO result = beneficiaireSunuService.save(beneficiaireSunuDTO);
        return ResponseEntity.created(new URI("/api/beneficiaire-sunus/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * PUT  /beneficiaire-sunus : Updates an existing beneficiaireSunu.
     *
     * @param beneficiaireSunuDTO the beneficiaireSunuDTO to update
     * @return the ResponseEntity with status 200 (OK) and with body the updated beneficiaireSunuDTO,
     * or with status 400 (Bad Request) if the beneficiaireSunuDTO is not valid,
     * or with status 500 (Internal Server Error) if the beneficiaireSunuDTO couldn't be updated
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PutMapping("/beneficiaire-sunus")
    public ResponseEntity<BeneficiaireSunuDTO> updateBeneficiaireSunu(@RequestBody BeneficiaireSunuDTO beneficiaireSunuDTO) throws URISyntaxException {
        log.debug("REST request to update BeneficiaireSunu : {}", beneficiaireSunuDTO);
        if (beneficiaireSunuDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        BeneficiaireSunuDTO result = beneficiaireSunuService.save(beneficiaireSunuDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(ENTITY_NAME, beneficiaireSunuDTO.getId().toString()))
            .body(result);
    }

    /**
     * GET  /beneficiaire-sunus : get all the beneficiaireSunus.
     *
     * @param pageable the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of beneficiaireSunus in body
     */
    @GetMapping("/beneficiaire-sunus")
    public ResponseEntity<List<BeneficiaireSunuDTO>> getAllBeneficiaireSunus(Pageable pageable) {
        log.debug("REST request to get a page of BeneficiaireSunus");
        Page<BeneficiaireSunuDTO> page = beneficiaireSunuService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/beneficiaire-sunus");
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * GET  /beneficiaire-sunus/:id : get the "id" beneficiaireSunu.
     *
     * @param id the id of the beneficiaireSunuDTO to retrieve
     * @return the ResponseEntity with status 200 (OK) and with body the beneficiaireSunuDTO, or with status 404 (Not Found)
     */
    @GetMapping("/beneficiaire-sunus/{id}")
    public ResponseEntity<BeneficiaireSunuDTO> getBeneficiaireSunu(@PathVariable Long id) {
        log.debug("REST request to get BeneficiaireSunu : {}", id);
        Optional<BeneficiaireSunuDTO> beneficiaireSunuDTO = beneficiaireSunuService.findOne(id);
        return ResponseUtil.wrapOrNotFound(beneficiaireSunuDTO);
    }

    /**
     * DELETE  /beneficiaire-sunus/:id : delete the "id" beneficiaireSunu.
     *
     * @param id the id of the beneficiaireSunuDTO to delete
     * @return the ResponseEntity with status 200 (OK)
     */
    @DeleteMapping("/beneficiaire-sunus/{id}")
    public ResponseEntity<Void> deleteBeneficiaireSunu(@PathVariable Long id) {
        log.debug("REST request to delete BeneficiaireSunu : {}", id);
        beneficiaireSunuService.delete(id);
        return ResponseEntity.ok().headers(HeaderUtil.createEntityDeletionAlert(ENTITY_NAME, id.toString())).build();
    }



    /**
     * GET  /parrainages : get all the parrainages.
     *
     * @param pageable the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of parrainages in body
     */
    @GetMapping("/beneficiaire-sunus/parrainage")
    public ResponseEntity<List<BeneficiaireSunuDTO>> getAllBeneficiaireByParainage(@RequestParam(value = "parrainageId") Long parrainageId, Pageable pageable) {
        log.debug("REST request to get a page of Parrainages");

        Page<BeneficiaireSunuDTO> page = beneficiaireSunuService.getAllBeneficiaireByParainage(parrainageId, pageable);

        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(page, "/beneficiaire-sunus/parrainage/{parrainageId}");
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }
}
