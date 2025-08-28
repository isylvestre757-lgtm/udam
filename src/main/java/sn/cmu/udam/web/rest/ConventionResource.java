package sn.cmu.udam.web.rest;

import java.net.URI;
import java.net.URISyntaxException;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import javax.servlet.http.HttpServletRequest;
import javax.transaction.Transactional;
import javax.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import org.springframework.web.util.UriComponentsBuilder;
import sn.cmu.udam.config.ApplicationProperties;
import sn.cmu.udam.repository.ConventionRepository;
import sn.cmu.udam.security.jwt.TokenProvider;
import sn.cmu.udam.service.*;
import sn.cmu.udam.domain.*;
import sn.cmu.udam.service.dto.*;
import sn.cmu.udam.web.rest.errors.BadRequestAlertException;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link sn.cmu.udam.domain.Convention}.
 */
@RestController
@RequestMapping("/api")
public class ConventionResource {

    private final Logger log = LoggerFactory.getLogger(ConventionResource.class);

    private static final String ENTITY_NAME = "udamConvention";

    private static final String URL_ADMIN = "http://localhost:8081/";

    RestTemplate restTemplate = new RestTemplate();
    HttpHeaders headers = new HttpHeaders();

    private static final String REST_URI_ADMIN_PRESTATAIRE = "http://localhost:8081/api/structures/prestataires";

    private static final String REST_URI_ADMIN_ASSUREUR = "http://localhost:8081/api/structures/assureurs/libelle";

    // private static final String REST_URI_ADMIN_ASSUREUR_ALL =
    // "http://localhost:8081/api/structures/assureurs/all";

    private static final String REST_URI_ADMIN_PS = "http://localhost:8081/api/serviceoffert-prestations/services";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    @Autowired
    private HttpServletRequest request;

    @Autowired
    private ApplicationProperties applicationProperties;

    @Autowired
    private TokenProvider tokenProvider;

    public static final String AUTHORIZATION_HEADER = "Authorization";

    private final ConventionService conventionService;
    private final ConventionPaquetBenService conventionPaquetBenService;
    private final ConventionForfaitService conventionForfaitService;
    private final PrestationExclueConventionService prestationExclueConventionService;
    private final ConventionRepository conventionRepository;

    public ConventionResource(
        ConventionService conventionService,
        ConventionForfaitService conventionForfaitService,
        ConventionPaquetBenService conventionPaquetBenService,
        PrestationExclueConventionService prestationExclueConventionService, ConventionRepository conventionRepository
    ) {
        this.conventionService = conventionService;
        this.conventionForfaitService = conventionForfaitService;
        this.conventionPaquetBenService = conventionPaquetBenService;
        this.prestationExclueConventionService = prestationExclueConventionService;
        this.conventionRepository = conventionRepository;
    }

    /*
     * /**
     * {@code POST /conventions} : Create a new convention.
     *
     * @param conventionDTO the conventionDTO to create.
     *
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with
     * body the new conventionDTO, or with status {@code 400 (Bad Request)} if the
     * convention has already an ID.
     *
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    /*
     * @PostMapping("/conventions")
     * public ResponseEntity<ConventionDTO> createConvention(@RequestBody
     * ConventionDTO conventionDTO) throws URISyntaxException {
     * log.debug("REST request to save Convention : {}", conventionDTO);
     * if (conventionDTO.getId() != null) {
     * throw new
     * BadRequestAlertException("A new convention cannot already have an ID",
     * ENTITY_NAME, "idexists");
     * }
     * ConventionDTO result = conventionService.save(conventionDTO);
     * return ResponseEntity
     * .created(new URI("/api/conventions/" + result.getId()))
     * .headers(HeaderUtil.createEntityCreationAlert(applicationName, true,
     * ENTITY_NAME, result.getId().toString()))
     * .body(result);
     * }
     */

    /**
     * {@code POST  /conventions} : Create a new convention.
     *
     * @param infosConventionDto the conventionDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with
     *         body the new conventionDTO, or with status {@code 400 (Bad Request)}
     *         if the convention has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @Transactional
    @PostMapping("/conventionAvecForfaits")
    public ResponseEntity<ConventionDTO> createConventionAvecForfait(@Valid @RequestBody InfosConventionDto infosConventionDto)
        throws URISyntaxException {
        log.debug("REST request to save Convention : {}", infosConventionDto);
        if (infosConventionDto.getId() != null) {
            throw new BadRequestAlertException("cet id existe dèja", ENTITY_NAME, "idexists");
        }

        if (infosConventionDto.getCaution() < 0d) {
            log.info("infosConventionDto.getCaution()----------------------- : {}", infosConventionDto.getCaution());
            throw new BadRequestAlertException("la caution ne doit pas etre négatif", ENTITY_NAME, " la caution ne doit pas etre négatif");
        }

        ConventionDTO conventionDTO = new ConventionDTO();
        conventionDTO.setDenomination(infosConventionDto.getDenomination());
        conventionDTO.setTypeFacturation(infosConventionDto.getTypeFacturation());
        conventionDTO.setCaution(infosConventionDto.getCaution());

        conventionDTO.setDateInsert(infosConventionDto.getDateInsert());
        conventionDTO.setUserInsertId(infosConventionDto.getUserInsertId());
        conventionDTO.setStructurePrestataireId(infosConventionDto.getStructurePrestataireId());
        conventionDTO.setDateDebutPeriode(infosConventionDto.getDateDebutPeriode());
        conventionDTO.setDateFinPeriode(infosConventionDto.getDateFinPeriode());
        conventionDTO.setStructureAssureurId(infosConventionDto.getStructureAssureurId());
        conventionDTO.setEtat(infosConventionDto.getEtat());
        log.debug("conventionDTO------------------------ : {}", conventionDTO);
        ConventionDTO result = conventionService.save(conventionDTO);

        if (infosConventionDto.getForfaitsChoisis().length > 0) {
            // gestion forfait
            ConventionForfaitDTO conventionForfaitDTO;
            log.debug("resultndickoulenght: {}", infosConventionDto.getForfaitsChoisis().length);
            for (int i = 0; i < infosConventionDto.getForfaitsChoisis().length; i++) {
                conventionForfaitDTO = new ConventionForfaitDTO();
                conventionForfaitDTO.setDateCreation(result.getDateInsert());
                conventionForfaitDTO.setConvention(result);
                conventionForfaitDTO.setForfaitId(infosConventionDto.getForfaitsChoisis()[i].getId());
                conventionForfaitDTO.setEtat(true);
                conventionForfaitDTO.setUserInsertId(infosConventionDto.getUserInsertId());
                conventionForfaitService.save(conventionForfaitDTO);
            }
        }
        return ResponseEntity
            .created(new URI("/api/conventions/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, false, ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * {@code POST  /conventions} : Create a new convention.
     *
     * @param infosConventionDto the conventionDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with
     *         body the new conventionDTO, or with status {@code 400 (Bad Request)}
     *         if the convention has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @Transactional
    @PostMapping("/conventionAvecActes")
    public ResponseEntity<ConventionDTO> createConventionAvecActe(@Valid @RequestBody InfosConventionDto infosConventionDto)
        throws URISyntaxException {
        log.debug("REST request to save Convention : {}", infosConventionDto);
        if (infosConventionDto.getId() != null) {
            throw new BadRequestAlertException("A new convention cannot already have an ID", ENTITY_NAME, "idexists");
        }
        if (infosConventionDto.getCaution() < 0d) {
            log.info("infosConventionDto.getCaution()----------------------- : {}", infosConventionDto.getCaution());
            throw new BadRequestAlertException("la caution ne doit pas etre négatif", ENTITY_NAME, "la caution ne doit pas etre négatif");
        }

        // Recherche du prestataire en fonction de l'id de la structure
        /*
         * RestTemplate restTemplate = new RestTemplate();
         * HttpHeaders headers = new HttpHeaders();
         * String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
         * headers.setContentType(MediaType.APPLICATION_JSON);
         * headers.add(AUTHORIZATION_HEADER, bearerToken);
         * log.info("TOKEN TOKEN ------------------------ : {}", bearerToken);
         * HttpEntity<InfosPrestataireDTO> entityInfosPrestataireDTO = new
         * HttpEntity<InfosPrestataireDTO>(headers);
         * InfosPrestataireDTO prestataire = new InfosPrestataireDTO();
         * ResponseEntity<InfosPrestataireDTO> responseEntityPrestataire =
         * restTemplate.exchange(
         * URL_ADMIN + "api/prestataires/infos/" +
         * infosConventionDto.getStructurePrestataireId(),
         * HttpMethod.GET,
         * entityInfosPrestataireDTO,
         * InfosPrestataireDTO.class);
         * prestataire = responseEntityPrestataire.getBody();
         * if (prestataire == null) {
         * throw new BadRequestAlertException("PRESTATAIRE_INTROUVABLE", ENTITY_NAME,
         * "Prestataire introuvable!");
         * }
         * infosConventionDto.setStructurePrestataireId(prestataire.getId());
         * // Instant dateCreation = Instant.now();
         * // log.debug("dateCreation------------------------ : {}", dateCreation);
         * // LocalDate dateEnregistrement = LocalDate.now();
         */
        ConventionDTO conventionDTO = new ConventionDTO();
        conventionDTO.setDenomination(infosConventionDto.getDenomination());
        conventionDTO.setTypeFacturation(infosConventionDto.getTypeFacturation());
        conventionDTO.setCaution(infosConventionDto.getCaution());
        conventionDTO.setDateInsert(infosConventionDto.getDateInsert());
        conventionDTO.setUserInsertId(infosConventionDto.getUserInsertId());
        conventionDTO.setStructurePrestataireId(infosConventionDto.getStructurePrestataireId());
        conventionDTO.setDateDebutPeriode(infosConventionDto.getDateDebutPeriode());
        conventionDTO.setDateFinPeriode(infosConventionDto.getDateFinPeriode());
        conventionDTO.setStructureAssureurId(infosConventionDto.getStructureAssureurId());
        conventionDTO.setEtat(infosConventionDto.getEtat());
        log.debug("conventionDTO------------------------ : {}", conventionDTO);
        ConventionDTO result = conventionService.save(conventionDTO);

        if (infosConventionDto.getPaquetBensChoisis().length > 0) {
            // gestion paquet de benefices
            ConventionPaquetBenDTO conventionPaquetBenDTO;
            log.debug("resultndickoulenght: {}", infosConventionDto.getPaquetBensChoisis().length);
            for (int i = 0; i < infosConventionDto.getPaquetBensChoisis().length; i++) {
                conventionPaquetBenDTO = new ConventionPaquetBenDTO();
                conventionPaquetBenDTO.setDateCreation(result.getDateInsert());
                conventionPaquetBenDTO.setConvention(result);
                conventionPaquetBenDTO.setPaquetBenId(infosConventionDto.getPaquetBensChoisis()[i].getPaquetBenId());
                conventionPaquetBenDTO.setEtat(true);
                conventionPaquetBenDTO.setIdTB(infosConventionDto.getPaquetBensChoisis()[i].getIdTB());
                conventionPaquetBenDTO.setUserInsertId(infosConventionDto.getUserInsertId());
                conventionPaquetBenService.save(conventionPaquetBenDTO);
            }
        }
        return ResponseEntity
            .created(new URI("/api/conventions/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, false, ENTITY_NAME, result.getId().toString()))
            .body(result);
    }


    @Transactional
    @PostMapping("/conventionAvecActes/withPrestationExclus")
    public ResponseEntity<ConventionDTO> createConventionAvecActeWithExcusion(@Valid @RequestBody ConventionWithPrestationExclueDto convention)
        throws URISyntaxException {
        log.debug("REST request to save Convention : {}", convention);
        if (convention.getInfosConventionDto().getId() != null) {
            throw new BadRequestAlertException("A new convention cannot already have an ID", ENTITY_NAME, "idexists");
        }
        if (convention.getInfosConventionDto().getCaution() < 0d) {
            log.info("infosConventionDto.getCaution()----------------------- : {}", convention.getInfosConventionDto().getCaution());
            throw new BadRequestAlertException("la caution ne doit pas etre négatif", ENTITY_NAME, "la caution ne doit pas etre négatif");
        }

        // Recherche du prestataire en fonction de l'id de la structure
        /*
         * RestTemplate restTemplate = new RestTemplate();
         * HttpHeaders headers = new HttpHeaders();
         * String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
         * headers.setContentType(MediaType.APPLICATION_JSON);
         * headers.add(AUTHORIZATION_HEADER, bearerToken);
         * log.info("TOKEN TOKEN ------------------------ : {}", bearerToken);
         * HttpEntity<InfosPrestataireDTO> entityInfosPrestataireDTO = new
         * HttpEntity<InfosPrestataireDTO>(headers);
         * InfosPrestataireDTO prestataire = new InfosPrestataireDTO();
         * ResponseEntity<InfosPrestataireDTO> responseEntityPrestataire =
         * restTemplate.exchange(
         * URL_ADMIN + "api/prestataires/infos/" +
         * infosConventionDto.getStructurePrestataireId(),
         * HttpMethod.GET,
         * entityInfosPrestataireDTO,
         * InfosPrestataireDTO.class);
         * prestataire = responseEntityPrestataire.getBody();
         * if (prestataire == null) {
         * throw new BadRequestAlertException("PRESTATAIRE_INTROUVABLE", ENTITY_NAME,
         * "Prestataire introuvable!");
         * }
         * infosConventionDto.setStructurePrestataireId(prestataire.getId());
         * // Instant dateCreation = Instant.now();
         * // log.debug("dateCreation------------------------ : {}", dateCreation);
         * // LocalDate dateEnregistrement = LocalDate.now();
         */
        ConventionDTO conventionDTO = new ConventionDTO();
        conventionDTO.setDenomination(convention.getInfosConventionDto().getDenomination());
        conventionDTO.setTypeFacturation(convention.getInfosConventionDto().getTypeFacturation());
        conventionDTO.setCaution(convention.getInfosConventionDto().getCaution());
        conventionDTO.setDateInsert(convention.getInfosConventionDto().getDateInsert());
        conventionDTO.setUserInsertId(convention.getInfosConventionDto().getUserInsertId());
        conventionDTO.setStructurePrestataireId(convention.getInfosConventionDto().getStructurePrestataireId());
        conventionDTO.setDateDebutPeriode(convention.getInfosConventionDto().getDateDebutPeriode());
        conventionDTO.setDateFinPeriode(convention.getInfosConventionDto().getDateFinPeriode());
        conventionDTO.setStructureAssureurId(convention.getInfosConventionDto().getStructureAssureurId());
        conventionDTO.setEtat(convention.getInfosConventionDto().getEtat());
        log.debug("conventionDTO------------------------ : {}", conventionDTO);
        ConventionDTO result = conventionService.save(conventionDTO);
        List<ConventionPaquetBenDTO> conventionPaquetBenDTOList = new ArrayList<>();

        if (convention.getInfosConventionDto().getPaquetBensChoisis().length > 0) {
            // gestion paquet de benefices
            ConventionPaquetBenDTO conventionPaquetBenDTO;
            log.debug("resultndickoulenght: {}", convention.getInfosConventionDto().getPaquetBensChoisis().length);
            for (int i = 0; i < convention.getInfosConventionDto().getPaquetBensChoisis().length; i++) {
                conventionPaquetBenDTO = new ConventionPaquetBenDTO();
                conventionPaquetBenDTO.setDateCreation(result.getDateInsert());
                conventionPaquetBenDTO.setConvention(result);
                conventionPaquetBenDTO.setPaquetBenId(convention.getInfosConventionDto().getPaquetBensChoisis()[i].getPaquetBenId());
                conventionPaquetBenDTO.setEtat(true);
                conventionPaquetBenDTO.setUserInsertId(convention.getInfosConventionDto().getUserInsertId());
                conventionPaquetBenDTO = conventionPaquetBenService.save(conventionPaquetBenDTO);
                conventionPaquetBenDTOList.add(conventionPaquetBenDTO);
            }

        }

        if (result != null && conventionPaquetBenDTOList.size()>0){
            if (convention.getPrestationExclueConventionDTOList().size()>0){
                for (PrestationExclueConventionDTO pec: convention.getPrestationExclueConventionDTOList()) {
                    pec.setConventionId(result.getId());
                    prestationExclueConventionService.save(pec);
                }
            }
        }
        return ResponseEntity
            .created(new URI("/api/conventions/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, false, ENTITY_NAME, result.getId().toString()))
            .body(result);
    }


    @GetMapping("/conventions/prestationsExclues")
    public ResponseEntity<List<PrestationDTO>> getAllPrestationExclue(Long conventionId, Pageable pageable) {

        log.debug("REST request to get a page of Conventions");
        List<PrestationExclueConventionDTO> prestationExclueConventionDTOList = prestationExclueConventionService.findByConventionId(conventionId);


        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(AUTHORIZATION_HEADER, bearerToken);
        log.info("TOKEN TOKEN ------------------------ : {}", bearerToken);

        List<PrestationDTO> prestationDTOList= new ArrayList<>();



        if (prestationExclueConventionDTOList != null && prestationExclueConventionDTOList.size()>0) {
            for (PrestationExclueConventionDTO o: prestationExclueConventionDTOList) {
                if (o.getPrestationId() != null){
                    HttpEntity<PrestationDTO> requestEntityPrestataire = new HttpEntity<>(headers);
                    PrestationDTO prestationDTO = new PrestationDTO();
                    ResponseEntity<PrestationDTO> responseEntityPrestataire = restTemplate.exchange(
                        applicationProperties.getRestUrlAdmin() + "/api/prestations/" + o.getPrestationId(),
                        HttpMethod.GET,
                        requestEntityPrestataire, PrestationDTO.class);
                    prestationDTO = responseEntityPrestataire.getBody();
                    log.info("prestation dtoooo : {}", prestationDTO);

                    if (prestationDTO != null) {
                        prestationDTOList.add((prestationDTO));
                    }
                }
            }

        }
        // headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().body(prestationDTOList);

    }
    /**
     * {@code PUT  /conventions/:id} : Updates an existing convention.
     *
     * @param id                 the id of the conventionDTO to save.
     * @param infosConventionDto the conventionDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body
     *         the updated conventionDTO,
     *         or with status {@code 400 (Bad Request)} if the conventionDTO is not
     *         valid,
     *         or with status {@code 500 (Internal Server Error)} if the
     *         conventionDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/conventionAvecForfaits/{id}")
    public ResponseEntity<ConventionDTO> updateConventionAvecForfait(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody InfosConventionDto infosConventionDto
    ) throws URISyntaxException {
        log.debug("REST request to update Convention : {}, {}", id, infosConventionDto);
        if (infosConventionDto.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, infosConventionDto.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }
        if (!conventionRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        if (infosConventionDto.getCaution() < 0d) {
            log.info("infosConventionDto.getCaution()----------------------- : {}", infosConventionDto.getCaution());
            throw new BadRequestAlertException("la caution ne doit pas etre négatif", ENTITY_NAME, " la caution ne doit pas etre négatif");
        }

        Instant dateCreation = Instant.now();
        Optional<ConventionDTO> conventionDTOBefore = conventionService.findOne(infosConventionDto.getId());
        if (!conventionDTOBefore.isPresent()) {
            throw new BadRequestAlertException("Convention Introuvable", ENTITY_NAME, "idnotfound");
        }

        LocalDate dateEnregistrement = LocalDate.now();
        Instant dateCurrent = Instant.now();
        conventionDTOBefore.get().setEtat(infosConventionDto.getEtat());
        conventionDTOBefore.get().setDenomination(infosConventionDto.getDenomination());
        conventionDTOBefore.get().setTypeFacturation(infosConventionDto.getTypeFacturation());

        conventionDTOBefore.get().setCaution(infosConventionDto.getCaution());

        conventionDTOBefore.get().setDateDebutPeriode(infosConventionDto.getDateDebutPeriode());
        conventionDTOBefore.get().setDateFinPeriode(infosConventionDto.getDateFinPeriode());

        conventionDTOBefore.get().setStructurePrestataireId(infosConventionDto.getStructurePrestataireId());
        // conventionDTO.setDateEnregistrement(dateEnregistrement);
        ConventionDTO result = conventionService.save(conventionDTOBefore.get());

        // Suppression des services offerts décocher
        List<ConventionForfaitDTO> forfaitConventionDTOS = conventionForfaitService.getForfaitByConvention(
            conventionDTOBefore.get().getId()
        );
        int temoin = 0;
        for (int i = 0; i < forfaitConventionDTOS.size(); i++) {
            temoin = 0;
            log.debug("Rest infosConventionDto.getPaquetSoinChoisis().length : {}", infosConventionDto.getForfaitsChoisis().length);

            for (int j = 0; j < infosConventionDto.getForfaitsChoisis().length; j++) {
                // if (infosConventionDto.getForfaitsChoisis()[j].getPaquetId() != null) {
                log.debug("Rest forfaitConventionDTOS.get(i).getForfaitId() : {}", forfaitConventionDTOS.get(i).getForfaitId());
                log.debug(
                    "REST infosConventionDto.getForfaitsChoisis()[j].getPaquetId(): {}",
                    infosConventionDto.getForfaitsChoisis()[j].getForfaitId()
                );
                if (forfaitConventionDTOS.get(i).getForfaitId().compareTo(infosConventionDto.getForfaitsChoisis()[j].getForfaitId()) == 0) {
                    temoin = 1;
                    // typeBeneficiairePaquetSoinService.save(serviceConventionDTOS.get(i));
                }
            }
            if (temoin == 0) {
                forfaitConventionDTOS.get(i).setEtat(false);
                forfaitConventionDTOS.get(i).setUserDeleteId(infosConventionDto.getUserUpdateId());
                forfaitConventionDTOS.get(i).setDateSuppression(dateCurrent);
                conventionForfaitService.save(forfaitConventionDTOS.get(i));
            }
        }
        // Enregistrement des nouveaux services offerts
        for (int i = 0; i < infosConventionDto.getForfaitsChoisis().length; i++) {
            // if (infosConventionDto.getForfaitsChoisis()[i].getForfaitId() == null) {
            temoin = 0;
            for (int j = 0; j < forfaitConventionDTOS.size(); j++) {
                if (forfaitConventionDTOS.get(j).getForfaitId().compareTo(infosConventionDto.getForfaitsChoisis()[i].getForfaitId()) == 0) {
                    temoin = 1;
                }
            }
            if (temoin == 0) {
                infosConventionDto.getForfaitsChoisis()[i].setConvention(result);
                infosConventionDto.getForfaitsChoisis()[i].setForfaitId(infosConventionDto.getForfaitsChoisis()[i].getForfaitId());
                infosConventionDto.getForfaitsChoisis()[i].setEtat(true);
                infosConventionDto.getForfaitsChoisis()[i].setUserInsertId(infosConventionDto.getUserInsertId());
                infosConventionDto.getForfaitsChoisis()[i].setDateCreation(infosConventionDto.getDateInsert());

                conventionForfaitService.save(infosConventionDto.getForfaitsChoisis()[i]);
            }
            // }

        }

        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, conventionDTOBefore.get().getId().toString()))
            .body(result);
    }

    /**
     * {@code PUT  /conventions/:id} : Updates an existing convention.
     *
     * @param id                 the id of the conventionDTO to save.
     * @param infosConventionDto the conventionDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body
     *         the updated conventionDTO,
     *         or with status {@code 400 (Bad Request)} if the conventionDTO is not
     *         valid,
     *         or with status {@code 500 (Internal Server Error)} if the
     *         conventionDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/conventionAvecActes/{id}")
    public ResponseEntity<ConventionDTO> updateConventionAvecActe(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody InfosConventionDto infosConventionDto
    ) throws URISyntaxException {
        log.debug("REST request to update Convention : {}, {}", id, infosConventionDto);
        if (infosConventionDto.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, infosConventionDto.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!conventionRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }
        Instant dateCreation = Instant.now();
        Optional<ConventionDTO> conventionDTOBefore = conventionService.findOne(infosConventionDto.getId());
        if (!conventionDTOBefore.isPresent()) {
            throw new BadRequestAlertException("Convention Introuvable", ENTITY_NAME, "idnotfound");
        }

        if (infosConventionDto.getCaution() < 0d) {
            log.info("infosConventionDto.getCaution()----------------------- : {}", infosConventionDto.getCaution());
            throw new BadRequestAlertException("la caution ne doit pas etre négatif", ENTITY_NAME, " la caution ne doit pas etre négatif");
        }

        LocalDate dateEnregistrement = LocalDate.now();
        Instant dateCurrent = Instant.now();
        conventionDTOBefore.get().setEtat(infosConventionDto.getEtat());
        conventionDTOBefore.get().setDenomination(infosConventionDto.getDenomination());
        conventionDTOBefore.get().setTypeFacturation(infosConventionDto.getTypeFacturation());
        conventionDTOBefore.get().setCaution(infosConventionDto.getCaution());
        conventionDTOBefore.get().setDateDebutPeriode(infosConventionDto.getDateDebutPeriode());
        conventionDTOBefore.get().setDateFinPeriode(infosConventionDto.getDateFinPeriode());
        conventionDTOBefore.get().setStructurePrestataireId(infosConventionDto.getStructurePrestataireId());

        // conventionDTO.setDateEnregistrement(dateEnregistrement);
        ConventionDTO result = conventionService.save(conventionDTOBefore.get());

        // Suppression des services offerts décocher
        List<ConventionPaquetBenDTO> paquetbenConventionDTOS = conventionPaquetBenService.getPaquetBenByConvention(
            conventionDTOBefore.get().getId()
        );
        int temoin = 0;
        for (int i = 0; i < paquetbenConventionDTOS.size(); i++) {
            temoin = 0;
            log.debug("Rest infosConventionDto.getPaquetSoinChoisis().length : {}", infosConventionDto.getPaquetBensChoisis().length);

            for (int j = 0; j < infosConventionDto.getPaquetBensChoisis().length; j++) {
                log.debug("Rest paquetbenConventionDTOS.get(i).getPaquetBenId() : {}", paquetbenConventionDTOS.get(i).getPaquetBenId());
                log.debug(
                    "REST infosConventionDto.getPaquetBensChoisis()[j].getPaquetId(): {}",
                    infosConventionDto.getPaquetBensChoisis()[j].getPaquetBenId()
                );
                if (
                    paquetbenConventionDTOS
                        .get(i)
                        .getPaquetBenId()
                        .compareTo(infosConventionDto.getPaquetBensChoisis()[j].getPaquetBenId()) ==
                    0
                ) {
                    temoin = 1;
                    // typeBeneficiairePaquetSoinService.save(serviceConventionDTOS.get(i));
                }
            }
            if (temoin == 0) {
                paquetbenConventionDTOS.get(i).setEtat(false);
                paquetbenConventionDTOS.get(i).setUserDeleteId(infosConventionDto.getUserUpdateId());
                paquetbenConventionDTOS.get(i).setDateSuppression(dateCurrent);
                conventionPaquetBenService.save(paquetbenConventionDTOS.get(i));
            }
        }
        // Enregistrement des nouveaux services offerts
        for (int i = 0; i < infosConventionDto.getPaquetBensChoisis().length; i++) {
            temoin = 0;
            for (int j = 0; j < paquetbenConventionDTOS.size(); j++) {
                if (
                    paquetbenConventionDTOS
                        .get(j)
                        .getPaquetBenId()
                        .compareTo(infosConventionDto.getPaquetBensChoisis()[i].getPaquetBenId()) ==
                    0
                ) {
                    temoin = 1;
                }
            }
            if (temoin == 0) {
                infosConventionDto.getPaquetBensChoisis()[i].setConvention(result);
                infosConventionDto.getPaquetBensChoisis()[i].setPaquetBenId(infosConventionDto.getPaquetBensChoisis()[i].getPaquetBenId());
                infosConventionDto.getPaquetBensChoisis()[i].setEtat(true);
                infosConventionDto.getPaquetBensChoisis()[i].setUserInsertId(infosConventionDto.getUserInsertId());
                infosConventionDto.getPaquetBensChoisis()[i].setDateCreation(infosConventionDto.getDateInsert());
                conventionPaquetBenService.save(infosConventionDto.getPaquetBensChoisis()[i]);
            }
            // }

        }

        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, conventionDTOBefore.get().getId().toString()))
            .body(result);
    }

    /**
     * {@code PATCH  /conventions/:id} : Partial updates given fields of an existing
     * convention, field will ignore if it is null
     *
     * @param id            the id of the conventionDTO to save.
     * @param conventionDTO the conventionDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body
     *         the updated conventionDTO,
     *         or with status {@code 400 (Bad Request)} if the conventionDTO is not
     *         valid,
     *         or with status {@code 404 (Not Found)} if the conventionDTO is not
     *         found,
     *         or with status {@code 500 (Internal Server Error)} if the
     *         conventionDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/conventions/{id}", consumes = "application/merge-patch+json")
    public ResponseEntity<ConventionDTO> partialUpdateConvention(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody ConventionDTO conventionDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update Convention partially : {}, {}", id, conventionDTO);
        if (conventionDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, conventionDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!conventionRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<ConventionDTO> result = conventionService.partialUpdate(conventionDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, conventionDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /conventions} : get all the conventions.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list
     *         of conventions in body.
     */
    @GetMapping("/conventions")
    public ResponseEntity<List<ConventionDTO>> getAllConventions(Pageable pageable) {
        log.debug("REST request to get a page of Conventions");
        Page<ConventionDTO> page = conventionService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /conventions/:id} : get the "id" convention.
     *
     * @param id the id of the conventionDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body
     *         the conventionDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/conventions/{id}")
    public ResponseEntity<ConventionDTO> getConvention(@PathVariable Long id) {
        log.debug("REST request to get Convention : {}", id);
        Optional<ConventionDTO> conventionDTO = conventionService.findOne(id);
        return ResponseUtil.wrapOrNotFound(conventionDTO);
    }

    /**
     * {@code GET  /conventions/search} : get all the PaquetSoin.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list
     *         of PaquetSoin in body.
     */
    @GetMapping("/conventions/search")
    public ResponseEntity<List<ConventionDTO>> getConventionsByMotCles(Long structureAssureurId, String motCles, Pageable pageable) {
        log.debug("REST request to get a page of conventions BystructureAssureurId{}: ", structureAssureurId);
        // Epuration des critères de recherches
        motCles = motCles.trim();
        Page<ConventionDTO> page = conventionService.findByMotCles(structureAssureurId, motCles, pageable);
        String idsPrestataires = "";
        for (int i = 0; i < page.getContent().size(); i++) {
            if (idsPrestataires.equals("")) {
                idsPrestataires = "" + page.getContent().get(i).getStructurePrestataireId();
            } else {
                idsPrestataires += "@" + page.getContent().get(i).getStructurePrestataireId();
            }
        }
        if (!idsPrestataires.equals("")) {
            try {
                RestTemplate restTemplate = new RestTemplate();
                HttpHeaders headers = new HttpHeaders();
                String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.add(AUTHORIZATION_HEADER, bearerToken);
                log.info("TOKEN TOKEN ------------------------ : {}", bearerToken);

                String[] tabIds = idsPrestataires.split("@");
                List<Long> prestatairesId = new ArrayList<Long>();
                for (int i = 0; i < tabIds.length; i++) {
                    if (tabIds[i] != null) {
                        prestatairesId.add(Long.parseLong(tabIds[i]));
                    }
                }
                log.info("prestatairesId ------------------------ : {}", prestatairesId);

                CriteresRecherchePrestataireCodeTypePrestataireDto requestEntityIdPrestataires = new CriteresRecherchePrestataireCodeTypePrestataireDto();
                requestEntityIdPrestataires.setPrestataireIds(prestatairesId);
                requestEntityIdPrestataires.setCodeTypePrestataire("ALL");
                HttpEntity<CriteresRecherchePrestataireCodeTypePrestataireDto> entityPrestataireDTO = new HttpEntity<CriteresRecherchePrestataireCodeTypePrestataireDto>(
                    requestEntityIdPrestataires,
                    headers
                );
                log.info("url ------------------------ : {}", this.applicationProperties.getRestUrlAdmin() + "/api/prestataires/ids");
                log.info("URL_ADMIN ------------------------ : {}", URL_ADMIN + "/api/prestataires/ids");
                InfosPrestataireDTO[] tabPrestatairesDTO = restTemplate.postForObject(
                    URL_ADMIN + "api/prestataires/ids",
                    entityPrestataireDTO,
                    InfosPrestataireDTO[].class
                );
                log.info("prestatairesListDTO ------------------------ : {}", "=======" + tabPrestatairesDTO.length);

                for (int i = 0; i < page.getContent().size(); i++) {
                    for (int j = 0; j < tabPrestatairesDTO.length; j++) {
                        Long idPresta1 = page.getContent().get(i).getStructurePrestataireId();
                        Long idPresta2 = tabPrestatairesDTO[j].getId();
                        if (idPresta1.compareTo(idPresta2) == 0) {
                            page.getContent().get(i).setLibellePrestataire(tabPrestatairesDTO[j].getLibelleStructure());
                        }
                    }
                }
            } catch (Exception e) {
                log.info("err ------------------------ : {}", e.getMessage());
                throw new BadRequestAlertException(
                    "ERREUR_LISTE_PRESTATAIRES",
                    ENTITY_NAME,
                    "Une erreur est survenue lors de la récupération de la liste des prestataires."
                );
            }
        }
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code DELETE  /conventions/:id} : delete the "id" convention.
     *
     * @param id the id of the conventionDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/conventions/{id}")
    public ResponseEntity<Void> deleteConvention(@PathVariable Long id) {
        log.debug("REST request to delete Convention : {}", id);
        conventionService.delete(id);
        return ResponseEntity
            .noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }

    // ---------------------------------- Méthodes pour la facturation de l'UDAM au
    // niveau de SITFAC -----------------------------------------------------------

    /**
     * GET /conventions/prestataire : get all the conventions By Prestataire.
     *
     * @param prestataireId the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of conventions
     *         in body
     */
    @GetMapping("/conventions/prestataire")
    public List<ConventionAssureurDto> getConventionsByPrestataire(@RequestParam(value = "prestataireId") Long structureId) {
        log.debug("REST request to get All of Conventions By Prestataire");

        restTemplate = new RestTemplate();
        headers = new HttpHeaders();

        // On va dans admin d'abord pour trouver l'id du prestataire

        Long prestataireId;

        PrestataireDTO prestataireDTO = new PrestataireDTO();

        try {
            String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
            log.info("TOKEN TOKEN ------------------------ : {}", bearerToken);

            HttpHeaders headers = new HttpHeaders();
            headers.set("Accept", "application/json");
            headers.add(AUTHORIZATION_HEADER, bearerToken);

            HttpEntity entity = new HttpEntity(headers);

            UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl(
                this.applicationProperties.getRestUrlAdmin() + "/api/prestataires/structure/" + structureId
            );

            HttpEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
                builder.toUriString(),
                HttpMethod.GET,
                entity,
                PrestataireDTO.class
            );
            prestataireDTO = responseEntityPrestataire.getBody();

            prestataireId = prestataireDTO.getId();
        } catch (Exception e) {
            throw new BadRequestAlertException(
                "ERREUR_LISTE_PRESTATAIRE",
                ENTITY_NAME,
                "Une erreur est survenue lors de la récupération de la liste des Prestataires."
            );
        }

        List<ConventionDTO> conventionsDTO = conventionService.findByPrestataire(prestataireId);
        List<Long> prestataireIds = new ArrayList<Long>();
        List<StructureDTO> structures = new ArrayList<StructureDTO>();
        StructureListDto requestEntityStructures = new StructureListDto();
        StructureDTO structureDTO = new StructureDTO();

        StructureListDto structuresListDTO = new StructureListDto();
        List<ConventionAssureurDto> conventionAssureursDTO = new ArrayList<ConventionAssureurDto>();
        ConventionAssureurDto conventionAssureurDTO = new ConventionAssureurDto();
        for (int i = 0; i < conventionsDTO.size(); i++) {
            prestataireIds.add(conventionsDTO.get(i).getStructureAssureurId());
            structureDTO = new StructureDTO();
            structureDTO.setId(conventionsDTO.get(i).getStructureAssureurId());
            structures.add(structureDTO);
        }
        if (structures.size() > 0) {
            try {
                requestEntityStructures.setStructures(structures);
                String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
                log.info("TOKEN TOKEN ------------------------ : {}", bearerToken);

                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.add(AUTHORIZATION_HEADER, bearerToken);

                HttpEntity<StructureListDto> entityStructureDTO = new HttpEntity<StructureListDto>(requestEntityStructures, headers);

                structuresListDTO = restTemplate.postForObject(REST_URI_ADMIN_PRESTATAIRE, entityStructureDTO, StructureListDto.class);
                for (int i = 0; i < structuresListDTO.getStructures().size(); i++) {
                    for (int j = 0; j < conventionsDTO.size(); j++) {
                        if (structuresListDTO.getStructures().get(i).getId() == conventionsDTO.get(j).getStructureAssureurId()) {
                            conventionAssureurDTO = new ConventionAssureurDto();
                            conventionAssureurDTO.setAssureur(structuresListDTO.getStructures().get(i));
                            conventionAssureurDTO.setConvention(conventionsDTO.get(j));
                            conventionAssureursDTO.add(conventionAssureurDTO);
                            break;
                        }
                    }
                }
            } catch (Exception e) {
                // throw new BadRequestAlertException(e.getMessage(), ENTITY_NAME, "Echec
                // enregistrement vérifier les données saisies");
            }
        }

        return conventionAssureursDTO;
    }

    /**
     * GET /conventions/prestataire/assureurs : get all the conventions By
     * Prestataire.
     *
     * @param prestataireId the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of conventions
     *         in body
     */
    @GetMapping("/conventions/prestataire/assureurs")
    public List<IdLibelleStructureDto> getAssureursByPrestataireAndLibelle(
        @RequestParam(value = "prestataireId") Long structureId,
        @RequestParam(value = "libelleAssureur") String libelleAssureur
    ) {
        log.debug("REST request to get All of Conventions By Prestataire : {} - {}", structureId, libelleAssureur);
        restTemplate = new RestTemplate();
        headers = new HttpHeaders();

        // On va dans admin d'abord pour trouver l'id du prestataire

        Long prestataireId;

        PrestataireDTO prestataireDTO = new PrestataireDTO();

        try {
            String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
            log.info("TOKEN TOKEN ------------------------ : {}", bearerToken);

            HttpHeaders headers = new HttpHeaders();
            headers.set("Accept", "application/json");
            headers.add(AUTHORIZATION_HEADER, bearerToken);

            HttpEntity entity = new HttpEntity(headers);

            UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl(
                this.applicationProperties.getRestUrlAdmin() + "/api/prestataires/structure/" + structureId
            );

            HttpEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
                builder.toUriString(),
                HttpMethod.GET,
                entity,
                PrestataireDTO.class
            );
            prestataireDTO = responseEntityPrestataire.getBody();

            prestataireId = prestataireDTO.getId();

            log.debug("NOTRE FAMEUX PRESTATAIRE {}", prestataireDTO);

            log.debug("Et on recupère ce dont on a besoin {}", prestataireId);
        } catch (Exception e) {
            throw new BadRequestAlertException(
                "ERREUR_LISTE_PRESTATAIRE",
                ENTITY_NAME,
                "Une erreur est survenue lors de la récupération de la liste des Prestataires."
            );
        }

        List<ConventionDTO> conventionsDTO = conventionService.findByPrestataire(prestataireId);
        List<Long> assureurIds = new ArrayList<Long>();
        CriteresRechercheAssureurDto requestEntityStructures = new CriteresRechercheAssureurDto();

        IdLibelleStructureListDto structuresListDTO = new IdLibelleStructureListDto();
        for (int i = 0; i < conventionsDTO.size(); i++) {
            assureurIds.add(conventionsDTO.get(i).getStructureAssureurId());
        }
        if (assureurIds.size() > 0) {
            try {
                requestEntityStructures.setAssureurIds(assureurIds);
                requestEntityStructures.setLibelleAssureur(libelleAssureur);
                String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
                log.info("TOKEN TOKEN ------------------------ : {}", bearerToken);

                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.add(AUTHORIZATION_HEADER, bearerToken);

                HttpEntity<CriteresRechercheAssureurDto> entityStructureDTO = new HttpEntity<CriteresRechercheAssureurDto>(
                    requestEntityStructures,
                    headers
                );

                structuresListDTO =
                    restTemplate.postForObject(REST_URI_ADMIN_ASSUREUR, entityStructureDTO, IdLibelleStructureListDto.class);
            } catch (Exception e) {}
        }

        return structuresListDTO.getAssureurs();
    }

    /**
     * GET /conventions/prestataire/all : get all the conventions By Prestataire.
     *
     * @param prestataireId the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of conventions
     *         in body
     */
    @GetMapping("/conventions/prestataire/all")
    public List<ConventionAssureurDto> getAllConventionsByPrestataire(@RequestParam(value = "prestataireId") Long structureId) {
        log.debug("REST requete pour lister toutes les Conventions lié à un Prestataire");
        restTemplate = new RestTemplate();
        headers = new HttpHeaders();

        // On va dans admin d'abord pour trouver l'id du prestataire

        Long prestataireId;

        PrestataireDTO prestataireDTO = new PrestataireDTO();

        try {
            String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
            log.info("TOKEN TOKEN ------------------------ : {}", bearerToken);

            HttpHeaders headers = new HttpHeaders();
            headers.set("Accept", "application/json");
            headers.add(AUTHORIZATION_HEADER, bearerToken);

            HttpEntity entity = new HttpEntity(headers);
            log.info("URL: {}", this.applicationProperties.getRestUrlAdmin() + "/api/prestataires/structure/" + structureId);
            UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl(
                this.applicationProperties.getRestUrlAdmin() + "/api/prestataires/structure/" + structureId
            );

            HttpEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
                builder.toUriString(),
                HttpMethod.GET,
                entity,
                PrestataireDTO.class
            );
            prestataireDTO = responseEntityPrestataire.getBody();

            prestataireId = prestataireDTO.getId();

            log.debug("NOTRE FAMEUX PRESTATAIRE {}", prestataireDTO);

            log.debug("Et on recupère ce dont on a besoin {}", prestataireId);
        } catch (Exception e) {
            throw new BadRequestAlertException(
                "ERREUR_LISTE_PRESTATAIRE",
                ENTITY_NAME,
                "Une erreur est survenue lors de la récupération de la liste des Prestataires."
            );
        }

        List<ConventionDTO> conventionsDTO = conventionService.findAllByPrestataire(prestataireId);
        log.info("ConventiosDTO {} ", conventionsDTO);
        List<Long> prestataireIds = new ArrayList<Long>();
        List<StructureDTO> structures = new ArrayList<StructureDTO>();
        StructureListDto requestEntityStructures = new StructureListDto();
        StructureDTO structureDTO = new StructureDTO();

        StructureListDto structuresListDTO = new StructureListDto();
        List<ConventionAssureurDto> conventionAssureursDTO = new ArrayList<ConventionAssureurDto>();
        ConventionAssureurDto conventionAssureurDTO = new ConventionAssureurDto();
        for (int i = 0; i < conventionsDTO.size(); i++) {
            prestataireIds.add(conventionsDTO.get(i).getStructureAssureurId());
            structureDTO = new StructureDTO();
            structureDTO.setId(conventionsDTO.get(i).getStructureAssureurId());
            structures.add(structureDTO);
        }
        if (structures.size() > 0) {
            try {
                requestEntityStructures.setStructures(structures);
                log.info("REQUEST ENTITY STRUCTURE ------------------------ : {}", requestEntityStructures.getStructures());
                String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
                log.info("TOKEN TOKEN ------------------------ : {}", bearerToken);

                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.add(AUTHORIZATION_HEADER, bearerToken);

                HttpEntity<StructureListDto> entityStructureDTO = new HttpEntity<StructureListDto>(requestEntityStructures, headers);

                structuresListDTO = restTemplate.postForObject(REST_URI_ADMIN_PRESTATAIRE, entityStructureDTO, StructureListDto.class);

                // log.info("structuresListDTO {} ", structuresListDTO.getStructures());
                // log.info("structuresListDTO.getStructures().size() ----- {} ",
                // structuresListDTO.getStructures().size());
                // log.info("conventionsDTO ----- {} ", conventionsDTO);
                // log.info("conventionsDTO.size() ----- {} ", conventionsDTO.size());
                for (int i = 0; i < structuresListDTO.getStructures().size(); i++) {
                    log.info(
                        "structuresListDTO.getStructures().get(i).getId() ----- {} ",
                        structuresListDTO.getStructures().get(i).getId()
                    );
                    for (int j = 0; j < conventionsDTO.size(); j++) {
                        if ((structuresListDTO.getStructures().get(i).getId()).equals(conventionsDTO.get(j).getStructureAssureurId())) {
                            conventionAssureurDTO = new ConventionAssureurDto();
                            conventionAssureurDTO.setAssureur(structuresListDTO.getStructures().get(i));
                            conventionAssureurDTO.setConvention(conventionsDTO.get(j));
                            conventionAssureursDTO.add(conventionAssureurDTO);
                            break;
                        }
                    }
                }
            } catch (Exception e) {}
        }

        return conventionAssureursDTO;
    }

    /**
     * GET /conventions/prestataire/assureurs-all : get all the conventions By
     * Prestataire.
     *
     * @param prestataireId the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of conventions
     *         in body
     */
    @GetMapping("/conventions/prestataire/assureurs-all")
    public List<IdLibelleStructureDto> getAssureursByPrestataire(@RequestParam(value = "prestataireId") Long structureId) {
        log.debug("REST request to get All of Assureurs By PrestataireID : {}", structureId);
        restTemplate = new RestTemplate();
        headers = new HttpHeaders();

        // On va dans admin d'abord pour trouver l'id du prestataire

        Long prestataireId;

        PrestataireDTO prestataireDTO = new PrestataireDTO();

        try {
            String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
            log.info("TOKEN TOKEN ------------------------ : {}", bearerToken);

            HttpHeaders headers = new HttpHeaders();
            headers.set("Accept", "application/json");
            headers.add(AUTHORIZATION_HEADER, bearerToken);

            HttpEntity entity = new HttpEntity(headers);

            UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl(
                this.applicationProperties.getRestUrlAdmin() + "/api/prestataires/structure/" + structureId
            );

            HttpEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
                builder.toUriString(),
                HttpMethod.GET,
                entity,
                PrestataireDTO.class
            );
            prestataireDTO = responseEntityPrestataire.getBody();

            prestataireId = prestataireDTO.getId();

            log.debug("NOTRE FAMEUX PRESTATAIRE {}", prestataireDTO);

            log.debug("Et on recupère ce dont on a besoin {}", prestataireId);
        } catch (Exception e) {
            throw new BadRequestAlertException(
                "ERREUR_LISTE_PRESTATAIRE",
                ENTITY_NAME,
                "Une erreur est survenue lors de la récupération de la liste des Prestataires."
            );
        }

        List<ConventionDTO> conventionsDTO = conventionService.findByPrestataire(prestataireId);
        // List<Long> assureurIds = new ArrayList<Long>();
        CriteresRechercheAssureurByPrestataireDto requestEntityStructures = new CriteresRechercheAssureurByPrestataireDto();

        IdLibelleStructureListDto structuresListDTO = new IdLibelleStructureListDto();

        String idsAssureurs = "";
        for (int i = 0; i < conventionsDTO.size(); i++) {
            if (idsAssureurs.equals("")) {
                idsAssureurs = "" + conventionsDTO.get(i).getStructureAssureurId();
            } else {
                idsAssureurs += "@" + conventionsDTO.get(i).getStructureAssureurId();
            }
        }
        log.info("idsAssureurs ------------------------ : {}", idsAssureurs);
        if (!idsAssureurs.equals("")) {
            try {
                String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
                log.info("TOKEN TOKEN ------------------------ : {}", bearerToken);

                HttpHeaders headers = new HttpHeaders();
                headers.set("Accept", "application/json");
                headers.add(AUTHORIZATION_HEADER, bearerToken);

                HttpEntity entity = new HttpEntity(headers);

                UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl(
                    this.applicationProperties.getRestUrlAdmin() + "/api/structures/assureurs-all/" + idsAssureurs
                );

                HttpEntity<IdLibelleStructureListDto> responseEntityStructure = restTemplate.exchange(
                    builder.toUriString(),
                    HttpMethod.GET,
                    entity,
                    IdLibelleStructureListDto.class
                );
                structuresListDTO = responseEntityStructure.getBody();
            } catch (Exception e) {
                throw new BadRequestAlertException(
                    "ERREUR_LISTE_ASSUREURS",
                    ENTITY_NAME,
                    "Une erreur est survenue lors de la récupération de la liste des assureurs."
                );
            }
        } else {
            throw new BadRequestAlertException("CONVENTION_INTROUVABLE", ENTITY_NAME, "Convention introuvable.");
        }

        return structuresListDTO.getAssureurs();
    }

    /**
     * GET /conventions/prestataire/assureurs-all : get all the conventions By
     * Prestataire.
     *
     * @param prestataireId the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of conventions
     *         in body
     */
    @GetMapping("/conventions/prestataire/assureurs-regime-all")
    public List<StructureDTO> getAssureursRegimeByPrestataire(
        @RequestParam(value = "prestataireId") Long structureId,
        @RequestParam(value = "codeRegime") String codeRegime
    ) {
        log.debug("REST request to get All of Assureurs By PrestataireID : {}", structureId);
        restTemplate = new RestTemplate();
        headers = new HttpHeaders();

        // On va dans admin d'abord pour trouver l'id du prestataire

        Long prestataireId;

        PrestataireDTO prestataireDTO = new PrestataireDTO();

        try {
            String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
            log.info("TOKEN TOKEN ------------------------ : {}", bearerToken);

            HttpHeaders headers = new HttpHeaders();
            headers.set("Accept", "application/json");
            headers.add(AUTHORIZATION_HEADER, bearerToken);

            HttpEntity entity = new HttpEntity(headers);

            UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl(
                this.applicationProperties.getRestUrlAdmin() + "/api/prestataires/structure/" + structureId
            );

            HttpEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
                builder.toUriString(),
                HttpMethod.GET,
                entity,
                PrestataireDTO.class
            );
            prestataireDTO = responseEntityPrestataire.getBody();

            prestataireId = prestataireDTO.getId();

            log.debug("NOTRE FAMEUX PRESTATAIRE {}", prestataireDTO);

            log.debug("Et on recupère ce dont on a besoin {}", prestataireId);
        } catch (Exception e) {
            throw new BadRequestAlertException(
                "ERREUR_LISTE_PRESTATAIRE",
                ENTITY_NAME,
                "Une erreur est survenue lors de la récupération de la liste des Prestataires."
            );
        }

        List<ConventionDTO> conventionsDTO = conventionService.findByPrestataire(prestataireId);
        List<StructureDTO> structuresListDTO = new ArrayList<StructureDTO>();

        String idsAssureurs = "";
        for (int i = 0; i < conventionsDTO.size(); i++) {
            if (idsAssureurs.equals("")) {
                idsAssureurs = "" + conventionsDTO.get(i).getStructureAssureurId();
            } else {
                idsAssureurs += "@" + conventionsDTO.get(i).getStructureAssureurId();
            }
        }
        // log.info("idsAssureurs ------------------------ : {}", idsAssureurs);
        if (!idsAssureurs.equals("")) {
            try {
                RestTemplate restTemplate = new RestTemplate();
                HttpHeaders headers = new HttpHeaders();
                String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.add(AUTHORIZATION_HEADER, bearerToken);
                log.info("TOKEN TOKEN ------------------------ : {}", bearerToken);

                String[] tabIds = idsAssureurs.split("@");
                List<Long> assureursId = new ArrayList<Long>();
                for (int i = 0; i < tabIds.length; i++) {
                    if (tabIds[i] != null) {
                        assureursId.add(Long.parseLong(tabIds[i]));
                    }
                }
                log.info("assureursId ------------------------ : {}", assureursId);

                CriteresRechercheAssureurRegimeDto requestEntityidAssureurs = new CriteresRechercheAssureurRegimeDto();
                requestEntityidAssureurs.setAssureurIds(assureursId);
                requestEntityidAssureurs.setCodeRegime(codeRegime);
                HttpEntity<CriteresRechercheAssureurRegimeDto> entityStructureDTO = new HttpEntity<CriteresRechercheAssureurRegimeDto>(
                    requestEntityidAssureurs,
                    headers
                );
                structuresListDTO =
                    restTemplate.postForObject(
                        this.applicationProperties.getRestUrlAdmin() + "/api/structures/assureurs-regime",
                        entityStructureDTO,
                        ArrayList.class
                    );
                log.info("je passe5 ------------------------ : {}");
            } catch (Exception e) {
                log.info("err ------------------------ : {}", e.getMessage());
                throw new BadRequestAlertException(
                    "ERREUR_LISTE_ASSUREURS",
                    ENTITY_NAME,
                    "Une erreur est survenue lors de la récupération de la liste des assureurs."
                );
            }
        } else {
            throw new BadRequestAlertException("CONVENTION_INTROUVABLE", ENTITY_NAME, "Convention introuvable.");
        }

        return structuresListDTO;
    }

    /**
     * GET /conventions/prestataire/regimes : get all the conventions By
     * Prestataire.
     *
     * @param prestataireId the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of conventions
     *         in body
     */
    @GetMapping("/conventions/prestataire/regimes")
    public List<IdLibelleRegimeDto> getRegimesByPrestataire(@RequestParam(value = "prestataireId") Long structureId) {
        log.debug("REST request to get All of Regime By PrestataireID : {}", structureId);
        restTemplate = new RestTemplate();
        headers = new HttpHeaders();
        Long prestataireId;
        // ON VA DANS ADMIN
        PrestataireDTO prestataireDTO = new PrestataireDTO();

        try {
            String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
            log.info("TOKEN TOKEN ------------------------ : {}", bearerToken);

            HttpHeaders headers = new HttpHeaders();
            headers.set("Accept", "application/json");
            headers.add(AUTHORIZATION_HEADER, bearerToken);

            HttpEntity entity = new HttpEntity(headers);

            UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl(
                this.applicationProperties.getRestUrlAdmin() + "/api/prestataires/structure/" + structureId
            );

            HttpEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
                builder.toUriString(),
                HttpMethod.GET,
                entity,
                PrestataireDTO.class
            );
            prestataireDTO = responseEntityPrestataire.getBody();

            prestataireId = prestataireDTO.getId();

            log.debug("NOTRE FAMEUX PRESTATAIRE {}", prestataireDTO);

            log.debug("Et on recupère ce dont on a besoin {}", prestataireId);
        } catch (Exception e) {
            throw new BadRequestAlertException(
                "ERREUR_LISTE_PRESTATAIRE",
                ENTITY_NAME,
                "Une erreur est survenue lors de la récupération de la liste des Prestataires."
            );
        }

        List<ConventionDTO> conventionsDTO = conventionService.findByPrestataire(prestataireId);
        // List<Long> assureurIds = new ArrayList<Long>();
        CriteresRechercheAssureurByPrestataireDto requestEntityStructures = new CriteresRechercheAssureurByPrestataireDto();

        IdLibelleRegimeListDto regimesListDTO = new IdLibelleRegimeListDto();
        String idsAssureurs = "";
        for (int i = 0; i < conventionsDTO.size(); i++) {
            if (idsAssureurs.equals("")) {
                idsAssureurs = "" + conventionsDTO.get(i).getStructureAssureurId();
            } else {
                idsAssureurs += "@" + conventionsDTO.get(i).getStructureAssureurId();
            }
        }
        log.info("idsAssureurs ------------------------ : {}", idsAssureurs);
        if (!idsAssureurs.equals("")) {
            try {
                String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
                log.info("TOKEN TOKEN ------------------------ : {}", bearerToken);

                HttpHeaders headers = new HttpHeaders();
                headers.set("Accept", "application/json");
                headers.add(AUTHORIZATION_HEADER, bearerToken);

                HttpEntity entity = new HttpEntity(headers);

                UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl(
                    this.applicationProperties.getRestUrlAdmin() + "/api/structures/regimeUdam-all/" + idsAssureurs
                );

                HttpEntity<IdLibelleRegimeListDto> responseEntityStructure = restTemplate.exchange(
                    builder.toUriString(),
                    HttpMethod.GET,
                    entity,
                    IdLibelleRegimeListDto.class
                );
                regimesListDTO = responseEntityStructure.getBody();
            } catch (Exception e) {
                throw new BadRequestAlertException(
                    "ERREUR_LISTE_ASSUREURS",
                    ENTITY_NAME,
                    "Une erreur est survenue lors de la récupération de la liste des assureurs."
                );
            }
        } else {
            throw new BadRequestAlertException("CONVENTION_INTROUVABLE", ENTITY_NAME, "Convention introuvable.");
        }
        return regimesListDTO.getRegimes();
    }

    /**
     * GET /conventions/prestataire-assureurs : get all the conventions.
     *
     * @param prestataireId id of prestataire
     * @param pageable      the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of conventions
     *         in body
     */
    @GetMapping("/conventions/prestataire-assureurs")
    public ResponseEntity<List<ConventionPrettyDTO>> getConventionsPrestataireAsureurs(
        @RequestParam(value = "prestataireId") Long structureId,
        Pageable pageable
    ) {
        log.debug("REST request to get a page of Conventions by prestataire {}", structureId);
        restTemplate = new RestTemplate();
        headers = new HttpHeaders();

        Long prestataireId;
        // ON VA DANS ADMIN
        PrestataireDTO prestataireDTO = new PrestataireDTO();

        try {
            String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
            log.info("TOKEN TOKEN ------------------------ : {}", bearerToken);

            HttpHeaders headers = new HttpHeaders();
            headers.set("Accept", "application/json");
            headers.add(AUTHORIZATION_HEADER, bearerToken);

            HttpEntity entity = new HttpEntity(headers);

            UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl(
                this.applicationProperties.getRestUrlAdmin() + "/api/prestataires/structure/" + structureId
            );

            HttpEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
                builder.toUriString(),
                HttpMethod.GET,
                entity,
                PrestataireDTO.class
            );
            prestataireDTO = responseEntityPrestataire.getBody();

            prestataireId = prestataireDTO.getId();

            log.debug("NOTRE FAMEUX PRESTATAIRE {}", prestataireDTO);

            log.debug("Et on recupère ce dont on a besoin {}", prestataireId);
        } catch (Exception e) {
            throw new BadRequestAlertException(
                "ERREUR_LISTE_PRESTATAIRE",
                ENTITY_NAME,
                "Une erreur est survenue lors de la récupération de la liste des Prestataires."
            );
        }

        Page<ConventionDTO> page = conventionService.findConventionsPrestataireAsureurs(prestataireId, pageable);

        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders head = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        head.setContentType(MediaType.APPLICATION_JSON);
        head.add(AUTHORIZATION_HEADER, bearerToken);
        HttpEntity<StructureDTO> requestEntity = new HttpEntity<>(head);

        List<ConventionDTO> listConventionDTO = page.getContent();
        List<ConventionPrettyDTO> listConventionPrettyDTO = new ArrayList<ConventionPrettyDTO>();

        try {
            for (ConventionDTO convention : listConventionDTO) {
                ConventionPrettyDTO conventionPrettyDTO = new ConventionPrettyDTO();
                StructureDTO assureur = new StructureDTO();
                StructureDTO prestataire = new StructureDTO();
                ResponseEntity<StructureDTO> responseEntityAssureur = restTemplate.exchange(
                    this.applicationProperties.getRestUrlAdmin() + "/api/structures/" + convention.getStructureAssureurId(),
                    HttpMethod.GET,
                    requestEntity,
                    StructureDTO.class
                );
                ResponseEntity<StructureDTO> responseEntityPrestataire = restTemplate.exchange(
                    this.applicationProperties.getRestUrlAdmin() + "/api/structures/" + convention.getStructurePrestataireId(),
                    HttpMethod.GET,
                    requestEntity,
                    StructureDTO.class
                );
                assureur = responseEntityAssureur.getBody();
                prestataire = responseEntityPrestataire.getBody();
                conventionPrettyDTO.setId(convention.getId());
                conventionPrettyDTO.setCaution(convention.getCaution());
                conventionPrettyDTO.setDateCreation(convention.getDateInsert());
                conventionPrettyDTO.setDateFinPeriode(convention.getDateFinPeriode());
                conventionPrettyDTO.setDateDebutPeriode(convention.getDateDebutPeriode());
                conventionPrettyDTO.setDenomination(convention.getDenomination());
                conventionPrettyDTO.setEtat(convention.isEtat());
                conventionPrettyDTO.setStructureAssureur(assureur);
                conventionPrettyDTO.setStructurePrestataire(prestataire);
                listConventionPrettyDTO.add(conventionPrettyDTO);
            }
        } catch (Exception e) {
            // TODO: handle exception
        }

        Page<ConventionPrettyDTO> pagePretty = new PageImpl<ConventionPrettyDTO>(
            listConventionPrettyDTO,
            page.getPageable(),
            page.getTotalElements()
        );

        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), pagePretty);
        return ResponseEntity.ok().headers(headers).body(pagePretty.getContent());
    }

    // ---------------------------------- Méthodes pour la facturation de l'UDAM au
    // niveau de SITFAC
    // FIN-----------------------------------------------------------

    /**
     * {@code GET  /findconvtermine} : get all the conventions.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list
     *         of conventions in body.
     */
    @GetMapping("/findconvtermine")
    /*
     * public @ResponseBody List<ConventionDTO> findconvtermine(@RequestParam(value
     * = "structureId") Long structureId) {
     * log.debug("REST request to get conventionId");
     * return conventionService.findconvtermine(structureId);
     *
     * }
     */

    public ResponseEntity<List<ConventionDTO>> findconvtermine(Long structureAssureurId, Pageable pageable) {
        log.debug("REST request to get a page of conventions BystructureAssureurId{}: ", structureAssureurId);
        Page<ConventionDTO> page = conventionService.findconvtermine(structureAssureurId, pageable);
        String idsPrestataires = "";
        for (int i = 0; i < page.getContent().size(); i++) {
            if (idsPrestataires.equals("")) {
                idsPrestataires = "" + page.getContent().get(i).getStructurePrestataireId();
            } else {
                idsPrestataires += "@" + page.getContent().get(i).getStructurePrestataireId();
            }
        }
        if (!idsPrestataires.equals("")) {
            try {
                RestTemplate restTemplate = new RestTemplate();
                HttpHeaders headers = new HttpHeaders();
                String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.add(AUTHORIZATION_HEADER, bearerToken);
                log.info("TOKEN TOKEN ------------------------ : {}", bearerToken);

                String[] tabIds = idsPrestataires.split("@");
                List<Long> prestatairesId = new ArrayList<Long>();
                for (int i = 0; i < tabIds.length; i++) {
                    if (tabIds[i] != null) {
                        prestatairesId.add(Long.parseLong(tabIds[i]));
                    }
                }
                log.info("prestatairesId ------------------------ : {}", prestatairesId);

                CriteresRecherchePrestataireCodeTypePrestataireDto requestEntityIdPrestataires = new CriteresRecherchePrestataireCodeTypePrestataireDto();
                requestEntityIdPrestataires.setPrestataireIds(prestatairesId);
                requestEntityIdPrestataires.setCodeTypePrestataire("ALL");
                HttpEntity<CriteresRecherchePrestataireCodeTypePrestataireDto> entityPrestataireDTO = new HttpEntity<CriteresRecherchePrestataireCodeTypePrestataireDto>(
                    requestEntityIdPrestataires,
                    headers
                );
                log.info("url ------------------------ : {}", this.applicationProperties.getRestUrlAdmin() + "/api/prestataires/ids");
                log.info("URL_ADMIN ------------------------ : {}", URL_ADMIN + "/api/prestataires/ids");
                InfosPrestataireDTO[] tabPrestatairesDTO = restTemplate.postForObject(
                    URL_ADMIN + "api/prestataires/ids",
                    entityPrestataireDTO,
                    InfosPrestataireDTO[].class
                );
                log.info("prestatairesListDTO ------------------------ : {}", "=======" + tabPrestatairesDTO.length);

                for (int i = 0; i < page.getContent().size(); i++) {
                    for (int j = 0; j < tabPrestatairesDTO.length; j++) {
                        Long idPresta1 = page.getContent().get(i).getStructurePrestataireId();
                        Long idPresta2 = tabPrestatairesDTO[j].getId();
                        if (idPresta1.compareTo(idPresta2) == 0) {
                            page.getContent().get(i).setLibellePrestataire(tabPrestatairesDTO[j].getLibelleStructure());
                        }
                    }
                }
            } catch (Exception e) {
                log.info("err ------------------------ : {}", e.getMessage());
                throw new BadRequestAlertException(
                    "ERREUR_LISTE_PRESTATAIRES",
                    ENTITY_NAME,
                    "Une erreur est survenue lors de la récupération de la liste des prestataires."
                );
            }
        }
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * GET /conventions/forfaitaire
     * @param structureId the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of conventions
     *         in body
     */
    @GetMapping("/conventions/forfaitaire")
    public List<ConventionDTO> getConventionByForfait(@RequestParam(value = "structureId") Long structureId) {
        log.debug("REST request to get All of Regime By PrestataireID : {}", structureId);
        return conventionService.findByForfaitaire(structureId);
    }

    /**
     * GET /conventions/acte
     * @param structureId the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of conventions
     *         in body
     */
    @GetMapping("/conventions/acte")
    public List<ConventionDTO> getConventionByActe(@RequestParam(value = "structureId") Long structureId) {
        log.debug("REST request to get All of Regime By PrestataireID : {}", structureId);
        return conventionService.findByActe(structureId);
    }

    @GetMapping("/conventions/idStructure")
    public List<Long> getIdPrestataireByConvention(@RequestParam(value = "structureId") Long structureId) {
        log.debug("REST request to get All of Regime By PrestataireID : {}", structureId);
        return conventionService.findIdPrestataireByConvention(structureId);
    }
    @GetMapping("/conventions/idPrestataire")
    public List<Long> getIdStructureByConvention(@RequestParam(value = "prestataireId") Long prestataireId) {
        log.debug("REST request to get All of Regime By PrestataireID : {}", prestataireId);
        return conventionRepository.findAllIdByAssureur(prestataireId);
    }

    @GetMapping("/conventions/idPointPrestataire")
    public List<Long> getIdStructureByConventionOffline(@RequestParam(value = "idPointPrestataire") Long idPointPrestataire) {
        log.debug("REST request to get All of Regime By PrestataireID : {}", idPointPrestataire);

        HttpEntity<Long> entityPrestataireDTOLong = new HttpEntity<Long>(headers);
        ResponseEntity<Long> responseEntityPrestataireStructure = restTemplate.exchange(
            this.URL_ADMIN + "api/prestataires/structureId?structureId="
                + idPointPrestataire,
            HttpMethod.GET, entityPrestataireDTOLong, Long.class);
        return conventionRepository.findAllIdByAssureur(responseEntityPrestataireStructure.getBody());
    }


}
