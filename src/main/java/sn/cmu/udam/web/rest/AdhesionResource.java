package sn.cmu.udam.web.rest;

import java.net.URI;
import java.net.URISyntaxException;
import java.time.Instant;
import java.util.*;
import javax.servlet.http.HttpServletRequest;
import javax.transaction.Transactional;
import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;


import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;


import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import org.springframework.web.util.UriComponentsBuilder;

import sn.cmu.udam.config.ApplicationProperties;
import sn.cmu.udam.domain.Adhesion;
import sn.cmu.udam.domain.Convention;
import sn.cmu.udam.domain.enumeration.Sexe;
import sn.cmu.udam.repository.AdhesionRepository;
import sn.cmu.udam.security.jwt.TokenProvider;
import sn.cmu.udam.service.*;
import sn.cmu.udam.service.dto.*;
import sn.cmu.udam.web.rest.errors.BadRequestAlertException;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.ZonedDateTime;
import java.time.LocalDate;

import java.time.ZoneId;
import java.util.Date;
import org.springframework.web.util.UriUtils;
import java.nio.charset.StandardCharsets;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
/**
 * REST controller for managing {@link sn.cmu.udam.domain.Adhesion}.
 */
@RestController
@RequestMapping("/api")
public class AdhesionResource {

private final Logger log = LoggerFactory.getLogger(AdhesionResource.class);

private static final String ENTITY_NAME = "udamAdhesion";

private static final String URL_FINANCE = "http://localhost:6061/";

private static final String REST_URI_FINANCE = "http://localhost:6061/api/operations";

private static final String REST_URI_NATUREOPERATION = "http://localhost:6061/api/nature-operations/codeNature/";

private static final String REST_URI_ADMIN = "http://localhost:8081/api/structures/details";

private static final String REST_URI_ADMIN2 = "http://localhost:8081/api/serviceoffert-prestations/services";

private static final String REST_URI_ADMIN3 = "http://localhost:8081/api/serviceoffert-medicaments/services";

private static final String REST_URI_BASE_ADMIN = "http://localhost:8081";

private final String AUTH_URL = "https://www.dgas-sn.org:9130/authenticate";
private final String DATA_URL = "https://www.dgas-sn.org:9130";


@Value("${jhipster.clientApp.name}")
private String applicationName;

private final AdhesionService adhesionService;
private TitulaireDTO titulaireBG = new TitulaireDTO();
private AdhesionDTO adhesionDTOBG = new AdhesionDTO();
// Pour DGAS
private TitulaireDTO titulaireDGAS = new TitulaireDTO();
private AdhesionDTO adhesionDTODGAS = new AdhesionDTO();

private final AdhesionRepository adhesionRepository;
private final RelationService relationService;
private final CotisationService cotisationService;
private final BeneficiaireService beneficiaireService;
private final TransfertService transfertService;
private final TitulaireService titulaireService;
private final TypeBeneficiaireService typeBeneficiaireService;
private final TypeBeneficiairePaquetSoinService paquetSoinsTypeBeneficiaireService;
private final ConventionForfaitService conventionForfaitService;
private final ConventionPaquetBenService conventionPaquetBenService;
private final PaquetSoinUnitePrestationService paquetSoinUnitePrestationService;
private final ForfaitService forfaitService;
private  AdhesionDTO  adhesionOffline ;


    int s;

    @Autowired
    private HttpServletRequest request;

    @Autowired
    private ApplicationProperties applicationProperties;

    @Autowired
    private TokenProvider tokenProvider;

    public static final String AUTHORIZATION_HEADER = "Authorization";

    // public int AdhesionDTO.getNbrMembre();

    public AdhesionResource(
            AdhesionService adhesionService,
            AdhesionRepository adhesionRepository,
            RelationService relationService,
            CotisationService cotisationService,
            BeneficiaireService beneficiaireService,
            TransfertService transfertService,
            TitulaireService titulaireService,
            TypeBeneficiaireService typeBeneficiaireService,
            TypeBeneficiairePaquetSoinService paquetSoinsTypeBeneficiaireService,
            ConventionForfaitService conventionForfaitService,
            ForfaitService forfaitService,
            ConventionPaquetBenService conventionPaquetBenService,
            PaquetSoinUnitePrestationService paquetSoinUnitePrestationService) {
        this.adhesionService = adhesionService;
        this.adhesionRepository = adhesionRepository;
        this.relationService = relationService;
        this.cotisationService = cotisationService;
        this.beneficiaireService = beneficiaireService;
        this.transfertService = transfertService;
        this.titulaireService = titulaireService;
        this.typeBeneficiaireService = typeBeneficiaireService;
        this.paquetSoinsTypeBeneficiaireService = paquetSoinsTypeBeneficiaireService;
        this.conventionForfaitService = conventionForfaitService;
        this.forfaitService = forfaitService;

        this.conventionPaquetBenService = conventionPaquetBenService;
        this.paquetSoinUnitePrestationService = paquetSoinUnitePrestationService;

    }

    /**
     * {@code POST  /adhesions} : Create a new adhesion.
     *
     * @param adhesionDTO the adhesionDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with
     *         bod
     *         the adhesion has already an ID.
     *         ws URISyntaxException if th
     */

    @Transactional
    @PostMapping("/adhesions")
    public ResponseEntity<AdhesionDTO> createAdhesion(@Valid @RequestBody AdhesionDTO adhesionDTO)
            throws URISyntaxException {
        log.debug("REST request to save Adhesion : {}", adhesionDTO);
        if (adhesionDTO.getId() != null) {
            throw new BadRequestAlertException("A new adhesion cannot already have an ID", ENTITY_NAME, "idexists");
        }
        // Lister la taille des adhérents
        List<BeneficiaireDTO> beneficiaires = beneficiaireService.listNbreAdherent(adhesionDTO.getStructureId());

        // Lister le nombre de population dans la structure
        List<BeneficiaireDTO> beneficiairesP = beneficiaireService.listPopulation(adhesionDTO.getStructureId());

        Instant dateCurrent = Instant.now();
        Date dateEnregistrement = new Date();
        Instant dateCreation = Instant.now();

        // Instanciation des variables pour la table cotisation

        // Instanciation des variables pour la table adhesion
        // adhesionDTO.setNbrMembreInit(adhesionDTO.getNbrMembre());
        log.debug(
                "adhesionDTO.getNbrMembre() : {}, {},{}",
                adhesionDTO.getNbrMembre(),
                adhesionDTO.getNbrAdherent(),
                adhesionDTO.getAdhesionType());
        adhesionDTO.setDateInsert(dateCurrent);
        adhesionDTO.setEstPaye(false);
        adhesionDTO.setEcritureComptable(false);
        if (adhesionDTO.getAdhesionType().trim().toUpperCase().equals("FAMILLE")) {
            adhesionDTO.setNbrMembre(1);
        }

        if (adhesionDTO.getAdhesionType().trim().toUpperCase().equals("GROUPE")) {
            if (adhesionDTO.getNbrAdherent() == null || adhesionDTO.getNbrAdherent() == 0) {
                adhesionDTO.setNbrAdherent(1);
            }
        }


        Long idRegion = adhesionDTO.getIdRegion();
        Long idDepartement = adhesionDTO.getIdDepartement();

        AdhesionDTO result = adhesionService.save(adhesionDTO);

        BeneficiaireDTO beneficiaireDTO = new BeneficiaireDTO();
        TitulaireDTO titulaireDTO = new TitulaireDTO();

        String codeAdherent = adhesionDTO.getCodeRegion() + "/" + (beneficiaires.size() + 1) + "/"
                + (beneficiairesP.size() + 1) + "/" + (1);
        if (adhesionDTO.getNbrAdherent() == null || adhesionDTO.getNbrAdherent() == 0) {
            // Ajout dans la table titulaire
            if (result.getAdhesionType().trim().toUpperCase().equals("FAMILLE")) {
                titulaireDTO.setNom(adhesionDTO.getNom());
                titulaireDTO.setPrenom(adhesionDTO.getPrenom());
                titulaireDTO.setTelephone(adhesionDTO.getTelephone());
                titulaireDTO.setAdresse(adhesionDTO.getAdresse());
                TitulaireDTO titulaire = titulaireService.save(titulaireDTO);

                beneficiaireDTO.setStatut(adhesionDTO.getStatut());
                beneficiaireDTO.setCode(codeAdherent);
                beneficiaireDTO.setNom(adhesionDTO.getNom());
                beneficiaireDTO.setPrenom(adhesionDTO.getPrenom());
                beneficiaireDTO.setAdresse(adhesionDTO.getAdresse());
                beneficiaireDTO.setTypePiece(adhesionDTO.getTypePiece());
                beneficiaireDTO.setNumeroPiece(adhesionDTO.getNumeroPiece());
                beneficiaireDTO.setDateNaissance(adhesionDTO.getDateNaissance());
                beneficiaireDTO.setLieuNaissance(adhesionDTO.getLieuNaissance());
                beneficiaireDTO.setSexe(adhesionDTO.getSexe());
                beneficiaireDTO.setEmail(adhesionDTO.getEmail());
                beneficiaireDTO.setCreatewhithadhesion(true);
                beneficiaireDTO.setTelephone(adhesionDTO.getTelephone());
                beneficiaireDTO.setDateInsert(dateCurrent);
                beneficiaireDTO.setStructureId(adhesionDTO.getStructureId());
                beneficiaireDTO.setAdherent(true);
                beneficiaireDTO.setEtat("Active");
                beneficiaireDTO.setTypeBeneficiaire(adhesionDTO.getTypeBeneficiaire());
                beneficiaireDTO.setAdhesion(result);
                beneficiaireDTO.setTitulaire(titulaire);
                beneficiaireDTO.setPhoto(adhesionDTO.getPhoto());
                beneficiaireDTO.setPhotoContentType(adhesionDTO.getPhotoContentType());
                beneficiaireDTO.setCommune(adhesionDTO.getCommune());
                beneficiaireDTO.setRelation(relationService.findByCode("LUIMEME").get());
                beneficiaireDTO.setDepartementId(idDepartement);
                beneficiaireDTO.setRegionId(idRegion);
                if (adhesionDTO.getTypeBeneficiaire().getLibelle().toUpperCase().equals("BSF")) {
                    beneficiaireDTO.setNumRNU(adhesionDTO.getNumeroRNU());
                }
                beneficiaireService.save(beneficiaireDTO);
            }

        } else {
            // generation
            for (int i = 0; i < adhesionDTO.getNbrAdherent(); i++) {

                String codeB = adhesionDTO.getCodeRegion() + "/" + (beneficiaires.size() + 1 + i) + "/"
                        + (beneficiairesP.size() + 1 + i) + "/" + (i + 1);

                // Ajout de titulaire
                TitulaireDTO titulaire = titulaireService.save(titulaireDTO);

                // String generatedStringCB = "FK1.0700.0312"+value+"." + value;
                beneficiaireDTO.setCode(codeB);
                beneficiaireDTO.setNom(null);
                beneficiaireDTO.setPrenom(null);
                beneficiaireDTO.setAdresse(null);
                beneficiaireDTO.setTypePiece(null);
                beneficiaireDTO.setNumeroPiece(null);
                beneficiaireDTO.setSexe(null);
                beneficiaireDTO.setDateNaissance(null);
                beneficiaireDTO.setLieuNaissance(null);
                beneficiaireDTO.setCreatewhithadhesion(true);
                beneficiaireDTO.setEmail(null);
                beneficiaireDTO.setTelephone(null);
                // beneficiaireDTO.setCotisation(resultCotisation);
                beneficiaireDTO.setAdhesion(result);
                beneficiaireDTO.setDateInsert(dateCurrent);
                beneficiaireDTO.setStructureId(adhesionDTO.getStructureId());
                // beneficiaireDTO.setCode(generatedStringCB);
                beneficiaireDTO.setAdherent(true);
                beneficiaireDTO.setRegionId(null);
                beneficiaireDTO.setDepartementId(null);
                if (adhesionDTO.getTypeBeneficiaire().getLibelle().toUpperCase().equals("BSF")) {
                    beneficiaireDTO.setNumRNU(adhesionDTO.getNumeroRNU());
                }
                beneficiaireDTO.setTitulaire(titulaire);

                beneficiaireDTO.setTypeBeneficiaire(adhesionDTO.getTypeBeneficiaire());
                BeneficiaireDTO benef = beneficiaireService.save(beneficiaireDTO);

            }
        }

        return ResponseEntity
                .created(new URI("/api/adhesions/" + result.getId()))
                .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME,
                        result.getId().toString()))
                .body(result);

    }

    protected TitulaireDTO createAdhesionOffline(AdhesionDTO adhesionDTO)
            throws URISyntaxException {
        log.debug("REST request to save Adhesion : {}", adhesionDTO);
        if (adhesionDTO.getId() != null) {
            throw new BadRequestAlertException("A new adhesion cannot already have an ID", ENTITY_NAME, "idexists");
        }

        Instant dateCurrent = Instant.now();
        Date dateEnregistrement = new Date();
        Instant dateCreation = Instant.now();

        // Instanciation des variables pour la table cotisation

        // Instanciation des variables pour la table adhesion
        // adhesionDTO.setNbrMembreInit(adhesionDTO.getNbrMembre());

        adhesionDTO.setDateInsert(dateCurrent);
        adhesionDTO.setEstPaye(false);
        adhesionDTO.setEcritureComptable(false);
        if (adhesionDTO.getAdhesionType().trim().toUpperCase().equals("FAMILLE")) {
            adhesionDTO.setNbrMembre(1);
        }

        if (adhesionDTO.getAdhesionType().trim().toUpperCase().equals("GROUPE")) {
            if (adhesionDTO.getNbrAdherent() == null || adhesionDTO.getNbrAdherent() == 0) {
                adhesionDTO.setNbrAdherent(1);
            }
        }

        adhesionOffline = adhesionService.save(adhesionDTO);

        TitulaireDTO titulaireDTO = new TitulaireDTO();
        TitulaireDTO titulaire = null;

        if (adhesionDTO.getNbrAdherent() == null || adhesionDTO.getNbrAdherent() == 0) {
            // Ajout dans la table titulaire
            if (adhesionOffline.getAdhesionType().trim().toUpperCase().equals("FAMILLE")) {
                titulaireDTO.setNom(adhesionDTO.getNom());
                titulaireDTO.setPrenom(adhesionDTO.getPrenom());

                titulaireDTO.setAdresse(adhesionDTO.getAdresse());
                titulaireDTO.setTelephone(adhesionDTO.getTelephone());
                titulaireDTO.setAdresse(adhesionDTO.getAdresse());
                titulaire = titulaireService.save(titulaireDTO);

            }

        }

        /*
         * if (adhesionOffline.getAdhesionType().trim().toUpperCase().equals("GROUPE")){
         * String nom = "Titulaire de " + adhesionDTO.getNom();
         * //String nom = "Titulaire de " + adhesionDTO.getNom();
         * titulaireDTO.setNom(nom);
         * titulaireDTO.setPrenom(nom);
         *
         * titulaireDTO.setAdresse(null);
         * titulaireDTO.setTelephone(null);
         * // titulaireDTO.setAdresse(adhesionDTO.getAdresse());
         * titulaire = titulaireService.save(titulaireDTO);
         * }
         */

        return titulaire;

    }

    protected AdhesionDTO createAdhesiongroupeOffline(AdhesionDTO adhesionDTO)
            throws URISyntaxException {
        log.debug("REST request to save Adhesion : {}", adhesionDTO);
        adhesionDTO.setId(null);
        if (adhesionDTO.getId() != null) {
            throw new BadRequestAlertException("A new adhesion cannot already have an ID", ENTITY_NAME, "idexists");
        }

        Instant dateCurrent = Instant.now();
        Date dateEnregistrement = new Date();
        Instant dateCreation = Instant.now();

        // Instanciation des variables pour la table cotisation

        // Instanciation des variables pour la table adhesion
        // adhesionDTO.setNbrMembreInit(adhesionDTO.getNbrMembre());

        adhesionDTO.setDateInsert(dateCurrent);
        adhesionDTO.setEstPaye(false);
        adhesionDTO.setEcritureComptable(false);

        if (adhesionDTO.getAdhesionType().trim().toUpperCase().equals("GROUPE")) {
            if (adhesionDTO.getNbrAdherent() == null || adhesionDTO.getNbrAdherent() == 0) {
                adhesionDTO.setNbrAdherent(0);
            }
        }

        adhesionOffline = adhesionService.save(adhesionDTO);

        return adhesionOffline;

    }

@Transactional
public ResponseEntity<AdhesionDTO> createAdhesionGroupeBG(AdhesionDTO adhesionDTO, BeneficiaireDTO beneficiaireDTOs)
    throws URISyntaxException {

    Instant dateCurrent = Instant.now();
    Date dateEnregistrement = new Date();
    Instant dateCreation = Instant.now();

    if (adhesionDTO.getId() != null) {
        throw new BadRequestAlertException("A new adhesion cannot already have an ID", ENTITY_NAME, "idexists");
    }
    // Lister la taille des adhérents
    List<BeneficiaireDTO> beneficiaires = beneficiaireService.listNbreAdherent(adhesionDTO.getStructureId());

    // Lister le nombre de population dans la structure
    List<BeneficiaireDTO> beneficiairesP = beneficiaireService.listPopulation(adhesionDTO.getStructureId());

    // Instanciation des variables pour la table cotisation

    // Instanciation des variables pour la table adhesion
    // adhesionDTO.setNbrMembreInit(adhesionDTO.getNbrMembre());

    adhesionDTO.setDateInsert(dateCurrent);
    adhesionDTO.setEstPaye(false);
    adhesionDTO.setEcritureComptable(false);

  //  if (adhesionDTO.getAdhesionType().trim().toUpperCase().equals("GROUPE")) {
        if (adhesionDTO.getNbrAdherent() == null || adhesionDTO.getNbrAdherent() == 0) {
            adhesionDTO.setNbrAdherent(1);
        }
  //  }

    AdhesionDTO result = adhesionService.save(adhesionDTO);
    this.adhesionDTOBG = result;
    BeneficiaireDTO beneficiaireDTO = new BeneficiaireDTO();
    TitulaireDTO titulaireDTO = new TitulaireDTO();

    String codeAdherent = adhesionDTO.getCodeRegion() + "/" + (beneficiaires.size() + 1) + "/"
        + (beneficiairesP.size() + 1) + "/" + (1);
    if (adhesionDTO.getNbrAdherent() != null) {

        for (int i = 0; i < adhesionDTO.getNbrAdherent(); i++) {
            // generation aleatoire de nombre

            // Ajout de titulaire
            titulaireDTO.setNom(adhesionDTO.getNom());
            titulaireDTO.setPrenom(adhesionDTO.getPrenom());
            titulaireDTO.setAdresse(adhesionDTO.getAdresse());
            titulaireDTO.setTelephone(adhesionDTO.getTelephone());
            this.titulaireBG = titulaireService.save(titulaireDTO);

            beneficiaireDTO.setStatut(adhesionDTO.getStatut());
            beneficiaireDTO.setCode(codeAdherent);
            beneficiaireDTO.setNom(adhesionDTO.getNom());
            beneficiaireDTO.setPrenom(adhesionDTO.getPrenom());
            beneficiaireDTO.setAdresse(adhesionDTO.getAdresse());
            beneficiaireDTO.setTypePiece(adhesionDTO.getTypePiece());
            beneficiaireDTO.setNumeroPiece(adhesionDTO.getNumeroPiece());
            beneficiaireDTO.setDateNaissance(adhesionDTO.getDateNaissance());
            beneficiaireDTO.setLieuNaissance(adhesionDTO.getLieuNaissance());
            beneficiaireDTO.setSexe(adhesionDTO.getSexe());
            beneficiaireDTO.setEmail(adhesionDTO.getEmail());
            beneficiaireDTO.setCreatewhithadhesion(true);
            beneficiaireDTO.setTelephone(adhesionDTO.getTelephone());
            beneficiaireDTO.setDateInsert(dateCurrent);
            beneficiaireDTO.setStructureId(adhesionDTO.getStructureId());
            beneficiaireDTO.setAdherent(true);
            beneficiaireDTO.setEtat("Active");
            beneficiaireDTO.setTypeBeneficiaire(adhesionDTO.getTypeBeneficiaire());
            beneficiaireDTO.setAdhesion(result);
            beneficiaireDTO.setTitulaire(titulaireBG);
            beneficiaireDTO.setPhoto(adhesionDTO.getPhoto());
            beneficiaireDTO.setPhotoContentType(adhesionDTO.getPhotoContentType());
            beneficiaireDTO.setCommune(beneficiaireDTOs.getCommune());
            beneficiaireDTO.setRelation(relationService.findByCode("LUIMEME").get());

            beneficiaireDTO.setRegionId(adhesionDTO.getIdRegion());
            beneficiaireDTO.setDepartementId(adhesionDTO.getIdDepartement());
            if (adhesionDTO.getTypeBeneficiaire().getLibelle().toUpperCase().equals("BSF")) {
                beneficiaireDTO.setNumRNU(adhesionDTO.getNumeroRNU());
            }
            BeneficiaireDTO resultBen = beneficiaireService.save(beneficiaireDTO);

        }
    }

    return ResponseEntity
        .created(new URI("/api/adhesions/" + result.getId()))
        .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME,
            result.getId().toString()))
        .body(result);

}
    // Parainage avec nbre de membre connus
    public ResponseEntity<AdhesionDTO> createAdhesionGroupeBGPar(AdhesionDTO adhesionDTO, List<BeneficiaireDTO> beneficiaireDTOs)
        throws URISyntaxException {

        Instant dateCurrent = Instant.now();

        if (adhesionDTO.getId() != null) {
            throw new BadRequestAlertException("A new adhesion cannot already have an ID", ENTITY_NAME, "idexists");
        }

        adhesionDTO.setDateInsert(dateCurrent);
        adhesionDTO.setEstPaye(false);
        adhesionDTO.setEcritureComptable(false);

        if (adhesionDTO.getNbrAdherent() == null || adhesionDTO.getNbrAdherent() == 0) {
            adhesionDTO.setNbrAdherent(1);
        }

        AdhesionDTO result = adhesionService.save(adhesionDTO);
        this.adhesionDTOBG = result;

        List<BeneficiaireDTO> beneficiairesExistants = beneficiaireService.listNbreAdherent(adhesionDTO.getStructureId());
        List<BeneficiaireDTO> populationExistante = beneficiaireService.listPopulation(adhesionDTO.getStructureId());

        int nbAdherentsAvant = beneficiairesExistants.size();
        int nbPopulationAvant = populationExistante.size();

        TitulaireDTO titulairePrincipal = null;
        int compteurAdherent = nbAdherentsAvant;

        for (int i = 0; i < beneficiaireDTOs.size(); i++) {
            BeneficiaireDTO b = new BeneficiaireDTO();
            BeneficiaireDTO incoming = beneficiaireDTOs.get(i);

            boolean isAdherent = incoming.isAdherent();
            int totalPopulation = nbPopulationAvant + i + 1;

            int codeAdherentNum;
            int rangFamille;

            if ("GROUPE".equalsIgnoreCase(adhesionDTO.getAdhesionType())) {
                compteurAdherent++;
                codeAdherentNum = compteurAdherent;
                rangFamille = 1;
            } else {
                // FAMILLE : tous les membres partagent le même numéro d’adhérent
                codeAdherentNum = nbAdherentsAvant + 1;
                rangFamille = isAdherent ? 1 : i + 1;
            }

            String codeAdherent = adhesionDTO.getCodeRegion() + "/" + codeAdherentNum + "/" + totalPopulation + "/" + rangFamille;

            TitulaireDTO titulaireDTO;

            if ("GROUPE".equalsIgnoreCase(adhesionDTO.getAdhesionType()) || isAdherent) {
                titulaireDTO = new TitulaireDTO();
                titulaireDTO.setNom(incoming.getNom());
                titulaireDTO.setPrenom(incoming.getPrenom());
                titulaireDTO.setAdresse(incoming.getAdresse());
                titulaireDTO.setTelephone(incoming.getTelephone());
                titulaireDTO = titulaireService.save(titulaireDTO);

                if (!"GROUPE".equalsIgnoreCase(adhesionDTO.getAdhesionType()) && i == 0) {
                    titulairePrincipal = titulaireDTO;
                }
            } else {
                titulaireDTO = titulairePrincipal;
            }

            b.setCode(codeAdherent);
            b.setNom(incoming.getNom());
            b.setPrenom(incoming.getPrenom());
            b.setAdresse(incoming.getAdresse());
            b.setTypePiece(incoming.getTypePiece());
            b.setNumeroPiece(incoming.getNumeroPiece());
            b.setDateNaissance(incoming.getDateNaissance());
            b.setLieuNaissance(incoming.getLieuNaissance());
            b.setSexe(incoming.getSexe());
            b.setEmail(incoming.getEmail());
            b.setCreatewhithadhesion(true);
            b.setTelephone(incoming.getTelephone());
            b.setDateInsert(dateCurrent);
            b.setStructureId(adhesionDTO.getStructureId());
            b.setAdherent(isAdherent);
            b.setEtat("Active");
            b.setTypeBeneficiaire(adhesionDTO.getTypeBeneficiaire());
            b.setAdhesion(result);
            b.setTitulaire(titulaireDTO);
            b.setPhoto(incoming.getPhoto());
            b.setPhotoContentType(incoming.getPhotoContentType());
            b.setCommune(incoming.getCommune());
            b.setRelation(relationService.findByCode("LUIMEME").orElse(null));
            b.setRegionId(adhesionDTO.getIdRegion());
            b.setDepartementId(adhesionDTO.getIdDepartement());

            if ("BSF".equalsIgnoreCase(adhesionDTO.getTypeBeneficiaire().getLibelle())) {
                b.setNumRNU(adhesionDTO.getNumeroRNU());
            }

            beneficiaireService.save(b);
        }

        return ResponseEntity
            .created(new URI("/api/adhesions/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
            .body(result);
    }


    @Transactional
    public ResponseEntity<AdhesionDTO> createAdhesionGroupeDGAS(AdhesionDTO adhesionDTO, BeneficiaireDTO beneficiaireDTOs)
        throws URISyntaxException {

        Instant dateCurrent = Instant.now();
        Date dateEnregistrement = new Date();
        Instant dateCreation = Instant.now();

        RestTemplate restTemplates = new RestTemplate();
        HttpHeaders headerss = new HttpHeaders();
        String bearerTokens = request.getHeader(AUTHORIZATION_HEADER);
        headerss.set("Accept", "application/json");
        headerss.add(AUTHORIZATION_HEADER, bearerTokens);
        HttpEntity entitys = new HttpEntity(headerss);
        String strucUrl = this.applicationProperties.getRestUrlAdmin() + "/api/structures/codecsu?code=CSU";
        Long strucId = restTemplates.exchange(
            strucUrl,
            HttpMethod.GET,
            new HttpEntity<>(headerss),
            Long.class
        ).getBody();

        if (adhesionDTO.getId() != null) {
            throw new BadRequestAlertException("A new adhesion cannot already have an ID", ENTITY_NAME, "idexists");
        }

        List<BeneficiaireDTO> beneficiaires = beneficiaireService.listNbreAdherent(adhesionDTO.getStructureId());
        List<BeneficiaireDTO> beneficiairesP = beneficiaireService.listPopulation(adhesionDTO.getStructureId());
        adhesionDTO.setDateInsert(dateCurrent);
        adhesionDTO.setEstPaye(true);
        adhesionDTO.setEcritureComptable(true);

        if (adhesionDTO.getNbrAdherent() == null || adhesionDTO.getNbrAdherent() == 0) {
            adhesionDTO.setNbrAdherent(1);
        }

        LocalDate today = LocalDate.now();
        adhesionDTO.setDateDebutc(today);
        adhesionDTO.setDateFinc(today.plusYears(100));

        AdhesionDTO result = adhesionService.save(adhesionDTO);
        this.adhesionDTODGAS = result;

        String codeAdherent = adhesionDTO.getCodeRegion() + "/" + (beneficiaires.size() + 1) + "/" + (beneficiairesP.size() + 1) + "/" + (1);

        if (adhesionDTO.getNbrAdherent() != null) {
            for (int i = 0; i < adhesionDTO.getNbrAdherent(); i++) {

                // Ajout de titulaire
                TitulaireDTO titulaireDTO = new TitulaireDTO();
                titulaireDTO.setNom(adhesionDTO.getNom());
                titulaireDTO.setPrenom(adhesionDTO.getPrenom());
                titulaireDTO.setAdresse(adhesionDTO.getAdresse());
                titulaireDTO.setTelephone(adhesionDTO.getTelephone());
                this.titulaireDGAS = titulaireService.save(titulaireDTO);

                BeneficiaireDTO beneficiaireDTO = new BeneficiaireDTO();
                beneficiaireDTO.setStatut(adhesionDTO.getStatut());
                beneficiaireDTO.setCode(codeAdherent);
                beneficiaireDTO.setNom(adhesionDTO.getNom());
                beneficiaireDTO.setPrenom(adhesionDTO.getPrenom());
                beneficiaireDTO.setAdresse(adhesionDTO.getAdresse());
                beneficiaireDTO.setTypePiece(adhesionDTO.getTypePiece());
                beneficiaireDTO.setNumeroPiece(adhesionDTO.getNumeroPiece());
                beneficiaireDTO.setDateNaissance(adhesionDTO.getDateNaissance());
                beneficiaireDTO.setLieuNaissance(adhesionDTO.getLieuNaissance());
                beneficiaireDTO.setSexe(adhesionDTO.getSexe());
                beneficiaireDTO.setEmail(adhesionDTO.getEmail());
                beneficiaireDTO.setCreatewhithadhesion(true);
                beneficiaireDTO.setTelephone(adhesionDTO.getTelephone());
                beneficiaireDTO.setDateInsert(dateCurrent);
                beneficiaireDTO.setStructureId(adhesionDTO.getStructureId());
                beneficiaireDTO.setAdherent(true);
                beneficiaireDTO.setEtat("Active");
                beneficiaireDTO.setTypeBeneficiaire(adhesionDTO.getTypeBeneficiaire());
                beneficiaireDTO.setAdhesion(result);
                beneficiaireDTO.setTitulaire(titulaireDGAS);
                beneficiaireDTO.setPhoto(adhesionDTO.getPhoto());
                beneficiaireDTO.setPhotoContentType(adhesionDTO.getPhotoContentType());
                beneficiaireDTO.setCommune(beneficiaireDTOs.getCommune());
              //  beneficiaireDTO.setRelation(relationService.findByCode("LUIMEME").get());
                beneficiaireDTO.setDateDebutc(today);
                beneficiaireDTO.setDateFinc(today.plusYears(100));
                beneficiaireDTO.setRegionId(adhesionDTO.getIdRegion());
                beneficiaireDTO.setDepartementId(adhesionDTO.getIdDepartement());
                beneficiaireDTO.setNumeroCsu(adhesionDTO.getReference());

                if ("BSF".equalsIgnoreCase(adhesionDTO.getTypeBeneficiaire().getLibelle())) {
                    beneficiaireDTO.setNumRNU(adhesionDTO.getNumeroRNU());
                }

                BeneficiaireDTO resultBen = beneficiaireService.save(beneficiaireDTO);

                // Création de la cotisation
                try {
                    RestTemplate restTemplate = new RestTemplate();
                    HttpHeaders headers = new HttpHeaders();
                    OperationDTO usrdto = null;

                    NatureOperationDTO natureOperationDTO = new NatureOperationDTO();
                    natureOperationDTO.setCode("NP004");
                    natureOperationDTO.setSens("ENTREE");
                    natureOperationDTO.setLibelle("Cotisation pour carte égalité des chances");

                    OperationDTO operationDTO = new OperationDTO();
                    operationDTO.setMontant(0.0);
                    operationDTO.setStructureId(strucId);
                    operationDTO.setNatureOperation(natureOperationDTO);

                    LocalDate dateCotisation = LocalDate.now();
                    ZonedDateTime zonedDateTime = dateCotisation.atStartOfDay(ZoneId.systemDefault());

                    CotisationDTO cotisationDTO = new CotisationDTO();
                    cotisationDTO.setOperation(operationDTO);
                    cotisationDTO.setDateInsert(dateCotisation);
                    cotisationDTO.setDateDebut(dateCotisation);
                    cotisationDTO.setUserInsertId(cotisationDTO.getUserInsertId());
                    cotisationDTO.setBeneficiaire(resultBen);
                    cotisationDTO.setAdhesion(resultBen.getAdhesion());
                    cotisationDTO.setEstPaye(true);
                    cotisationDTO.setNbreJours(36400);
                    cotisationDTO.setDelaiObservation(0);
                    cotisationDTO.setRenouvellement(true);
                    cotisationDTO.setEcritureComptable(true);
                    cotisationDTO.setDateCotisation(dateCotisation);
                    cotisationDTO.setDateFin(cotisationDTO.getDateDebut().plusDays(36400));

                    resultBen.setDateDebutc(dateCotisation);
                    beneficiaireService.save(resultBen);

                    CotisationDTO resultCotisation = cotisationService.save(cotisationDTO);

                    if (cotisationDTO.getOperation() != null) {
                        cotisationDTO.getOperation().setSourceOperationId(resultCotisation.getId());

                        try {
                            String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add(AUTHORIZATION_HEADER, bearerToken);

                            cotisationDTO.getOperation().setTypeMoyenPaiementSelected("BANQUE");
                            cotisationDTO.getOperation().setDateOperation(zonedDateTime);
                            cotisationDTO.getOperation().setObservation("Cotisation Automatique");

                            HttpEntity<OperationDTO> entityOperationDTO = new HttpEntity<>(cotisationDTO.getOperation(), headers);
                            usrdto = restTemplate.postForObject(
                                applicationProperties.getRestUrlFinance() + "/api/operationsSunu",
                                entityOperationDTO,
                                OperationDTO.class
                            );

                            if (usrdto == null || usrdto.getId() == null) {
                                throw new Exception("Échec de la création de l'opération SUNU");
                            }

                            resultCotisation.setEcritureComptable(true);
                            cotisationService.save(resultCotisation);

                        } catch (Exception e) {
                            log.error("Erreur lors de l'appel à /api/operationsSunu : {}", e.getMessage());
                            throw new BadRequestAlertException("Erreur lors de l'enregistrement SUNU", ENTITY_NAME, "apierror");
                        }
                    }

                } catch (Exception e) {
                    log.error("Erreur lors de la création de la cotisation : {}", e.getMessage());
                    throw new BadRequestAlertException(e.getMessage(), ENTITY_NAME, "operationerror");
                }
            }
        }

        return ResponseEntity
            .created(new URI("/api/adhesions/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
            .body(result);
    }



   /* @Transactional
    public ResponseEntity<AdhesionDTO> createAdhesionGroupeDGAS(AdhesionDTO adhesionDTO, BeneficiaireDTO beneficiaireDTOs)
        throws URISyntaxException {

        Instant dateCurrent = Instant.now();
        Date dateEnregistrement = new Date();
        Instant dateCreation = Instant.now();

        if (adhesionDTO.getId() != null) {
            throw new BadRequestAlertException("A new adhesion cannot already have an ID", ENTITY_NAME, "idexists");
        }
        // Lister la taille des adhérents
        List<BeneficiaireDTO> beneficiaires = beneficiaireService.listNbreAdherent(adhesionDTO.getStructureId());

        // Lister le nombre de population dans la structure
        List<BeneficiaireDTO> beneficiairesP = beneficiaireService.listPopulation(adhesionDTO.getStructureId());

        // Instanciation des variables pour la table cotisation

        // Instanciation des variables pour la table adhesion
        // adhesionDTO.setNbrMembreInit(adhesionDTO.getNbrMembre());

        adhesionDTO.setDateInsert(dateCurrent);
        adhesionDTO.setEstPaye(true);
        adhesionDTO.setEcritureComptable(true);

        //  if (adhesionDTO.getAdhesionType().trim().toUpperCase().equals("GROUPE")) {
        if (adhesionDTO.getNbrAdherent() == null || adhesionDTO.getNbrAdherent() == 0) {
            adhesionDTO.setNbrAdherent(1);
        }
        //  }
        LocalDate today = LocalDate.now();
        adhesionDTO.setDateDebutc(today);
        adhesionDTO.setDateFinc(today.plusYears(100));

        AdhesionDTO result = adhesionService.save(adhesionDTO);
        this.adhesionDTODGAS = result;
        BeneficiaireDTO beneficiaireDTO = new BeneficiaireDTO();
        TitulaireDTO titulaireDTO = new TitulaireDTO();

        String codeAdherent = adhesionDTO.getCodeRegion() + "/" + (beneficiaires.size() + 1) + "/"
            + (beneficiairesP.size() + 1) + "/" + (1);
        if (adhesionDTO.getNbrAdherent() != null) {

            for (int i = 0; i < adhesionDTO.getNbrAdherent(); i++) {
                // generation aleatoire de nombre

                // Ajout de titulaire
                titulaireDTO.setNom(adhesionDTO.getNom());
                titulaireDTO.setPrenom(adhesionDTO.getPrenom());
                titulaireDTO.setAdresse(adhesionDTO.getAdresse());
                titulaireDTO.setTelephone(adhesionDTO.getTelephone());
                this.titulaireDGAS = titulaireService.save(titulaireDTO);

                beneficiaireDTO.setStatut(adhesionDTO.getStatut());
                beneficiaireDTO.setCode(codeAdherent);
                beneficiaireDTO.setNom(adhesionDTO.getNom());
                beneficiaireDTO.setPrenom(adhesionDTO.getPrenom());
                beneficiaireDTO.setAdresse(adhesionDTO.getAdresse());
                beneficiaireDTO.setTypePiece(adhesionDTO.getTypePiece());
                beneficiaireDTO.setNumeroPiece(adhesionDTO.getNumeroPiece());
                beneficiaireDTO.setDateNaissance(adhesionDTO.getDateNaissance());
                beneficiaireDTO.setLieuNaissance(adhesionDTO.getLieuNaissance());
                beneficiaireDTO.setSexe(adhesionDTO.getSexe());
                beneficiaireDTO.setEmail(adhesionDTO.getEmail());
                beneficiaireDTO.setCreatewhithadhesion(true);
                beneficiaireDTO.setTelephone(adhesionDTO.getTelephone());
                beneficiaireDTO.setDateInsert(dateCurrent);
                beneficiaireDTO.setStructureId(adhesionDTO.getStructureId());
                beneficiaireDTO.setAdherent(true);
                beneficiaireDTO.setEtat("Active");
                beneficiaireDTO.setTypeBeneficiaire(adhesionDTO.getTypeBeneficiaire());
                beneficiaireDTO.setAdhesion(result);
                beneficiaireDTO.setTitulaire(titulaireBG);
                beneficiaireDTO.setPhoto(adhesionDTO.getPhoto());
                beneficiaireDTO.setPhotoContentType(adhesionDTO.getPhotoContentType());
                beneficiaireDTO.setCommune(beneficiaireDTOs.getCommune());
                beneficiaireDTO.setRelation(relationService.findByCode("LUIMEME").get());
                beneficiaireDTO.setDateDebutc(today);
                beneficiaireDTO.setDateFinc(today.plusYears(100));

                beneficiaireDTO.setRegionId(adhesionDTO.getIdRegion());
                beneficiaireDTO.setDepartementId(adhesionDTO.getIdDepartement());
                if (adhesionDTO.getTypeBeneficiaire().getLibelle().toUpperCase().equals("BSF")) {
                    beneficiaireDTO.setNumRNU(adhesionDTO.getNumeroRNU());
                }
                BeneficiaireDTO resultBen = beneficiaireService.save(beneficiaireDTO);

            }
        }

        return ResponseEntity
            .created(new URI("/api/adhesions/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME,
                result.getId().toString()))
            .body(result);

    }*/


    @PutMapping("/adhesions/{id}")
    public ResponseEntity<AdhesionDTO> updateAdhesion(
            @PathVariable(value = "id", required = false) final Long id,
            @Valid @RequestBody AdhesionDTO adhesionDTO
    // @Valid @RequestBody AdhesionOperationDto adhesionOperationDto
    ) throws URISyntaxException {
        log.debug("REST request to update Adhesion : {}, {}", id, adhesionDTO);
        if (adhesionDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, adhesionDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!adhesionRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }
        if (adhesionDTO.getNbrMembre() <= 0) {
            throw new BadRequestAlertException(
                    "Le nombre de membres ne doit pas etre inférieur ou égal à 0",
                    ENTITY_NAME,
                    "Le nombre de membres ne doit pas etre inférieur ou égal à 0");
        } else if (adhesionDTO.getNbrAdherent() != null && adhesionDTO.getNbrMembre() < adhesionDTO.getNbrAdherent()) {
            throw new BadRequestAlertException(
                    "Le nombre de bénéficiaire doit être superieure au nombre d'adhérent",
                    ENTITY_NAME,
                    "Le nombre de bénéficiaire doit être superieure au nombre d'adhérent");
        } else if (adhesionDTO.getNbrAdherent() != null && adhesionDTO.getNbrAdherent() <= 0) {
            throw new BadRequestAlertException(
                    "Le nombre d'adhérents ne doit pas être null",
                    ENTITY_NAME,
                    "Le nombre d'adhérents ne doit pas être inferieur ou égal à zéro ");
        }

        BeneficiaireDTO beneficiaireDTO = new BeneficiaireDTO();

        Instant dateCurrent = Instant.now();
        adhesionDTO.setDateUpdate(dateCurrent);
        // Controle sur le nombre de membres pour sa modification par rapport aux
        // membres dèja enrégistrés

        /*
         * if (adhesionDTO.getNbrMembre() < adhesionDTO.getNbrMembreInsert()) {
         * throw new BadRequestAlertException(
         * "Le nombre de membre ne doit pas etre inférieur au nombre dèja enrégistré",
         * ENTITY_NAME,
         * "Le nombre de  membre ne doit pas etre inférieur au nombre dèja enrégistré");
         * }
         */

        // Lister l'ensemble des adherents d'une adhesion
        Long nbBeneficiairesByAdesion = beneficiaireService.getNbreAdherentByAdhesion(adhesionDTO.getStructureId(),
                adhesionDTO.getId());
        log.debug("REST request nbBeneficiairesByAdesion : {}", nbBeneficiairesByAdesion);
        if (adhesionDTO.getNbrAdherent() < nbBeneficiairesByAdesion) {
            throw new BadRequestAlertException(
                    "Le nombre d'adherent ne doit pas etre inférieur au nombre dèja enrégistré",
                    ENTITY_NAME,
                    "Le nombre d'adherent ne doit pas etre inférieur au nombre dèja enrégistré");
        }
        AdhesionDTO result = adhesionService.save(adhesionDTO);
        return ResponseEntity
                .ok()
                .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME,
                        adhesionDTO.getId().toString()))
                .body(result);
    }

    /**
     * {@code PATCH  /adhesions/:id} : Partial updates given fields of an existing
     * adhesion, field will ignore if it is null
     *
     * @param id          the id of the adhesionDTO to save.
     * @param adhesionDTO the adhesionDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body
     *         the updated adhesionDTO,
     *         or with status {@code 400 (Bad Request)} if the adhesionDTO is not
     *         valid,
     *         or with status {@code 404 (Not Found)} if the adhesionDTO is not
     *         found,
     *         or with status {@code 500 (Internal Server Error)} if the adhesionDTO
     *         couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/adhesions/{id}", consumes = "application/merge-patch+json")
    public ResponseEntity<AdhesionDTO> partialUpdateAdhesion(
            @PathVariable(value = "id", required = false) final Long id,
            @NotNull @RequestBody AdhesionDTO adhesionDTO) throws URISyntaxException {
        log.debug("REST request to partial update Adhesion partially : {}, {}", id, adhesionDTO);
        if (adhesionDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, adhesionDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!adhesionRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<AdhesionDTO> result = adhesionService.partialUpdate(adhesionDTO);

        return ResponseUtil.wrapOrNotFound(
                result,
                HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, adhesionDTO.getId().toString()));
    }

    /**
     * {@code GET  /adhesions} : get all the adhesions.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list
     *         of adhesions in body.
     */

    @GetMapping("/adhesions")
    public ResponseEntity<List<AdhesionDTO>> getAllAdhesions(Pageable pageable) {
        log.debug("REST request to get a page of Adhesions");
        Page<AdhesionDTO> page = adhesionService.findAll(pageable);
        HttpHeaders headers = PaginationUtil
                .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }


    @GetMapping("/adhesions/by-region")
    public ResponseEntity<List<AdhesionDTO>> getAllAdhesionsByRegion(@NotNull Long  regionId,  Pageable pageable) {
        log.debug("REST request to get a page of Adhesions");

        Page<AdhesionDTO> page = adhesionService.getAdhesionByRegion(regionId,pageable);
        HttpHeaders headers = PaginationUtil
            .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /adhesions} : get all the adhesions.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list
     *         of adhesions in body.
     */
    @GetMapping("/adhesions-familles")
    public ResponseEntity<List<AdhesionDTO>> getAllAdhesionsFamille(Pageable pageable) {
        log.debug("REST request to get a page of Adhesions");
        Page<AdhesionDTO> page = adhesionService.findAllFamille(pageable);
        HttpHeaders headers = PaginationUtil
                .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * GET /adhesions/initiative-gratuite : Get Infos by typeBeneficiaireId
     *
     * @param typeBeneficiaireId
     * @return the ResponseEntity with status 201 (Created) and with body
     *         InfosFactureIndividuelleUdamDTO
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @Transactional
    @GetMapping("/adhesions/initiative-gratuite")
    public InfosFactureIndividuelleUdamDTO getInfosInitiativeGratuite(
            @RequestParam(value = "typeBeneficiaireId") Long typeBeneficiaireId,
            @RequestParam(value = "structuretbId") Long structuretbId,
            @RequestParam(value = "structureId") Long structureId) throws URISyntaxException {
        log.debug("REST request to get Infos by typeBeneficiaireId : {}-{}-{}", typeBeneficiaireId, structuretbId,
                structureId);

        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        InfosFactureIndividuelleUdamDTO infos = new InfosFactureIndividuelleUdamDTO();

        Long prestataireId;
        // ON VA DANS ADMIN
        PrestataireDTO prestataireDTO = new PrestataireDTO();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        log.info("TOKEN TOKEN ------------------------ : {}", bearerToken);
        headers.set("Accept", "application/json");
        headers.add(AUTHORIZATION_HEADER, bearerToken);

        HttpEntity entity = new HttpEntity(headers);

        UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl(
                this.applicationProperties.getRestUrlAdmin() + "/api/prestataires/structure/" + structureId);

        HttpEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
                builder.toUriString(),
                HttpMethod.GET,
                entity,
                PrestataireDTO.class);
        prestataireDTO = responseEntityPrestataire.getBody();

        prestataireId = prestataireDTO.getId();

        log.debug("NOTRE FAMEUX PRESTATAIRE {}-{}-{}", structuretbId, structureId, prestataireId);

        Optional<Convention> convgratos = beneficiaireService.findInfosConvBeneficiaireGratuit(structuretbId,
                prestataireId);
        infos.setConventionId(convgratos.get().getId());
        infos.setStructureAffiliationId(structuretbId);
        infos.setTypeFacturation(convgratos.get().getTypeFacturation());

        infos.setTypeBeneficiaireId(typeBeneficiaireId);
        List<ConventionForfaitDTO> conventionForfaits = conventionForfaitService.getForfaitByConvention(
                infos.getConventionId());

        List<Long> forfaitIds = new ArrayList<Long>();
        for (int i = 0; i < conventionForfaits.size(); i++) {
            if (conventionForfaits.get(i) != null) {
                forfaitIds.add(conventionForfaits.get(i).getForfaitId());
            }
        }

        List<ForfaitDTO> forfaitConventionne = forfaitService.getForfaitsByIds(forfaitIds);

        for (int i = 0; i < forfaitConventionne.size(); i++) {
            // forfaitConventionnes.setForfaits(forfaitConventionne);
            infos.setForConv(forfaitConventionne);
        }

        StructureDTO structur = new StructureDTO();

        UnitePrestationPrestationListDto listSopsDTO = new UnitePrestationPrestationListDto();

        // récupération des conventionspaquets de benefice pour se
        // servir de leurs idsAssure

        List<ConventionPaquetBenDTO> copbn = conventionPaquetBenService.getPaquetBenByConvention(
                infos.getConventionId());

        List<Long> paquetBenId = new ArrayList<Long>();

        try {
            if (copbn.size() > 0) {
                String paquetBenIds = "";
                for (int i = 0; i < copbn.size(); i++) {
                    if (paquetBenIds.equals("")) {
                        paquetBenIds = "" + copbn.get(i).getPaquetBenId();
                    } else {
                        paquetBenIds += "@" + copbn.get(i).getPaquetBenId();
                    }
                }

                String[] tabIds = paquetBenIds.split("@");
                paquetBenId = new ArrayList<Long>();
                for (int i = 0; i < tabIds.length; i++) {
                    if (tabIds[i] != null) {
                        paquetBenId.add(Long.parseLong(tabIds[i]));
                    }
                }
            }

            List<PaquetSoinUnitePrestationDTO> psso = paquetSoinUnitePrestationService
                    .getPaquetSoinUnitePrestationByPaquetIds(
                            paquetBenId);
            infos.setPsup(psso);
            if (psso.size() > 0) {
                String serviceIds = "";

                for (int i = 0; i < psso.size(); i++) {
                    if (serviceIds.equals("")) {
                        serviceIds = "" + psso.get(i).getUniteId();
                    } else {
                        serviceIds += "@" + psso.get(i).getUniteId();
                    }
                }

                if (!serviceIds.equals("")) {
                    try {

                        UriComponentsBuilder builder1 = UriComponentsBuilder.fromHttpUrl(
                                this.applicationProperties.getRestUrlAdmin() +
                                        "/api/uniteprestation-prestations/services-structure/" +
                                        infos.getStructureAffiliationId() +
                                        "/" +
                                        serviceIds);
                        log.debug("BUILDER1 ------------------------ : {}", builder1.toUriString());
                        HttpEntity<UnitePrestationPrestationListDto> responseEntityStructure = restTemplate.exchange(
                                builder1.toUriString(),
                                HttpMethod.GET,
                                entity,
                                UnitePrestationPrestationListDto.class);
                        listSopsDTO = responseEntityStructure.getBody();
                        log.debug("listSopsDTO ------------------------ : {}", listSopsDTO.getUpps());

                        infos.setRegime(listSopsDTO.getRegime());
                        infos.setUpps(listSopsDTO.getUpps());

                        infos.setStructureAffiliation(listSopsDTO.getStructureLibelle());
                    } catch (Exception e) {
                        throw new BadRequestAlertException(
                                "ERREUR_LISTE_UNITE_PRESTATION_PRESTATION",
                                ENTITY_NAME,
                                "Une erreur est survenue lors de la récupération de la liste des unités de prestation prestation.");
                    }
                } else {
                    throw new BadRequestAlertException(
                            "UNITE_PRESTATION_PRESTATION_INTROUVABLE",
                            ENTITY_NAME,
                            "Unité de prestation Prestation introuvable.");
                }
            }

            UriComponentsBuilder builder2 = UriComponentsBuilder.fromHttpUrl(
                    this.applicationProperties.getRestUrlAdmin() + "/api/structures/"
                            + infos.getStructureAffiliationId());
            log.debug("BUILDER ------------------------ : {}", builder2.toUriString());
            HttpEntity<StructureDTO> responseEntityStructure = restTemplate.exchange(
                    builder2.toUriString(),
                    HttpMethod.GET,
                    entity,
                    StructureDTO.class

            );

            structur = responseEntityStructure.getBody();
            log.debug("STRUCTURERRRRRR ------------------------ : {}", structur);

            infos.setRegime(structur.getType().getLibelle());
            // infos.setSops(sopsDTO.getSops());
            infos.setStructureAffiliation(structur.getLibelle());
        }

        catch (Exception e) {

            throw new BadRequestAlertException(
                    "EUR_RECHERCHE_STRUCTURE", ENTITY_NAME,
                    "Une erreur est survenue lors de la recupération de la structure");
        }

        return infos;
    }

    /**
     * {@code GET  /adhesions} : get all the adhesions.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list
     *         of adhesions in body.
     */
    @GetMapping("/adhesions-groupes")
    public ResponseEntity<List<AdhesionDTO>> getAllAdhesionsGroupe(Pageable pageable) {
        log.debug("REST request to get a page of Adhesions");
        Page<AdhesionDTO> page = adhesionService.findAllGroupe(pageable);
        HttpHeaders headers = PaginationUtil
                .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    @GetMapping("/adhesions-groupes/byStructureId")
    public ResponseEntity<List<AdhesionDTO>> getAllAdhesionsGroupeByStructId(Long structureId, Pageable pageable) {
        log.debug("REST request to get a page of Adhesions");
        Page<AdhesionDTO> page = adhesionService.findAllGroupeByStructureId(structureId, pageable);
        HttpHeaders headers = PaginationUtil
                .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    @GetMapping("/adhesions-familles/byStructureId")
    public ResponseEntity<List<AdhesionDTO>> getAllAdhesionsFamilleByStructId(Long structureId, Pageable pageable) {
        log.debug("REST request to get a page of Adhesions");
        Page<AdhesionDTO> page = adhesionService.findAllFamilleByStructureId(structureId, pageable);
        HttpHeaders headers = PaginationUtil
                .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    @GetMapping("/adhesions/offline/byStructureId")
    public ResponseEntity<List<AdhesionDTO>> getAllAdhesionsByStructId(Long structureId) {
        log.debug("REST request to get a page of Adhesions");
        List<AdhesionDTO> page = adhesionService.findAdhesionByStructureId(structureId);
        return ResponseEntity.ok().body(page);
    }

    /**
     * {@code GET  /adhesions} : get all the adhesions.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list
     *         of adhesions in body.
     */
    @GetMapping("/adhesions-villages")
    public ResponseEntity<List<AdhesionDTO>> getAllAdhesionsVillage(Pageable pageable) {
        log.debug("REST request to get a page of Adhesions");
        Page<AdhesionDTO> page = adhesionService.findAllVillage(pageable);
        HttpHeaders headers = PaginationUtil
                .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /adhesions} : get all the adhesions.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list
     *         of adhesions in body.
     */

    /*
     * @GetMapping("/adhesions-cotise")
     * public List<AdhesionCotisationDto> findAlladhesionCotise(
     *
     * @RequestParam(value = "structureId") Long structureId,
     *
     * @RequestParam(value = "today") LocalDate today) {
     * log.debug("REST request to get a page of Adhesions");
     * // List<AdhesionCotisationDto> listadhCotisation = new
     * // ArrayList<AdhesionCotisationDto>();
     * List<AdhesionCotisationDto> page =
     * adhesionService.findAlladhesionCotise(structureId, today);
     * // listadhCotisation.add(page);
     * log.debug("REST page.getContent():{}", page.size());
     *
     * if (page.size() > 0) {
     * for (int i = 0; i < page.size(); i++) {
     * Optional<AdhesionDTO> adhesionDTO =
     * adhesionService.findOne(page.get(i).getIdadhesion());
     * log.debug("REST adhesionDTO:{}", adhesionDTO);
     * if (adhesionDTO.get().getDateDebutc() == null ||
     * adhesionDTO.get().getDateFinc() == null) {
     * adhesionDTO.get().setDateDebutc(page.get(i).getDateDebut());
     * adhesionDTO.get().setDateFinc(page.get(i).getDateFin());
     * adhesionService.save(adhesionDTO.get());
     * }
     *
     * }
     *
     * }
     *
     * /*
     * HttpHeaders headers = PaginationUtil
     * .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest
     * (), page);
     * return ResponseEntity.ok().headers(headers).body(page.getContent());
     */
    /*
     * return page;
     * }
     */

    /*
     * @GetMapping("/adhesions-cotise")
     * public ResponseEntity<List<AdhesionCotisationDto>> findAlladhesionCotise(
     *
     * @RequestParam(value = "structureId") Long structureId,
     *
     * @RequestParam(value = "today") LocalDate today,
     * Pageable pageable) {
     * log.debug("REST request to get a page of Adhesions");
     * Page<AdhesionCotisationDto> page =
     * adhesionService.findAlladhesionCotise(structureId, today, pageable);
     * log.debug("REST page.getContent():{}",
     * page.getContent().get(0).getIdadhesion());
     * if (page.getContent().size() > 0) {
     * for (int i = 0; i < page.getContent().size(); i++) {
     * Optional<AdhesionDTO> adhesionDTO =
     * adhesionService.findOne(page.getContent().get(i).getIdadhesion());
     * log.debug("REST adhesionDTO:{}", adhesionDTO);
     * adhesionDTO.get().setDateDebutc(page.getContent().get(i).getDateDebut());
     * adhesionDTO.get().setDateFinc(page.getContent().get(i).getDateFin());
     * adhesionService.save(adhesionDTO.get());
     * }
     *
     * }
     * HttpHeaders headers = PaginationUtil
     * .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest
     * (), page);
     * return ResponseEntity.ok().headers(headers).body(page.getContent());
     * }
     */

    /**
     * {@code GET  /adhesions/:id} : get the "id" adhesion.
     *
     * @param id the id of the adhesionDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body
     *         the adhesionDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/adhesions/{id}")
    public ResponseEntity<AdhesionDTO> getAdhesion(@PathVariable Long id) {
        log.debug("REST request to get Adhesion : {}", id);
        Optional<AdhesionDTO> adhesionDTO = adhesionService.findOne(id);
        return ResponseUtil.wrapOrNotFound(adhesionDTO);
    }

    /**
     * {@code GET  /adhesion/search} : get all the adhesion by PersonneMorale.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list
     *         of adhesions by PersonneMorale in body.
     */
    @GetMapping("/adhesion/search")
    public ResponseEntity<List<AdhesionDTO>> getAdhesionPartcipantByMultiCriteres(Long groupeId, Pageable pageable) {
        log.debug("REST request to get a page of AdhesionEmploye By PersonneMorale Id {}: ", groupeId);
        // Epuration des critères de recherches

        Page<AdhesionDTO> page = adhesionService.findByMultiCriteres(groupeId, pageable);
        HttpHeaders headers = PaginationUtil
                .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * POST /adhesions/paiement-frais-adhesion : Updtate list of adhesions in
     * body
     *
     * @param adhesionOperationDto
     * @return list of adhesions in body
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PutMapping("/adhesions/paiement-frais-adhesion")
    public AdhesionDTO paiementFraisAdhesion(@RequestBody AdhesionOperationDto adhesionOperationDto)
            throws URISyntaxException {
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        AdhesionDTO adhesionDTO = adhesionOperationDto.getAdhesion();
        // boolean temoin = false;
        OperationDTO usrdto = null;
        HttpEntity<OperationDTO> entityOperationDTO = null;
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);

        try {
            if (!adhesionDTO.getEstPaye()) {
                // log.debug("REST request to update Droit adhesionDTO.getEstPaye() {}",

                // temoin = false;
                adhesionDTO.setEstPaye(true);

                if (adhesionOperationDto.getOperation().getMontant() != null
                        && adhesionOperationDto.getOperation().getMontant() > 0) {
                    adhesionOperationDto.getOperation().setSourceOperationId(adhesionDTO.getId());
                    try {
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add(AUTHORIZATION_HEADER, bearerToken);
                        entityOperationDTO = new HttpEntity<OperationDTO>(adhesionOperationDto.getOperation(), headers);
                        log.info("URL : {}", this.applicationProperties.getRestUrlFinance() + "/api/operations");
                        usrdto = restTemplate.postForObject(
                                this.applicationProperties.getRestUrlFinance() + "/api/operations",
                                entityOperationDTO,
                                OperationDTO.class);
                        log.info("Verification :{}", usrdto);

                        if (usrdto.getId() != null) {
                            // En cas de succés au niveau de finance, mettre le champ operationFinance à
                            // true
                            // temoin = true;
                            adhesionDTO.setEcritureComptable(true);
                        }
                    } catch (Exception e) {
                        // En cas d'erreur au niveau de finance, mettre le champ operationFinance à
                        // false
                        // temoin = false;
                        adhesionDTO.setEcritureComptable(false);
                    }
                }
                // adhesionsDTO.get(i).setOperationFinanceExist(temoin);
                adhesionService.save(adhesionDTO);
            }
        } catch (Exception e) {
            throw new BadRequestAlertException(e.getMessage(), ENTITY_NAME,
                    "Echec enregistrement vérifier les données saisies");
        }

        return adhesionDTO;
    }

    // Optimisation de l'API paiementAdhesion

    /**
     * POST /adhesions/paiement-frais-adhesionsunu : Updtate list of adhesions in
     * body
     *
     * @param adhesionOperationDto
     * @return list of adhesions in body
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PutMapping("/adhesions/paiement-frais-adhesionsunu/{adhesionId}")
    public AdhesionDTO paiementFraisAdhesionSunu(
            @PathVariable(value = "adhesionId", required = true) final Long adhesionId,
            @RequestBody PaiementAdhesionDTO adhesionOperationDto)
            throws URISyntaxException {
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        Optional<AdhesionDTO> adhesionDTOSunu = adhesionService.findOne(adhesionId);

        AdhesionDTO adhesionDTO = adhesionDTOSunu.get();
        // boolean temoin = false;
        OperationDTO usrdto = null;
        HttpEntity<OperationDTO> entityOperationDTO = null;
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        // Setter des valeurs

        NatureOperationDTO natureOperationDTO = new NatureOperationDTO();
        natureOperationDTO.setCode("NP001");
        natureOperationDTO.setSens("ENTREE");
        natureOperationDTO.setId(1L);
        natureOperationDTO.setLibelle("Versement des droits d'adhésion");

        // Initialisation Operation

        OperationDTO operationDTO = new OperationDTO();
        operationDTO.setMontant(adhesionOperationDto.getMontant());
        operationDTO.setStructureId(adhesionDTOSunu.get().getStructureId());
        operationDTO.setNatureOperation(natureOperationDTO);
        adhesionOperationDto.setOperation(operationDTO);
        adhesionOperationDto.setStructureId(adhesionDTOSunu.get().getStructureId());
        adhesionOperationDto.getOperation().setTypeMoyenPaiementSelected("BANQUE");

        try {
            if (!adhesionDTO.getEstPaye()) {
                // log.debug("REST request to update Droit adhesionDTO.getEstPaye() {}",

                // temoin = false;
                adhesionDTO.setEstPaye(true);

                if (adhesionOperationDto.getOperation().getMontant() != null
                        && adhesionOperationDto.getOperation().getMontant() > 0) {
                    adhesionOperationDto.getOperation().setSourceOperationId(adhesionId);
                    try {
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add(AUTHORIZATION_HEADER, bearerToken);
                        entityOperationDTO = new HttpEntity<OperationDTO>(adhesionOperationDto.getOperation(), headers);
                        log.info("URL : {}", this.applicationProperties.getRestUrlFinance() + "/api/operationsSunu");
                        usrdto = restTemplate.postForObject(
                                this.applicationProperties.getRestUrlFinance() + "/api/operationsSunu",
                                entityOperationDTO,
                                OperationDTO.class);
                        log.info("Verification :{}", usrdto);

                        if (usrdto.getId() != null) {
                            // En cas de succés au niveau de finance, mettre le champ operationFinance à
                            // true
                            // temoin = true;
                            adhesionDTO.setEcritureComptable(true);
                            adhesionDTO.setEstPaye(true);
                        }
                    } catch (Exception e) {
                        // En cas d'erreur au niveau de finance, mettre le champ operationFinance à
                        // false
                        // temoin = false;
                        adhesionDTO.setEcritureComptable(false);
                    }
                }
                // adhesionsDTO.get(i).setOperationFinanceExist(temoin);
                adhesionService.save(adhesionDTO);
            }
        } catch (Exception e) {
            throw new BadRequestAlertException(e.getMessage(), ENTITY_NAME,
                    "Echec enregistrement vérifier les données saisies");
        }

        return adhesionDTO;
    }

    /**
     * {@code DELETE  /adhesions/:id} : delete the "id" adhesion.
     *
     * @param id the id of the adhesionDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/adhesions/{id}")
    public ResponseEntity<Void> deleteAdhesion(@PathVariable Long id) {
        log.debug("REST request to delete Adhesion : {}", id);

        try {
            adhesionService.delete(id);
        } catch (Exception e) {
            throw new BadRequestAlertException(
                    e.getMessage(),
                    ENTITY_NAME,
                    "Echec Suppression : Vous ne pouvez pas supprimer cet adhésion !!!");
        }

        return ResponseEntity
                .noContent()
                .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
                .build();
    }

    /**
     * {@code GET  /groupes/search} : get all the groupes.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list
     *         of type-groupe in body.
     */
    @GetMapping("/adhesions/search")
    public ResponseEntity<List<AdhesionDTO>> getAdhesionByDenomination(
            Long structureId,
            String denomination,
            String dateAdhesion,
            Pageable pageable) {
        log.debug("REST request to get a page of Groupe {}: ");
        // Epuration des critères de recherches
        Page<AdhesionDTO> page = adhesionService.findAdhesionByDenomination(structureId, denomination, dateAdhesion,
                pageable);
        HttpHeaders headers = PaginationUtil
                .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }



    @GetMapping("/adhesions/search/by-region")
    public ResponseEntity<List<AdhesionDTO>> getAdhesionByDenominationAndRegion(
        Long structureId,
        String denomination,
        String dateAdhesion,
        Long regionId,
        Pageable pageable) {
        log.debug("REST request to get a page of Groupe {}: ");
        // Epuration des critères de recherches
        Page<AdhesionDTO> page = adhesionService.findAdhesionByDenominationAndRegion(structureId, denomination, dateAdhesion,
           regionId, pageable);
        HttpHeaders headers = PaginationUtil
            .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }


    /**
     * {@code GET  /adhesions/famille} : get all the family adhesion by structureId.
     *
     */
    @GetMapping("/adhesions/famille")
    public List<Adhesion> getFamilleAdhesion(@RequestParam(value = "structureId") Long structureId) {
        // Epuration des critères de recherches
        List<Adhesion> page = adhesionService.findFamilleAdhesion(structureId);
        return page;
    }

    /**
     * {@code GET  /adhesions/groupe} : get all the family adhesion by structureId.
     *
     */
    @GetMapping("/adhesions/village")
    public List<Adhesion> getVillageAdhesion(@RequestParam(value = "structureId") Long structureId) {
        // Epuration des critères de recherches
        List<Adhesion> page = adhesionService.findVillageAdhesion(structureId);
        return page;
    }

    /**
     * {@code GET  /adhesions/groupe} : get all the family adhesion by structureId.
     *
     */
    @GetMapping("/adhesions/groupe")
    public List<Adhesion> getGroupeAdhesion(@RequestParam(value = "structureId") Long structureId) {
        // Epuration des critères de recherches
        List<Adhesion> page = adhesionService.findGroupeAdhesion(structureId);
        return page;
    }

    @PostMapping("/adhesion-beneficiaires/importationAllInOne")
    public ResponseEntity<AdhesionDTO> saveAdhesionWithBeneficiaire(@RequestBody List<AdhesionImportDTO> adhesionDTOs)
            throws URISyntaxException {
        ResponseEntity<AdhesionDTO> adhesion = null;

        for (AdhesionImportDTO adhesionDTO : adhesionDTOs) {
            TypeBeneficiaireDTO typeBeneficiaire = typeBeneficiaireService
                    .findByLibelle(adhesionDTO.getAdhesion().getStructureId(),
                            adhesionDTO.getTypeBeneficiaire().toUpperCase().trim())
                    .get();
            adhesionDTO.getAdhesion().setNbrMembre(0);
            adhesionDTO.getAdhesion().setTypeBeneficiaire(typeBeneficiaire);
            adhesion = createAdhesion(adhesionDTO.getAdhesion());
            if (adhesionDTO.getBeneficiaireDTOS() != null) {
                log.debug("REST request to save his beneficiaires : {}", adhesionDTO.getBeneficiaireDTOS());

                if (adhesionDTO.getBeneficiaireDTOS().size() > 0) {
                    for (BeneficiaireDTO beneficiaireDTO : adhesionDTO.getBeneficiaireDTOS()) {

                        TitulaireDTO titulaire = titulaireService.findByName(adhesion.getBody().getNom(),
                                adhesion.getBody().getPrenom(), adhesion.getBody().getTelephone()).get();
                        beneficiaireDTO.setAdhesion(adhesion.getBody());
                        beneficiaireDTO.setTypeBeneficiaire(typeBeneficiaire);
                        beneficiaireDTO.setTitulaire(titulaire);
                        RelationDTO rel = relationService.findByLibelle(beneficiaireDTO.getAutreRelation()).get();
                        if (rel != null) {
                            beneficiaireDTO.setRelation(rel);
                            beneficiaireDTO.setAutreRelation(null);
                        } else {
                            RelationDTO relAutre = relationService.findByLibelle("AUTRE").get();
                            beneficiaireDTO.setRelation(relAutre);

                        }

                        List<BeneficiaireDTO> beneficiairesA = beneficiaireService
                                .listNbreAdherent(beneficiaireDTO.getStructureId());
                        log.debug("taillle des adherents dans benefff : {}", beneficiairesA);
                        // Lister le nombre de population dans la structure
                        List<BeneficiaireDTO> beneficiairesP = beneficiaireService
                                .listPopulation(beneficiaireDTO.getStructureId());
                        log.debug("taillle Population benef : {}", beneficiairesP.size());
                        log.debug("stucture benef: {}", beneficiaireDTO.getStructureId());
                        log.debug("titulaire benef : {}", beneficiaireDTO.getTitulaire().getId());
                        log.debug("adhesion benef : {}", adhesion);

                        // Lister l'adherent selectionné
                        BeneficiaireDTO beneficiairesSelect = beneficiaireService.getAdherentByIdTitulaire(
                                beneficiaireDTO.getStructureId(),
                                beneficiaireDTO.getTitulaire().getId()).get(0);

                        log.debug("adherent en coursjdjjjj : {}", beneficiairesSelect.getCode());

                        // controle sur les beneficiaires d'un groupe
                        List<BeneficiaireDTO> ensembleBeneficiaire = beneficiaireService.listNbreBenefAdhesion(
                                beneficiaireDTO.getStructureId(),
                                beneficiaireDTO.getAdhesion().getId());

                        log.debug("obtenir la taille : {}", ensembleBeneficiaire.size());
                        beneficiaireDTO.getAdhesion().setNbrMembreInsert(ensembleBeneficiaire.size() + 1);
                        adhesionService.save(beneficiaireDTO.getAdhesion());
                        // gestion des femmes enceintes
                        Sexe sexe = Sexe.FEMININ;

                        if (beneficiaireDTO.getAdhesion().getTypeBeneficiaire().getEstFe() != null &&
                                beneficiaireDTO.getAdhesion().getTypeBeneficiaire().getEstFe() == true &&
                                beneficiaireDTO.getSexe() != sexe.FEMININ) {
                            throw new BadRequestAlertException(
                                    "Le bénéficiaire doit être de sexe féminin",
                                    ENTITY_NAME,
                                    "Le bénéficiaire doit être de sexe féminin");
                        }

                        if (beneficiaireDTO.getAdhesion().getNbrMembre() < (ensembleBeneficiaire.size() + 1)) {
                            beneficiaireDTO.getAdhesion()
                                    .setNbrMembre(beneficiaireDTO.getAdhesion().getNbrMembre() + 1);
                            beneficiaireDTO.getAdhesion()
                                    .setNbrMembreInsert(beneficiaireDTO.getAdhesion().getNbrMembreInsert());
                            adhesionService.save(beneficiaireDTO.getAdhesion());
                        }

                        // Lister la position du beneficiaire
                        List<BeneficiaireDTO> listNbreBenefdeMAdherent = beneficiaireService.listNbreBenefdeMAdherent(
                                adhesion.getBody().getStructureId(),
                                titulaire.getId());
                        log.debug("listNbreBenefdeMAdherent() : {}", listNbreBenefdeMAdherent.size());
                        // Tableau pour delimiter le code de l'adherent par /
                        String[] words = beneficiairesSelect.getCode().split("/");

                        // codification code beneficiaire
                        String codeB = beneficiaireDTO.getAdhesion().getCodeRegion() +
                                "/" +
                                words[1] +
                                "/" +
                                (beneficiairesP.size() + 1) +
                                "/" +
                                (listNbreBenefdeMAdherent.size() + 1);
                        if (beneficiaireDTO.getId() != null) {
                            throw new BadRequestAlertException("A new beneficiaire cannot already have an ID",
                                    ENTITY_NAME, "idexists");
                        }
                        // Etat ativé par defaut
                        Instant dateCurrent = Instant.now();
                        beneficiaireDTO.setEtat("Active");

                        beneficiaireDTO.setAdherent(false);
                        beneficiaireDTO.setQuitter(false);

                        beneficiaireDTO.setCode(codeB);
                        beneficiaireDTO.setDateInsert(dateCurrent);

                        BeneficiaireDTO result = beneficiaireService.save(beneficiaireDTO);

                    }
                }

            }

        }

        return ResponseEntity.ok().body(adhesion.getBody());

    }

    @PostMapping("/adhesion-beneficiaires/importationAllInOne/offline")
    public ResponseEntity<List<AdhesionImportDTO>> saveAdhesionOffline(
            @RequestBody List<AdhesionImportDTO> adhesionDTOs)
            throws URISyntaxException {
        List<AdhesionImportDTO> listToReturn = new ArrayList<>();

        for (AdhesionImportDTO adhesionDTO : adhesionDTOs) {
            AdhesionImportDTO adhesion = new AdhesionImportDTO();
            TypeBeneficiaireDTO typeBeneficiaire = typeBeneficiaireService
                    .findByLibelle(adhesionDTO.getAdhesion().getStructureId(),
                            adhesionDTO.getTypeBeneficiaire().toUpperCase().trim())
                    .get();
            adhesionDTO.getAdhesion().setTypeBeneficiaire(typeBeneficiaire);
            log.debug("Adhasion : {}", adhesionDTO.getAdhesion());
            if (adhesionDTO.getAdhesion().getAdhesionType().equals("FAMILLE")) {

                TitulaireDTO titulaire = createAdhesionOffline(adhesionDTO.getAdhesion());

                if (titulaire != null) {

                    adhesion.setAdhesion(adhesionOffline);
                    if (adhesionDTO.getBeneficiaireDTOS() != null) {
                        log.debug("REST request to save his beneficiaires : {}", adhesionDTO.getBeneficiaireDTOS());

                        if (adhesionDTO.getBeneficiaireDTOS().size() > 0) {
                            List<BeneficiaireDTO> listBenef = new ArrayList<>();
                            BeneficiaireDTO adherent = new BeneficiaireDTO();
                            for (BeneficiaireDTO beneficiaireDTO : adhesionDTO.getBeneficiaireDTOS()) {

                                beneficiaireDTO.setId(null);
                                beneficiaireDTO.setAdhesion(adhesionOffline);
                                beneficiaireDTO.setTypeBeneficiaire(typeBeneficiaire);
                                beneficiaireDTO.setTitulaire(titulaire);

                                if (beneficiaireDTO.getAdherent()) {
                                    adherent = new BeneficiaireDTO();

                                    // Lister la taille des adhérents
                                    List<BeneficiaireDTO> beneficiaires = beneficiaireService
                                            .listNbreAdherent(adhesionDTO.getAdhesion().getStructureId());
                                    log.debug("taillle des adherents : {}", beneficiaires.size());

                                    // Lister le nombre de population dans la structure
                                    List<BeneficiaireDTO> beneficiairesP = beneficiaireService
                                            .listPopulation(adhesionDTO.getAdhesion().getStructureId());
                                    log.debug("taillle Population : {}", beneficiairesP.size());

                                    beneficiaireDTO.setRelation(relationService.findByCode("LUIMEME").get());
                                    String codeAdherent = adhesionDTO.getAdhesion().getCodeRegion() + "/"
                                            + (beneficiaires.size() + 1) + "/"
                                            + (beneficiairesP.size() + 1) + "/" + (1);
                                    beneficiaireDTO.setCode(codeAdherent);
                                    beneficiaireDTO.setCreatewhithadhesion(true);
                                    if (beneficiaireDTO.getDateInsert() == null) {
                                        beneficiaireDTO.setDateInsert(adhesionOffline.getDateInsert());
                                    }
                                    beneficiaireDTO.setEtat("Active");
                                    adherent = beneficiaireService.save(beneficiaireDTO);
                                    listBenef.add(adherent);
                                } else {

                                    List<BeneficiaireDTO> beneficiairesA = beneficiaireService
                                            .listNbreAdherent(beneficiaireDTO.getStructureId());

                                    // Lister le nombre de population dans la structure
                                    List<BeneficiaireDTO> beneficiairesP = beneficiaireService
                                            .listPopulation(beneficiaireDTO.getStructureId());

                                    // Lister l'adherent selectionné
                                    BeneficiaireDTO beneficiairesSelect = beneficiaireService.getAdherentByIdTitulaire(
                                            beneficiaireDTO.getStructureId(),
                                            beneficiaireDTO.getTitulaire().getId()).get(0);

                                    log.debug("adherent en coursjdjjjj : {}", beneficiairesSelect.getCode());

                                    // controle sur les beneficiaires d'un groupe
                                    List<BeneficiaireDTO> ensembleBeneficiaire = beneficiaireService
                                            .listNbreBenefAdhesion(
                                                    beneficiaireDTO.getStructureId(),
                                                    beneficiaireDTO.getAdhesion().getId());

                                    log.debug("obtenir la taille : {}", ensembleBeneficiaire.size());
                                    beneficiaireDTO.getAdhesion().setNbrMembreInsert(ensembleBeneficiaire.size() + 1);
                                    adhesionService.save(beneficiaireDTO.getAdhesion());
                                    // gestion des femmes enceintes
                                    Sexe sexe = Sexe.FEMININ;

                                    if (beneficiaireDTO.getAdhesion().getTypeBeneficiaire().getEstFe() != null &&
                                            beneficiaireDTO.getAdhesion().getTypeBeneficiaire().getEstFe() == true &&
                                            beneficiaireDTO.getSexe() != sexe.FEMININ) {
                                        throw new BadRequestAlertException(
                                                "Le bénéficiaire doit être de sexe féminin",
                                                ENTITY_NAME,
                                                "Le bénéficiaire doit être de sexe féminin");
                                    }

                                    if (beneficiaireDTO.getAdhesion()
                                            .getNbrMembre() < (ensembleBeneficiaire.size() + 1)) {
                                        beneficiaireDTO.getAdhesion()
                                                .setNbrMembre(beneficiaireDTO.getAdhesion().getNbrMembre() + 1);
                                        beneficiaireDTO.getAdhesion()
                                                .setNbrMembreInsert(beneficiaireDTO.getAdhesion().getNbrMembreInsert());
                                        adhesionService.save(beneficiaireDTO.getAdhesion());
                                    }

                                    // Lister la position du beneficiaire
                                    List<BeneficiaireDTO> listNbreBenefdeMAdherent = beneficiaireService
                                            .listNbreBenefdeMAdherent(
                                                    adherent.getStructureId(),
                                                    titulaire.getId());
                                    log.debug("listNbreBenefdeMAdherent() : {}", listNbreBenefdeMAdherent.size());
                                    // Tableau pour delimiter le code de l'adherent par /
                                    String[] words = beneficiairesSelect.getCode().split("/");

                                    // codification code beneficiaire
                                    String codeB = beneficiaireDTO.getAdhesion().getCodeRegion() +
                                            "/" +
                                            words[1] +
                                            "/" +
                                            (beneficiairesP.size() + 1) +
                                            "/" +
                                            (listNbreBenefdeMAdherent.size() + 1);
                                    if (beneficiaireDTO.getId() != null) {
                                        throw new BadRequestAlertException(
                                                "A new beneficiaire cannot already have an ID",
                                                ENTITY_NAME, "idexists");
                                    }
                                    // Etat ativé par defaut
                                    Instant dateCurrent = Instant.now();
                                    beneficiaireDTO.setEtat("Active");

                                    // beneficiaireDTO.setAdherent(false);
                                    beneficiaireDTO.setQuitter(false);

                                    beneficiaireDTO.setCode(codeB);
                                    beneficiaireDTO.setDateInsert(dateCurrent);

                                    BeneficiaireDTO result = beneficiaireService.save(beneficiaireDTO);
                                    listBenef.add(result);
                                }

                            }
                            adhesion.setBeneficiaireDTOS(listBenef);
                        }

                    }

                }

                if (adhesion.getAdhesion() != null) {
                    listToReturn.add(adhesion);
                }
            } else if (adhesionDTO.getAdhesion().getAdhesionType().equals("GROUPE")) {
                AdhesionDTO adhesionDTO1 = createAdhesiongroupeOffline(adhesionDTO.getAdhesion());
                adhesion.setAdhesion(adhesionDTO1);
                if (adhesionDTO.getBeneficiaireDTOS() != null) {

                    log.debug("REST request to save his beneficiaires : {}", adhesionDTO.getBeneficiaireDTOS());
                    if (adhesion.getAdhesion().getAdhesionType().equals("GROUPE")) {
                        if (adhesionDTO.getBeneficiaireDTOS().size() > 0) {
                            List<BeneficiaireDTO> listBenef = new ArrayList<>();
                            List<BeneficiaireDTO> listBen = adhesionDTO.getBeneficiaireDTOS();
                            TitulaireDTO titulaireDTO = new TitulaireDTO();
                            Long id = null;
                            BeneficiaireDTO adherent = new BeneficiaireDTO();
                            for (BeneficiaireDTO beneficiaireDTO : listBen) {

                                beneficiaireDTO.setAdhesion(adhesionOffline);
                                beneficiaireDTO.setTypeBeneficiaire(typeBeneficiaire);
                                if (beneficiaireDTO.getAdherent() == true) {

                                    titulaireDTO = new TitulaireDTO();
                                    titulaireDTO.setNom(beneficiaireDTO.getNom());
                                    titulaireDTO.setPrenom(beneficiaireDTO.getPrenom());

                                    titulaireDTO.setAdresse(beneficiaireDTO.getAdresse());
                                    titulaireDTO.setTelephone(beneficiaireDTO.getTelephone());
                                    titulaireDTO.setAdresse(beneficiaireDTO.getAdresse());
                                    titulaireDTO = titulaireService.save(titulaireDTO);

                                    beneficiaireDTO.setTitulaire(titulaireDTO);
                                    if (beneficiaireDTO.getAdherent()) {
                                        adherent = new BeneficiaireDTO();

                                        // Lister la taille des adhérents
                                        List<BeneficiaireDTO> beneficiaires = beneficiaireService
                                                .listNbreAdherent(adhesionDTO.getAdhesion().getStructureId());
                                        log.debug("taillle des adherents : {}", beneficiaires.size());

                                        // Lister le nombre de population dans la structure
                                        List<BeneficiaireDTO> beneficiairesP = beneficiaireService
                                                .listPopulation(adhesionDTO.getAdhesion().getStructureId());
                                        log.debug("taillle Population : {}", beneficiairesP.size());

                                        beneficiaireDTO.setRelation(relationService.findByCode("LUIMEME").get());
                                        String codeAdherent = adhesionDTO.getAdhesion().getCodeRegion() + "/"
                                                + (beneficiaires.size() + 1) + "/"
                                                + (beneficiairesP.size() + 1) + "/" + (1);
                                        Instant dateCurrent = Instant.now();
                                        beneficiaireDTO.setCode(codeAdherent);
                                        beneficiaireDTO.setEtat("Active");
                                        beneficiaireDTO.setDateInsert(dateCurrent);
                                        adherent = beneficiaireService.save(beneficiaireDTO);
                                        listBenef.add(adherent);
                                    }
                                } else {
                                    List<BeneficiaireDTO> beneficiairesA = beneficiaireService
                                            .listNbreAdherent(beneficiaireDTO.getStructureId());

                                    // Lister le nombre de population dans la structure
                                    List<BeneficiaireDTO> beneficiairesP = beneficiaireService
                                            .listPopulation(beneficiaireDTO.getStructureId());

                                    // Lister l'adherent selectionné
                                    BeneficiaireDTO beneficiairesSelect = beneficiaireService.getAdherentByIdTitulaire(
                                            beneficiaireDTO.getStructureId(),
                                            adherent.getTitulaire().getId()).get(0);

                                    log.debug("adherent en coursjdjjjj : {}", beneficiairesSelect.getCode());

                                    // controle sur les beneficiaires d'un groupe
                                    List<BeneficiaireDTO> ensembleBeneficiaire = beneficiaireService
                                            .listNbreBenefAdhesion(
                                                    beneficiaireDTO.getStructureId(),
                                                    beneficiaireDTO.getAdhesion().getId());

                                    log.debug("obtenir la taille : {}", ensembleBeneficiaire.size());
                                    beneficiaireDTO.getAdhesion().setNbrMembreInsert(ensembleBeneficiaire.size() + 1);
                                    // gestion des femmes enceintes
                                    Sexe sexe = Sexe.FEMININ;

                                    if (beneficiaireDTO.getAdhesion().getTypeBeneficiaire().getEstFe() != null &&
                                            beneficiaireDTO.getAdhesion().getTypeBeneficiaire().getEstFe() == true &&
                                            beneficiaireDTO.getSexe() != sexe.FEMININ) {
                                        throw new BadRequestAlertException(
                                                "Le bénéficiaire doit être de sexe féminin",
                                                ENTITY_NAME,
                                                "Le bénéficiaire doit être de sexe féminin");
                                    }
                                    adhesionService.save(adherent.getAdhesion());

                                    if (beneficiaireDTO.getAdhesion()
                                            .getNbrMembre() < (ensembleBeneficiaire.size() + 1)) {
                                        beneficiaireDTO.getAdhesion()
                                                .setNbrMembre(beneficiaireDTO.getAdhesion().getNbrMembre() + 1);
                                        beneficiaireDTO.getAdhesion()
                                                .setNbrMembreInsert(adherent.getAdhesion().getNbrMembreInsert());
                                        adhesionService.save(adherent.getAdhesion());
                                    }

                                    // Lister la position du beneficiaire
                                    List<BeneficiaireDTO> listNbreBenefdeMAdherent = beneficiaireService
                                            .listNbreBenefdeMAdherent(
                                                    adherent.getStructureId(),
                                                    titulaireDTO.getId());
                                    log.debug("listNbreBenefdeMAdherent() : {}", listNbreBenefdeMAdherent.size());
                                    // Tableau pour delimiter le code de l'adherent par /
                                    String[] words = beneficiairesSelect.getCode().split("/");

                                    // codification code beneficiaire
                                    String codeB = beneficiaireDTO.getAdhesion().getCodeRegion() +
                                            "/" +
                                            words[1] +
                                            "/" +
                                            (beneficiairesP.size() + 1) +
                                            "/" +
                                            (listNbreBenefdeMAdherent.size() + 1);
                                    if (beneficiaireDTO.getId() != null) {
                                        throw new BadRequestAlertException(
                                                "A new beneficiaire cannot already have an ID",
                                                ENTITY_NAME, "idexists");
                                    }
                                    // Etat ativé par defaut
                                    Instant dateCurrent = Instant.now();
                                    beneficiaireDTO.setEtat("Active");

                                    // beneficiaireDTO.setAdherent(false);
                                    beneficiaireDTO.setQuitter(false);

                                    beneficiaireDTO.setCode(codeB);
                                    beneficiaireDTO.setDateInsert(dateCurrent);
                                    beneficiaireDTO.setTitulaire(adherent.getTitulaire());

                                    BeneficiaireDTO result = beneficiaireService.save(beneficiaireDTO);
                                    listBenef.add(result);

                                }

                            }
                            adhesion.setBeneficiaireDTOS(listBenef);
                        }

                    }

                }

                if (adhesion.getAdhesion() != null) {
                    listToReturn.add(adhesion);
                }
            }

        }

        return ResponseEntity.ok().body(listToReturn);

    }

    protected List<BeneficiaireDTO> listGroupe(List<BeneficiaireDTO> listToChange) {
        if (listToChange == null) {
            return new ArrayList<>();
        }

        // Map to group beneficiaries by their `titulaire_adherent` ID
        Map<Long, List<BeneficiaireDTO>> titulaireMap = new HashMap<>();
        List<BeneficiaireDTO> adherents = new ArrayList<>();

        for (BeneficiaireDTO benef : listToChange) {
            if (benef.getAdherent()) {
                adherents.add(benef); // Collect adherents
            }

            // Group beneficiaries by `titulaire_adherent`
            titulaireMap.computeIfAbsent(benef.getTitulaire_adherent(), k -> new ArrayList<>()).add(benef);
        }

        // Combine adherents with their beneficiaries
        List<BeneficiaireDTO> groupedList = new ArrayList<>();
        for (BeneficiaireDTO adherent : adherents) {
            groupedList.add(adherent); // Add the adherent
            List<BeneficiaireDTO> beneficiaries = titulaireMap.get(adherent.getId());
            if (beneficiaries != null) {
                groupedList.addAll(beneficiaries); // Add associated beneficiaries
            }
        }

        return groupedList;
    }

 @Transactional
public ResponseEntity<BeneficiaireDTO> createBeneficiaireBG(BeneficiaireDTO beneficiaireDTO)
    throws URISyntaxException {
    //log.debug("REST request to save Beneficiaire : {}", beneficiaireDTO);
    beneficiaireDTO.setTitulaire(this.titulaireBG);
    // Lister le nombre d'adherents
    List<BeneficiaireDTO> beneficiairesA = beneficiaireService
        .listNbreAdherent(beneficiaireDTO.getStructureId());
    // Lister le nombre de population dans la structure
    List<BeneficiaireDTO> beneficiairesP = beneficiaireService
        .listPopulation(beneficiaireDTO.getStructureId());

    // Lister l'adherent selectionné
    List<BeneficiaireDTO> beneficiairesSelect = beneficiaireService.listNbreAdherentSelect(
        beneficiaireDTO.getStructureId(),
        beneficiaireDTO.getTitulaire().getId());

    // controle sur les beneficiaires d'un groupe
    List<BeneficiaireDTO> ensembleBeneficiaire = beneficiaireService.listNbreBenefAdhesion(
        beneficiaireDTO.getStructureId(),
        beneficiaireDTO.getAdhesion().getId());
    beneficiaireDTO.getAdhesion().setNbrMembreInsert(ensembleBeneficiaire.size() + 1);
    adhesionService.save(beneficiaireDTO.getAdhesion());
    // gestion des femmes enceintes
    Sexe sexe = Sexe.FEMININ;

    if (beneficiaireDTO.getAdhesion().getTypeBeneficiaire().getEstFe() != null &&
        beneficiaireDTO.getAdhesion().getTypeBeneficiaire().getEstFe() == true &&
        beneficiaireDTO.getSexe() != sexe.FEMININ) {
        throw new BadRequestAlertException(
            "Le bénéficiaire doit être de sexe féminin",
            ENTITY_NAME,
            "Le bénéficiaire doit être de sexe féminin");
    }

    if (beneficiaireDTO.getAdhesion().getNbrMembre() < (ensembleBeneficiaire.size() + 1)) {
        beneficiaireDTO.getAdhesion().setNbrMembre(beneficiaireDTO.getAdhesion().getNbrMembre() + 1);
        beneficiaireDTO.getAdhesion()
            .setNbrMembreInsert(beneficiaireDTO.getAdhesion().getNbrMembreInsert());
        adhesionService.save(beneficiaireDTO.getAdhesion());
    }

    // Lister la position du beneficiaire
    List<BeneficiaireDTO> listNbreBenefdeMAdherent = beneficiaireService.listNbreBenefdeMAdherent(
        beneficiaireDTO.getStructureId(),
        beneficiaireDTO.getTitulaire().getId());
    //log.debug("listNbreBenefdeMAdherent() : {}", listNbreBenefdeMAdherent.size());
    // Tableau pour delimiter le code de l'adherent par /
    String[] words = beneficiairesSelect.get(0).getCode().split("/");

    // codification code beneficiaire
    String codeB = beneficiaireDTO.getAdhesion().getCodeRegion() +
        "/" +
        words[1] +
        "/" +
        (beneficiairesP.size() + 1) +
        "/" +
        (listNbreBenefdeMAdherent.size() + 1);

    // Vérif Unicité code benef pour la structure connecté
    Optional<BeneficiaireDTO> verifCodeBenefDTO = beneficiaireService
        .findByCode(codeB);
    if (verifCodeBenefDTO.isPresent()) {
        throw new BadRequestAlertException(
            "Le code '" + codeB + "' est déjà utilisé par: '"
                + verifCodeBenefDTO.get().getNom() + verifCodeBenefDTO.get().getPrenom()
                + "'.",
            ENTITY_NAME, "codeexists");
    }

    if (beneficiaireDTO.getId() != null) {
        throw new BadRequestAlertException("L'id existe dèja", ENTITY_NAME, "idexists");
    }

    // Etat ativé par defaut
    Instant dateCurrent = Instant.now();
    beneficiaireDTO.setEtat("Active");
    beneficiaireDTO.setRegionId(this.adhesionDTOBG.getIdRegion());
    beneficiaireDTO.setDepartementId(this.adhesionDTOBG.getIdDepartement());

    /*
     * if (beneficiaireDTO.getAdhesion().getNbrMembre() >
     * (ensembleBeneficiaire.size() + 1)) {
     * beneficiaireDTO.setCreatewhithadhesion(true);
     * } else {
     * beneficiaireDTO.setCreatewhithadhesion(false);
     * }
     */
    beneficiaireDTO.setAdherent(false);
    beneficiaireDTO.setQuitter(false);

    beneficiaireDTO.setCode(codeB);
    beneficiaireDTO.setDateInsert(dateCurrent);
    BeneficiaireDTO result = beneficiaireService.save(beneficiaireDTO);

    return ResponseEntity
        .created(new URI("/api/beneficiaires/" + result.getId()))
        .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME,
            result.getId().toString()))
        .body(result);
}

@Transactional
@PostMapping("/adhesion-beneficiaires/allInOne")
public ResponseEntity<RetourAdhesionDTO> saveAllllInOne(@RequestBody List<AdhesionImportDTO> adhesionDTOs)
    throws URISyntaxException {
    ResponseEntity<AdhesionDTO> adhesion = null;
    RetourAdhesionDTO retourAdhesionDTO = new RetourAdhesionDTO();
    for (AdhesionImportDTO adhesionDTO : adhesionDTOs) {
        Optional<TypeBeneficiaireDTO> typeBeneficiaire = typeBeneficiaireService.findByIdSunu(adhesionDTO.getAdhesion().getStructureId(),
            adhesionDTO.getAdhesion().getTypeBeneficiaire().getId());

        if (adhesionDTO.getAdhesion().getStructureId() == null || adhesionDTO.getAdhesion().getCodeRegion() == null) {
            throw new BadRequestAlertException("Structure et code region ne doivent pas etre nuls", ENTITY_NAME, "Structure et code region ne doivent pas etre nuls");
        }
        if (adhesionDTO.getBeneficiaireDTOS() != null) {


            if (adhesionDTO.getBeneficiaireDTOS().size() > 0) {
                adhesionDTO.getAdhesion().setNbrMembre(adhesionDTO.getBeneficiaireDTOS().size());
                adhesionDTO.getAdhesion().setTypeBeneficiaire(typeBeneficiaire.get());
                adhesionDTO.getAdhesion().setReference("SUNUCSU");
                List<BeneficiaireDTO> listBeneficiaires = adhesionDTO.getBeneficiaireDTOS();

                for (int i = 0; i < listBeneficiaires.size(); i++) {

                    listBeneficiaires.get(0).setAdherent(true);
                    if (listBeneficiaires.get(i).getAdherent() == true) {
                        adhesionDTO.getAdhesion().setAdresse(listBeneficiaires.get(0).getAdresse());
                        // adhesionDTO.getAdhesion().setCommune( listBeneficiaires.get(0).getCommune());
                        adhesionDTO.getAdhesion().setNom(listBeneficiaires.get(0).getNom());
                        adhesionDTO.getAdhesion().setPrenom(listBeneficiaires.get(0).getPrenom());
                        adhesionDTO.getAdhesion().setTelephone(listBeneficiaires.get(0).getTelephone());
                        adhesionDTO.getAdhesion().setEmail(listBeneficiaires.get(0).getEmail());
                        adhesionDTO.getAdhesion().setDateNaissance(listBeneficiaires.get(0).getDateNaissance());
                        adhesionDTO.getAdhesion().setLieuNaissance(listBeneficiaires.get(0).getLieuNaissance());
                        adhesionDTO.getAdhesion().setSexe(listBeneficiaires.get(0).getSexe());
                        adhesionDTO.getAdhesion().setTypePiece(listBeneficiaires.get(0).getTypePiece());
                        adhesionDTO.getAdhesion().setNumeroPiece(listBeneficiaires.get(0).getNumeroPiece());
                        listBeneficiaires.get(0).setRegionId(adhesionDTO.getAdhesion().getIdRegion());
                        listBeneficiaires.get(0).setDepartementId(adhesionDTO.getAdhesion().getIdDepartement());
                        adhesion = createAdhesionGroupeBG(adhesionDTO.getAdhesion(), listBeneficiaires.get(0));

                    } else {

                        listBeneficiaires.get(i).setAdhesion(this.adhesionDTOBG);
                        listBeneficiaires.get(i).setTypeBeneficiaire(this.adhesionDTOBG.getTypeBeneficiaire());
                        listBeneficiaires.get(i).setRegionId(adhesionDTO.getAdhesion().getIdRegion());
                        listBeneficiaires.get(i).setDepartementId(adhesionDTO.getAdhesion().getIdDepartement());
                        createBeneficiaireBG(listBeneficiaires.get(i));

                    }
                }
            }
        }
    }
    List<BeneficiaireDTO> listBenef = beneficiaireService.listBeneficiaireSunu(this.adhesionDTOBG.getStructureId(),this.adhesionDTOBG.getId());
    retourAdhesionDTO.setListBeneficiaire(listBenef);
    retourAdhesionDTO.setAdhesionDTO(adhesion.getBody());

    return ResponseEntity.ok().body(retourAdhesionDTO);
}


// Pour parainnage DG

    @Transactional
    @PostMapping("/adhesion-beneficiaires/allInOneForparainage")
    public ResponseEntity<RetourAdhesionDTO> saveAllllInOneForParainage(@RequestBody List<AdhesionImportDTO> adhesionDTOs)
        throws URISyntaxException {

        ResponseEntity<AdhesionDTO> adhesion = null;
        RetourAdhesionDTO retourAdhesionDTO = new RetourAdhesionDTO();

        for (AdhesionImportDTO adhesionDTO : adhesionDTOs) {

            Optional<TypeBeneficiaireDTO> typeBeneficiaire = typeBeneficiaireService.findByIdSunu(
                adhesionDTO.getAdhesion().getStructureId(),
                adhesionDTO.getAdhesion().getTypeBeneficiaire().getId()
            );

            if (adhesionDTO.getAdhesion().getStructureId() == null || adhesionDTO.getAdhesion().getCodeRegion() == null) {
                throw new BadRequestAlertException("Structure et code region ne doivent pas être nuls", ENTITY_NAME, "structure_null");
            }

            if (adhesionDTO.getBeneficiaireDTOS() != null && !adhesionDTO.getBeneficiaireDTOS().isEmpty()) {

                List<BeneficiaireDTO> listBeneficiaires = adhesionDTO.getBeneficiaireDTOS();

                // Affecte GROUPE ou un autre type d'adhésion selon le besoin
                String adhesionType = adhesionDTO.getAdhesion().getAdhesionType();
                if (adhesionType == null) {
                    adhesionType = "FAMILLE"; // par défaut
                    adhesionDTO.getAdhesion().setAdhesionType(adhesionType);
                }

                adhesionDTO.getAdhesion().setNbrMembre(listBeneficiaires.size());
                adhesionDTO.getAdhesion().setNbrAdherent(listBeneficiaires.size());
                adhesionDTO.getAdhesion().setTypeBeneficiaire(typeBeneficiaire.get());
                adhesionDTO.getAdhesion().setReference("SUNUCSU");

                // Renseigner les infos de l'adhésion à partir du 1er bénéficiaire
                BeneficiaireDTO premier = listBeneficiaires.get(0);
                adhesionDTO.getAdhesion().setAdresse(premier.getAdresse());
                adhesionDTO.getAdhesion().setNom(premier.getNom());
                adhesionDTO.getAdhesion().setPrenom(premier.getPrenom());
                adhesionDTO.getAdhesion().setTelephone(premier.getTelephone());
                adhesionDTO.getAdhesion().setEmail(premier.getEmail());
                adhesionDTO.getAdhesion().setDateNaissance(premier.getDateNaissance());
                adhesionDTO.getAdhesion().setLieuNaissance(premier.getLieuNaissance());
                adhesionDTO.getAdhesion().setSexe(premier.getSexe());
                adhesionDTO.getAdhesion().setTypePiece(premier.getTypePiece());
                adhesionDTO.getAdhesion().setNumeroPiece(premier.getNumeroPiece());

                // Mise à jour des bénéficiaires selon le type d’adhésion
                for (int i = 0; i < listBeneficiaires.size(); i++) {
                    BeneficiaireDTO b = listBeneficiaires.get(i);

                    // Détermine s’il est adhérent en fonction du type d’adhésion
                    if ("GROUPE".equalsIgnoreCase(adhesionType)) {
                        b.setAdherent(true);
                    } else {
                        b.setAdherent(i == 0); // seul le premier
                        adhesionDTO.getAdhesion().setNbrAdherent(1);
                    }

                    b.setRegionId(adhesionDTO.getAdhesion().getIdRegion());
                    b.setDepartementId(adhesionDTO.getAdhesion().getIdDepartement());
                }

                adhesion = createAdhesionGroupeBGPar(adhesionDTO.getAdhesion(), listBeneficiaires);
            }
        }

        List<BeneficiaireDTO> listBenef = beneficiaireService.listBeneficiaireSunu(
            this.adhesionDTOBG.getStructureId(),
            this.adhesionDTOBG.getId()
        );
        retourAdhesionDTO.setListBeneficiaire(listBenef);
        retourAdhesionDTO.setAdhesionDTO(adhesion.getBody());

        return ResponseEntity.ok().body(retourAdhesionDTO);
    }


  /*  public ResponseEntity<RetourAdhesionDTO> saveAllllInOneForParainage(@RequestBody List<AdhesionImportDTO> adhesionDTOs)
        throws URISyntaxException {

        ResponseEntity<AdhesionDTO> adhesion = null;
        RetourAdhesionDTO retourAdhesionDTO = new RetourAdhesionDTO();

        for (AdhesionImportDTO adhesionDTO : adhesionDTOs) {

            Optional<TypeBeneficiaireDTO> typeBeneficiaire = typeBeneficiaireService.findByIdSunu(
                adhesionDTO.getAdhesion().getStructureId(),
                adhesionDTO.getAdhesion().getTypeBeneficiaire().getId()
            );

            adhesionDTO.getAdhesion().setAdhesionType("GROUPE");

            if (adhesionDTO.getAdhesion().getStructureId() == null || adhesionDTO.getAdhesion().getCodeRegion() == null) {
                throw new BadRequestAlertException("Structure et code region ne doivent pas être nuls", ENTITY_NAME, "structure_null");
            }

            if (adhesionDTO.getBeneficiaireDTOS() != null && !adhesionDTO.getBeneficiaireDTOS().isEmpty()) {

                List<BeneficiaireDTO> listBeneficiaires = adhesionDTO.getBeneficiaireDTOS();

                adhesionDTO.getAdhesion().setNbrMembre(listBeneficiaires.size());
                adhesionDTO.getAdhesion().setNbrAdherent(listBeneficiaires.size());
                adhesionDTO.getAdhesion().setTypeBeneficiaire(typeBeneficiaire.get());
                adhesionDTO.getAdhesion().setReference("SUNUCSU");

                // Renseigner les infos de l'adhésion à partir du 1er bénéficiaire
                BeneficiaireDTO premier = listBeneficiaires.get(0);
                adhesionDTO.getAdhesion().setAdresse(premier.getAdresse());
                adhesionDTO.getAdhesion().setNom(premier.getNom());
                adhesionDTO.getAdhesion().setPrenom(premier.getPrenom());
                adhesionDTO.getAdhesion().setTelephone(premier.getTelephone());
                adhesionDTO.getAdhesion().setEmail(premier.getEmail());
                adhesionDTO.getAdhesion().setDateNaissance(premier.getDateNaissance());
                adhesionDTO.getAdhesion().setLieuNaissance(premier.getLieuNaissance());
                adhesionDTO.getAdhesion().setSexe(premier.getSexe());
                adhesionDTO.getAdhesion().setTypePiece(premier.getTypePiece());
                adhesionDTO.getAdhesion().setNumeroPiece(premier.getNumeroPiece());

                // Appliquer des valeurs globales à tous les bénéficiaires
                for (BeneficiaireDTO b : listBeneficiaires) {
                    b.setAdherent(true);
                    b.setRegionId(adhesionDTO.getAdhesion().getIdRegion());
                    b.setDepartementId(adhesionDTO.getAdhesion().getIdDepartement());
                }

                adhesion = createAdhesionGroupeBGPar(adhesionDTO.getAdhesion(), listBeneficiaires);
            }
        }

        List<BeneficiaireDTO> listBenef = beneficiaireService.listBeneficiaireSunu(
            this.adhesionDTOBG.getStructureId(),
            this.adhesionDTOBG.getId()
        );
        retourAdhesionDTO.setListBeneficiaire(listBenef);
        retourAdhesionDTO.setAdhesionDTO(adhesion.getBody());

        return ResponseEntity.ok().body(retourAdhesionDTO);
    }*/




    @Transactional
    @PostMapping("/adhesion-beneficiaires/dgais")
    public ResponseEntity<RetourAdhesionDTO> saveForDgas(@RequestBody List<AdhesionImportDTO> adhesionDTOs)
        throws URISyntaxException {
        ResponseEntity<AdhesionDTO> adhesion = null;
        RetourAdhesionDTO retourAdhesionDTO = new RetourAdhesionDTO();

        // Debut
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        log.info("TOKEN TOKEN ------------------------ : {}", bearerToken);
        headers.set("Accept", "application/json");
        headers.add(AUTHORIZATION_HEADER, bearerToken);
        HttpEntity entity = new HttpEntity(headers);
        String strucUrl = this.applicationProperties.getRestUrlAdmin() + "/api/structures/codecsu?code=CSU";
        Long strucId = restTemplate.exchange(
            strucUrl,
            HttpMethod.GET,
            new HttpEntity<>(headers),
            Long.class
        ).getBody();

        // Fin

        for (AdhesionImportDTO adhesionDTO : adhesionDTOs) {
          // Optional<TypeBeneficiaireDTO> typeBeneficiaire = typeBeneficiaireService.findByCode(3804L, "CEC");
            Optional<TypeBeneficiaireDTO> typeBeneficiaire = typeBeneficiaireService.findByCode(strucId, "CEC");
            if (typeBeneficiaire.isEmpty()) {
                throw new BadRequestAlertException("le Type bénéficiaires est nul", ENTITY_NAME, "le Type bénéficiaires est nul");
            }

            // Optional<TypeBeneficiaireDTO> typeBeneficiaire = typeBeneficiaireService.findByCode(3767L, "CLASSIQUE");
            List<BeneficiaireDTO> listBeneficiaires = adhesionDTO.getBeneficiaireDTOS();
                    for (int i = 0; i < listBeneficiaires.size(); i++) {
                        listBeneficiaires.get(i).setAdherent(true);
                        AdhesionDTO adhesionDTOG = new AdhesionDTO();
                        adhesionDTOG.setNbrMembre(1);
                        adhesionDTOG.setTypeBeneficiaire(typeBeneficiaire.get());
                        adhesionDTOG.setReference("DGAIS");
                        adhesionDTOG.setAdhesionType("GROUPE");
                        adhesionDTOG.setCodeRegion("CSU");
                        adhesionDTOG.setStructureId(typeBeneficiaire.get().getStructureId());
                        adhesionDTOG.setEstPaye(true);
                        adhesionDTOG.setEcritureComptable(true);
                        adhesionDTOG.setDenomination("Adhésion groupe "+" "+ listBeneficiaires.get(i).getPrenom()+" "+listBeneficiaires.get(i).getNom());

                        Date dateEnregistrement = new Date();
                        adhesionDTOG.setDateAdhesion(dateEnregistrement);
                        if (listBeneficiaires.get(i).getAdherent() == true) {
                            adhesionDTO.setAdhesion(adhesionDTOG);
                            adhesionDTO.getAdhesion().setAdresse(listBeneficiaires.get(i).getAdresse());
                            // adhesionDTO.getAdhesion().setCommune( listBeneficiaires.get(0).getCommune());
                            adhesionDTO.getAdhesion().setNom(listBeneficiaires.get(i).getNom());
                            adhesionDTO.getAdhesion().setPrenom(listBeneficiaires.get(i).getPrenom());
                            adhesionDTO.getAdhesion().setTelephone(listBeneficiaires.get(i).getTelephone());
                            adhesionDTO.getAdhesion().setEmail(listBeneficiaires.get(i).getEmail());
                            adhesionDTO.getAdhesion().setDateNaissance(listBeneficiaires.get(i).getDateNaissance());
                            adhesionDTO.getAdhesion().setLieuNaissance(listBeneficiaires.get(i).getLieuNaissance());
                            adhesionDTO.getAdhesion().setSexe(listBeneficiaires.get(i).getSexe());
                            adhesionDTO.getAdhesion().setTypePiece(listBeneficiaires.get(i).getTypePiece());
                            adhesionDTO.getAdhesion().setNumeroPiece(listBeneficiaires.get(i).getNumeroPiece());
                            adhesionDTO.getAdhesion().setIdRegion(listBeneficiaires.get(i).getRegionId());
                            adhesionDTO.getAdhesion().setIdDepartement(listBeneficiaires.get(i).getDepartementId());
                            adhesionDTO.getAdhesion().setReference(listBeneficiaires.get(i).getNumeroCsu());

                            adhesionDTO.getAdhesion().setPhoto(listBeneficiaires.get(i).getPhoto());
                            adhesionDTO.getAdhesion().setPhotoContentType(listBeneficiaires.get(i).getPhotoContentType());

                            adhesion = createAdhesionGroupeDGAS(adhesionDTO.getAdhesion(), listBeneficiaires.get(i));

                        }
                    }
        }
        List<BeneficiaireDTO> listBenef = beneficiaireService.listBeneficiaireSunu(this.adhesionDTOBG.getStructureId(),this.adhesionDTOBG.getId());
        retourAdhesionDTO.setListBeneficiaire(listBenef);
        if (adhesion == null || adhesion.getBody() == null) {
            throw new IllegalStateException("Aucun bénéficiaire à enrôler : les données d'adhésion sont vides.");
        }

        retourAdhesionDTO.setAdhesionDTO(adhesion.getBody());

        return ResponseEntity.ok().body(retourAdhesionDTO);
    }

    // Recuperation des informztions de la DGAS
    public String getTokenFromDGAS() {
        String url = "https://www.dgas-sn.org:9130/authenticate";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);
        RestTemplate restTemplate = new RestTemplate();
        MultiValueMap<String, String> body = new LinkedMultiValueMap<>();
        body.add("user", "sencsu");
       // body.add("password", "R9lK8l#U8yGNZ@GX");
        body.add("password", "vCZoDX5@A3oyG1UZ");


        HttpEntity<MultiValueMap<String, String>> request = new HttpEntity<>(body, headers);

        ResponseEntity<String> response = restTemplate.postForEntity(url, request, String.class);

        if (response.getStatusCode().is2xxSuccessful()) {
            // Supposons que le token est retourné brut dans le body, sinon adapte le parsing
            return response.getBody();
        } else {
            throw new RuntimeException("Échec d'authentification DGAS: " + response.getStatusCode());
        }
    }
    public List<AdhesionImportDTO> fetchAdhesionsFromDGAS1() {
        String tokenResponse = getTokenFromDGAS();
        log.debug("Token DGAS brut: {}", tokenResponse);

        String token;
        try {
            JsonNode tokenJson = new ObjectMapper().readTree(tokenResponse);
            token = tokenJson.get("token-access").asText();
        } catch (Exception e) {
            throw new RuntimeException("Impossible d'extraire le token DGAS", e);
        }
        log.debug("Token DGAS extrait: {}", token);

        RestTemplate restTemplate = new RestTemplate();
        RestTemplate restTemplate1 = new RestTemplate();

        MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
        body.add("action", "liste");

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);
        headers.set("Authorization", "Bearer " + token); // 🔥 Ajout ici du token

        HttpEntity<MultiValueMap<String, Object>> requestEntity = new HttpEntity<>(body, headers);

        String url = "https://www.dgas-sn.org:9130";
        ResponseEntity<String> response = restTemplate.postForEntity(url, requestEntity, String.class);


        if (!response.getStatusCode().is2xxSuccessful()) {
            throw new RuntimeException("Erreur HTTP DGAS : " + response.getStatusCode());
        }

        try {
            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(response.getBody());

            if (root.has("result") && "No Action".equalsIgnoreCase(root.get("result").asText())) {
                log.warn("DGAS : aucune donnée à importer (result=No Action)");
                return Collections.emptyList();
            }

            List<BeneficiaireDTO> beneficiaires = new ArrayList<>();
            for (JsonNode node : root) {
                BeneficiaireDTO b = new BeneficiaireDTO();
                b.setNumeroCsu("CSU");
              //b.setNumeroCsu(node.get("numero").asText());

                b.setPrenom(node.get("prenoms").asText());
                b.setNom(node.get("nom").asText());
                String sexeValue = node.get("sexe").asText();
                b.setSexe("Homme".equalsIgnoreCase(sexeValue) ? Sexe.MASCULIN : Sexe.FEMININ);

                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                b.setDateNaissance(LocalDate.parse(node.get("date_naissance").asText(), formatter));
                // Traitement de region et departement

                try {
                    HttpHeaders headers1 = new HttpHeaders();
                    String bearerToken1 = request
                        .getHeader(AUTHORIZATION_HEADER);
                    headers1.set("Accept",
                        "application/json");
                    headers1.add(AUTHORIZATION_HEADER,
                        bearerToken1);
                    HttpEntity entity1 = new HttpEntity(headers1);
                    System.out.println("Response: " + bearerToken1);

                    String urlR = REST_URI_BASE_ADMIN
                        + "/api/structures/regiondgas?libelle=" + node.get("nom_region").asText();

                    String url1 = REST_URI_BASE_ADMIN
                        + "/api/structures/departementdgas?libelle=" + node.get("nom_departement").asText();

                    ResponseEntity<Long> response0 = restTemplate1.exchange(
                        urlR,
                        HttpMethod.GET,
                        entity1,
                        Long.class
                    );

                    ResponseEntity<Long> responseDep = restTemplate1.exchange(
                        url1,
                        HttpMethod.GET,
                        entity1,
                        Long.class
                    );

                    Long regionId = (response0 != null && response0.getBody() != null) ? response0.getBody() : 0L;
                    Long departementId = (responseDep != null && responseDep.getBody() != null) ? responseDep.getBody() : 0L;

                    b.setRegionId(regionId);
                    b.setDepartementId(departementId);
                    if (regionId == 0L) {
                        log.warn("ID région par défaut (0) utilisé, car la réponse était vide ou nulle.");
                    }
                    if (departementId == 0L) {
                        log.warn("ID département par défaut (0) utilisé, car la réponse était vide ou nulle.");
                    }

                } catch (Exception e) {
                    log.error("Erreur lors de la récupération des IDs région/département depuis le microservice Admin", e);
                    // En cas d'erreur, on attribue aussi les valeurs par défaut
                    b.setRegionId(0L);
                    b.setDepartementId(0L);
                }

                b.setLieuNaissance(node.get("lieu_naissance").asText());
                b.setAdresse(node.get("adresse").asText());
              //  b.setCommune(""); // À adapter
                b.setCommune(node.get("nom_commune").asText());
                String email = node.get("email").asText();
                b.setEmail("NEANT".equalsIgnoreCase(email) ? null : email);
                b.setTelephone(node.get("telephone").asText().replaceAll(" ", ""));
                b.setNumeroPiece(node.get("numero_document").asText());
                b.setTypePiece(node.get("type_document").asText());
                b.setStatut("VALIDE");
                b.setEtat("Active");
                b.setNumeroCsu(node.get("numero").asText());

                String base64Photo = node.get("photo").asText();
                if (base64Photo != null && !"NEANT".equalsIgnoreCase(base64Photo)) {
                    byte[] photoBytes = Base64.getDecoder().decode(base64Photo);
                    b.setPhoto(photoBytes);
                    b.setPhotoContentType("image/jpeg");
                }

                beneficiaires.add(b);
            }

            AdhesionImportDTO adhesionImport = new AdhesionImportDTO();
            adhesionImport.setBeneficiaireDTOS(beneficiaires);
            log.debug("REST request to save hhhdhhdhhdhdhdh : {}", beneficiaires);

            return List.of(adhesionImport);

        } catch (Exception e) {
            log.error("Erreur lors du traitement de la réponse DGAS", e);
            throw new RuntimeException("Erreur lors du mapping JSON -> DTO", e);
        }
    }


    public String getToken() {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);

        MultiValueMap<String, String> form = new LinkedMultiValueMap<>();
        form.add("user", "sencsu");
        form.add("password", "R9lK8l#U8yGNZ@GX");

        RestTemplate restTemplate = new RestTemplate();
        HttpEntity<MultiValueMap<String, String>> request = new HttpEntity<>(form, headers);
        ResponseEntity<String> response = restTemplate.postForEntity(AUTH_URL, request, String.class);

        try {
            ObjectMapper mapper = new ObjectMapper();
            JsonNode node = mapper.readTree(response.getBody());
            return node.get("token").asText(); // si le token est sous { "token": "xxxxx" }
        } catch (Exception e) {
            throw new RuntimeException("Erreur lors du parsing du token DGAS", e);
        }
    }


    @PostMapping("/adhesions/fromdgais")
    public ResponseEntity<RetourAdhesionDTO> saveFromRemoteDGAS() throws URISyntaxException {
        List<AdhesionImportDTO> adhesionDTOs = fetchAdhesionsFromDGAS1();
        // Vérifier si la liste est vide et lancer une exception si c'est le cas
        if (adhesionDTOs.isEmpty()) {
            throw new RuntimeException("Erreur: La liste est vide. Impossible de continuer le traitement.");
        }
        // Appel à la méthode existante pour sauvegarder les adhésions
        return saveForDgas(adhesionDTOs);
    }


    @GetMapping("/adhesions/synchronisation")
    public List<Adhesion> getGroupeAdhesionSynchronisation(@RequestParam(value = "structureId") Long structureId) {
    // Epuration des critères de recherches
    List<Adhesion> page = adhesionService.adhesionSynchronisation(structureId);
    return page;
}
}
