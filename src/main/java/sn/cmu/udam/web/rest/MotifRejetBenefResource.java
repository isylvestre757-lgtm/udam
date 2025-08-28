package sn.cmu.udam.web.rest;
import sn.cmu.udam.service.MotifRejetBenefService;
import sn.cmu.udam.web.rest.errors.BadRequestAlertException;
import sn.cmu.udam.web.rest.util.HeaderUtil;
import sn.cmu.udam.web.rest.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;
import sn.cmu.udam.service.dto.MotifRejetBenefDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.net.URISyntaxException;

import java.util.List;
import java.util.Optional;

/**
 * REST controller for managing MotifRejetBenef.
 */
@RestController
@RequestMapping("/api")
public class MotifRejetBenefResource {

    private final Logger log = LoggerFactory.getLogger(MotifRejetBenefResource.class);

    private static final String ENTITY_NAME = "udamMotifRejetBenef";

    private final MotifRejetBenefService motifRejetBenefService;

    public MotifRejetBenefResource(MotifRejetBenefService motifRejetBenefService) {
        this.motifRejetBenefService = motifRejetBenefService;
    }

    /**
     * POST  /motif-rejet-benefs : Create a new motifRejetBenef.
     *
     * @param motifRejetBenefDTO the motifRejetBenefDTO to create
     * @return the ResponseEntity with status 201 (Created) and with body the new motifRejetBenefDTO, or with status 400 (Bad Request) if the motifRejetBenef has already an ID
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PostMapping("/motif-rejet-benefs")
    public ResponseEntity<MotifRejetBenefDTO> createMotifRejetBenef(@RequestBody MotifRejetBenefDTO motifRejetBenefDTO) throws URISyntaxException {
        log.debug("REST request to save MotifRejetBenef : {}", motifRejetBenefDTO);
        if (motifRejetBenefDTO.getId() != null) {
            throw new BadRequestAlertException("A new motifRejetBenef cannot already have an ID", ENTITY_NAME, "idexists");
        }
        MotifRejetBenefDTO result = motifRejetBenefService.save(motifRejetBenefDTO);
        return ResponseEntity.created(new URI("/api/motif-rejet-benefs/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * PUT  /motif-rejet-benefs : Updates an existing motifRejetBenef.
     *
     * @param motifRejetBenefDTO the motifRejetBenefDTO to update
     * @return the ResponseEntity with status 200 (OK) and with body the updated motifRejetBenefDTO,
     * or with status 400 (Bad Request) if the motifRejetBenefDTO is not valid,
     * or with status 500 (Internal Server Error) if the motifRejetBenefDTO couldn't be updated
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PutMapping("/motif-rejet-benefs")
    public ResponseEntity<MotifRejetBenefDTO> updateMotifRejetBenef(@RequestBody MotifRejetBenefDTO motifRejetBenefDTO) throws URISyntaxException {
        log.debug("REST request to update MotifRejetBenef : {}", motifRejetBenefDTO);
        if (motifRejetBenefDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        MotifRejetBenefDTO result = motifRejetBenefService.save(motifRejetBenefDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(ENTITY_NAME, motifRejetBenefDTO.getId().toString()))
            .body(result);
    }

    /**
     * GET  /motif-rejet-benefs : get all the motifRejetBenefs.
     *
     * @param pageable the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of motifRejetBenefs in body
     */
    @GetMapping("/motif-rejet-benefs")
    public ResponseEntity<List<MotifRejetBenefDTO>> getAllMotifRejetBenefs(Pageable pageable) {
        log.debug("REST request to get a page of MotifRejetBenefs");
        Page<MotifRejetBenefDTO> page = motifRejetBenefService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/motif-rejet-benefs");
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * GET  /motif-rejet-benefs/:id : get the "id" motifRejetBenef.
     *
     * @param id the id of the motifRejetBenefDTO to retrieve
     * @return the ResponseEntity with status 200 (OK) and with body the motifRejetBenefDTO, or with status 404 (Not Found)
     */
    @GetMapping("/motif-rejet-benefs/{id}")
    public ResponseEntity<MotifRejetBenefDTO> getMotifRejetBenef(@PathVariable Long id) {
        log.debug("REST request to get MotifRejetBenef : {}", id);
        Optional<MotifRejetBenefDTO> motifRejetBenefDTO = motifRejetBenefService.findOne(id);
        return ResponseUtil.wrapOrNotFound(motifRejetBenefDTO);
    }

    /**
     * DELETE  /motif-rejet-benefs/:id : delete the "id" motifRejetBenef.
     *
     * @param id the id of the motifRejetBenefDTO to delete
     * @return the ResponseEntity with status 200 (OK)
     */
    @DeleteMapping("/motif-rejet-benefs/{id}")
    public ResponseEntity<Void> deleteMotifRejetBenef(@PathVariable Long id) {
        log.debug("REST request to delete MotifRejetBenef : {}", id);
        motifRejetBenefService.delete(id);
        return ResponseEntity.ok().headers(HeaderUtil.createEntityDeletionAlert(ENTITY_NAME, id.toString())).build();
    }
}
