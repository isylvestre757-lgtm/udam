package sn.cmu.udam.web.rest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import sn.cmu.udam.config.ApplicationProperties;
import sn.cmu.udam.security.jwt.TokenProvider;
import sn.cmu.udam.service.ForfaitPrestationService;
import sn.cmu.udam.repository.ForfaitPrestationRepository;
import sn.cmu.udam.service.dto.*;
import sn.cmu.udam.web.rest.errors.BadRequestAlertException;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

import javax.servlet.http.HttpServletRequest;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Objects;

/**
 * Cet API permet la gestion des données de l'entité serviceforfait: l'ajout, la modification, la liste et la suppression
 * REST controller for managing ForfaitPrestation.
 */
@RestController
@RequestMapping("/api")
public class ForfaitPrestationResource {

    private final Logger log = LoggerFactory.getLogger(ForfaitPrestationResource.class);

    private static final String ENTITY_NAME = "udamForfaitPrestation";


    private static final String URL_ADMIN = "http://localhost:8081/";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    @Autowired
    private HttpServletRequest request;

    @Autowired
    private ApplicationProperties applicationProperties;

    // @Autowired
    // private TokenProvider tokenProvider;

    public static final String AUTHORIZATION_HEADER = "Authorization";

   // private static final String REST_URI_SERVICE_OFFERT   = "http://localhost:8081/api/service-offerts/" ;


    private final ForfaitPrestationService forfaitPrestationService;

    private final ForfaitPrestationRepository forfaitPrestationRepository;




    public ForfaitPrestationResource(ForfaitPrestationService forfaitPrestationService,ForfaitPrestationRepository forfaitPrestationRepository) {
        this.forfaitPrestationService = forfaitPrestationService;
        this.forfaitPrestationRepository = forfaitPrestationRepository;
    }

     /**
     * {@code POST  /forfait-prestations} : Create a new forfaitPrestation.
     *
     * @param forfaitPrestationDTO the forfaitPrestationDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new forfaitPrestationDTO, or with status {@code 400 (Bad Request)} if the forfaitPrestation has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("/forfait-prestations")
    public ResponseEntity<ForfaitPrestationDTO> createForfaitPrestation(
        @RequestBody ForfaitPrestationDTO forfaitPrestationDTO
    ) throws URISyntaxException {
        log.debug("REST request to save ForfaitPrestation : {}", forfaitPrestationDTO);
        if (forfaitPrestationDTO.getId() != null) {
            throw new BadRequestAlertException("A new forfaitPrestation cannot already have an ID", ENTITY_NAME, "idexists");
        }
        ForfaitPrestationDTO result = forfaitPrestationService.save(forfaitPrestationDTO);
        return ResponseEntity
            .created(new URI("/api/forfait-prestations/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, false, ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

     /**
     * {@code PUT  /forfait-prestations/:id} : Updates an existing forfaitPrestation.
     *
     * @param id the id of the forfaitPrestationDTO to save.
     * @param forfaitPrestationDTO the forfaitPrestationDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated forfaitPrestationDTO,
     * or with status {@code 400 (Bad Request)} if the forfaitPrestationDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the forfaitPrestationDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/forfait-prestations/{id}")
    public ResponseEntity<ForfaitPrestationDTO> updateForfaitPrestation(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody ForfaitPrestationDTO forfaitPrestationDTO
    ) throws URISyntaxException {
        log.debug("REST request to update ForfaitPrestation : {}, {}", id, forfaitPrestationDTO);
        if (forfaitPrestationDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, forfaitPrestationDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!forfaitPrestationRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        ForfaitPrestationDTO result = forfaitPrestationService.save(forfaitPrestationDTO);
        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, forfaitPrestationDTO.getId().toString()))
            .body(result);
    }

    /**
     * {@code PATCH  /forfait-prestations/:id} : Partial updates given fields of an existing forfaitPrestation, field will ignore if it is null
     *
     * @param id the id of the forfaitPrestationDTO to save.
     * @param forfaitPrestationDTO the forfaitPrestationDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated forfaitPrestationDTO,
     * or with status {@code 400 (Bad Request)} if the forfaitPrestationDTO is not valid,
     * or with status {@code 404 (Not Found)} if the forfaitPrestationDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the forfaitPrestationDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/forfait-prestations/{id}", consumes = "application/merge-patch+json")
    public ResponseEntity<ForfaitPrestationDTO> partialUpdateForfaitPrestation(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody ForfaitPrestationDTO forfaitPrestationDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update ForfaitPrestation partially : {}, {}", id, forfaitPrestationDTO);
        if (forfaitPrestationDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, forfaitPrestationDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!forfaitPrestationRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<ForfaitPrestationDTO> result = forfaitPrestationService.partialUpdate(forfaitPrestationDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, forfaitPrestationDTO.getId().toString())
        );
    }


    /**
     * {@code GET  /forfait-prestations} : get all the forfaitPrestations.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of forfaitPrestations in body.
     */
    @GetMapping("/forfait-prestations")
    public ResponseEntity<List<ForfaitPrestationDTO>> getAllForfaitPrestations(Pageable pageable) {
        log.debug("REST request to get a page of ForfaitPrestations");
        Page<ForfaitPrestationDTO> page = forfaitPrestationService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code DELETE  /forfait-prestations/:id} : delete the "id" forfaitPrestation.
     *
     * @param id the id of the forfaitPrestationDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/forfait-prestations/{id}")
    public ResponseEntity<Void> deleteForfaitPrestation(@PathVariable Long id) {
        log.debug("REST request to delete ForfaitPrestation : {}", id);
        forfaitPrestationService.delete(id);
        return ResponseEntity
            .noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, false, ENTITY_NAME, id.toString()))
            .build();
    }

    /**
     * Permet de rechercher une donnée précise de l'entité forfaitPrestation
     * GET  /forfait-prestations/:id : get the "id" forfaitPrestation.
     *
     * @param id the id of the forfaitPrestationDTO to retrieve
     * @return the ResponseEntity with status 200 (OK) and with body the forfaitPrestationDTO, or with status 404 (Not Found)
     */
    @GetMapping("/forfait-prestations/{id}")
    public ResponseEntity<ForfaitPrestationDTO> getForfaitPrestation(@PathVariable Long id) {
        log.debug("REST request to get ForfaitPrestation : {}", id);
        Optional<ForfaitPrestationDTO> forfaitPrestationDTO = forfaitPrestationService.findOne(id);
        return ResponseUtil.wrapOrNotFound(forfaitPrestationDTO);
    }


    // /**
    //  * GET  /forfait-prestation/forfaits : get all the Forfaits by Forfaits.
    //  *
    //  * @param forfaitsId
    //  * @return the ResponseEntity with status 200 (OK) and the list of Forfaits in body
    //  */
    // @GetMapping("/forfait-prestations/forfait")
    // public List<ForfaitPrestationDTO> getPrestationByForfait(@RequestParam(value = "forfaitsId") Long forfaitsId) {
    //     log.debug("REST request to get List of Prestation by Forfaits : {}", forfaitsId);
    //     return forfaitPrestationService.getPrestationByForfait(forfaitsId);
    // }

    /**
     * GET  /forfait-prestations/forfait : get all the Forfaits by Forfait.
     *
     * @param forfaitId
     * @return the ResponseEntity with status 200 (OK) and the list of Forfait in body
     */
    @GetMapping("/forfait-prestations/forfait")
    public List<ForfaitPrestationDTO> getPrestationByForfait(@RequestParam(value = "forfaitId") Long forfaitId) {
        log.debug("REST request to get List of Prestation by Forfait : {}", forfaitId);
        return forfaitPrestationService.getPrestationByForfait(forfaitId);
    }



     /**
     * GET  /forfait-prestations/forfait/details : get page of Forfaits by Forfait.
     *
     * @param forfaitId
     * @return the ResponseEntity with status 200 (OK) and the page of Forfait in body
     */
    @GetMapping("/forfait-prestations/forfait/details")
    public ResponseEntity<List<ForfaitPrestationDTO>> getPrestationByForfait(
        @RequestParam(value = "forfaitId") Long forfaitId,
        Pageable pageable
    ) {
        log.debug("REST request to get Page of Prestation by Forfait : {}", forfaitId);
        Page<ForfaitPrestationDTO> page = forfaitPrestationService.getPrestationByForfaitDetails(forfaitId, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

     /**
     * GET  /forfait-prestations/forfaits : get all the Forfaits by Forfaits.
     *
     * @param forfaitsId
     * @return the ResponseEntity with status 200 (OK) and the list of Forfaits in body
     */
    @GetMapping("/forfaits-prestations/forfaits")
    public List<ForfaitPrestationDTO> getPrestationByForfaits(@RequestParam(value = "forfaitsId") Long forfaitsId) {
        log.debug("REST request to get List of Prestation by Forfaits : {}", forfaitsId);
        return forfaitPrestationService.getPrestationByForfait(forfaitsId);
    }

     /**
     * GET  /forfaits-prestations/forfaits : get all the Forfaits by Forfaits.
     *
     * @param ForfaitsIds
     * @return the ResponseEntity with status 200 (OK) and the list of Forfaits in body
     */
    @GetMapping("/forfait-prestations/forfaits")
    public List<ForfaitPrestationDTO> getPrestationsByForfaits(@RequestParam(value = "ForfaitsIds") Long ForfaitsIds) {
        log.debug("REST request to get List of Prestation by Forfaits : {}", ForfaitsIds);
        return forfaitPrestationService.getPrestationByForfait(ForfaitsIds);
    }

    /**
     * GET  /forfaits-prestations/id : get all the Forfaits by id.
     *
     * @param id
     * @return the ResponseEntity with status 200 (OK) and the list of Forfaits in body
     */
    @GetMapping("/forfait-prestations/id")
    public List<ForfaitPrestationDTO> getForfaitPrestationById(@RequestParam(value = "id") Long id) {
        log.debug("REST request to get List of Prestation by Forfaits : {}", id);
        return forfaitPrestationService.getForfaitPrestationByid(id);
    }
    //pour la convention

    /**
     * {@code GET  /forfait-prestations/type-structure} : get all the forfaitPrestationss.
     *
     * @param typeStructureId the id of typeStructureId.
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of forfaitPrestationss in body.
     */
    @GetMapping("/forfait-prestations/type-structure")
    public ResponseEntity<List<ForfaitPrestationAvecDetailsPrestationDto>> getForfaitPrestationssByTypeStructure(
        Long typeStructureId,
        Pageable pageable
    ) {
        log.debug("REST request to get a page of ForfaitPrestationss By typeStructureId : {}", typeStructureId);
        Page<ForfaitPrestationDTO> page = forfaitPrestationService.getPrestationByTypeStructure(typeStructureId, pageable);
        List<ForfaitPrestationAvecDetailsPrestationDto> forfaitPrestationsAvecDetailsPrestationDtos = new ArrayList<ForfaitPrestationAvecDetailsPrestationDto>();
        String idsPrestations = "";
        for (int i = 0; i < page.getContent().size(); i++) {
            if (idsPrestations.equals("")) {
                idsPrestations = "" + page.getContent().get(i).getPrestationId();
            } else {
                idsPrestations += "@" + page.getContent().get(i).getPrestationId();
            }
        }
        if (!idsPrestations.equals("")) {
            try {
                RestTemplate restTemplate = new RestTemplate();
                HttpHeaders headers = new HttpHeaders();
                String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.add(AUTHORIZATION_HEADER, bearerToken);
                log.info("TOKEN TOKEN ------------------------ : {}", bearerToken);

                String[] tabIds = idsPrestations.split("@");
                List<Long> prestationsId = new ArrayList<Long>();
                for (int i = 0; i < tabIds.length; i++) {
                    if (tabIds[i] != null) {
                        prestationsId.add(Long.parseLong(tabIds[i]));
                    }
                }
                log.info("PrestationsId ------------------------ : {}", prestationsId);

                CriteresRecherchePrestationDto requestEntityIdPrestations = new CriteresRecherchePrestationDto();
                requestEntityIdPrestations.setPrestationIds(prestationsId);
                HttpEntity<CriteresRecherchePrestationDto> entityPrestationDto = new HttpEntity<CriteresRecherchePrestationDto>(
                    requestEntityIdPrestations,
                    headers
                );
                log.info("url ------------------------ : {}", this.applicationProperties.getRestUrlAdmin() + "/api/service-offerts/ids");
                log.info("URL_ADMIN ------------------------ : {}", URL_ADMIN + "/api/prestations/ids");
                PrestationDTO[] tabPrestationDTO = restTemplate.postForObject(
                    URL_ADMIN + "api/prestations/ids",
                    entityPrestationDto,
                    PrestationDTO[].class
                );
                log.info("tabPrestationDTO ------------------------ : {}", "=======" + tabPrestationDTO.length);

                for (int i = 0; i < page.getContent().size(); i++) {
                    for (int j = 0; j < tabPrestationDTO.length; j++) {
                        Long idServ1 = page.getContent().get(i).getPrestationId();
                        Long idServ2 = tabPrestationDTO[j].getId();
                        if (idServ1.compareTo(idServ2) == 0) {
                            ForfaitPrestationAvecDetailsPrestationDto pssads = new ForfaitPrestationAvecDetailsPrestationDto();
                            pssads.setId(page.getContent().get(i).getId());
                            pssads.setTauxCouverture(page.getContent().get(i).getTauxCouverture());
                            pssads.setForfaitPrestationId(page.getContent().get(i).getPrestationId());
                            pssads.setForfait(page.getContent().get(i).getForfait());
                            forfaitPrestationsAvecDetailsPrestationDtos.add(pssads);
                        }
                    }
                }
            } catch (Exception e) {
                log.info("err ------------------------ : {}", e.getMessage());
                throw new BadRequestAlertException(
                    "ERREUR_LISTE_SERVICE_OFFERTS",
                    ENTITY_NAME,
                    "Une erreur est survenue lors de la récupération de la liste des services offerts."
                );
            }
        } else {
            // throw new BadRequestAlertException("CONVENTION_INTROUVABLE", ENTITY_NAME, "Convention introuvable.");
        }

        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(forfaitPrestationsAvecDetailsPrestationDtos);
    }



    // fin pour la convention





}
