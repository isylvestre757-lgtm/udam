package sn.cmu.udam.web.rest;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Optional;

import javax.validation.Valid;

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

//import io.github.jhipster.web.util.ResponseUtil;
import sn.cmu.udam.service.ParrainageBeneficiaireService;
import sn.cmu.udam.service.dto.ParrainageBeneficiaireDTO;
import sn.cmu.udam.web.rest.errors.BadRequestAlertException;
import sn.cmu.udam.web.rest.util.HeaderUtil;
import sn.cmu.udam.web.rest.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing ParrainageBeneficiaire.
 */
@RestController
@RequestMapping("/api")
public class ParrainageBeneficiaireResource {

    private final Logger log = LoggerFactory.getLogger(ParrainageBeneficiaireResource.class);

    private static final String ENTITY_NAME = "udamParrainageBeneficiaire";

    private final ParrainageBeneficiaireService parrainageBeneficiaireService;

    public ParrainageBeneficiaireResource(ParrainageBeneficiaireService parrainageBeneficiaireService) {
        this.parrainageBeneficiaireService = parrainageBeneficiaireService;
    }

    /**
     * POST  /parrainage-beneficiaires : Create a new parrainageBeneficiaire.
     *
     * @param parrainageBeneficiaireDTO the parrainageBeneficiaireDTO to create
     * @return the ResponseEntity with status 201 (Created) and with body the new parrainageBeneficiaireDTO, or with status 400 (Bad Request) if the parrainageBeneficiaire has already an ID
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PostMapping("/parrainage-beneficiaires")
    public ResponseEntity<ParrainageBeneficiaireDTO> createParrainageBeneficiaire(@Valid @RequestBody ParrainageBeneficiaireDTO parrainageBeneficiaireDTO) throws URISyntaxException {
        log.debug("REST request to save ParrainageBeneficiaire : {}", parrainageBeneficiaireDTO);
        if (parrainageBeneficiaireDTO.getId() != null) {
            throw new BadRequestAlertException("A new parrainageBeneficiaire cannot already have an ID", ENTITY_NAME, "idexists");
        }
        ParrainageBeneficiaireDTO result = parrainageBeneficiaireService.save(parrainageBeneficiaireDTO);
        return ResponseEntity.created(new URI("/api/parrainage-beneficiaires/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * PUT  /parrainage-beneficiaires : Updates an existing parrainageBeneficiaire.
     *
     * @param parrainageBeneficiaireDTO the parrainageBeneficiaireDTO to update
     * @return the ResponseEntity with status 200 (OK) and with body the updated parrainageBeneficiaireDTO,
     * or with status 400 (Bad Request) if the parrainageBeneficiaireDTO is not valid,
     * or with status 500 (Internal Server Error) if the parrainageBeneficiaireDTO couldn't be updated
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PutMapping("/parrainage-beneficiaires")
    public ResponseEntity<ParrainageBeneficiaireDTO> updateParrainageBeneficiaire(@Valid @RequestBody ParrainageBeneficiaireDTO parrainageBeneficiaireDTO) throws URISyntaxException {
        log.debug("REST request to update ParrainageBeneficiaire : {}", parrainageBeneficiaireDTO);
        if (parrainageBeneficiaireDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        ParrainageBeneficiaireDTO result = parrainageBeneficiaireService.save(parrainageBeneficiaireDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(ENTITY_NAME, parrainageBeneficiaireDTO.getId().toString()))
            .body(result);
    }

    /**
     * GET  /parrainage-beneficiaires : get all the parrainageBeneficiaires.
     *
     * @param pageable the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of parrainageBeneficiaires in body
     */
    @GetMapping("/parrainage-beneficiaires")
    public ResponseEntity<List<ParrainageBeneficiaireDTO>> getAllParrainageBeneficiaires(Pageable pageable) {
        log.debug("REST request to get a page of ParrainageBeneficiaires");
        Page<ParrainageBeneficiaireDTO> page = parrainageBeneficiaireService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/parrainage-beneficiaires");
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * GET  /parrainage-beneficiaires/:id : get the "id" parrainageBeneficiaire.
     *
     * @param id the id of the parrainageBeneficiaireDTO to retrieve
     * @return the ResponseEntity with status 200 (OK) and with body the parrainageBeneficiaireDTO, or with status 404 (Not Found)
     */
    @GetMapping("/parrainage-beneficiaires/{id}")
    public ResponseEntity<ParrainageBeneficiaireDTO> getParrainageBeneficiaire(@PathVariable Long id) {
        log.debug("REST request to get ParrainageBeneficiaire : {}", id);
        Optional<ParrainageBeneficiaireDTO> parrainageBeneficiaireDTO = parrainageBeneficiaireService.findOne(id);
        return ResponseUtil.wrapOrNotFound(parrainageBeneficiaireDTO);
    }

    /**
     * DELETE  /parrainage-beneficiaires/:id : delete the "id" parrainageBeneficiaire.
     *
     * @param id the id of the parrainageBeneficiaireDTO to delete
     * @return the ResponseEntity with status 200 (OK)
     */
    @DeleteMapping("/parrainage-beneficiaires/{id}")
    public ResponseEntity<Void> deleteParrainageBeneficiaire(@PathVariable Long id) {
        log.debug("REST request to delete ParrainageBeneficiaire : {}", id);
        parrainageBeneficiaireService.delete(id);
        return ResponseEntity.ok().headers(HeaderUtil.createEntityDeletionAlert(ENTITY_NAME, id.toString())).build();
    }

      /**
     * GET  /parrainage-beneficiaires : get all the parrainageBeneficiaires.
     *
     * @param pageable the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of parrainageBeneficiaires in body
     */
    @GetMapping("/parrainage-beneficiaires/structure")
    public ResponseEntity<List<ParrainageBeneficiaireDTO>> getParrainBenefByStructures(@RequestParam(value = "codeStructure") String codeStructure,Pageable pageable) {
        log.debug("REST request to get a page of ParrainageBeneficiaires");
        Page<ParrainageBeneficiaireDTO> page = parrainageBeneficiaireService.findParrainBenefByStructure(codeStructure, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/parrainage-beneficiaires/structure");
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }
}
