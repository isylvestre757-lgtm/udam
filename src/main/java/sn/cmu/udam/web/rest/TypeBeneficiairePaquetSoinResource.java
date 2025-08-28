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
import sn.cmu.udam.repository.TypeBeneficiairePaquetSoinRepository;
import sn.cmu.udam.security.jwt.TokenProvider;
import sn.cmu.udam.service.TypeBeneficiairePaquetSoinService;
import sn.cmu.udam.service.dto.TypeBeneficiairePaquetSoinsDTO;
import sn.cmu.udam.service.dto.TypeBeneficiairePaquetSoinsDTO;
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
 * REST controller for managing {@link sn.cmu.udam.domain.TypeBeneficiairePaquetSoin}.
 */
@RestController
@RequestMapping("/api")
public class TypeBeneficiairePaquetSoinResource {
    private final Logger log = LoggerFactory.getLogger(TypeBeneficiairePaquetSoinResource.class);

    private static final String ENTITY_NAME = "gestudamTypeBeneficiairePaquetSoin";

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

    private final TypeBeneficiairePaquetSoinService typeBeneficiairePaquetSoinService;

    private final TypeBeneficiairePaquetSoinRepository typeBeneficiairePaquetSoinRepository;

    public TypeBeneficiairePaquetSoinResource(
        TypeBeneficiairePaquetSoinService typeBeneficiairePaquetSoinService,
        TypeBeneficiairePaquetSoinRepository typeBeneficiairePaquetSoinRepository
    ) {
        this.typeBeneficiairePaquetSoinService = typeBeneficiairePaquetSoinService;
        this.typeBeneficiairePaquetSoinRepository = typeBeneficiairePaquetSoinRepository;
    }

    /**
     * {@code POST  /type-beneficiaire-paquet-soins} : Create a new typeBeneficiairePaquetSoin.
     *
     * @param typeBeneficiairePaquetSoinsDTO the typeBeneficiairePaquetSoinsDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new typeBeneficiairePaquetSoinsDTO, or with status {@code 400 (Bad Request)} if the typeBeneficiairePaquetSoin has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("/type-beneficiaire-paquet-soins")
    public ResponseEntity<TypeBeneficiairePaquetSoinsDTO> createTypeBeneficiairePaquetSoin(
        @RequestBody TypeBeneficiairePaquetSoinsDTO typeBeneficiairePaquetSoinsDTO
    ) throws URISyntaxException {
        log.debug("REST request to save typeBeneficiairePaquetSoin : {}", typeBeneficiairePaquetSoinsDTO);
        if (typeBeneficiairePaquetSoinsDTO.getId() != null) {
            throw new BadRequestAlertException("A new typeBeneficiairePaquetSoin cannot already have an ID", ENTITY_NAME, "idexists");
        }
        TypeBeneficiairePaquetSoinsDTO result = typeBeneficiairePaquetSoinService.save(typeBeneficiairePaquetSoinsDTO);
        return ResponseEntity
            .created(new URI("/api/type-beneficiaire-paquet-soins/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, false, ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * {@code PUT  /type-beneficiaire-paquet-soins/:id} : Updates an existing typeBeneficiairePaquetSoin.
     *
     * @param id the id of the typeBeneficiairePaquetSoinsDTO to save.
     * @param typeBeneficiairePaquetSoinsDTO the typeBeneficiairePaquetSoinsDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated typeBeneficiairePaquetSoinsDTO,
     * or with status {@code 400 (Bad Request)} if the typeBeneficiairePaquetSoinsDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the typeBeneficiairePaquetSoinsDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/type-beneficiaire-paquet-soins/{id}")
    public ResponseEntity<TypeBeneficiairePaquetSoinsDTO> updateTypeBeneficiairePaquetSoin(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody TypeBeneficiairePaquetSoinsDTO typeBeneficiairePaquetSoinsDTO
    ) throws URISyntaxException {
        log.debug("REST request to update typeBeneficiairePaquetSoin : {}, {}", id, typeBeneficiairePaquetSoinsDTO);
        if (typeBeneficiairePaquetSoinsDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, typeBeneficiairePaquetSoinsDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!typeBeneficiairePaquetSoinRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        TypeBeneficiairePaquetSoinsDTO result = typeBeneficiairePaquetSoinService.save(typeBeneficiairePaquetSoinsDTO);
        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, typeBeneficiairePaquetSoinsDTO.getId().toString()))
            .body(result);
    }

    /**
     * {@code PATCH  /type-beneficiaire-paquet-soins/:id} : Partial updates given fields of an existing typeBeneficiairePaquetSoin, field will ignore if it is null
     *
     * @param id the id of the typeBeneficiairePaquetSoinsDTO to save.
     * @param typeBeneficiairePaquetSoinsDTO the typeBeneficiairePaquetSoinsDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated typeBeneficiairePaquetSoinsDTO,
     * or with status {@code 400 (Bad Request)} if the typeBeneficiairePaquetSoinsDTO is not valid,
     * or with status {@code 404 (Not Found)} if the typeBeneficiairePaquetSoinsDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the typeBeneficiairePaquetSoinsDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/type-beneficiaire-paquet-soins/{id}", consumes = "application/merge-patch+json")
    public ResponseEntity<TypeBeneficiairePaquetSoinsDTO> partialUpdateTypeBeneficiairePaquetSoin(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody TypeBeneficiairePaquetSoinsDTO typeBeneficiairePaquetSoinsDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update typeBeneficiairePaquetSoin partially : {}, {}", id, typeBeneficiairePaquetSoinsDTO);
        if (typeBeneficiairePaquetSoinsDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, typeBeneficiairePaquetSoinsDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!typeBeneficiairePaquetSoinRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<TypeBeneficiairePaquetSoinsDTO> result = typeBeneficiairePaquetSoinService.partialUpdate(typeBeneficiairePaquetSoinsDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, typeBeneficiairePaquetSoinsDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /type-beneficiaire-paquet-soins} : get all the typeBeneficiairePaquetSoins.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of typeBeneficiairePaquetSoins in body.
     */
    @GetMapping("/type-beneficiaire-paquet-soins")
    public ResponseEntity<List<TypeBeneficiairePaquetSoinsDTO>> getAllTypeBeneficiairePaquetSoins(Pageable pageable) {
        log.debug("REST request to get a page of typeBeneficiairePaquetSoins");
        Page<TypeBeneficiairePaquetSoinsDTO> page = typeBeneficiairePaquetSoinService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /type-beneficiaire-paquet-soins/:id} : get the "id" typeBeneficiairePaquetSoin.
     *
     * @param id the id of the typeBeneficiairePaquetSoinsDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the typeBeneficiairePaquetSoinsDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/type-beneficiaire-paquet-soins/{id}")
    public ResponseEntity<TypeBeneficiairePaquetSoinsDTO> getTypeBeneficiairePaquetSoin(@PathVariable Long id) {
        log.debug("REST request to get typeBeneficiairePaquetSoin : {}", id);
        Optional<TypeBeneficiairePaquetSoinsDTO> typeBeneficiairePaquetSoinsDTO = typeBeneficiairePaquetSoinService.findOne(id);
        return ResponseUtil.wrapOrNotFound(typeBeneficiairePaquetSoinsDTO);
    }

    /**
     * {@code DELETE  /type-beneficiaire-paquet-soins/:id} : delete the "id" typeBeneficiairePaquetSoin.
     *
     * @param id the id of the typeBeneficiairePaquetSoinsDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/type-beneficiaire-paquet-soins/{id}")
    public ResponseEntity<Void> deleteTypeBeneficiairePaquetSoin(@PathVariable Long id) {
        log.debug("REST request to delete typeBeneficiairePaquetSoin : {}", id);
        typeBeneficiairePaquetSoinService.delete(id);
        return ResponseEntity
            .noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, false, ENTITY_NAME, id.toString()))
            .build();
    }


    /**
     * GET  /type-beneficiaire-paquet-soins/type-beneficiaire : get all the PaquetSoins by type-beneficiaire.
     *
     * @param typeBeneficiaireId
     * @return the ResponseEntity with status 200 (OK) and the list of PaquetSoin in body
     */
    @GetMapping("/type-beneficiaire-paquet-soins/type-beneficiaire")
    public List<TypeBeneficiairePaquetSoinsDTO> getPaquetSoinByTypeBeneficiaire(@RequestParam(value = "typeBeneficiaireId") Long typeBeneficiaireId) {
        log.debug("REST request to get List of paquetSoin by type-beneficiaire : {}", typeBeneficiaireId);
        return typeBeneficiairePaquetSoinService.getPaquetSoinByTypeBeneficiaire(typeBeneficiaireId);
    }


    /**
     * GET  /type-beneficiaire-paquet-soins/type-beneficiaire/details : get page of PaquetSoins by typeBeneficiaire.
     *
     * @param typeBeneficiaireId
     * @return the ResponseEntity with status 200 (OK) and the page of PaquetSoin in body
     */
    @GetMapping("/type-beneficiaire-paquet-soins/type-beneficiaire/details")
    public ResponseEntity<List<TypeBeneficiairePaquetSoinsDTO>> getPaquetSoinByTypeBeneficiaire(
        @RequestParam(value = "typeBeneficiaireId") Long typeBeneficiaireId,
        Pageable pageable
    ) {
        log.debug("REST request to get Page of PaquetSoin by typeBeneficiaire : {}", typeBeneficiaireId);
        Page<TypeBeneficiairePaquetSoinsDTO> page = typeBeneficiairePaquetSoinService.getPaquetSointByTypeBeneficiaireDetails(typeBeneficiaireId, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /type-beneficiaire-paquet-soins/structure} : get all the typeBeneficiairePaquetSoins.
     *
     * @param structureId the id of Structure.
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of typeBeneficiairePaquetSoins in body.
     */
  /*  @GetMapping("/type-beneficiaire-paquet-soins/structure")
    public ResponseEntity<List<TypeBeneficiairePaquetSoinAvecDetailsServiceDto>> getTypeBeneficiairePaquetSoinsByStructure(
        Long structureId,
        Pageable pageable
    ) {
        log.debug("REST request to get a page of TypeBeneficiairePaquetSoins By Structure : {}", structureId);
        Page<TypeBeneficiairePaquetSoinsDTO> page = typeBeneficiairePaquetSoinService.getServiceOffertByStructure(structureId, pageable);
        List<TypeBeneficiairePaquetSoinAvecDetailsServiceDto> typeBeneficiairePaquetSoinAvecDetailsServiceDtos = new ArrayList<TypeBeneficiairePaquetSoinAvecDetailsServiceDto>();
        String idsServiceOfferts = "";
        for (int i = 0; i < page.getContent().size(); i++) {
            if (idsServiceOfferts.equals("")) {
                idsServiceOfferts = "" + page.getContent().get(i).getServiceId();
            } else {
                idsServiceOfferts += "@" + page.getContent().get(i).getServiceId();
            }
        }
        if (!idsServiceOfferts.equals("")) {
            try {
                RestTemplate restTemplate = new RestTemplate();
                HttpHeaders headers = new HttpHeaders();
                String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.add(AUTHORIZATION_HEADER, bearerToken);
                log.info("TOKEN TOKEN ------------------------ : {}", bearerToken);

                String[] tabIds = idsServiceOfferts.split("@");
                List<Long> serviceOffertsId = new ArrayList<Long>();
                for (int i = 0; i < tabIds.length; i++) {
                    if (tabIds[i] != null) {
                        serviceOffertsId.add(Long.parseLong(tabIds[i]));
                    }
                }
                log.info("serviceOffertsId ------------------------ : {}", serviceOffertsId);

                CriteresRechercheServiceOffertDto requestEntityIdServiceOfferts = new CriteresRechercheServiceOffertDto();
                requestEntityIdServiceOfferts.setServiceOffertIds(serviceOffertsId);
                HttpEntity<CriteresRechercheServiceOffertDto> entityServiceOffertDto = new HttpEntity<CriteresRechercheServiceOffertDto>(
                    requestEntityIdServiceOfferts,
                    headers
                );
                log.info("url ------------------------ : {}", this.applicationProperties.getRestUrlAdmin() + "api/service-offerts/ids");
                log.info("URL_ADMIN ------------------------ : {}", URL_ADMIN + "api/service-offerts/ids");
                ServiceOffertDTO[] tabServiceOffertDTO = restTemplate.postForObject(
                    URL_ADMIN + "api/service-offerts/ids",
                    entityServiceOffertDto,
                    ServiceOffertDTO[].class
                );
                log.info("tabServiceOffertDTO ------------------------ : {}", "=======" + tabServiceOffertDTO.length);

                for (int i = 0; i < page.getContent().size(); i++) {
                    for (int j = 0; j < tabServiceOffertDTO.length; j++) {
                        Long idServ1 = page.getContent().get(i).getServiceId();
                        Long idServ2 = tabServiceOffertDTO[j].getId();
                        if (idServ1.compareTo(idServ2) == 0) {
                            TypeBeneficiairePaquetSoinAvecDetailsServiceDto pssads = new TypeBeneficiairePaquetSoinAvecDetailsServiceDto();
                            pssads.setLibelleService(tabServiceOffertDTO[j].getLibelle());
                            pssads.setTypeService(tabServiceOffertDTO[j].getTypeService().getLibelle());
                            pssads.setId(page.getContent().get(i).getId());
                            pssads.setPlafondActe(page.getContent().get(i).getPlafondActe());
                            pssads.setPlafondParPeriode(page.getContent().get(i).getPlafondParPeriode());
                            pssads.setDureePlafond(page.getContent().get(i).getDureePlafond());
                            pssads.setTauxCouverture(page.getContent().get(i).getTauxCouverture());
                            pssads.setServiceId(page.getContent().get(i).getServiceId());
                            pssads.setPaquetSoin(page.getContent().get(i).getPaquetSoin());
                            typeBeneficiairePaquetSoinAvecDetailsServiceDtos.add(pssads);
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
        return ResponseEntity.ok().headers(headers).body(typeBeneficiairePaquetSoinAvecDetailsServiceDtos);
    }

    /**
     * get Type Structure IPM.
     *
     * @return the TypeStructureDTO
     */
   /* public TypeStructureDTO getTypeStructureIPM() {
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);

        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(AUTHORIZATION_HEADER, bearerToken);

        HttpEntity<TypeStructureDTO> requestEntityStructure = new HttpEntity<>(headers);

        HttpEntity<TypeStructureDTO> responseEntityStructure = restTemplate.exchange(
            this.applicationProperties.getRestUrlAdmin() + "/api/type-structures/IPM",
            HttpMethod.GET,
            requestEntityStructure,
            TypeStructureDTO.class
        );
        TypeStructureDTO typestructureDTO = responseEntityStructure.getBody();

        return typestructureDTO;
    }

    /**
     * get Type Structure IPM.
     *
     * @return the TypeStructureDTO
     */
 /*   public List<Long> getListServiceExclus(Long structureId, Long typeStructureId) {
        log.debug("Parametres  : {} {}", structureId, typeStructureId);
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);

        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(AUTHORIZATION_HEADER, bearerToken);

        HttpEntity<List<Long>> requestEntityStructure = new HttpEntity<>(headers);

        HttpEntity<ArrayList> responseEntityStructure = restTemplate.exchange(
            this.applicationProperties.getRestUrlAdmin() +
                "/api/exclusion-services/gestionnaire/type-structure-ipm?gestionnaireId=" +
                structureId +
                "&typeStructureId=" +
                typeStructureId +
                "",
            HttpMethod.GET,
            requestEntityStructure,
            ArrayList.class
        );

        List<Long> listExclus = responseEntityStructure.getBody();

        log.debug("List Id : {}", listExclus);

        return listExclus;
    }*/

}
