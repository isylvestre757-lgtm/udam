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
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import sn.cmu.udam.repository.ForfaitMedicamentRepository;
import sn.cmu.udam.service.ForfaitMedicamentService;
import sn.cmu.udam.service.MedicamentConventionService;
import sn.cmu.udam.service.dto.*;
import sn.cmu.udam.web.rest.errors.BadRequestAlertException;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link sn.cmu.udam.domain.ForfaitMedicament}.
 */
@RestController
@RequestMapping("/api")
public class ForfaitMedicamentResource {

    private final Logger log = LoggerFactory.getLogger(ForfaitMedicamentResource.class);

    private static final String ENTITY_NAME = "udamForfaitMedicament";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;



    public static final String AUTHORIZATION_HEADER = "Authorization";

   private final ForfaitMedicamentService forfaitMedicamentService;

  //  private final MedicamentConventionService medicamentConventionService;

    private final ForfaitMedicamentRepository forfaitMedicamentRepository;

    public ForfaitMedicamentResource(
        ForfaitMedicamentService forfaitMedicamentService,
        MedicamentConventionService medicamentConventionService,
        ForfaitMedicamentRepository forfaitMedicamentRepository
    ) {
        this.forfaitMedicamentService = forfaitMedicamentService;
    //    this.medicamentConventionService = medicamentConventionService;
        this.forfaitMedicamentRepository = forfaitMedicamentRepository;
    }

    /**
     * {@code POST  /forfait-medicaments} : Create a new forfaitMedicament.
     *
     * @param forfaitMedicamentDTO the forfaitMedicamentDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new forfaitMedicamentDTO, or with status {@code 400 (Bad Request)} if the forfaitMedicament has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("/forfait-medicaments")
    public ResponseEntity<ForfaitMedicamentDTO> createForfaitMedicament(
        @RequestBody ForfaitMedicamentDTO forfaitMedicamentDTO
    ) throws URISyntaxException {
        log.debug("REST request to save ForfaitMedicament : {}", forfaitMedicamentDTO);
        if (forfaitMedicamentDTO.getId() != null) {
            throw new BadRequestAlertException("A new forfaitMedicament cannot already have an ID", ENTITY_NAME, "idexists");
        }
        ForfaitMedicamentDTO result = forfaitMedicamentService.save(forfaitMedicamentDTO);
        return ResponseEntity
            .created(new URI("/api/forfait-medicaments/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, false, ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * {@code PUT  /forfait-medicaments/:id} : Updates an existing forfaitMedicament.
     *
     * @param id the id of the forfaitMedicamentDTO to save.
     * @param forfaitMedicamentDTO the forfaitMedicamentDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated forfaitMedicamentDTO,
     * or with status {@code 400 (Bad Request)} if the forfaitMedicamentDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the forfaitMedicamentDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/forfait-medicaments/{id}")
    public ResponseEntity<ForfaitMedicamentDTO> updateForfaitMedicament(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody ForfaitMedicamentDTO forfaitMedicamentDTO
    ) throws URISyntaxException {
        log.debug("REST request to update ForfaitMedicament : {}, {}", id, forfaitMedicamentDTO);
        if (forfaitMedicamentDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, forfaitMedicamentDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!forfaitMedicamentRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        ForfaitMedicamentDTO result = forfaitMedicamentService.save(forfaitMedicamentDTO);
        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, forfaitMedicamentDTO.getId().toString()))
            .body(result);
    }

    /**
     * {@code PATCH  /forfait-medicaments/:id} : Partial updates given fields of an existing forfaitMedicament, field will ignore if it is null
     *
     * @param id the id of the forfaitMedicamentDTO to save.
     * @param forfaitMedicamentDTO the forfaitMedicamentDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated forfaitMedicamentDTO,
     * or with status {@code 400 (Bad Request)} if the forfaitMedicamentDTO is not valid,
     * or with status {@code 404 (Not Found)} if the forfaitMedicamentDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the forfaitMedicamentDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/forfait-medicaments/{id}", consumes = "application/merge-patch+json")
    public ResponseEntity<ForfaitMedicamentDTO> partialUpdateForfaitMedicament(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody ForfaitMedicamentDTO forfaitMedicamentDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update ForfaitMedicament partially : {}, {}", id, forfaitMedicamentDTO);
        if (forfaitMedicamentDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, forfaitMedicamentDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!forfaitMedicamentRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<ForfaitMedicamentDTO> result = forfaitMedicamentService.partialUpdate(forfaitMedicamentDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, forfaitMedicamentDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /forfait-medicaments} : get all the forfaitMedicaments.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of forfaitMedicaments in body.
     */
    @GetMapping("/forfait-medicaments")
    public ResponseEntity<List<ForfaitMedicamentDTO>> getAllForfaitMedicaments(Pageable pageable) {
        log.debug("REST request to get a page of ForfaitMedicaments");
        Page<ForfaitMedicamentDTO> page = forfaitMedicamentService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /forfait-medicaments/:id} : get the "id" forfaitMedicament.
     *
     * @param id the id of the forfaitMedicamentDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the forfaitMedicamentDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/forfait-medicaments/{id}")
    public ResponseEntity<ForfaitMedicamentDTO> getForfaitMedicament(@PathVariable Long id) {
        log.debug("REST request to get ForfaitMedicament : {}", id);
        Optional<ForfaitMedicamentDTO> forfaitMedicamentDTO = forfaitMedicamentService.findOne(id);
        return ResponseUtil.wrapOrNotFound(forfaitMedicamentDTO);
    }

    /**
     * {@code DELETE  /forfait-medicaments/:id} : delete the "id" forfaitMedicament.
     *
     * @param id the id of the forfaitMedicamentDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/forfait-medicaments/{id}")
    public ResponseEntity<Void> deleteForfaitMedicament(@PathVariable Long id) {
        log.debug("REST request to delete ForfaitMedicament : {}", id);
        forfaitMedicamentService.delete(id);
        return ResponseEntity
            .noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, false, ENTITY_NAME, id.toString()))
            .build();
    }



    /**
     * GET  /forfait-medicament/forfaits : get all the Forfaits by Forfaits.
     *
     * @param forfaitsId
     * @return the ResponseEntity with status 200 (OK) and the list of Forfaits in body
     */
   /* @GetMapping("/forfait-medicaments/forfait")
    public List<ForfaitMedicamentDTO> getMedicamentByForfait(@RequestParam(value = "forfaitsId") Long forfaitsId) {
        log.debug("REST request to get List of Medicament by Forfaits : {}", forfaitsId);
        return forfaitMedicamentService.getMedicamentByForfait(forfaitsId);
    }*/

     /**
     * GET  /forfait-medicaments/forfait : get all the Forfaits by Forfait.
     *
     * @param forfaitId
     * @return the ResponseEntity with status 200 (OK) and the list of Forfait in body
     */
    @GetMapping("/forfait-medicaments/forfait")
    public List<ForfaitMedicamentDTO> getMedicamentByForfait(@RequestParam(value = "forfaitId") Long forfaitId) {
        log.debug("REST request to get List of Medicament by Forfait : {}", forfaitId);
        return forfaitMedicamentService.getMedicamentByForfait(forfaitId);
    }

     /**
     * GET  /forfait-medicaments/forfait/details : get page of Forfaits by Forfait.
     *
     * @param forfaitId
     * @return the ResponseEntity with status 200 (OK) and the page of Forfait in body
     */
    @GetMapping("/forfait-medicaments/forfait/details")
    public ResponseEntity<List<ForfaitMedicamentDTO>> getMedicamentByForfait(
        @RequestParam(value = "forfaitId") Long forfaitId,
        Pageable pageable
    ) {
        log.debug("REST request to get Page of ServiceOffert by Forfait : {}", forfaitId);
        Page<ForfaitMedicamentDTO> page = forfaitMedicamentService.getMedicamentByForfaitDetails(forfaitId, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }


    /**
     * GET  /forfait-medicaments/forfaits : get all the Forfaits by Forfaits.
     *
     * @param forfaitsId
     * @return the ResponseEntity with status 200 (OK) and the list of Forfaits in body
     */
    @GetMapping("/forfaits-medicaments/forfaits")
    public List<ForfaitMedicamentDTO> getMedicamentByForfaits(@RequestParam(value = "forfaitsId") Long forfaitsId) {
        log.debug("REST request to get List of ServiceOffert by Forfaits : {}", forfaitsId);
        return forfaitMedicamentService.getMedicamentByForfait(forfaitsId);
    }

     /**
     * GET  /forfaits-medicaments/forfaits : get all the Forfaits by Forfaits.
     *
     * @param ForfaitsIds
     * @return the ResponseEntity with status 200 (OK) and the list of Forfaits in body
     */
    @GetMapping("/forfait-medicaments/forfaits")
    public List<ForfaitMedicamentDTO> getMedicamentsByForfaits(@RequestParam(value = "ForfaitsIds") Long ForfaitsIds) {
        log.debug("REST request to get List of Medicament by Forfaits : {}", ForfaitsIds);
        return forfaitMedicamentService.getMedicamentByForfait(ForfaitsIds);
    }

    /**
     * GET  /forfaits-medicaments/id : get all the Forfaits by id.
     *
     * @param id
     * @return the ResponseEntity with status 200 (OK) and the list of Forfaits in body
     */
    @GetMapping("/forfait-medicaments/id")
    public List<ForfaitMedicamentDTO> getForfaitMedicamentById(@RequestParam(value = "id") Long id) {
        log.debug("REST request to get List of Medicament by Forfaits : {}", id);
        return forfaitMedicamentService.getForfaitMedicamentByid(id);
    }


}
