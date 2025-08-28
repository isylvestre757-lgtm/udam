package sn.cmu.udam.web.rest;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import javax.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import sn.cmu.udam.config.ApplicationProperties;
import sn.cmu.udam.repository.PaquetSoinUnitePrestationRepository;
import sn.cmu.udam.security.jwt.TokenProvider;
import sn.cmu.udam.service.PaquetSoinUnitePrestationService;
import sn.cmu.udam.service.dto.*;
import sn.cmu.udam.web.rest.errors.BadRequestAlertException;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;
import  java.util.*;
/**
 * REST controller for managing {@link sn.cmu.udam.domain.PaquetSoinUnitePrestation}.
 */
@RestController
@RequestMapping("/api")
public class PaquetSoinUnitePrestationResource {

    private final Logger log = LoggerFactory.getLogger(PaquetSoinUnitePrestationResource.class);

    private static final String ENTITY_NAME = "gestamoPaquetSoinUnitePrestation";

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

    private static final String REST_URI_SERVICE_OFFERT   = "http://localhost:8081/api/unite-prestations/" ;

    private final PaquetSoinUnitePrestationService paquetSoinUnitePrestationService;

    //private final ServiceConventionService serviceConventionService;

    private final PaquetSoinUnitePrestationRepository paquetSoinUnitePrestationRepository;

    public PaquetSoinUnitePrestationResource(
        PaquetSoinUnitePrestationService paquetSoinUnitePrestationService, PaquetSoinUnitePrestationRepository paquetSoinUnitePrestationRepository
    ) {
        this.paquetSoinUnitePrestationService = paquetSoinUnitePrestationService;
        this.paquetSoinUnitePrestationRepository = paquetSoinUnitePrestationRepository;
    }

    /**
     * {@code POST  /paquet-soin-unite-prestations} : Create a new paquetSoinUnitePrestation.
     *
     * @param paquetSoinUnitePrestationDTO the paquetSoinUnitePrestationDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new paquetSoinUnitePrestationDTO, or with status {@code 400 (Bad Request)} if the paquetSoinUnitePrestation has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("/paquet-soin-unite-prestations")
    public ResponseEntity<PaquetSoinUnitePrestationDTO> createPaquetSoinUnitePrestation(
        @RequestBody PaquetSoinUnitePrestationDTO paquetSoinUnitePrestationDTO
    ) throws URISyntaxException {
        log.debug("REST request to save PaquetSoinUnitePrestation : {}", paquetSoinUnitePrestationDTO);
        if (paquetSoinUnitePrestationDTO.getId() != null) {
            throw new BadRequestAlertException("A new paquetSoinUnitePrestation cannot already have an ID", ENTITY_NAME, "idexists");
        }
        PaquetSoinUnitePrestationDTO result = paquetSoinUnitePrestationService.save(paquetSoinUnitePrestationDTO);
        return ResponseEntity
            .created(new URI("/api/paquet-soin-unite-prestations/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, false, ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * {@code PUT  /paquet-soin-unite-prestations/:id} : Updates an existing paquetSoinUnitePrestation.
     *
     * @param id the id of the paquetSoinUnitePrestationDTO to save.
     * @param paquetSoinUnitePrestationDTO the paquetSoinUnitePrestationDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated paquetSoinUnitePrestationDTO,
     * or with status {@code 400 (Bad Request)} if the paquetSoinUnitePrestationDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the paquetSoinUnitePrestationDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/paquet-soin-unite-prestations/{id}")
    public ResponseEntity<PaquetSoinUnitePrestationDTO> updatePaquetSoinUnitePrestation(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody PaquetSoinUnitePrestationDTO paquetSoinUnitePrestationDTO
    ) throws URISyntaxException {
        log.debug("REST request to update PaquetSoinUnitePrestation : {}, {}", id, paquetSoinUnitePrestationDTO);
        if (paquetSoinUnitePrestationDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, paquetSoinUnitePrestationDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!paquetSoinUnitePrestationRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        PaquetSoinUnitePrestationDTO result = paquetSoinUnitePrestationService.save(paquetSoinUnitePrestationDTO);
        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, paquetSoinUnitePrestationDTO.getId().toString()))
            .body(result);
    }

    /**
     * {@code PATCH  /paquet-soin-unite-prestations/:id} : Partial updates given fields of an existing paquetSoinUnitePrestation, field will ignore if it is null
     *
     * @param id the id of the paquetSoinUnitePrestationDTO to save.
     * @param paquetSoinUnitePrestationDTO the paquetSoinUnitePrestationDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated paquetSoinUnitePrestationDTO,
     * or with status {@code 400 (Bad Request)} if the paquetSoinUnitePrestationDTO is not valid,
     * or with status {@code 404 (Not Found)} if the paquetSoinUnitePrestationDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the paquetSoinUnitePrestationDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/paquet-soin-unite-prestations/{id}", consumes = "application/merge-patch+json")
    public ResponseEntity<PaquetSoinUnitePrestationDTO> partialUpdatePaquetSoinUnitePrestation(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody PaquetSoinUnitePrestationDTO paquetSoinUnitePrestationDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update PaquetSoinUnitePrestation partially : {}, {}", id, paquetSoinUnitePrestationDTO);
        if (paquetSoinUnitePrestationDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, paquetSoinUnitePrestationDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!paquetSoinUnitePrestationRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<PaquetSoinUnitePrestationDTO> result = paquetSoinUnitePrestationService.partialUpdate(paquetSoinUnitePrestationDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, paquetSoinUnitePrestationDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /paquet-soin-unite-prestations} : get all the paquetSoinUnitePrestations.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of paquetSoinUnitePrestations in body.
     */
    @GetMapping("/paquet-soin-unite-prestations")
    public ResponseEntity<List<PaquetSoinUnitePrestationDTO>> getAllPaquetSoinUnitePrestations(Pageable pageable) {
        log.debug("REST request to get a page of PaquetSoinUnitePrestations");
        Page<PaquetSoinUnitePrestationDTO> page = paquetSoinUnitePrestationService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /paquet-soin-unite-prestations/:id} : get the "id" paquetSoinUnitePrestation.
     *
     * @param id the id of the paquetSoinUnitePrestationDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the paquetSoinUnitePrestationDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/paquet-soin-unite-prestations/{id}")
    public ResponseEntity<PaquetSoinUnitePrestationDTO> getPaquetSoinUnitePrestation(@PathVariable Long id) {
        log.debug("REST request to get PaquetSoinUnitePrestation : {}", id);
        Optional<PaquetSoinUnitePrestationDTO> paquetSoinUnitePrestationDTO = paquetSoinUnitePrestationService.findOne(id);
        return ResponseUtil.wrapOrNotFound(paquetSoinUnitePrestationDTO);
    }

    /**
     * {@code DELETE  /paquet-soin-unite-prestations/:id} : delete the "id" paquetSoinUnitePrestation.
     *
     * @param id the id of the paquetSoinUnitePrestationDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/paquet-soin-unite-prestations/{id}")
    public ResponseEntity<Void> deletePaquetSoinUnitePrestation(@PathVariable Long id) {
        log.debug("REST request to delete PaquetSoinUnitePrestation : {}", id);
        paquetSoinUnitePrestationService.delete(id);
        return ResponseEntity
            .noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, false, ENTITY_NAME, id.toString()))
            .build();
    }

    /**
     * GET  /paquet-soin-unite-prestations/paquet-soin : get all the PaquetSoins by PaquetSoin.
     *
     * @param paquetSoinId
     * @return the ResponseEntity with status 200 (OK) and the list of PaquetSoin in body
     */
    @GetMapping("/paquet-soin-unite-prestations/paquet-soin")
    public List<PaquetSoinUnitePrestationDTO> getUnitePrestationByPaquetSoin(@RequestParam(value = "paquetSoinId") Long paquetSoinId) {
        log.debug("REST request to get List of UnitePrestation by PaquetSoin : {}", paquetSoinId);

        List<PaquetSoinUnitePrestationDTO> psus = paquetSoinUnitePrestationService.getUnitePrestationByPaquetSoin(paquetSoinId);
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(AUTHORIZATION_HEADER, bearerToken);
        HttpEntity<UnitePrestationDTO> requestEntityUnitePrest = new HttpEntity<>(headers);


        if (psus != null &&  psus.size() > 0){
            for (PaquetSoinUnitePrestationDTO p : psus) {
                UnitePrestationDTO unitePrestationDTO = new UnitePrestationDTO();
                ResponseEntity<UnitePrestationDTO> responseEntityPrestataire = restTemplate.exchange(
                    applicationProperties.getRestUrlAdmin() + "/api/unite-prestations/" + p.getUniteId() ,
                    HttpMethod.GET,
                    requestEntityUnitePrest, UnitePrestationDTO.class);
                unitePrestationDTO = responseEntityPrestataire.getBody();
                if (unitePrestationDTO != null){
                    p.setUnitePrestation(unitePrestationDTO);
                }
            }

        }


        return psus;
    }

    /**
     * GET  /paquet-soin-unite-prestations/paquet-soin/details : get page of PaquetSoins by PaquetSoin.
     *
     * @param paquetSoinId
     * @return the ResponseEntity with status 200 (OK) and the page of PaquetSoin in body
     */
    @GetMapping("/paquet-soin-unite-prestations/paquet-soin/details")
    public ResponseEntity<List<PaquetSoinUnitePrestationDTO>> getUnitePrestationByPaquetSoin(
        @RequestParam(value = "paquetSoinId") Long paquetSoinId,
        Pageable pageable
    ) {
        log.debug("REST request to get Page of UnitePrestation by PaquetSoin : {}", paquetSoinId);
        Page<PaquetSoinUnitePrestationDTO> page = paquetSoinUnitePrestationService.getUnitePrestationByPaquetSoinDetails(paquetSoinId, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }


    /**
     * GET  /paquet-soin-unite-prestations/paquet-soins : get all the PaquetSoins by PaquetSoins.
     *
     * @param paquetSoinsId
     * @return the ResponseEntity with status 200 (OK) and the list of PaquetSoins in body
     */
    @GetMapping("/paquet-soins-unite-prestations/paquet-soins")
    public List<PaquetSoinUnitePrestationDTO> getUnitePrestationByPaquetSoins(@RequestParam(value = "paquetSoinsId") Long paquetSoinsId) {
        log.debug("REST request to get List of UnitePrestation by PaquetSoins : {}", paquetSoinsId);
        return paquetSoinUnitePrestationService.getUnitePrestationByPaquetSoin(paquetSoinsId);
    }
/*
    /**
     * GET  /paquet-soins-unite-prestations/paquet-soins : get all the PaquetSoins by PaquetSoins.
     *
     * @param typeStructureId
     * @return the ResponseEntity with status 200 (OK) and the list of PaquetSoins in body
     */
   /* @GetMapping("/paquet-soin-unite-prestations/type-structure")
    public List<PaquetSoinUnitePrestationDTO> getUnitePrestationByTypeStructure(@RequestParam(value = "typeStructureId") Long typeStructureId) {
        log.debug("REST request to get List of UnitePrestation by PaquetSoins : {}", typeStructureId);

        RestTemplate restTemplate=new RestTemplate();

        HttpHeaders headers = new HttpHeaders();
        //RECUPERER LES SERVICES CORRESPONDANTS
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(AUTHORIZATION_HEADER, bearerToken);
        HttpEntity<UnitePrestationDTO> requestEntity = new HttpEntity<>(headers);

        List<PaquetSoinUnitePrestationDTO> paquetSoinUnitePrestationDTOs = paquetSoinUnitePrestationService.getUnitePrestationByTypeStructure(typeStructureId);

       /* for(PaquetSoinUnitePrestationDTO paquet : paquetSoinUnitePrestationDTOs)
        {
            UnitePrestationDTO service = new UnitePrestationDTO();
            ResponseEntity<UnitePrestationDTO> responseEntity= restTemplate.exchange(REST_URI_SERVICE_OFFERT+paquet.getUniteId(),HttpMethod.GET, requestEntity,UnitePrestationDTO.class);
            service = responseEntity.getBody();
            paquet.setUnitePrestation(service);
        }
        return paquetSoinUnitePrestationDTOs;
    }*/

    /**
     * GET  /paquet-soins-unite-prestations/paquets-soins : get all the PaquetSoins by PaquetsSoins.
     *
     * @param paquetsSoinsIds
     * @return the ResponseEntity with status 200 (OK) and the list of PaquetSoins in body
     */
    @GetMapping("/paquet-soin-unite-prestations/paquets-soins")
    public List<PaquetSoinUnitePrestationDTO> getUnitePrestationByPaquetsSoins(@RequestParam(value = "paquetsSoinsIds") Long paquetsSoinsIds) {
        log.debug("REST request to get List of UnitePrestation by PaquetsSoins : {}", paquetsSoinsIds);
        return paquetSoinUnitePrestationService.getUnitePrestationByPaquetSoin(paquetsSoinsIds);
    }

    /**
     * GET  /paquet-soins-unite-prestations/id : get all the PaquetSoins by id.
     *
     * @param id
     * @return the ResponseEntity with status 200 (OK) and the list of PaquetSoins in body
     */
    @GetMapping("/paquet-soin-unite-prestations/id")
    public List<PaquetSoinUnitePrestationDTO> getPaquetUnitePrestationById(@RequestParam(value = "id") Long id) {
        log.debug("REST request to get List of UnitePrestation by PaquetsSoins : {}", id);
        return paquetSoinUnitePrestationService.getPaquetSoinUnitePrestationByid(id);
    }

    /**
     * {@code GET  /paquet-soin-unite-prestations/type-structure} : get all the paquetSoinUnitePrestations.
     *
     * @param typeStructureId the id of typeStructureId.
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of paquetSoinUnitePrestations in body.
     */
    @GetMapping("/paquet-soin-unite-prestations/type-structure")
    public ResponseEntity<List<PaquetSoinUnitePrestationAvecDetailsUniteDto>> getPaquetSoinUnitePrestationsByTypeStructure(
        Long typeStructureId,
        Pageable pageable
    ) {
        log.debug("REST request to get a page of PaquetSoinUnitePrestations By typeStructureId : {}", typeStructureId);
        Page<PaquetSoinUnitePrestationDTO> page = paquetSoinUnitePrestationService.getUnitePrestationByTypeStructure(typeStructureId, pageable);
        List<PaquetSoinUnitePrestationAvecDetailsUniteDto> paquetSoinUnitePrestationAvecDetailsServiceDtos = new ArrayList<PaquetSoinUnitePrestationAvecDetailsUniteDto>();
        String idsUnitePrestations = "";
        for (int i = 0; i < page.getContent().size(); i++) {
            if (idsUnitePrestations.equals("")) {
                idsUnitePrestations = "" + page.getContent().get(i).getUniteId();
            } else {
                idsUnitePrestations += "@" + page.getContent().get(i).getUniteId();
            }
        }
        if (!idsUnitePrestations.equals("")) {
            try {
                RestTemplate restTemplate = new RestTemplate();
                HttpHeaders headers = new HttpHeaders();
                String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.add(AUTHORIZATION_HEADER, bearerToken);
                log.info("TOKEN TOKEN ------------------------ : {}", bearerToken);

                String[] tabIds = idsUnitePrestations.split("@");
                List<Long> unitePrestationsId = new ArrayList<Long>();
                for (int i = 0; i < tabIds.length; i++) {
                    if (tabIds[i] != null) {
                        unitePrestationsId.add(Long.parseLong(tabIds[i]));
                    }
                }
                log.info("unitePrestationsId ------------------------ : {}", unitePrestationsId);

                CriteresRechercheUnitePrestationDto requestEntityIdUnitePrestations = new CriteresRechercheUnitePrestationDto();
                requestEntityIdUnitePrestations.setUnitePrestationIds(unitePrestationsId);
                HttpEntity<CriteresRechercheUnitePrestationDto> entityUnitePrestationDto = new HttpEntity<CriteresRechercheUnitePrestationDto>(
                    requestEntityIdUnitePrestations,
                    headers
                );
                log.info("url ------------------------ : {}", this.applicationProperties.getRestUrlAdmin() + "/api/unite-prestations/ids");
                log.info("URL_ADMIN ------------------------ : {}", URL_ADMIN + "/api/unite-prestations/ids");
                UnitePrestationDTO[] tabUnitePrestationDTO = restTemplate.postForObject(
                    URL_ADMIN + "api/unite-prestations/ids",
                    entityUnitePrestationDto,
                    UnitePrestationDTO[].class
                );
                log.info("tabUnitePrestationDTO ------------------------ : {}", "=======" + tabUnitePrestationDTO.length);

                for (int i = 0; i < page.getContent().size(); i++) {
                    for (int j = 0; j < tabUnitePrestationDTO.length; j++) {
                        Long idServ1 = page.getContent().get(i).getUniteId();
                        Long idServ2 = tabUnitePrestationDTO[j].getId();
                        if (idServ1.compareTo(idServ2) == 0) {
                            PaquetSoinUnitePrestationAvecDetailsUniteDto pssads = new PaquetSoinUnitePrestationAvecDetailsUniteDto();
                            pssads.setLibelleUnite(tabUnitePrestationDTO[j].getUnite());
                            pssads.setId(page.getContent().get(i).getId());
                            pssads.setPlafondActe(page.getContent().get(i).getPlafondActe());
                            pssads.setPlafondParPeriode(page.getContent().get(i).getPlafondParPeriode());
                            pssads.setDureePlafond(page.getContent().get(i).getDureePlafond());
                            pssads.setTauxCouverture(page.getContent().get(i).getTauxCouverture());
                            pssads.setUniteId(page.getContent().get(i).getUniteId());
                            pssads.setPaquetSoin(page.getContent().get(i).getPaquetSoin());
                            paquetSoinUnitePrestationAvecDetailsServiceDtos.add(pssads);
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
        return ResponseEntity.ok().headers(headers).body(paquetSoinUnitePrestationAvecDetailsServiceDtos);
    }




    /**
     * POST  /paquet-soin-unite-prestations/ids : get all the PaquetSoinUnitePrestation by paquetSoinUnitePrestationIds.
     *
     * @param criteresRecherche  criteresRecherche
     * @return the ResponseEntity with status 200 (OK) and the list of PaquetSoin in body
     */
    @PostMapping("/paquet-soin-unite-prestations/ids")
    public List<PaquetSoinUnitePrestationDTO> getPaquetUnitePrestationsByIds(@RequestBody CriteresRecherchePaquetSoinUnitePrestationDto criteresRecherche) throws URISyntaxException {
        log.debug("////////////////////////////////////////////////////////////////////criteresRecherchePaquet:{}",criteresRecherche);
        List<Long> paquetSoinUnitePrestationIds = criteresRecherche.getPaquetSoinUnitePrestationIds();
        log.debug("REST request to get Prestataires  by PaquetSoinIds : {} ", paquetSoinUnitePrestationIds);
        return paquetSoinUnitePrestationService.getPaquetSoinUnitePrestationByIds(paquetSoinUnitePrestationIds);
    }




    /**
     * POST  /paquet-soin-unite-prestations/ids : get all the PaquetSoinUnitePrestation by paquetSoinUnitePrestationIds.
     *
     * @param criteresRecherche  criteresRecherche
     * @return the ResponseEntity with status 200 (OK) and the list of PaquetSoin in body
     */
    @GetMapping("/paquet-soin-unite-prestations/structure")
    public List<Map<String, Long>> getPaquetUnitePrestationsByStructure(@RequestParam(value = "structureId") Long structureId) throws URISyntaxException {
        // Utiliser un Set pour garantir l'unicité des éléments
        Set<Map<String, Long>> uniqueSet = new HashSet<>();

        // Récupérer la liste des uniteIds liés à une structure donnée
        List<Long> listPaquetPresta = paquetSoinUnitePrestationService.getUnitePrestationByStructure(structureId);

        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(AUTHORIZATION_HEADER, bearerToken);

        // Parcourir chaque uniteId de la liste
        for (Long uniteId : listPaquetPresta) {
            // Construire l'URL avec le uniteId courant
            String url = applicationProperties.getRestUrlAdmin() + "api/uniteprestation-prestations/unite?uniteId=" + uniteId;

            // Appeler l'API REST et récupérer la réponse
            ResponseEntity<List<Map<String, Long>>> responseEntity = restTemplate.exchange(
                url,
                HttpMethod.GET,
                new HttpEntity<>(headers), // Inclure les headers pour l'autorisation
                new ParameterizedTypeReference<List<Map<String, Long>>>() {}
            );

            // Récupérer le corps de la réponse
            List<Map<String, Long>> responseList = responseEntity.getBody();

            // Ajouter structureId à chaque map et ajouter au Set
            if (responseList != null) {
                for (Map<String, Long> map : responseList) {
                    map.put("structureId", structureId); // Ajouter structureId
                    uniqueSet.add(map); // Ajouter au Set pour garantir l'unicité
                }
            }
        }

        // Retourner la liste finale en convertissant le Set en List
        return new ArrayList<>(uniqueSet);
    }

}
