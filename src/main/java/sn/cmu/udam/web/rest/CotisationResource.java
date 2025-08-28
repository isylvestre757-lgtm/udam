package sn.cmu.udam.web.rest;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.ArrayList;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.beans.factory.annotation.Autowired;

import javax.validation.constraints.NotNull;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import sn.cmu.udam.repository.CotisationRepository;
import sn.cmu.udam.service.CotisationService;
import sn.cmu.udam.service.AdhesionService;
import sn.cmu.udam.service.BeneficiaireService;
import sn.cmu.udam.service.dto.*;
import sn.cmu.udam.web.rest.errors.BadRequestAlertException;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;
import javax.transaction.Transactional;
import javax.servlet.http.HttpServletRequest;
import org.springframework.http.HttpEntity;
import sn.cmu.udam.config.ApplicationProperties;
import sn.cmu.udam.security.jwt.TokenProvider;
import org.springframework.web.client.RestTemplate;
import java.time.Instant;
import java.time.LocalDate;
import java.time.Period;

import org.springframework.data.domain.PageRequest;
import java.time.ZonedDateTime;
import java.time.ZoneId;
/**
 * REST controller for managing {@link sn.cmu.udam.domain.Cotisation}.
 */
@RestController
@RequestMapping("/api")
public class CotisationResource {

    private final Logger log = LoggerFactory.getLogger(CotisationResource.class);

    private static final String ENTITY_NAME = "udamCotisation";
    private static final String URL_FINANCE = "http://localhost:6061/";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final CotisationService cotisationService;

    private final BeneficiaireService beneficiaireService;

    private final AdhesionService adhesionService;

    private final CotisationRepository cotisationRepository;

    @Autowired
    private HttpServletRequest request;

    @Autowired
    private ApplicationProperties applicationProperties;

    @Autowired
    private TokenProvider tokenProvider;

    public static final String AUTHORIZATION_HEADER = "Authorization";

    public CotisationResource(CotisationService cotisationService, BeneficiaireService beneficiaireService,
            AdhesionService adhesionService, CotisationRepository cotisationRepository) {
        this.cotisationService = cotisationService;
        this.beneficiaireService = beneficiaireService;
        this.adhesionService = adhesionService;
        this.cotisationRepository = cotisationRepository;
    }

    /**
     * {@code POST  /cotisations} : Create a new cotisation.
     *
     * @param cotisationDTO the cotisationDTO to create.
     * @return the {@link List} with status {@code 201 (Created)} and with body the
     *         new cotisationDTO, or with status {@code 400 (Bad Request)} if the
     *         cotisation has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @Transactional
    @PostMapping("/cotisations/{adhesionId}")
    public List<CotisationDTO> createCotisation(
            @PathVariable(value = "adhesionId", required = true) final Long adhesionId,
            @RequestBody CotisationDTO cotisationDTO) throws URISyntaxException {
        Optional<AdhesionDTO> adhesionDTO = adhesionService.findOne(adhesionId);
        log.debug("REST cotisationDTO : {}", cotisationDTO);
        log.debug("REST adhesionDTO : {}", adhesionDTO.get().getStructureId());
        HttpEntity<OperationDTO> entityOperationDTO = null;
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        OperationDTO usrdto = null;

        List<CotisationDTO> listCotisation = new ArrayList<CotisationDTO>();
        if (cotisationDTO.getId() != null) {
            throw new BadRequestAlertException("L'id exist de la cotisation existe dèja ", ENTITY_NAME, "idexists");
        }

        List<BeneficiaireDTO> beneficiaires = beneficiaireService
                .listNbreBenefAdhesion(adhesionDTO.get().getStructureId(), adhesionDTO.get().getId());
        Pageable pageable = PageRequest.of(0, 1);

        for (int i = 0; i < beneficiaires.size(); i++) {
            try {

                // chercher la dernière cotisation du bénéficiaire
                Page<CotisationDTO> lastCotisation = cotisationService.getLastCotisation(
                        cotisationDTO.getStructureId(), adhesionDTO.get().getId(), beneficiaires.get(i).getId(),
                        pageable);

                if (!lastCotisation.getContent().isEmpty()) {
                    for (CotisationDTO dernierCotisation : lastCotisation.getContent()) {
                        // lastDateDemandeSub= demandeSubventionDTO.getDateFin();
                        cotisationDTO.setDateDebut(dernierCotisation.getDateFin().plusDays(1));
                    }
                    //cotisationDTO.setDateDebut(cotisationDTO.getDateDebut());
                }

                //////////////////////////////////////////////////////////////

                LocalDate dateCreation = LocalDate.now();
                cotisationDTO.setMontant(cotisationDTO.getMontant());
                cotisationDTO.setDateInsert(dateCreation);
                cotisationDTO.setUserInsertId(cotisationDTO.getUserInsertId());
                cotisationDTO.setStructureId(cotisationDTO.getStructureId());
                cotisationDTO.setDateCotisation(cotisationDTO.getDateCotisation());
                cotisationDTO.setDateDebut(cotisationDTO.getDateDebut());
                cotisationDTO.setTypeBeneficiaire(cotisationDTO.getTypeBeneficiaire());
                cotisationDTO.setTypeCotisation(cotisationDTO.getTypeCotisation());
                cotisationDTO.setAdhesion(adhesionDTO.get());
                cotisationDTO.setBeneficiaire(beneficiaires.get(i));
                cotisationDTO.setEstPaye(true);
                log.debug("REST cotisationDTO.getTypeCotisation().getNbreJours() - 1 : {}",
                        cotisationDTO.getTypeCotisation().getNbreJours() - 1);
                cotisationDTO.setDateFin(
                        cotisationDTO.getDateDebut().plusDays(cotisationDTO.getTypeCotisation().getNbreJours() - 1));
                cotisationDTO.setNbreJours(cotisationDTO.getTypeCotisation().getNbreJours());
                cotisationDTO.setDelaiObservation(cotisationDTO.getTypeCotisation().getDelaiObservation());
                cotisationDTO.setRenouvellement(true);

                CotisationDTO result = cotisationService.save(cotisationDTO);

                beneficiaires.get(i).setDateDebutc(cotisationDTO.getDateDebut());
                beneficiaires.get(i).setDateFinc(cotisationDTO.getDateFin());
                beneficiaireService.save(beneficiaires.get(i));

                cotisationDTO.getOperation().setMontant(cotisationDTO.getMontant());
                if (cotisationDTO.getOperation().getMontant() != null
                        && cotisationDTO.getOperation().getMontant() > 0) {
                    cotisationDTO.getOperation().setSourceOperationId(result.getId());

                    try {
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add(AUTHORIZATION_HEADER, bearerToken);
                        entityOperationDTO = new HttpEntity<OperationDTO>(cotisationDTO.getOperation(), headers);
                        log.debug("REST entityOperationDTO : {}", entityOperationDTO);
                        usrdto = restTemplate.postForObject(
                                this.applicationProperties.getRestUrlFinance() + "/api/operations",
                                entityOperationDTO,
                                OperationDTO.class);

                        if (usrdto.getId() != null) {
                            // En cas de succés au niveau de finance, mettre le champ operationFinance à
                            // true
                            // temoin = true;
                            result.setEcritureComptable(true);
                        }
                    } catch (Exception e) {
                        // En cas d'erreur au niveau de finance, mettre le champ operationFinance à
                        // false
                        // temoin = false;
                        log.debug("REST e.getMessage Finance() : {}", e.getMessage());
                        result.setEcritureComptable(false);
                    }
                    cotisationService.save(result);

                }

                log.debug("REST request to save cotisationDTO.getOperation() : {}",
                        cotisationDTO.getOperation());
                result.setOperation(usrdto);
                listCotisation.add(result);

            } catch (Exception e) {
                log.debug("REST e.getMessage() : {}", e.getMessage());
                throw new BadRequestAlertException(e.getMessage(), ENTITY_NAME,
                        "Echec cotisation vérifier les données saisies");
            }
        }

        adhesionDTO.get().setDateDebutc(listCotisation.get(0).getDateDebut());
        adhesionDTO.get().setDateFinc(listCotisation.get(0).getDateFin());


        adhesionService.save(adhesionDTO.get());

        return listCotisation;

    }

    ///////////////////////// gestion cotisationbenef/////////////////////

    /**
     * {@code POST  /cotisations} : Create a new cotisation.
     *
     * @param cotisationDTO the cotisationDTO to create.
     * @return the {@link List} with status {@code 201 (Created)} and with body the
     *         new cotisationDTO, or with status {@code 400 (Bad Request)} if the
     *         cotisation has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @Transactional
    @PostMapping("/cotisations/benef/{beneficiaireId}")
    public CotisationDTO createCotisationBenef(
            @PathVariable(value = "beneficiaireId", required = true) final Long beneficiaireId,
            @RequestBody CotisationDTO cotisationDTO) throws URISyntaxException {
        Optional<BeneficiaireDTO> beneficiaireDTO = beneficiaireService.findOne(beneficiaireId);
        log.debug("REST cotisationDTO : {}", cotisationDTO);
        log.debug("REST beneficiaireDTO : {}", beneficiaireDTO);
        HttpEntity<OperationDTO> entityOperationDTO = null;
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        OperationDTO usrdto = null;
        CotisationDTO cotisationBenef = new CotisationDTO();
        if (cotisationDTO.getId() != null) {
            throw new BadRequestAlertException("L'id de la cotisation existe dèja ", ENTITY_NAME, "idexists");
        }

        try {

            // chercher la dernière cotisation du bénéficiaire
            /*
             * Page<CotisationDTO> lastCotisation = cotisationService.getLastCotisation(
             * cotisationDTO.getStructureId(), beneficiaireDTO.get().getAdhesion().getId(),
             * beneficiaireId,
             * pageable);
             * log.debug("REST lastCotisation : {}", lastCotisation.getContent().size());
             *
             * if (lastCotisation.getContent().size() <= 0) {
             * cotisationDTO.setDateDebut(cotisationDTO.getDateDebut());
             * } else {
             * for (CotisationDTO dernierCotisation : lastCotisation.getContent()) {
             * // lastDateDemandeSub= demandeSubventionDTO.getDateFin();
             * cotisationDTO.setDateDebut(dernierCotisation.getDateFin().plusDays(1));
             * }
             * }
             */

            //////////////////////////////////////////////////////////////

            LocalDate dateCreation = LocalDate.now();

            cotisationDTO.setMontant(cotisationDTO.getMontant());
            cotisationDTO.setDateInsert(dateCreation);
            cotisationDTO.setUserInsertId(cotisationDTO.getUserInsertId());
            cotisationDTO.setStructureId(cotisationDTO.getStructureId());
            cotisationDTO.setDateCotisation(cotisationDTO.getDateCotisation());
            cotisationDTO.setDateDebut(cotisationDTO.getDateDebut());
            cotisationDTO.setTypeBeneficiaire(cotisationDTO.getTypeBeneficiaire());
            cotisationDTO.setTypeCotisation(cotisationDTO.getTypeCotisation());
            cotisationDTO.setAdhesion(beneficiaireDTO.get().getAdhesion());
            cotisationDTO.setBeneficiaire(beneficiaireDTO.get());
            cotisationDTO.setEstPaye(true);
            log.debug("REST cotisationDTO11: {}", cotisationDTO);
            log.debug("REST cotisationDTO.getTypeCotisation().getNbreJours() - 1 : {}",
                    cotisationDTO.getTypeCotisation().getNbreJours() - 1);
            cotisationDTO.setDateFin(
                    cotisationDTO.getDateDebut().plusDays(cotisationDTO.getTypeCotisation().getNbreJours() - 1));
            cotisationDTO.setNbreJours(cotisationDTO.getTypeCotisation().getNbreJours());
            cotisationDTO.setDelaiObservation(cotisationDTO.getTypeCotisation().getDelaiObservation());
            cotisationDTO.setRenouvellement(true);

            CotisationDTO result = cotisationService.save(cotisationDTO);
            log.debug("REST beneficiaireDTO.get().getAligner(): {}", beneficiaireDTO.get().getAligner());
            if (beneficiaireDTO.get().getAligner() == null) {
                log.debug("REST dans if null:");
                beneficiaireDTO.get().setDateDebutc(cotisationDTO.getDateDebut());
                beneficiaireDTO.get().setDateFinc(cotisationDTO.getDateFin());
                beneficiaireService.save(beneficiaireDTO.get());

            } else {
                log.debug("dans le else :{}", beneficiaireDTO.get().getAligner());

                Optional<BeneficiaireDTO> adherentDTO = beneficiaireService
                        .getAdherentByBenef(beneficiaireDTO.get().getStructureId(),
                                beneficiaireDTO.get().getTitulaire().getId());
                beneficiaireDTO.get().setDateDebutc(adherentDTO.get().getDateDebutc());
                beneficiaireDTO.get().setDateFinc(adherentDTO.get().getDateFinc());
                beneficiaireService.save(beneficiaireDTO.get());

            }

            cotisationDTO.getOperation().setMontant(cotisationDTO.getMontant());
            if (cotisationDTO.getOperation().getMontant() != null
                    && cotisationDTO.getOperation().getMontant() > 0) {
                cotisationDTO.getOperation().setSourceOperationId(result.getId());

                try {
                    headers.setContentType(MediaType.APPLICATION_JSON);
                    headers.add(AUTHORIZATION_HEADER, bearerToken);
                    entityOperationDTO = new HttpEntity<OperationDTO>(cotisationDTO.getOperation(), headers);
                    log.debug("REST entityOperationDTO : {}", entityOperationDTO);
                    usrdto = restTemplate.postForObject(
                            this.applicationProperties.getRestUrlFinance() + "/api/operations",
                            entityOperationDTO,
                            OperationDTO.class);

                    if (usrdto.getId() != null) {
                        // En cas de succés au niveau de finance, mettre le champ operationFinance à
                        // true
                        // temoin = true;
                        result.setEcritureComptable(true);
                    }
                } catch (Exception e) {
                    // En cas d'erreur au niveau de finance, mettre le champ operationFinance à
                    // false
                    // temoin = false;
                    log.debug("REST e.getMessage() : {}", e.getMessage());
                    result.setEcritureComptable(false);
                }
                cotisationService.save(result);

            }

            log.debug("REST request to save cotisationDTO.getOperation() : {}",
                    cotisationDTO.getOperation());

            // listCotisation.add(result);

        } catch (Exception e) {
            log.debug("REST e.getMessage() : {}", e.getMessage());
            throw new BadRequestAlertException(e.getMessage(), ENTITY_NAME,
                    "Echec cotisation vérifier les données saisies");
        }
        return cotisationBenef;

    }


@Transactional
@PostMapping("/cotisations/beneficiaires/{beneficiaireId}")
public CotisationDTO createCotisationBeneff(
    @PathVariable(value = "beneficiaireId", required = true) final Long beneficiaireId,
    @RequestBody CotisationDTO cotisationDTO) throws URISyntaxException {
    Optional<BeneficiaireDTO> beneficiaireDTO = beneficiaireService.findOne(beneficiaireId);
    log.debug("REST cotisationDTO : {}", cotisationDTO);
    log.debug("REST beneficiaireDTO : {}", beneficiaireDTO);
    HttpEntity<OperationDTO> entityOperationDTO = null;
    String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
    RestTemplate restTemplate = new RestTemplate();
    HttpHeaders headers = new HttpHeaders();
    OperationDTO usrdto = null;

    if (cotisationDTO.getId() != null) {
        throw new BadRequestAlertException("L'id de la cotisation existe déjà ", ENTITY_NAME, "idexists");
    }

    try {
        LocalDate dateCreation = LocalDate.now();

        cotisationDTO.setDateInsert(dateCreation);
        cotisationDTO.setUserInsertId(cotisationDTO.getUserInsertId());
        cotisationDTO.setAdhesion(beneficiaireDTO.get().getAdhesion());
        cotisationDTO.setBeneficiaire(beneficiaireDTO.get());
        cotisationDTO.setEstPaye(true);
        cotisationDTO.setDateFin(cotisationDTO.getDateDebut().plusDays(cotisationDTO.getTypeCotisation().getNbreJours() - 1));
        cotisationDTO.setNbreJours(cotisationDTO.getTypeCotisation().getNbreJours());
        cotisationDTO.setDelaiObservation(cotisationDTO.getTypeCotisation().getDelaiObservation());
        cotisationDTO.setRenouvellement(true);

        CotisationDTO result = cotisationService.save(cotisationDTO);
        log.debug("REST beneficiaireDTO.get().getAligner(): {}", beneficiaireDTO.get().getAligner());

        if (beneficiaireDTO.get().getAligner() == null) {
            beneficiaireDTO.get().setDateDebutc(cotisationDTO.getDateDebut());
            beneficiaireDTO.get().setDateFinc(cotisationDTO.getDateFin());
        } else {
            Optional<BeneficiaireDTO> adherentDTO = beneficiaireService.getAdherentByBenef(beneficiaireDTO.get().getStructureId(), beneficiaireDTO.get().getTitulaire().getId());
            beneficiaireDTO.get().setDateDebutc(adherentDTO.get().getDateDebutc());
            beneficiaireDTO.get().setDateFinc(adherentDTO.get().getDateFinc());
        }
        beneficiaireService.save(beneficiaireDTO.get());

        if (cotisationDTO.getOperation() != null && cotisationDTO.getOperation().getMontant() != null && cotisationDTO.getOperation().getMontant() > 0) {
            cotisationDTO.getOperation().setSourceOperationId(result.getId());
            try {
                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.add(AUTHORIZATION_HEADER, bearerToken);
                entityOperationDTO = new HttpEntity<>(cotisationDTO.getOperation(), headers);
                log.debug("REST entityOperationDTO : {}", entityOperationDTO);
                usrdto = restTemplate.postForObject(
                    this.applicationProperties.getRestUrlFinance() + "/api/operations",
                    entityOperationDTO,
                    OperationDTO.class);

                if (usrdto != null && usrdto.getId() != null) {
                    result.setEcritureComptable(true);
                }
            } catch (Exception e) {
                log.debug("REST e.getMessage() : {}", e.getMessage());
                result.setEcritureComptable(false);
            }
            cotisationService.save(result);
        }

        log.debug("REST request to save cotisationDTO.getOperation() : {}", cotisationDTO.getOperation());
        return result;

    } catch (Exception e) {
        log.debug("REST e.getMessage() : {}", e.getMessage());
        throw new BadRequestAlertException(e.getMessage(), ENTITY_NAME, "Echec cotisation vérifier les données saisies");
    }
}


// Reorganisation de l'API pour le renouvellement de la cotisation

    @Transactional
    @PostMapping("/cotisations/beneficiairesunu/{beneficiaireId}")
    public CotisationDTO createCotisationBenefff(
            @PathVariable(value = "beneficiaireId", required = true) final Long beneficiaireId,
            @RequestBody CotisationDTO cotisationDTO) throws URISyntaxException {

        Optional<BeneficiaireDTO> beneficiaireDTO = beneficiaireService.findOne(beneficiaireId);
        log.debug("REST cotisationDTO : {}", cotisationDTO);
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        OperationDTO usrdto = null;

        // Initialisation des DTO
        NatureOperationDTO natureOperationDTO = new NatureOperationDTO();
        natureOperationDTO.setCode("NP004");
        natureOperationDTO.setSens("ENTREE");
        natureOperationDTO.setLibelle("Renouvellement");

        OperationDTO operationDTO = new OperationDTO();
        operationDTO.setMontant(cotisationDTO.getMontant());
        operationDTO.setStructureId(cotisationDTO.getStructureId());
        operationDTO.setNatureOperation(natureOperationDTO);
        operationDTO.setMoyenPaiementId(633L);
        cotisationDTO.setOperation(operationDTO);

        if (cotisationDTO.getId() != null) {
            throw new BadRequestAlertException("L'id de la cotisation existe déjà", ENTITY_NAME, "idexists");
        }

        if (beneficiaireDTO.get().getDateFinc() == null) {
            throw new BadRequestAlertException("Impossible de Renouvellement ,Ce bénéficiaire n'a jamais cotisé", ENTITY_NAME, "Impossible de Renouvellement,Ce bénéficiaire n'a jamais cotisé");
        }


        try {
            LocalDate dateCreation = LocalDate.now();
            ZonedDateTime zonedDateTime = dateCreation.atStartOfDay(ZoneId.systemDefault());

            cotisationDTO.setDateInsert(dateCreation);
            cotisationDTO.setDateDebut(dateCreation);
            cotisationDTO.setUserInsertId(cotisationDTO.getUserInsertId());
            cotisationDTO.setAdhesion(beneficiaireDTO.get().getAdhesion());
            cotisationDTO.setBeneficiaire(beneficiaireDTO.get());
            cotisationDTO.setEstPaye(true);
            cotisationDTO.setNbreJours(364);
            cotisationDTO.setDelaiObservation(0);
            cotisationDTO.setRenouvellement(true);
            cotisationDTO.setEcritureComptable(true);
            cotisationDTO.setDateCotisation(dateCreation);
            beneficiaireDTO.get().setDateDebutc(dateCreation);

            if (dateCreation.isBefore(beneficiaireDTO.get().getDateFinc())) {
                cotisationDTO.setDateFin(beneficiaireDTO.get().getDateFinc().plusDays(364));
                beneficiaireDTO.get().setDateFinc(beneficiaireDTO.get().getDateFinc().plusDays(364));
            } else {
                beneficiaireDTO.get().setDateFinc(dateCreation.plusDays(364));
                cotisationDTO.setDateFin(dateCreation.plusDays(364));
            }

            CotisationDTO result = cotisationService.save(cotisationDTO);
            beneficiaireService.save(beneficiaireDTO.get());

            if (cotisationDTO.getOperation() != null && cotisationDTO.getOperation().getMontant() != null
                    && cotisationDTO.getOperation().getMontant() > 0) {
                cotisationDTO.getOperation().setSourceOperationId(result.getId());

                // Appel à l'API /api/operationsSunu
                try {
                    headers.setContentType(MediaType.APPLICATION_JSON);
                    headers.add(AUTHORIZATION_HEADER, bearerToken);
                    cotisationDTO.getOperation().setTypeMoyenPaiementSelected("BANQUE");
                    cotisationDTO.getOperation().setDateOperation(zonedDateTime);
                    cotisationDTO.getOperation().setObservation("Renouvellement SUNUCMU");

                    HttpEntity<OperationDTO> entityOperationDTO = new HttpEntity<>(cotisationDTO.getOperation(), headers);
                    log.debug("REST entityOperationDTO : {}", entityOperationDTO);

                    usrdto = restTemplate.postForObject(
                            this.applicationProperties.getRestUrlFinance() + "/api/operationsSunu",
                            entityOperationDTO,
                            OperationDTO.class);

                    if (usrdto == null || usrdto.getId() == null) {
                        throw new Exception("Echec de la création de l'opération SUNU");
                    }

                    result.setEcritureComptable(true);

                } catch (Exception e) {
                    log.error("Erreur lors de l'appel à /api/operationsSunu : {}", e.getMessage());
                    throw new BadRequestAlertException("Echec de l'enregistrement dans /api/operationsSunu", ENTITY_NAME, "apierror");
                }

                cotisationService.save(result);
            }

            log.debug("REST request to save cotisationDTO.getOperation() : {}", cotisationDTO.getOperation());
            return result;

        } catch (Exception e) {
            log.error("Erreur lors de la création de la cotisation : {}", e.getMessage());
            throw new BadRequestAlertException(e.getMessage(), ENTITY_NAME, "operationerror");
        }
    }


    @Transactional
    @PostMapping("/cotisations/beneficiairesunucsu/{beneficiaireId}")
    public CotisationDTO createCotisationBenefSeul(
        @PathVariable(value = "beneficiaireId", required = true) final Long beneficiaireId,
        @RequestBody CotisationDTO cotisationDTO) throws URISyntaxException {

        Optional<BeneficiaireDTO> beneficiaireDTO = beneficiaireService.findOne(beneficiaireId);
        Optional<AdhesionDTO> adhesionDTO = adhesionService.findOne(beneficiaireDTO.get().getAdhesion().getId());
        log.debug("REST cotisationDTO : {}", cotisationDTO);
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        OperationDTO usrdto = null;

        // Initialisation des DTO
        NatureOperationDTO natureOperationDTO = new NatureOperationDTO();
        natureOperationDTO.setCode("NP004");
        natureOperationDTO.setSens("ENTREE");
        natureOperationDTO.setLibelle("Cotisation Sunu CMU");

        OperationDTO operationDTO = new OperationDTO();
        operationDTO.setMontant(cotisationDTO.getMontant());
        operationDTO.setStructureId(cotisationDTO.getStructureId());
        operationDTO.setNatureOperation(natureOperationDTO);
        cotisationDTO.setOperation(operationDTO);

        if (cotisationDTO.getId() != null) {
            throw new BadRequestAlertException("L'id de la cotisation existe déjà", ENTITY_NAME, "idexists");
        }

        try {
            LocalDate dateCreation = LocalDate.now();
            ZonedDateTime zonedDateTime = dateCreation.atStartOfDay(ZoneId.systemDefault());

            cotisationDTO.setDateInsert(dateCreation);
            cotisationDTO.setDateDebut(dateCreation);
            cotisationDTO.setUserInsertId(cotisationDTO.getUserInsertId());
            cotisationDTO.setAdhesion(beneficiaireDTO.get().getAdhesion());
            cotisationDTO.setBeneficiaire(beneficiaireDTO.get());
            cotisationDTO.setEstPaye(true);
            cotisationDTO.setNbreJours(364);
            cotisationDTO.setDelaiObservation(0);
            cotisationDTO.setRenouvellement(true);
            cotisationDTO.setEcritureComptable(true);
            cotisationDTO.setDateCotisation(dateCreation);
            beneficiaireDTO.get().setDateDebutc(dateCreation);

            cotisationDTO.setDateFin(cotisationDTO.getDateDebut().plusDays(364));
            beneficiaireDTO.get().setDateDebutc(dateCreation);

            beneficiaireDTO.get().setDateFinc(cotisationDTO.getDateFin());


            CotisationDTO result = cotisationService.save(cotisationDTO);
            beneficiaireService.save(beneficiaireDTO.get());

            if (cotisationDTO.getOperation() != null && cotisationDTO.getOperation().getMontant() != null
                && cotisationDTO.getOperation().getMontant() > 0) {
                cotisationDTO.getOperation().setSourceOperationId(result.getId());

                // Appel à l'API /api/operationsSunu
                try {
                    headers.setContentType(MediaType.APPLICATION_JSON);
                    headers.add(AUTHORIZATION_HEADER, bearerToken);
                    cotisationDTO.getOperation().setTypeMoyenPaiementSelected("BANQUE");
                    cotisationDTO.getOperation().setDateOperation(zonedDateTime);
                    cotisationDTO.getOperation().setObservation("Cotisation SUNUCMU");

                    HttpEntity<OperationDTO> entityOperationDTO = new HttpEntity<>(cotisationDTO.getOperation(), headers);
                    log.debug("REST entityOperationDTO : {}", entityOperationDTO);

                    usrdto = restTemplate.postForObject(
                        this.applicationProperties.getRestUrlFinance() + "/api/operationsSunu",
                        entityOperationDTO,
                        OperationDTO.class);

                    if (usrdto == null || usrdto.getId() == null) {
                        throw new Exception("Echec de la création de l'opération SUNU");
                    }

                    result.setEcritureComptable(true);

                } catch (Exception e) {
                    log.error("Erreur lors de l'appel à /api/operationsSunu : {}", e.getMessage());
                    throw new BadRequestAlertException("Echec de l'enregistrement dans /api/operationsSunu", ENTITY_NAME, "apierror");
                }

                cotisationService.save(result);
            }

            log.debug("REST request to save cotisationDTO.getOperation() : {}", cotisationDTO.getOperation());
            adhesionDTO.get().setDateDebutc(cotisationDTO.getDateDebut());
            adhesionDTO.get().setDateFinc(cotisationDTO.getDateFin());
            adhesionService.save(adhesionDTO.get());
            return result;

        } catch (Exception e) {
            log.error("Erreur lors de la création de la cotisation : {}", e.getMessage());
            throw new BadRequestAlertException(e.getMessage(), ENTITY_NAME, "operationerror");
        }
    }




    // Cotisation d'une adhesion avec tous ces beneficiaires

    /**
     * {@code POST  /cotisations/sunu/{adhesionId}} : Create a new cotisation.
     *
     * @param cotisationDTO the cotisationDTO to create.
     * @return the {@link List} with status {@code 201 (Created)} and with body the
     *         new cotisationDTO, or with status {@code 400 (Bad Request)} if the
     *         cotisation has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @Transactional
    @PostMapping("/cotisations/sunu/{adhesionId}")
    public List<CotisationResponseDTO> createCotisationSunu(
        @PathVariable(value = "adhesionId", required = true) final Long adhesionId,
        @RequestBody CotisationDTO cotisationDTO) throws URISyntaxException {
        Optional<AdhesionDTO> adhesionDTO = adhesionService.findOne(adhesionId);
        log.debug("REST adhesionDTO : {}", adhesionDTO.get().getStructureId());
        HttpEntity<OperationDTO> entityOperationDTO = null;
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        OperationDTO usrdto = null;

        List<CotisationResponseDTO> listCotisationResponse = new ArrayList<>();
        if (cotisationDTO.getId() != null) {
            throw new BadRequestAlertException("L'id exist de la cotisation existe déjà", ENTITY_NAME, "idexists");
        }

        List<BeneficiaireDTO> beneficiaires = beneficiaireService
            .listNbreBenefAdhesion(adhesionDTO.get().getStructureId(), adhesionDTO.get().getId());
        Pageable pageable = PageRequest.of(0, 1);

        for (int i = 0; i < beneficiaires.size(); i++) {
            try {
                Page<CotisationDTO> lastCotisation = cotisationService.getLastCotisation(
                    cotisationDTO.getStructureId(), adhesionDTO.get().getId(), beneficiaires.get(i).getId(),
                    pageable);

                if (!lastCotisation.getContent().isEmpty()) {
                    for (CotisationDTO dernierCotisation : lastCotisation.getContent()) {
                        cotisationDTO.setDateDebut(dernierCotisation.getDateFin().plusDays(1));
                    }
                }

                LocalDate dateCreation = LocalDate.now();
                ZonedDateTime zonedDateTime = dateCreation.atStartOfDay(ZoneId.systemDefault());

                NatureOperationDTO natureOperationDTO = new NatureOperationDTO();
                natureOperationDTO.setCode("NP004");
                natureOperationDTO.setSens("ENTREE");
                natureOperationDTO.setLibelle("Cotisation bénéficiaire");

                OperationDTO operationDTO = new OperationDTO();
                operationDTO.setMontant(cotisationDTO.getMontant());
                operationDTO.setStructureId(adhesionDTO.get().getStructureId());
                operationDTO.setNatureOperation(natureOperationDTO);
                cotisationDTO.setOperation(operationDTO);

                cotisationDTO.getOperation().setTypeMoyenPaiementSelected("BANQUE");
                cotisationDTO.getOperation().setDateOperation(zonedDateTime);
                cotisationDTO.getOperation().setObservation("Cotisation Bénéficiaire SUNUCMU");
                cotisationDTO.setMontant(cotisationDTO.getMontant());
                cotisationDTO.setDateInsert(dateCreation);
                cotisationDTO.setStructureId(adhesionDTO.get().getStructureId());
                cotisationDTO.setDateCotisation(cotisationDTO.getDateCotisation());
                cotisationDTO.setDateDebut(dateCreation);
                cotisationDTO.setTypeBeneficiaire(adhesionDTO.get().getTypeBeneficiaire());
                cotisationDTO.setAdhesion(adhesionDTO.get());
                cotisationDTO.setBeneficiaire(beneficiaires.get(i));
                cotisationDTO.setEstPaye(true);
                cotisationDTO.setDateFin(cotisationDTO.getDateDebut().plusDays(364));
                cotisationDTO.setNbreJours(364);
                cotisationDTO.setDelaiObservation(30);
                cotisationDTO.setRenouvellement(false);

                CotisationDTO result = cotisationService.save(cotisationDTO);

                beneficiaires.get(i).setDateDebutc(cotisationDTO.getDateDebut());
                beneficiaires.get(i).setDateFinc(cotisationDTO.getDateFin());
                beneficiaireService.save(beneficiaires.get(i));

                cotisationDTO.getOperation().setMontant(cotisationDTO.getMontant());
                if (cotisationDTO.getOperation().getMontant() != null
                    && cotisationDTO.getOperation().getMontant() > 0) {
                    cotisationDTO.getOperation().setSourceOperationId(result.getId());

                    try {
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add(AUTHORIZATION_HEADER, bearerToken);
                        entityOperationDTO = new HttpEntity<>(cotisationDTO.getOperation(), headers);
                        usrdto = restTemplate.postForObject(
                            this.applicationProperties.getRestUrlFinance() + "/api/operationsSunu",
                            entityOperationDTO,
                            OperationDTO.class
                        );

                        if (usrdto != null && usrdto.getId() != null) {
                            result.setEcritureComptable(true);
                            result.setOperation(usrdto);
                            cotisationService.save(result);
                        } else {
                            throw new BadRequestAlertException(
                                "Échec lors de l'enregistrement de l'opération financière.",
                                ENTITY_NAME,
                                "operationfinancefailed"
                            );
                        }
                    } catch (Exception e) {
                        log.debug("REST e.getMessage Finance() : {}", e.getMessage());
                        throw new BadRequestAlertException(
                            "Erreur au niveau du service Finance : " + e.getMessage(),
                            ENTITY_NAME,
                            "financeerror"
                        );
                    }
                }

                CotisationResponseDTO responseDTO = new CotisationResponseDTO();
                responseDTO.setAdhesionId(adhesionDTO.get().getId());
                responseDTO.setAdhesionDateDebut(adhesionDTO.get().getDateDebutc());
                responseDTO.setAdhesionDateFin(adhesionDTO.get().getDateFinc());
                responseDTO.setBeneficiaireCode(beneficiaires.get(i).getCode());
                responseDTO.setBeneficiaireId(beneficiaires.get(i).getId());
                responseDTO.setBeneficiaireDateDebutC(beneficiaires.get(i).getDateDebutc());
                responseDTO.setBeneficiaireDateFinC(beneficiaires.get(i).getDateFinc());
                responseDTO.setMontant(cotisationDTO.getMontant());
                responseDTO.setEcritureComptable(result.getEcritureComptable());

                listCotisationResponse.add(responseDTO);

            } catch (Exception e) {
                log.debug("REST e.getMessage() : {}", e.getMessage());
                throw new BadRequestAlertException(e.getMessage(), ENTITY_NAME,
                    "Echec cotisation vérifier les données saisies");
            }
        }
        adhesionDTO.get().setEcritureComptable(true);
        adhesionDTO.get().setEstPaye(true);
        adhesionDTO.get().setDateDebutc(beneficiaires.get(1).getDateDebutc());
        adhesionDTO.get().setDateFinc(beneficiaires.get(1).getDateFinc());
        adhesionService.save(adhesionDTO.get());

        return listCotisationResponse;
    }






/*
    @Transactional
    @PostMapping("/cotisations/sunu/{adhesionId}")
    public List<CotisationDTO> createCotisationSunu(
        @PathVariable(value = "adhesionId", required = true) final Long adhesionId,
        @RequestBody CotisationDTO cotisationDTO) throws URISyntaxException {
        Optional<AdhesionDTO> adhesionDTO = adhesionService.findOne(adhesionId);
        log.debug("REST adhesionDTO : {}", adhesionDTO.get().getStructureId());
        HttpEntity<OperationDTO> entityOperationDTO = null;
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        OperationDTO usrdto = null;



        List<CotisationDTO> listCotisation = new ArrayList<CotisationDTO>();
        if (cotisationDTO.getId() != null) {
            throw new BadRequestAlertException("L'id exist de la cotisation existe dèja ", ENTITY_NAME, "idexists");
        }

        List<BeneficiaireDTO> beneficiaires = beneficiaireService
            .listNbreBenefAdhesion(adhesionDTO.get().getStructureId(), adhesionDTO.get().getId());
        Pageable pageable = PageRequest.of(0, 1);

        for (int i = 0; i < beneficiaires.size(); i++) {
            try {

                // chercher la dernière cotisation du bénéficiaire
                Page<CotisationDTO> lastCotisation = cotisationService.getLastCotisation(
                    cotisationDTO.getStructureId(), adhesionDTO.get().getId(), beneficiaires.get(i).getId(),
                    pageable);

                if (!lastCotisation.getContent().isEmpty()) {
                    for (CotisationDTO dernierCotisation : lastCotisation.getContent()) {
                        // lastDateDemandeSub= demandeSubventionDTO.getDateFin();
                        cotisationDTO.setDateDebut(dernierCotisation.getDateFin().plusDays(1));
                    }
                    //cotisationDTO.setDateDebut(cotisationDTO.getDateDebut());
                }

                //////////////////////////////////////////////////////////////

                LocalDate dateCreation = LocalDate.now();
                ZonedDateTime zonedDateTime = dateCreation.atStartOfDay(ZoneId.systemDefault());


                NatureOperationDTO natureOperationDTO = new NatureOperationDTO();
                natureOperationDTO.setCode("NP004");
                natureOperationDTO.setSens("ENTREE");
                natureOperationDTO.setLibelle("Cotisation bénéficiaire");

                // Initialisation Operation

                OperationDTO operationDTO = new OperationDTO();
                operationDTO.setMontant(cotisationDTO.getMontant());
                operationDTO.setStructureId(adhesionDTO.get().getStructureId());
                operationDTO.setNatureOperation(natureOperationDTO);
                operationDTO.setMoyenPaiementId(633L);
                cotisationDTO.setOperation(operationDTO);

                cotisationDTO.getOperation().setTypeMoyenPaiementSelected("BANQUE");
                cotisationDTO.getOperation().setDateOperation(zonedDateTime);
                cotisationDTO.getOperation().setObservation("Cotisation Bénéficiaire SUNUCMU");
                cotisationDTO.setMontant(cotisationDTO.getMontant());
                cotisationDTO.setDateInsert(dateCreation);
                cotisationDTO.setStructureId(adhesionDTO.get().getStructureId());
                cotisationDTO.setDateCotisation(cotisationDTO.getDateCotisation());
                cotisationDTO.setDateDebut(dateCreation);
                cotisationDTO.setTypeBeneficiaire(adhesionDTO.get().getTypeBeneficiaire());
               // cotisationDTO.setTypeCotisation(cotisationDTO.getTypeCotisation());
                cotisationDTO.setAdhesion(adhesionDTO.get());
                cotisationDTO.setBeneficiaire(beneficiaires.get(i));
                cotisationDTO.setEstPaye(true);
                cotisationDTO.setDateFin(
                    cotisationDTO.getDateDebut().plusDays(364));
                cotisationDTO.setNbreJours(364);
                cotisationDTO.setDelaiObservation(30);
                cotisationDTO.setRenouvellement(false);

                CotisationDTO result = cotisationService.save(cotisationDTO);

                beneficiaires.get(i).setDateDebutc(cotisationDTO.getDateDebut());
                beneficiaires.get(i).setDateFinc(cotisationDTO.getDateFin());
                beneficiaireService.save(beneficiaires.get(i));

                cotisationDTO.getOperation().setMontant(cotisationDTO.getMontant());
                if (cotisationDTO.getOperation().getMontant() != null
                    && cotisationDTO.getOperation().getMontant() > 0) {
                    cotisationDTO.getOperation().setSourceOperationId(result.getId());

                    try {
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add(AUTHORIZATION_HEADER, bearerToken);
                        entityOperationDTO = new HttpEntity<>(cotisationDTO.getOperation(), headers);
                        usrdto = restTemplate.postForObject(
                            this.applicationProperties.getRestUrlFinance() + "/api/operationsSunu",
                            entityOperationDTO,
                            OperationDTO.class
                        );

                        if (usrdto != null && usrdto.getId() != null) {
                            // En cas de succès au niveau de finance
                            result.setEcritureComptable(true);
                            result.setOperation(usrdto);
                            cotisationService.save(result);
                            listCotisation.add(result);
                        } else {
                            throw new BadRequestAlertException(
                                "Échec lors de l'enregistrement de l'opération financière.",
                                ENTITY_NAME,
                                "operationfinancefailed"
                            );
                        }
                    } catch (Exception e) {
                        log.debug("REST e.getMessage Finance() : {}", e.getMessage());
                        throw new BadRequestAlertException(
                            "Erreur au niveau du service Finance : " + e.getMessage(),
                            ENTITY_NAME,
                            "financeerror"
                        );
                    }

                    //   cotisationService.save(result);

                }


                result.setOperation(usrdto);
                listCotisation.add(result);

            } catch (Exception e) {
                log.debug("REST e.getMessage() : {}", e.getMessage());
                throw new BadRequestAlertException(e.getMessage(), ENTITY_NAME,
                    "Echec cotisation vérifier les données saisies");
            }
        }

        adhesionDTO.get().setDateDebutc(listCotisation.get(0).getDateDebut());
        adhesionDTO.get().setDateFinc(listCotisation.get(0).getDateFin());


        adhesionService.save(adhesionDTO.get());

        return listCotisation;

    }

*/





///////////////// fin cotisation benef///////////////////////

    /**
     * {@code PUT  /cotisations/:id} : Updates an existing cotisation.
     *
     * @param id            the id of the cotisationDTO to save.
     * @param cotisationDTO the cotisationDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body
     *         the updated cotisationDTO,
     *         or with status {@code 400 (Bad Request)} if the cotisationDTO is not
     *         valid,
     *         or with status {@code 500 (Internal Server Error)} if the
     *         cotisationDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/cotisations/{id}")
    public ResponseEntity<CotisationDTO> updateCotisation(
            @PathVariable(value = "id", required = false) final Long id,
            @RequestBody CotisationDTO cotisationDTO) throws URISyntaxException {
        log.debug("REST request to update Cotisation : {}, {}", id, cotisationDTO);
        if (cotisationDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, cotisationDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!cotisationRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        CotisationDTO result = cotisationService.save(cotisationDTO);
        return ResponseEntity
                .ok()
                .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME,
                        cotisationDTO.getId().toString()))
                .body(result);
    }

    /**
     * {@code PATCH  /cotisations/:id} : Partial updates given fields of an existing
     * cotisation, field will ignore if it is null
     *
     * @param id            the id of the cotisationDTO to save.
     * @param cotisationDTO the cotisationDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body
     *         the updated cotisationDTO,
     *         or with status {@code 400 (Bad Request)} if the cotisationDTO is not
     *         valid,
     *         or with status {@code 404 (Not Found)} if the cotisationDTO is not
     *         found,
     *         or with status {@code 500 (Internal Server Error)} if the
     *         cotisationDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/cotisations/{id}", consumes = "application/merge-patch+json")
    public ResponseEntity<CotisationDTO> partialUpdateCotisation(
            @PathVariable(value = "id", required = false) final Long id,
            @RequestBody CotisationDTO cotisationDTO) throws URISyntaxException {
        log.debug("REST request to partial update Cotisation partially : {}, {}", id, cotisationDTO);
        if (cotisationDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, cotisationDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!cotisationRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<CotisationDTO> result = cotisationService.partialUpdate(cotisationDTO);

        return ResponseUtil.wrapOrNotFound(
                result,
                HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME,
                        cotisationDTO.getId().toString()));
    }

    /**
     * {@code GET  /cotisations} : get all the cotisations.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list
     *         of cotisations in body.
     */
    @GetMapping("/cotisations")
    public ResponseEntity<List<CotisationDTO>> getAllCotisations(Pageable pageable) {
        log.debug("REST request to get a page of Cotisations");
        Page<CotisationDTO> page = cotisationService.findAll(pageable);
        HttpHeaders headers = PaginationUtil
                .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /cotisations} : get all the cotisations valides.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list
     *         of cotisations in body.
     */
    @GetMapping("/cotisations/valid")
    public ResponseEntity<List<CotisationDTO>> getCotisationValid(@RequestParam(value = "structureId") Long structureId,
            @RequestParam(value = "today") LocalDate today, @RequestParam(value = "adhesionId") Long adhesionId,
            Pageable pageable) {
        log.debug("REST request to get a page of Cotisations");
        Page<CotisationDTO> page = cotisationService.getCotisationValid(structureId, today, adhesionId, pageable);
        HttpHeaders headers = PaginationUtil
                .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /cotisations} : get all the cotisations valides actifs.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list
     *         of cotisations in body.
     */
    @GetMapping("/cotisations/validActif")
    public ResponseEntity<List<CotisationDTO>> getCotisationValidActif(@RequestParam(value = "structureId") Long structureId,
                                                                  @RequestParam(value = "today") LocalDate today, @RequestParam(value = "adhesionId") Long adhesionId,
                                                                  Pageable pageable) {
        log.debug("REST request to get a page of Cotisations");
        Page<CotisationDTO> page = cotisationService.getCotisationValidActif(structureId, today, adhesionId, pageable);
        log.debug("REST request to get a page of Cotisations,page.getContent: {}",page.getContent());
        HttpHeaders headers = PaginationUtil
            .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }


    /**
     * {@code GET  /cotisations} : get all the cotisations valides.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list
     *         of cotisations in body.
     */
    @GetMapping("/allCotisations/valid")
    public ResponseEntity<List<CotisationDTO>> getAllCotisationValid(
            @RequestParam(value = "structureId") Long structureId,
            @RequestParam(value = "today") LocalDate today,
            Pageable pageable) {
        log.debug("REST request to get a page of Cotisations");
        Page<CotisationDTO> page = cotisationService.getAllCotisationValid(structureId, today, pageable);
        log.debug("page-------------------:{}", page.getContent());
        HttpHeaders headers = PaginationUtil
                .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);

        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /cotisations/:id} : get the "id" cotisation.
     *
     * @param id the id of the cotisationDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body
     *         the cotisationDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/cotisations/{id}")
    public ResponseEntity<CotisationDTO> getCotisation(@PathVariable Long id) {
        log.debug("REST request to get Cotisation : {}", id);
        Optional<CotisationDTO> cotisationDTO = cotisationService.findOne(id);
        return ResponseUtil.wrapOrNotFound(cotisationDTO);
    }

    /**
     * GET /cotisations/nbre-cotisation : get count cotisation By Groupe.
     *
     * @param structureId id of UDAM
     * @return the ResponseEntity with status 200 (OK) and the count in body
     */
    @GetMapping("/cotisations/nbre-cotisation/{structureId}")
    public Double getNbreCotisation(@PathVariable Long structureId) {
        log.debug("REST request to get Nbre Cotisation By Structure: {}", structureId);

        return cotisationService.getNbreCotisation(structureId);
    }

    @Transactional
    @PutMapping("/cotisations/paiement-avance-cotisation")
    public CotisationDTO paiementAvanceCotisation(@RequestBody CotisationOperationDto cotisationOperationDto)
            throws URISyntaxException {
        log.debug("REST request to Advance payment of dues : {}", cotisationOperationDto);

        // LocalDate dateCreation = ();
        CotisationDTO cotisationDTO = cotisationOperationDto.getCotisation();
        log.debug("REST cotisationDTO : {}", cotisationDTO);
        log.debug("getNbreMois() : {}", cotisationOperationDto.getNbreMois());

        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();

        // boolean temoin = false;
        OperationDTO usrdto = null;
        HttpEntity<OperationDTO> entityOperationDTO = null;
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        // cotisationDTO.setDateCotisation(dateCreation);
        log.debug("usrdto.getId() {}", cotisationDTO.getEstPaye());

        try {
            // if (cotisationDTO.getEstPaye() !=true) {
            cotisationDTO.setEstPaye(true);
            // Date Debut
            cotisationDTO.setDateDebut(LocalDate.now());
            // Insertion du champs dateFin en fonction de la duré
            if (cotisationOperationDto.getNbreMois() == 1) {
                cotisationDTO.setDateFin(cotisationDTO.getDateDebut().plusDays(90));
                cotisationDTO.setNbreJours(90);
                cotisationDTO.setDelaiObservation(60);
            }
            if (cotisationOperationDto.getNbreMois() == 2) {
                cotisationDTO.setDateFin(cotisationDTO.getDateDebut().plusDays(180));
                cotisationDTO.setNbreJours(180);
                cotisationDTO.setDelaiObservation(50);
            }
            if (cotisationOperationDto.getNbreMois() == 3) {
                cotisationDTO.setDateFin(cotisationDTO.getDateDebut().plusDays(365));
                cotisationDTO.setNbreJours(365);
                cotisationDTO.setDelaiObservation(30);
            }
            cotisationDTO.setRenouvellement(true);
            // cotisationDTO = cotisationDTO;
            if (cotisationOperationDto.getOperation().getMontant() != null
                    && cotisationOperationDto.getOperation().getMontant() > 0) {
                cotisationOperationDto.getOperation().setSourceOperationId(cotisationDTO.getId());

                try {
                    headers.setContentType(MediaType.APPLICATION_JSON);
                    headers.add(AUTHORIZATION_HEADER, bearerToken);
                    entityOperationDTO = new HttpEntity<OperationDTO>(cotisationOperationDto.getOperation(), headers);

                    usrdto = restTemplate.postForObject(
                            this.applicationProperties.getRestUrlFinance() + "/api/operations", entityOperationDTO,
                            OperationDTO.class);

                    log.debug("usrdto : {}", usrdto);

                    if (usrdto.getId() != null) {
                        // En cas de succés au niveau de finance, mettre le champ operationFinance à
                        // true
                        // temoin = true;
                        cotisationDTO.setEcritureComptable(true);
                    }
                } catch (Exception e) {
                    // En cas d'erreur au niveau de finance, mettre le champ operationFinance à
                    // false
                    // temoin = false;
                    cotisationDTO.setEcritureComptable(false);
                }
            }

            // adhesionsDTO.get(i).setOperationFinanceExist(temoin);
            cotisationService.save(cotisationDTO);

        } catch (Exception e) {
            throw new BadRequestAlertException(e.getMessage(), ENTITY_NAME,
                    "Echec cotisation vérifier les données saisies");
        }
        return cotisationDTO;
    }

    @Transactional
    @PutMapping("/cotisations/paiement-avance-renouvellement")
    public CotisationDTO paiementAvanceRenouvellement(
            @RequestBody CotisationOperationRenouvellementDto cotisationOperationDto) throws URISyntaxException {
        log.debug("REST request to Advance payment of dues : {}", cotisationOperationDto);

        // LocalDate dateCreation = ();
        CotisationDTO cotisationDTO = cotisationOperationDto.getCotisation();
        log.debug("REST cotisationDTO : {}", cotisationOperationDto.getDateFin());

        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();

        // boolean temoin = false;
        OperationDTO usrdto = null;
        HttpEntity<OperationDTO> entityOperationDTO = null;
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);

        // Date Debut
        cotisationDTO.setDateDebut(LocalDate.now());
        // Insertion du champs dateFin en fonction de la durée
        if (cotisationOperationDto.getNbreMois() == 1) {
            cotisationDTO.setDateFin(cotisationOperationDto.getDateFin().plusDays(91));
            cotisationDTO.setNbreJours(90);
            cotisationDTO.setDelaiObservation(60);
            cotisationDTO.setEcritureComptable(true);
            cotisationDTO.setEstPaye(true);

        }
        if (cotisationOperationDto.getNbreMois() == 2) {
            cotisationDTO.setDateFin(cotisationOperationDto.getDateFin().plusDays(180));
            cotisationDTO.setNbreJours(180);
            cotisationDTO.setDelaiObservation(50);
            cotisationDTO.setEcritureComptable(true);
            cotisationDTO.setEstPaye(true);

        }
        if (cotisationOperationDto.getNbreMois() == 3) {
            cotisationDTO.setDateFin(cotisationOperationDto.getDateFin().plusDays(365));
            cotisationDTO.setNbreJours(365);
            cotisationDTO.setDelaiObservation(30);
            cotisationDTO.setEcritureComptable(true);
            cotisationDTO.setEstPaye(true);

        }

        cotisationService.save(cotisationDTO);

        return cotisationDTO;
    }

    /**
     * {@code DELETE  /cotisations/:id} : delete the "id" cotisation.
     *
     * @param id the id of the cotisationDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/cotisations/{id}")
    public ResponseEntity<Void> deleteCotisation(@PathVariable Long id) {
        log.debug("REST request to delete Cotisation : {}", id);
        cotisationService.delete(id);
        return ResponseEntity
                .noContent()
                .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
                .build();
    }

    @GetMapping("/cotisations/synchronisations")
    public List<CotisationDTO> nbreCotisations(@RequestParam(value = "structureId") Long structureId) {

        List<CotisationDTO> cot = cotisationService.nbreCotisations(structureId);
        return cot;
    }

    /**
     * GET  /cotisations/totalBeneficiaire : get total beneficiaire.
     *
     * @param structureID
     * @return nombre total beneficiare à jour, or with status 404 (Not Found)
     */
    @GetMapping("/cotisations/totalBeneficiaire")
    public Long getTotalBenficiaireAjour(@RequestParam(value = "structureID") Long structureID) {
        log.debug("REST request to get Total Beneficiaire à jour :");
        LocalDate currentDate = LocalDate.now();
        return cotisationService.findTotalBenficiaireAjour(currentDate,structureID);
    }

    /**
     * GET  /cotisations/totalRenouvellement : get total beneficiaire.
     *
     * @param structureID
     * @return nombre total beneficiare à jour, or with status 404 (Not Found)
     */
    @GetMapping("/cotisations/totalRenouvellement")
    public Long getTotalRenouvellement(@RequestParam(value = "structureID") Long structureID) {
        log.debug("REST request to get Total Beneficiaire à jour :");
        LocalDate currentDate = LocalDate.now();
        return cotisationService.findTotalRenouvellement(currentDate,structureID);
    }

    @GetMapping("/cotisations/tauxRecouvrement/structure")
    public Double  tauxRecouvrement(@RequestParam(value = "structureId") Long structureId){
        Pageable pageable = PageRequest.of(1, 20);
        Double montantCotisationPercues = getCotisationsPercues(structureId, pageable).getBody().getMontantTotal();
        //Double montantCotisationPercuesAvance = getCotisationsPercuesAvance(structureId,pageable).getBody().getMontantTotal();
        Long cotisationEmise = beneficiaireService.findCotisationEmiseStructure(structureId);
        Double taux = ((montantCotisationPercues)*100)/cotisationEmise;
        log.debug("montantCotisationPercues= {}",montantCotisationPercues);
        return taux;
    }

    /**
     * GET  /cotisations/percues/structure : get all the cotisations By Structure and typePiece.
     *
     * @param structureId,motCles,dateCotisation,dateDebut,dateFin,pageable the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of cotisations in body
     */
    @GetMapping("/cotisations/percues/structure/{structureId}")
    public ResponseEntity<CotisationPercueMontantTotalDto> getCotisationsPercues(@PathVariable Long structureId, Pageable pageable) {
        log.debug("REST request to get All of Cotisations Perçues By structure");
        ExerciceDTO exerciceEnCours;
        try {
            RestTemplate restTemplate = new RestTemplate();
            HttpHeaders headers = new HttpHeaders();
            String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.add(AUTHORIZATION_HEADER, bearerToken);
            HttpEntity<ExerciceDTO> requestEntity = new HttpEntity<>(headers);

            ResponseEntity<ExerciceDTO> responseEntityExercice = restTemplate.exchange(
                this.applicationProperties.getRestUrlFinance()+"/api/exercices/ouvert/structure?structureId="+structureId, HttpMethod.GET, requestEntity,
                ExerciceDTO.class);
            exerciceEnCours = responseEntityExercice.getBody();
            //log.info("exerciceEnCours : {}", exerciceEnCours.getDateFin());
        } catch(Exception e) {
            throw new BadRequestAlertException(e.getMessage(), ENTITY_NAME, "Exercice en cours introuvable");
        }

        Double mntTotal = 0.0;
        List<CotisationDTO> cotisations = cotisationService.getMntCotisationsPercues(structureId, exerciceEnCours.getDateDebut(), exerciceEnCours.getDateFin());
        Double mntCotisationMois = 0.0;
        int nbreMoisCotisationPercue = 0;
        Double mntCotisationPercue = 0.0;
        for (int i =0; i < cotisations.size(); i++) {
            if (cotisations.get(i).getMontant() == null || cotisations.get(i).getMontant() == 0) {
                mntCotisationMois = 0.0;
            } else {
                mntCotisationMois = cotisations.get(i).getMontant() / getNbreMois(cotisations.get(i).getDateDebut(), cotisations.get(i).getDateFin());
            }
            if (cotisations.get(i).getDateFin().getYear() == exerciceEnCours.getDateFin().getYear()) {
                nbreMoisCotisationPercue = getNbreMois(cotisations.get(i).getDateDebut(), cotisations.get(i).getDateFin());
            } else if (cotisations.get(i).getDateFin().getYear() > exerciceEnCours.getDateFin().getYear()) {
                nbreMoisCotisationPercue = getNbreMois(cotisations.get(i).getDateDebut(), exerciceEnCours.getDateFin());
            }

            mntCotisationPercue = nbreMoisCotisationPercue * mntCotisationMois;
            mntCotisationPercue = (double) Math.round(mntCotisationPercue);
            mntTotal +=  mntCotisationPercue;
        }

        Page<CotisationDTO> page = cotisationService.getCotisationsPercues(structureId, exerciceEnCours.getDateDebut(), exerciceEnCours.getDateFin(), pageable);

        mntCotisationMois = 0.0;
        nbreMoisCotisationPercue = 0;
        mntCotisationPercue = 0.0;
        List<CotisationPercueDto> cotisationsPercues = new ArrayList<CotisationPercueDto>();
        CotisationPercueDto cotisationPercue;
        for (int i =0; i < page.getContent().size(); i++) {
            if (page.getContent().get(i).getMontant() == null || page.getContent().get(i).getMontant() == 0) {
                mntCotisationMois = 0.0;
            } else {
                mntCotisationMois = page.getContent().get(i).getMontant() / getNbreMois(page.getContent().get(i).getDateDebut(), page.getContent().get(i).getDateFin());
            }

            // nbreMoisCotisationPercue = getNbreMois(exerciceEnCours.getDateFin(), page.getContent().get(i).getDateFin());
            cotisationPercue = new CotisationPercueDto();
            if (page.getContent().get(i).getDateFin().getYear() == exerciceEnCours.getDateFin().getYear()) {
                nbreMoisCotisationPercue = getNbreMois(page.getContent().get(i).getDateDebut(), page.getContent().get(i).getDateFin());
                cotisationPercue.setDateDebut(page.getContent().get(i).getDateDebut());
                cotisationPercue.setDateFin(page.getContent().get(i).getDateFin());
            } else if (page.getContent().get(i).getDateFin().getYear() > exerciceEnCours.getDateFin().getYear()) {
                nbreMoisCotisationPercue = getNbreMois(page.getContent().get(i).getDateDebut(), exerciceEnCours.getDateFin());
                cotisationPercue.setDateDebut(page.getContent().get(i).getDateDebut());
                cotisationPercue.setDateFin(exerciceEnCours.getDateFin());
            }
            mntCotisationPercue = nbreMoisCotisationPercue * mntCotisationMois;
            mntCotisationPercue = (double) Math.round(mntCotisationPercue);


            cotisationPercue.setMontant(mntCotisationPercue);
            cotisationPercue.setNbreMois(nbreMoisCotisationPercue);
            cotisationPercue.setBeneficiaire(page.getContent().get(i).getBeneficiaire());
            cotisationPercue.setTypeBeneficiaire(page.getContent().get(i).getTypeBeneficiaire());
            cotisationsPercues.add(cotisationPercue);
        }
        CotisationPercueMontantTotalDto cmtDTO = new CotisationPercueMontantTotalDto();
        cmtDTO.setMontantTotal(mntTotal);
        cmtDTO.setCotisations(cotisationsPercues);
        HttpHeaders headers = PaginationUtil
        .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(cmtDTO);
    }


    private int getNbreMois(LocalDate date1, LocalDate date2) {
        Period period = Period.between(date1, date2);
        return (period.getYears()*12)+period.getMonths();
    }
}
