package sn.cmu.udam.web.rest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.client.RestTemplate;
import sn.cmu.udam.repository.TypeBeneficiaireRepository;
import sn.cmu.udam.service.TypeBeneficiaireForfaitService;
import sn.cmu.udam.service.TypeBeneficiairePaquetSoinService;
import sn.cmu.udam.service.TypeBeneficiaireService;
import sn.cmu.udam.service.dto.*;
import sn.cmu.udam.service.ConventionService;
import sn.cmu.udam.web.rest.errors.BadRequestAlertException;
import sn.cmu.udam.config.ApplicationProperties;
import sn.cmu.udam.domain.TypeBeneficiaire;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Instant;
import java.util.List;
import java.util.Objects;
import javax.servlet.http.HttpServletRequest;

import java.util.Optional;

import org.springframework.web.client.RestTemplate;

/**
 * REST controller for managing {@link sn.cmu.udam.domain.TypeBeneficiaire}.
 */
@RestController
@RequestMapping("/api")
public class TypeBeneficiaireResource {

        private final Logger log = LoggerFactory.getLogger(TypeBeneficiaireResource.class);

        private static final String ENTITY_NAME = "gestudamTypeBeneficiaire";

        @Value("${jhipster.clientApp.name}")
        private String applicationName;

        private final TypeBeneficiaireService typeBeneficiaireService;

        private final TypeBeneficiaireRepository typeBeneficiaireRepository;

        private final TypeBeneficiaireForfaitService typeBeneficiaireForfaitService;

        private final TypeBeneficiairePaquetSoinService typeBeneficiairePaquetSoinService;

        private final ConventionService conventionService;

        public static final String AUTHORIZATION_HEADER = "Authorization";

        @Autowired
        private HttpServletRequest request;

        @Autowired
        ApplicationProperties applicationProperties;

        public TypeBeneficiaireResource(TypeBeneficiaireService typeBeneficiaireService,
                        TypeBeneficiaireRepository typeBeneficiaireRepository,
                        TypeBeneficiaireForfaitService typeBeneficiaireForfaitService,
                        TypeBeneficiairePaquetSoinService typeBeneficiairePaquetSoinService,
                        ConventionService conventionService) {
                this.typeBeneficiaireService = typeBeneficiaireService;
                this.typeBeneficiaireRepository = typeBeneficiaireRepository;
                this.typeBeneficiaireForfaitService = typeBeneficiaireForfaitService;
                this.typeBeneficiairePaquetSoinService = typeBeneficiairePaquetSoinService;
                this.conventionService = conventionService;
        }

        /**
         * {@code POST  /type-beneficiaires} : Create a new typeBeneficiaire.
         *
         * @param infosTypeBeneficiaireDto the typeBeneficiaireDTO to create.
         * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with
         *         body the new TypeBeneficiaireDTO, or with status
         *         {@code 400 (Bad Request)} if the typeBeneficiaire has already an ID.
         * @throws URISyntaxException if the Location URI syntax is incorrect.
         */
        @Transactional
        @PostMapping("/type-beneficiaires")

        public ResponseEntity<TypeBeneficiaireDTO> createTypeBeneficiaire(
                        @Valid @RequestBody InfosTypeBeneficiaireDto infosTypeBeneficiaireDto)
                        throws URISyntaxException {
                log.debug("REST request to save TypeBeneficiaire : {}", infosTypeBeneficiaireDto);
                if (infosTypeBeneficiaireDto.getId() != null) {
                        throw new BadRequestAlertException("A new typeBeneficiaire cannot already have an ID",
                                        ENTITY_NAME,
                                        "idexists");
                }
                // Vérif Unicité code type-beneficiaire pour la structure connecté
                Optional<TypeBeneficiaireDTO> verifCodeTypeBeneficiaireDTO = typeBeneficiaireService
                                .findByCode(infosTypeBeneficiaireDto.getStructureId(),
                                                infosTypeBeneficiaireDto.getCode());
                if (verifCodeTypeBeneficiaireDTO.isPresent()) {
                        throw new BadRequestAlertException(
                                        "Le code '" + infosTypeBeneficiaireDto.getCode()
                                                        + "' est déjà utilisé par le paquet de soins : '"
                                                        + verifCodeTypeBeneficiaireDTO.get().getCode() + "'.",
                                        ENTITY_NAME, "codeexists");
                }
                // Vérif Unicité libelle type-beneficiaire pour la structure connecté
                Optional<TypeBeneficiaireDTO> verifLibelleTypeBeneficiaireDTO = typeBeneficiaireService
                                .findByLibelle(infosTypeBeneficiaireDto.getStructureId(),
                                                infosTypeBeneficiaireDto.getLibelle());
                if (verifLibelleTypeBeneficiaireDTO.isPresent()) {
                        throw new BadRequestAlertException("Le libellé '" + infosTypeBeneficiaireDto.getLibelle()
                                        + "' est déjà utilisé par le paquet de soins : '"
                                        + verifLibelleTypeBeneficiaireDTO.get().getLibelle() + "'.", ENTITY_NAME,
                                        "libelleexists");
                }

                Instant dateCreation = Instant.now();
                // LocalDate dateEnregistrement = LocalDate.now();
                TypeBeneficiaireDTO typeBeneficiaireDTO = new TypeBeneficiaireDTO();
                typeBeneficiaireDTO.setLibelle(infosTypeBeneficiaireDto.getLibelle());
                typeBeneficiaireDTO.setCode(infosTypeBeneficiaireDto.getCode());
                typeBeneficiaireDTO.setGenre(infosTypeBeneficiaireDto.getGenre());
                typeBeneficiaireDTO.setEstFe(infosTypeBeneficiaireDto.getEstFe());
                typeBeneficiaireDTO.setEstGratuit(infosTypeBeneficiaireDto.getEstGratuit());
                typeBeneficiaireDTO.setPaquetSoin(infosTypeBeneficiaireDto.getPaquetSoin());
                typeBeneficiaireDTO.setCategorieTBId(infosTypeBeneficiaireDto.getCategorieTB().getId());
                try {

                        RestTemplate restTemplate = new RestTemplate();
                        HttpHeaders headers = new HttpHeaders();
                        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add(AUTHORIZATION_HEADER, bearerToken);
                        log.info("TOKEN TOKEN ------------------------ : {}", bearerToken);

                        HttpEntity<CategorieTBDTO> requestEntityStructure = new HttpEntity<>(headers);

                        log.info("getRestUrlAdmin() ------------------------ : {}",
                                        this.applicationProperties.getRestUrlAdmin());

                        HttpEntity<CategorieTBDTO> responseEntityStructure = restTemplate.exchange(
                                        this.applicationProperties.getRestUrlAdmin() + "/api/categoriesTB/"
                                                        + typeBeneficiaireDTO.getCategorieTBId(),
                                        HttpMethod.GET,
                                        requestEntityStructure,
                                        CategorieTBDTO.class);
                        CategorieTBDTO categorieTBDTO = responseEntityStructure.getBody();

                        typeBeneficiaireDTO.setCategorieTB(categorieTBDTO);

                } catch (Exception e) {
                        throw new BadRequestAlertException("ERREUR_LISTE_CATEGORIETB", ENTITY_NAME,
                                        "Une erreur est survenue lors de la récupération de la liste des catégories de types de bénéficiaire.");
                }

                // typeBeneficiaireDTO.setCategorieTB(infosTypeBeneficiaireDto.getCategorieTB());

                typeBeneficiaireDTO.setMontantCotisation(infosTypeBeneficiaireDto.getMontantCotisation());

                typeBeneficiaireDTO.setDateInsert(dateCreation);
                // typeBeneficiaireDTO.setDateEnregistrement(dateEnregistrement);
                typeBeneficiaireDTO.setUserInsertId(infosTypeBeneficiaireDto.getUserInsertId());
                typeBeneficiaireDTO.setStructureId(infosTypeBeneficiaireDto.getStructureId());
                typeBeneficiaireDTO.setPhotoContentType(infosTypeBeneficiaireDto.getPhotoContentType());
                typeBeneficiaireDTO.setPhoto(infosTypeBeneficiaireDto.getPhoto());
                typeBeneficiaireDTO.setMontantCotisation(infosTypeBeneficiaireDto.getMontantCotisation());
                typeBeneficiaireDTO.setMontantDroitAdhesion(infosTypeBeneficiaireDto.getMontantDroitAdhesion());
                typeBeneficiaireDTO.setPeriodeObservation(infosTypeBeneficiaireDto.getPeriodeObservation());
                typeBeneficiaireDTO.setTypeStructureId(infosTypeBeneficiaireDto.getTypeStructureId());
                typeBeneficiaireDTO.setEtat(true);
                log.debug("typeBeneficiaireDTO: {}", typeBeneficiaireDTO);

                TypeBeneficiaireDTO result = typeBeneficiaireService.save(typeBeneficiaireDTO);
                return ResponseEntity
                                .created(new URI("/api/type-beneficiaires/" + result.getId()))
                                .headers(HeaderUtil.createEntityCreationAlert(applicationName, false, ENTITY_NAME,
                                                result.getId().toString()))
                                .body(result);
        }

        /*
         * public ResponseEntity<TypeBeneficiaireDTO> createTypeBeneficiaire(
         * 
         * @Valid @RequestBody InfosTypeBeneficiaireDto infosTypeBeneficiaireDto)
         * throws URISyntaxException {
         * log.debug("REST request to save TypeBeneficiaire : {}",
         * infosTypeBeneficiaireDto);
         * if (infosTypeBeneficiaireDto.getId() != null) {
         * throw new
         * BadRequestAlertException("A new typeBeneficiaire cannot already have an ID",
         * ENTITY_NAME,
         * "idexists");
         * }
         * // Vérif Unicité code type-beneficiaire pour la structure connecté
         * Optional<TypeBeneficiaireDTO> verifCodeTypeBeneficiaireDTO =
         * typeBeneficiaireService
         * .findByCode(infosTypeBeneficiaireDto.getStructureId(),
         * infosTypeBeneficiaireDto.getCode());
         * if (verifCodeTypeBeneficiaireDTO.isPresent()) {
         * throw new BadRequestAlertException(
         * "Le code '" + infosTypeBeneficiaireDto.getCode()
         * + "' est déjà utilisé par le paquet de soins : '"
         * + verifCodeTypeBeneficiaireDTO.get().getCode() + "'.",
         * ENTITY_NAME, "codeexists");
         * }
         * // Vérif Unicité libelle type-beneficiaire pour la structure connecté
         * Optional<TypeBeneficiaireDTO> verifLibelleTypeBeneficiaireDTO =
         * typeBeneficiaireService
         * .findByLibelle(infosTypeBeneficiaireDto.getStructureId(),
         * infosTypeBeneficiaireDto.getLibelle());
         * if (verifLibelleTypeBeneficiaireDTO.isPresent()) {
         * throw new BadRequestAlertException("Le libellé '" +
         * infosTypeBeneficiaireDto.getLibelle()
         * + "' est déjà utilisé par le paquet de soins : '"
         * + verifLibelleTypeBeneficiaireDTO.get().getLibelle() + "'.", ENTITY_NAME,
         * "libelleexists");
         * }
         * 
         * Instant dateCreation = Instant.now();
         * // LocalDate dateEnregistrement = LocalDate.now();
         * TypeBeneficiaireDTO typeBeneficiaireDTO = new TypeBeneficiaireDTO();
         * typeBeneficiaireDTO.setLibelle(infosTypeBeneficiaireDto.getLibelle());
         * typeBeneficiaireDTO.setCode(infosTypeBeneficiaireDto.getCode());
         * typeBeneficiaireDTO.setGenre(infosTypeBeneficiaireDto.getGenre());
         * typeBeneficiaireDTO.setEstFe(infosTypeBeneficiaireDto.getEstFe());
         * typeBeneficiaireDTO.setEstGratuit(infosTypeBeneficiaireDto.getEstGratuit());
         * typeBeneficiaireDTO.setMontantCotisation(infosTypeBeneficiaireDto.
         * getMontantCotisation());
         * 
         * typeBeneficiaireDTO.setDateInsert(dateCreation);
         * // typeBeneficiaireDTO.setDateEnregistrement(dateEnregistrement);
         * typeBeneficiaireDTO.setUserInsertId(infosTypeBeneficiaireDto.getUserInsertId(
         * ));
         * typeBeneficiaireDTO.setStructureId(infosTypeBeneficiaireDto.getStructureId())
         * ;
         * typeBeneficiaireDTO.setPhotoContentType(infosTypeBeneficiaireDto.
         * getPhotoContentType());
         * typeBeneficiaireDTO.setPhoto(infosTypeBeneficiaireDto.getPhoto());
         * typeBeneficiaireDTO.setMontantCotisation(infosTypeBeneficiaireDto.
         * getMontantCotisation());
         * typeBeneficiaireDTO.setMontantDroitAdhesion(infosTypeBeneficiaireDto.
         * getMontantDroitAdhesion());
         * typeBeneficiaireDTO.setPeriodeObservation(infosTypeBeneficiaireDto.
         * getPeriodeObservation());
         * typeBeneficiaireDTO.setTypeStructureId(infosTypeBeneficiaireDto.
         * getTypeStructureId());
         * typeBeneficiaireDTO.setCategorieTBId(infosTypeBeneficiaireDto.getCategorieTB(
         * ).getId());
         * typeBeneficiaireDTO.setEtat(true);
         * log.debug("typeBeneficiaireDTO: {}", typeBeneficiaireDTO);
         * 
         * TypeBeneficiaireDTO result =
         * typeBeneficiaireService.save(typeBeneficiaireDTO);
         * 
         * TypeBeneficiairePaquetSoinsDTO typeBeneficiairePaquetSoinDTO;
         * if(infosTypeBeneficiaireDto.getPaquetSoinChoisis().length>0){
         * for (int i = 0; i < infosTypeBeneficiaireDto.getPaquetSoinChoisis().length;
         * i++) {
         * typeBeneficiairePaquetSoinDTO = new TypeBeneficiairePaquetSoinsDTO();
         * typeBeneficiairePaquetSoinDTO.setDateCreation(dateCreation);
         * typeBeneficiairePaquetSoinDTO.setTypeBeneficiaire(result);
         * typeBeneficiairePaquetSoinDTO.setPaquetId
         * (infosTypeBeneficiaireDto.getPaquetSoinChoisis()[i].getId());
         * typeBeneficiairePaquetSoinDTO
         * .setTaux(infosTypeBeneficiaireDto.getPaquetSoinChoisis()[i].getTaux());
         * typeBeneficiairePaquetSoinDTO.setEtat(true);
         * typeBeneficiairePaquetSoinDTO.setUserInsertId(infosTypeBeneficiaireDto.
         * getUserInsertId());
         * // typeBeneficiairePaquetSoinDTO.setId(infosTypeBeneficiaireDto.
         * getInfosTypeBeneficiairePaquetSoin()[i].getIdUserInsert());
         * 
         * typeBeneficiairePaquetSoinService.save(typeBeneficiairePaquetSoinDTO);
         * }
         * }
         * 
         * 
         * return ResponseEntity
         * .created(new URI("/api/type-beneficiaires/" + result.getId()))
         * .headers(HeaderUtil.createEntityCreationAlert(applicationName, false,
         * ENTITY_NAME,
         * result.getId().toString()))
         * .body(result);
         * }
         */
        /**
         * {@code PUT  /type-beneficiaires/:id} : Updates an existing typeBeneficiaire.
         *
         * @param id                       the id of the typeBeneficiaireDTO to save.
         * @param infosTypeBeneficiaireDto the typeBeneficiaireDTO to update.
         * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body
         *         the updated typeBeneficiaireDTO,
         *         or with status {@code 400 (Bad Request)} if the typeBeneficiaireDTO
         *         is not valid,
         *         or with status {@code 500 (Internal Server Error)} if the
         *         typeBeneficiaireDTO couldn't be updated.
         * @throws URISyntaxException if the Location URI syntax is incorrect.
         */
        @PutMapping("/type-beneficiaires/{id}")
        public ResponseEntity<TypeBeneficiaireDTO> updateTypeBeneficiaire(
                        @PathVariable(value = "id", required = false) final Long id,
                        @Valid @RequestBody InfosTypeBeneficiaireDto infosTypeBeneficiaireDto)
                        throws URISyntaxException {
                log.debug("REST request to update TypeBeneficiaire : {}, {}", id, infosTypeBeneficiaireDto);
                if (infosTypeBeneficiaireDto.getId() == null) {
                        throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
                }
                if (!Objects.equals(id, infosTypeBeneficiaireDto.getId())) {
                        throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
                }

                Optional<TypeBeneficiaireDTO> typeBeneficiaireDTO = typeBeneficiaireService.findOne(id);
                if (!typeBeneficiaireDTO.isPresent()) {
                        throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
                }

                // Vérif Unicité code type-beneficiaire pour la structure connecté
                Optional<TypeBeneficiaireDTO> verifCodeTypeBeneficiaireDTO = typeBeneficiaireService
                                .findByCodeBeforeUpdate(
                                                infosTypeBeneficiaireDto.getStructureId(),
                                                infosTypeBeneficiaireDto.getId(),
                                                infosTypeBeneficiaireDto.getCode());
                if (verifCodeTypeBeneficiaireDTO.isPresent()) {
                        throw new BadRequestAlertException(
                                        "Le code '" + infosTypeBeneficiaireDto.getCode()
                                                        + "' est déjà utilisé par le paquet de soins : '"
                                                        + verifCodeTypeBeneficiaireDTO.get().getCode() + "'.",
                                        ENTITY_NAME, "codeexists");
                }

                Instant dateCurrent = Instant.now();
                typeBeneficiaireDTO.get().setCode(infosTypeBeneficiaireDto.getCode());
                typeBeneficiaireDTO.get().setLibelle(infosTypeBeneficiaireDto.getLibelle());
                typeBeneficiaireDTO.get().setMontantDroitAdhesion(infosTypeBeneficiaireDto.getMontantDroitAdhesion());
                typeBeneficiaireDTO.get().setMontantCotisation(infosTypeBeneficiaireDto.getMontantCotisation());
                typeBeneficiaireDTO.get().setGenre(infosTypeBeneficiaireDto.getGenre());
                typeBeneficiaireDTO.get().setEstFe(infosTypeBeneficiaireDto.getEstFe());
                typeBeneficiaireDTO.get().setEstGratuit(infosTypeBeneficiaireDto.getEstGratuit());
                typeBeneficiaireDTO.get().setUserUpdateId(infosTypeBeneficiaireDto.getUserUpdateId());
                typeBeneficiaireDTO.get().setDateUpdate(dateCurrent);
                typeBeneficiaireDTO.get().setPaquetSoin(infosTypeBeneficiaireDto.getPaquetSoin());
                typeBeneficiaireDTO.get().setCategorieTBId(infosTypeBeneficiaireDto.getCategorieTB().getId());
                typeBeneficiaireDTO.get().setCategorieTB(infosTypeBeneficiaireDto.getCategorieTB());
                typeBeneficiaireDTO.get().setPhotoContentType(infosTypeBeneficiaireDto.getPhotoContentType());
                typeBeneficiaireDTO.get().setPhoto(infosTypeBeneficiaireDto.getPhoto());
                log.debug("Rest  typeBeneficiaireDTO : {}", typeBeneficiaireDTO);

                TypeBeneficiaireDTO result = typeBeneficiaireService.save(typeBeneficiaireDTO.get());

                return ResponseEntity
                                .ok()
                                .headers(HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME,
                                                typeBeneficiaireDTO.get().getId().toString()))
                                .body(result);
        }

        /*
         * public ResponseEntity<TypeBeneficiaireDTO> updateTypeBeneficiaire(
         * 
         * @PathVariable(value = "id", required = false) final Long id,
         * 
         * @Valid @RequestBody InfosTypeBeneficiaireDto infosTypeBeneficiaireDto)
         * throws URISyntaxException {
         * log.debug("REST request to update TypeBeneficiaire : {}, {}", id,
         * infosTypeBeneficiaireDto);
         * if (infosTypeBeneficiaireDto.getId() == null) {
         * throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
         * }
         * if (!Objects.equals(id, infosTypeBeneficiaireDto.getId())) {
         * throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
         * }
         * 
         * Optional<TypeBeneficiaireDTO> typeBeneficiaireDTO =
         * typeBeneficiaireService.findOne(id);
         * if (!typeBeneficiaireDTO.isPresent()) {
         * throw new BadRequestAlertException("Entity not found", ENTITY_NAME,
         * "idnotfound");
         * }
         * 
         * // Vérif Unicité code type-beneficiaire pour la structure connecté
         * Optional<TypeBeneficiaireDTO> verifCodeTypeBeneficiaireDTO =
         * typeBeneficiaireService
         * .findByCodeBeforeUpdate(
         * infosTypeBeneficiaireDto.getStructureId(),
         * infosTypeBeneficiaireDto.getId(),
         * infosTypeBeneficiaireDto.getCode());
         * if (verifCodeTypeBeneficiaireDTO.isPresent()) {
         * throw new BadRequestAlertException(
         * "Le code '" + infosTypeBeneficiaireDto.getCode()
         * + "' est déjà utilisé par le paquet de soins : '"
         * + verifCodeTypeBeneficiaireDTO.get().getCode() + "'.",
         * ENTITY_NAME, "codeexists");
         * }
         * 
         * Instant dateCurrent = Instant.now();
         * typeBeneficiaireDTO.get().setCode(infosTypeBeneficiaireDto.getCode());
         * typeBeneficiaireDTO.get().setLibelle(infosTypeBeneficiaireDto.getLibelle());
         * typeBeneficiaireDTO.get().setMontantDroitAdhesion(infosTypeBeneficiaireDto.
         * getMontantDroitAdhesion());
         * typeBeneficiaireDTO.get().setMontantCotisation(infosTypeBeneficiaireDto.
         * getMontantCotisation());
         * typeBeneficiaireDTO.get().setGenre(infosTypeBeneficiaireDto.getGenre());
         * typeBeneficiaireDTO.get().setEstFe(infosTypeBeneficiaireDto.getEstFe());
         * typeBeneficiaireDTO.get().setEstGratuit(infosTypeBeneficiaireDto.
         * getEstGratuit());
         * typeBeneficiaireDTO.get().setUserUpdateId(infosTypeBeneficiaireDto.
         * getUserUpdateId());
         * typeBeneficiaireDTO.get().setDateUpdate(dateCurrent);
         * typeBeneficiaireDTO.get().setCategorieTBId(infosTypeBeneficiaireDto.
         * getCategorieTB().getId());
         * 
         * 
         * typeBeneficiaireDTO.get().setPhotoContentType(infosTypeBeneficiaireDto.
         * getPhotoContentType());
         * typeBeneficiaireDTO.get().setPhoto(infosTypeBeneficiaireDto.getPhoto());
         * log.debug("Rest  typeBeneficiaireDTO : {}", typeBeneficiaireDTO);
         * 
         * TypeBeneficiaireDTO result =
         * typeBeneficiaireService.save(typeBeneficiaireDTO.get());
         * 
         * // Suppression des services offerts décocher
         * List<TypeBeneficiairePaquetSoinsDTO> typeBeneficiairePaquetSoinDTOs =
         * typeBeneficiairePaquetSoinService
         * .getPaquetSoinByTypeBeneficiaire(typeBeneficiaireDTO.get().getId());
         * int temoin = 0;
         * for (int i = 0; i < typeBeneficiairePaquetSoinDTOs.size(); i++) {
         * 
         * temoin = 0;
         * for (int j = 0; j < infosTypeBeneficiaireDto.getPaquetSoinChoisis().length;
         * j++) {
         * if (typeBeneficiairePaquetSoinDTOs.get(i).getPaquetId()
         * .compareTo(infosTypeBeneficiaireDto.getPaquetSoinChoisis()[j].getPaquetId())
         * == 0) {
         * temoin = 1;
         * // Mis à jour des informations
         * /*typeBeneficiairePaquetSoinDTOs.get(i)
         * .setTaux(infosTypeBeneficiaireDto.getPaquetSoinChoisis()[j].getTaux());
         */

        /*
         * typeBeneficiairePaquetSoinService.save(typeBeneficiairePaquetSoinDTOs.get(i))
         * ;
         * }
         * 
         * }
         * if (temoin == 0) {
         * typeBeneficiairePaquetSoinDTOs.get(i).setEtat(false);
         * // typeBeneficiairePaquetSoinDTOs.get(i).setUserDeleteId(
         * infosTypeBeneficiaireDto.getUserUpdateId());
         * typeBeneficiairePaquetSoinDTOs.get(i).setDateSuppression(dateCurrent);
         * typeBeneficiairePaquetSoinService.save(typeBeneficiairePaquetSoinDTOs.get(i))
         * ;
         * }
         * }
         * // Enregistrement des nouveaux services offerts
         * for (int i = 0; i < infosTypeBeneficiaireDto.getPaquetSoinChoisis().length;
         * i++) {
         * // if (infosTypeBeneficiaireDto.getPaquetSoinChoisis()[i].getPaquetId() ==
         * null)
         * // {
         * temoin = 0;
         * for (int j = 0; j < typeBeneficiairePaquetSoinDTOs.size(); j++) {
         * if (typeBeneficiairePaquetSoinDTOs.get(j).getPaquetId()
         * .compareTo(infosTypeBeneficiaireDto.getPaquetSoinChoisis()[i].getPaquetId())
         * == 0) {
         * temoin = 1;
         * }
         * }
         * if (temoin == 0) {
         * infosTypeBeneficiaireDto.getPaquetSoinChoisis()[i].setTypeBeneficiaire(result
         * );
         * infosTypeBeneficiaireDto.getPaquetSoinChoisis()[i]
         * .setPaquetId(infosTypeBeneficiaireDto.getPaquetSoinChoisis()[i].getPaquetId()
         * );
         * infosTypeBeneficiaireDto.getPaquetSoinChoisis()[i].setEtat(true);
         * infosTypeBeneficiaireDto.getPaquetSoinChoisis()[i].setUserInsertId(
         * infosTypeBeneficiaireDto.getUserInsertId());
         * infosTypeBeneficiaireDto.getPaquetSoinChoisis()[i].setDateCreation(
         * dateCurrent);
         * typeBeneficiairePaquetSoinService.save(infosTypeBeneficiaireDto.
         * getPaquetSoinChoisis()[i]);
         * }
         * // }
         * 
         * }
         * 
         * 
         * return ResponseEntity
         * .ok()
         * .headers(HeaderUtil.createEntityUpdateAlert(applicationName, false,
         * ENTITY_NAME,
         * typeBeneficiaireDTO.get().getId().toString()))
         * .body(result);
         * }
         */
        /**
         * {@code PATCH  /type-beneficiaires/:id} : Partial updates given fields of an
         * existing typeBeneficiaire, field will ignore if it is null
         *
         * @param id                  the id of the typeBeneficiaireDTO to save.
         * @param typeBeneficiaireDTO the typeBeneficiaireDTO to update.
         * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body
         *         the updated typeBeneficiaireDTO,
         *         or with status {@code 400 (Bad Request)} if the typeBeneficiaireDTO
         *         is not valid,
         *         or with status {@code 404 (Not Found)} if the typeBeneficiaireDTO is
         *         not found,
         *         or with status {@code 500 (Internal Server Error)} if the
         *         typeBeneficiaireDTO couldn't be updated.
         * @throws URISyntaxException if the Location URI syntax is incorrect.
         */
        @PatchMapping(value = "/type-beneficiaires/{id}", consumes = "application/merge-patch+json")
        public ResponseEntity<TypeBeneficiaireDTO> partialUpdateTypeBeneficiaire(
                        @PathVariable(value = "id", required = false) final Long id,
                        @NotNull @RequestBody TypeBeneficiaireDTO typeBeneficiaireDTO) throws URISyntaxException {
                log.debug("REST request to partial update TypeBeneficiaire partially : {}, {}", id,
                                typeBeneficiaireDTO);
                if (typeBeneficiaireDTO.getId() == null) {
                        throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
                }
                if (!Objects.equals(id, typeBeneficiaireDTO.getId())) {
                        throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
                }

                if (!typeBeneficiaireRepository.existsById(id)) {
                        throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
                }

                Optional<TypeBeneficiaireDTO> result = typeBeneficiaireService.partialUpdate(typeBeneficiaireDTO);

                return ResponseUtil.wrapOrNotFound(
                                result,
                                HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME,
                                                typeBeneficiaireDTO.getId().toString()));
        }

        /**
         * {@code GET  /type-beneficiaires} : get all the typeBeneficiaires.
         *
         * @param pageable the pagination information.
         * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list
         *         of typeBeneficiaires in body.
         */
        @GetMapping("/type-beneficiaires")
        public ResponseEntity<List<TypeBeneficiaireDTO>> getAllTypeBeneficiaires(Long structureId, Pageable pageable) {
                log.debug("REST request to get a page of TypeBeneficiaires");
                Page<TypeBeneficiaireDTO> page = typeBeneficiaireService.getAllTypeBeneficiairesByStructure(structureId,
                                pageable);
                HttpHeaders headers = new HttpHeaders();
                headers.add("Access-Control-Allow-Origin", "*");
                headers.add("Access-Control-Allow-Methods", "GET, POST, PUT");
                headers.add("Access-Control-Allow-Headers", "Content-Type");
                headers.add("Cache-Control", "no-cache, no-store, must-revalidate");
                headers.add("Pragma", "no-cache");
                headers.add("Expires", "0");
                headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(),
                                page);
                return ResponseEntity.ok().headers(headers).body(page.getContent());
        }

        /**
         * {@code GET  /type-beneficiaires/:id} : get the "id" typeBeneficiaire.
         *
         * @param id the id of the typeBeneficiaireDTO to retrieve.
         * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body
         *         the typeBeneficiaireDTO, or with status {@code 404 (Not Found)}.
         */
        @GetMapping("/type-beneficiaires/{id}")
        public ResponseEntity<TypeBeneficiaireDTO> getTypeBeneficiaire(@PathVariable Long id) {
                log.debug("REST request to get TypeBeneficiaire : {}", id);
                Optional<TypeBeneficiaireDTO> typeBeneficiaireDTO = typeBeneficiaireService.findOne(id);
                if (typeBeneficiaireDTO != null) {
                        try {

                                RestTemplate restTemplate = new RestTemplate();
                                HttpHeaders headers = new HttpHeaders();
                                String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
                                headers.setContentType(MediaType.APPLICATION_JSON);
                                headers.add(AUTHORIZATION_HEADER, bearerToken);
                                log.info("TOKEN TOKEN ------------------------ : {}", bearerToken);

                                HttpEntity<CategorieTBDTO> requestEntityStructure = new HttpEntity<>(headers);

                                log.info("getRestUrlAdmin() ------------------------ : {}",
                                                this.applicationProperties.getRestUrlAdmin());

                                HttpEntity<CategorieTBDTO> responseEntityStructure = restTemplate.exchange(
                                                this.applicationProperties.getRestUrlAdmin() + "/api/categoriesTB/"
                                                                + typeBeneficiaireDTO.get().getCategorieTBId(),
                                                HttpMethod.GET,
                                                requestEntityStructure,
                                                CategorieTBDTO.class);
                                CategorieTBDTO categorieTBDTO = responseEntityStructure.getBody();

                                typeBeneficiaireDTO.get().setCategorieTB(categorieTBDTO);
                                log.debug("typeBeneficiaireDTO.get() : {}",
                                                typeBeneficiaireDTO.get().getCategorieTBId());

                        } catch (Exception e) {
                                throw new BadRequestAlertException("ERREUR_LISTE_CATEGORIETB", ENTITY_NAME,
                                                "Une erreur est survenue lors de la récupération de la liste des catégories de types de bénéficiaire.");
                        }

                }

                return ResponseUtil.wrapOrNotFound(typeBeneficiaireDTO);
        }

        /**
         * DELETE /type-beneficiaires/:id : delete the "id" typeBeneficiaires.
         *
         * @param id the id of the typeBeneficiairesDTO to delete
         * @return the ResponseEntity with status 200 (OK)
         */
        @Transactional
        @DeleteMapping("/type-beneficiaires/{id}")
        public ResponseEntity<Void> deleteTypeBeneficiaire(@PathVariable Long id) {
                log.debug("REST request to delete TypeBeneficiaire : {}", id);

                try {
                        List<TypeBeneficiaireForfaitDTO> listTypeBeneficiaireForfaitDTO = typeBeneficiaireForfaitService
                                        .getForfaitsupByTypeBeneficiaire(id);
                        log.debug("REST request listTypeBeneficiaireForfaitDTO : {}",
                                        listTypeBeneficiaireForfaitDTO.size());
                        for (int i = 0; i < listTypeBeneficiaireForfaitDTO.size(); i++) {
                                typeBeneficiaireForfaitService.delete(listTypeBeneficiaireForfaitDTO.get(i).getId());
                        }
                        typeBeneficiaireService.delete(id);
                } catch (Exception e) {
                        throw new BadRequestAlertException(e.getMessage(), ENTITY_NAME,
                                        " Impossible de supprimer ce type bénéficiaire car ces services sont rattachés à d'autres entités. Veuillez d'abord supprimer ces entittés. ");
                }

                // ForfaitService.delete(id);
                return ResponseEntity
                                .noContent()
                                .headers(HeaderUtil.createEntityDeletionAlert(applicationName, false, ENTITY_NAME,
                                                id.toString()))
                                .build();
        }

        /**
         * {@code GET  /type-beneficiaires/search} : get all the typeBeneficiaire.
         *
         * @param pageable the pagination information.
         * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list
         *         of typeBeneficiaire in body.
         */
        @GetMapping("/type-beneficiaires/search")
        public ResponseEntity<List<TypeBeneficiaireDTO>> getTypeBeneficiairesByMotCles(
                        Long structureId,
                        String motCles,
                        Pageable pageable) {
                log.debug("REST request to get a page of typeBeneficiaires By Strucure Id {}: ", structureId);
                // Epuration des critères de recherches
                motCles = motCles.trim();
                Page<TypeBeneficiaireDTO> page = typeBeneficiaireService.findByMotCles(
                                structureId,
                                motCles,
                                pageable);
                HttpHeaders headers = PaginationUtil
                                .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
                return ResponseEntity.ok().headers(headers).body(page.getContent());
        }

        @GetMapping("/type-beneficiaires/byLibelle")
        public ResponseEntity<List<TypeBeneficiaireDTO>> getTypeBeneficiairesByLibelle(
                        Long structureId,
                        String motCles,
                        Pageable pageable) {
                log.debug("REST request to get a page of typeBeneficiaires By Strucure Id {}: ", structureId);
                // Epuration des critères de recherches
                motCles = motCles.trim();
                Page<TypeBeneficiaireDTO> page = typeBeneficiaireService.findByLibelle(
                                structureId,
                                motCles,
                                pageable);
                HttpHeaders headers = PaginationUtil
                                .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
                return ResponseEntity.ok().headers(headers).body(page.getContent());
        }

        @GetMapping("/type-beneficiaires/byInitiative")
        public List<TypeBeneficiaireDTO> getTypeBeneficiairesByInitiative() {
                try {
                        RestTemplate restTemplate = new RestTemplate();
                        HttpHeaders headers = new HttpHeaders();
                        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add(AUTHORIZATION_HEADER, bearerToken);
                        log.info("TOKEN TOKEN ------------------------ : {}", bearerToken);

                        HttpEntity<StructureDTO> requestEntityStructure = new HttpEntity<>(headers);

                        HttpEntity<CategorieTBDTO> responseEntityCategorie = restTemplate.exchange(
                                        this.applicationProperties.getRestUrlAdmin()
                                                        + "/api/categoriesTBByCode/INITIATIVE",

                                        HttpMethod.GET,
                                        requestEntityStructure,
                                        CategorieTBDTO.class);

                        CategorieTBDTO categorieTBDTO = responseEntityCategorie.getBody();

                        List<TypeBeneficiaireDTO> typeBeneficiaires = typeBeneficiaireService
                                        .findTypeBeneficiaireByIdCattb(categorieTBDTO.getId());

                        return typeBeneficiaires;

                } catch (Exception e) {
                        throw new BadRequestAlertException("ERREUR_LISTE_TYPEBENEFICIAIRES", ENTITY_NAME,
                                        "Une erreur est survenue lors de la récupération de la catégorie.");
                }

        }

        @GetMapping("/type-beneficiaires/byLibelleOne")
        public ResponseEntity<TypeBeneficiaireDTO> getTypeBeneficiairesByLibelleGetOne(
                        Long structureId,
                        String motCles) {
                log.debug("REST request to get a page of typeBeneficiaires By Strucure Id {}: ", structureId);
                // Epuration des critères de recherches
                motCles = motCles.trim();
                TypeBeneficiaireDTO page = typeBeneficiaireService.findByLibelle(
                                structureId,
                                motCles).get();
                return ResponseEntity.ok().body(page);
        }

        /**
         * GET /type-beneficiaires/type-structure : get all typeBeneficiaires by
         * typeStructureId.
         *
         * @param typeStructureId id du TypeStructure
         * @return the ResponseEntity with status 200 (OK) and the list of
         *         typeBeneficiaires in body
         */
        @GetMapping("/type-beneficiaires/type-structure")
        public List<TypeBeneficiaireDTO> getTypeBeneficiaireByTypeStructure(
                        @RequestParam(value = "typeStructureId") Long typeStructureId) {
                log.debug("REST request to get List of TypeBeneficiaire by TypeStructure");
                return typeBeneficiaireService.findTypeBeneficiaireByTypeStructure(typeStructureId);
        }

        // ---------------------------------- Méthodes pour la facturation de l'UDAM au
        // niveau de SITFAC -----------------------------------------------------------
        // //

        /**
         * GET /type-beneficiaires/code-structure : get all typeBeneficiaires by
         * codeStructure.
         *
         * @param prestataireId code de la Structure
         * @return the ResponseEntity with status 200 (OK) and the list of
         *         typeBeneficiaires in body
         */

        @GetMapping("/type-beneficiaires/code-structure")
        public StructureTypeBeneficiaireDto getTypeBeneficiaireByCodeStructure(
                        @RequestParam(value = "prestataireId") Long prestataireId) {

                StructureTypeBeneficiaireDto structureTypeBeneficiaireDto = new StructureTypeBeneficiaireDto();

                try {

                        RestTemplate restTemplate = new RestTemplate();
                        HttpHeaders headers = new HttpHeaders();
                        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add(AUTHORIZATION_HEADER, bearerToken);
                        log.info("TOKEN TOKEN ------------------------ : {}", bearerToken);

                        HttpEntity<StructureDTO> requestEntityStructure = new HttpEntity<>(headers);

                        log.info("getRestUrlAdmin() ------------------------ : {}",
                                        this.applicationProperties.getRestUrlAdmin());

                        HttpEntity<StructureDTO> responseEntityStructure = restTemplate.exchange(
                                        this.applicationProperties.getRestUrlAdmin() + "/api/structures/code-structure",
                                        HttpMethod.GET,
                                        requestEntityStructure,
                                        StructureDTO.class);

                        log.info("getRestUrlAdmin() responseEntityStructure------------------------ : {}",
                                        responseEntityStructure);
                        StructureDTO structureDTO = responseEntityStructure.getBody();
                        structureTypeBeneficiaireDto.setStructure(structureDTO);

                        HttpEntity<CategorieTBDTO> responseEntityCategorie = restTemplate.exchange(
                                        this.applicationProperties.getRestUrlAdmin()
                                                        + "/api/categoriesTBByCode/INITIATIVE",

                                        HttpMethod.GET,
                                        requestEntityStructure,
                                        CategorieTBDTO.class);

                        CategorieTBDTO categorieTBDTO = responseEntityCategorie.getBody();

                        log.info("getRestUrlAdmin() categorie ------------------------ : {}",
                                        categorieTBDTO);

                        List<TypeBeneficiaireDTO> typeBeneficiaires = typeBeneficiaireService
                                        .findTypeBeneficiaireByIdCattb(categorieTBDTO.getId());

                        log.info("getRestUrlAdmin() typeBeneficiaires ------------------------ : {}",
                                        typeBeneficiaires);

                        structureTypeBeneficiaireDto.setTypeBeneficiaires(typeBeneficiaires);

                        Optional<ConventionDTO> convention = conventionService
                                        .findConventionInitiativeGratuiteByPrestataire(prestataireId,
                                                        structureDTO.getId());
                        if (convention.isPresent()) {
                                structureTypeBeneficiaireDto.setConvention(convention.get());
                        }
                        return structureTypeBeneficiaireDto;

                } catch (Exception e) {
                        throw new BadRequestAlertException("ERREUR_LISTE_TYPEBENEFICIAIRES", ENTITY_NAME,
                                        "Une erreur est survenue lors de la récupération de la liste des types de bénéficiaire.");
                }

        }

        /*
         * public StructureTypeBeneficiaireDto getTypeBeneficiaireByCodeStructure(
         * 
         * @RequestParam(value = "prestataireId") Long prestataireId) {
         * log.debug("REST request to get List of TypeBeneficiaire by CodeStructure.");
         * StructureTypeBeneficiaireDto structureTypeBeneficiaireDto = new
         * StructureTypeBeneficiaireDto();
         * 
         * try {
         * 
         * RestTemplate restTemplate = new RestTemplate();
         * HttpHeaders headers = new HttpHeaders();
         * String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
         * headers.setContentType(MediaType.APPLICATION_JSON);
         * headers.add(AUTHORIZATION_HEADER, bearerToken);
         * log.info("TOKEN TOKEN ------------------------ : {}", bearerToken);
         * 
         * HttpEntity<StructureDTO> requestEntityStructure = new HttpEntity<>(headers);
         * 
         * log.info("getRestUrlAdmin() ------------------------ : {}",
         * this.applicationProperties.getRestUrlAdmin());
         * 
         * HttpEntity<StructureDTO> responseEntityStructure = restTemplate.exchange(
         * this.applicationProperties.getRestUrlAdmin() +
         * "/api/structures/code-structure",
         * HttpMethod.GET,
         * requestEntityStructure,
         * StructureDTO.class);
         * StructureDTO structureDTO = responseEntityStructure.getBody();
         * structureTypeBeneficiaireDto.setStructure(structureDTO);
         * List<TypeBeneficiaireDTO> typeBeneficiaires = typeBeneficiaireService
         * .findTypeBeneficiaireByTypeStructure(structureDTO.getType().getId());
         * structureTypeBeneficiaireDto.setTypeBeneficiaires(typeBeneficiaires);
         * 
         * Optional<ConventionDTO> convention = conventionService
         * .findConventionInitiativeGratuiteByPrestataire(prestataireId,
         * structureDTO.getId());
         * if (convention.isPresent()) {
         * structureTypeBeneficiaireDto.setConvention(convention.get());
         * }
         * return structureTypeBeneficiaireDto;
         * 
         * } catch (Exception e) {
         * throw new BadRequestAlertException("ERREUR_LISTE_TYPEBENEFICIAIRES",
         * ENTITY_NAME,
         * "Une erreur est survenue lors de la récupération de la liste des types de bénéficiaire."
         * );
         * }
         * 
         * }
         */

        /**
         * GET /type-beneficiaires/type-structure/infos : get all typeBeneficiaires by
         * typeStructureId.
         *
         * @param typeStructureId id du TypeStructure
         * @return the ResponseEntity with status 200 (OK) and the list of
         *         typeBeneficiaires in body
         */
        @GetMapping("/type-beneficiaires/type-structure/infos")
        public List<TypeBeneficiaire> getInfosTypeBeneficiaireByTypeStructure(
                        @RequestParam(value = "typeStructureId") Long typeStructureId,
                        @RequestParam(value = "codeRegime") String codeRegime) {
                log.debug("REST request to get List of TypeBeneficiaire by TypeStructure");
                RestTemplate restTemplate = new RestTemplate();
                HttpHeaders headers = new HttpHeaders();
                String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.add(AUTHORIZATION_HEADER, bearerToken);
                log.info("TOKEN TOKEN ------------------------ : {}", bearerToken);

                HttpEntity<CategorieTBDTO> requestEntityStructure = new HttpEntity<>(headers);

                log.info("getRestUrlAdmin() ------------------------ : {}",
                                this.applicationProperties.getRestUrlAdmin());
                log.debug("REST request to get List of TypeBeneficiaire by TypeStructure");
                List<TypeBeneficiaire> page = typeBeneficiaireService
                                .findInfosTypeBeneficiaireByTypeStructure(typeStructureId, codeRegime);

                for (int i = 0; i < page.size(); i++) {
                        log.debug("REST request", (page.get(i).getCategorieTBId()));
                        if (page.get(i).getCategorieTBId() != null) {
                                try {

                                        HttpEntity<CategorieTBDTO> responseEntityStructure = restTemplate.exchange(
                                                        this.applicationProperties.getRestUrlAdmin()
                                                                        + "/api/categoriesTB/"
                                                                        + page.get(i).getCategorieTBId(),
                                                        HttpMethod.GET,
                                                        requestEntityStructure,
                                                        CategorieTBDTO.class);
                                        CategorieTBDTO categorieTBDTO = responseEntityStructure.getBody();

                                        page.get(i).setCategorieTB(categorieTBDTO);

                                } catch (Exception e) {
                                        throw new BadRequestAlertException("ERREUR_LISTE_CATEGORIETB", ENTITY_NAME,
                                                        "Une erreur est survenue lors de la récupération de la liste des catégories de types de bénéficiaire.");
                                }

                        }
                }
                log.debug("pageeeeeeeeeeeee:{}", page);
                return page;

        }

        /**
         * GET /type-beneficiaires/id-structure : get all typeBeneficiaires by
         * StructureId.
         *
         * @param StructureId id de la Structure
         * @return the ResponseEntity with status 200 (OK) and the list of
         *         typeBeneficiaires in body
         */
        @GetMapping("/type-beneficiaires/byStructureId")
        public List<TypeBeneficiaireDTO> getTypeBeneficiairesByStructureId(
                        @RequestParam(value = "structureId") Long structureId) {
                log.debug("REST request to get List of TypeBeneficiaire by structureId");
                return typeBeneficiaireService.getTypeBeneficiairesByStructureId(structureId);
        }

        /**
         * GET /type-beneficiaires/id-categorie : get all typeBeneficiaires by
         * categorieTBid.
         *
         * @param StructureId id de la Structure
         * @return the ResponseEntity with status 200 (OK) and the list of
         *         typeBeneficiaires in body
         */
        @GetMapping("/type-beneficiaires/categorieTBId")
        public List<TypeBeneficiaireDTO> getTypeBeneficiairesByCategorieTBId(

                        @RequestParam(value = "categorieTBId") Long categorieTBId) {
                log.debug("REST request to get List of TypeBeneficiaire by categorieTBId");
                return typeBeneficiaireService.getTypeBeneficiairesByCategorieTBId(categorieTBId);
        }

        /**
         *
         * @param StructureId id de la Structure
         * @return the ResponseEntity with status 200 (OK) and the list of
         *         typeBeneficiaires in body
         */
        @GetMapping("/type-beneficiaires/categorie")
        public List<TypeBeneficiaireDTO> getTypeBeneficiairesByCategorie(
                        @RequestParam(value = "structureId") Long structureId,
                        @RequestParam(value = "codeCategorie") String codeCategorie) {
                RestTemplate restTemplate = new RestTemplate();
                HttpHeaders headers = new HttpHeaders();
                String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.add(AUTHORIZATION_HEADER, bearerToken);

                HttpEntity<CategorieTBDTO> requestEntity = new HttpEntity<>(headers);

                /*
                 * HttpEntity<CategorieTBDTO> responseEntityBenef = restTemplate.exchange(
                 * this.applicationProperties.getRestUrlGestudam() + "/api/categoriesTBByCode/"
                 * + codeCategorie,
                 * HttpMethod.GET, requestEntity, CategorieTBDTO.class);
                 */

                HttpEntity<CategorieTBDTO> responseEntityBenef = restTemplate.exchange(
                                this.applicationProperties.getRestUrlAdmin() + "/api/categoriesTBByCode/"
                                                + codeCategorie,
                                HttpMethod.GET, requestEntity, CategorieTBDTO.class);
                return typeBeneficiaireService.getTypeBeneficiairesByCategorie(structureId,
                                responseEntityBenef.getBody().getId());

        }

        @GetMapping("/type-beneficiaires/gratuit")
        public Optional<TypeBeneficiaireDTO> getTypeBeneficiairesByGratuit(
                        @RequestParam(value = "code") String code) {
                return typeBeneficiaireService.findByCodee(code);
        }

}
