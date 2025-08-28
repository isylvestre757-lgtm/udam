package sn.cmu.udam.web.rest;

import java.lang.String;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import javax.servlet.http.HttpServletRequest;
import javax.transaction.Transactional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.*;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import org.springframework.web.util.UriComponentsBuilder;

import sn.cmu.udam.config.ApplicationProperties;
import sn.cmu.udam.domain.*;
import sn.cmu.udam.domain.enumeration.*;
import sn.cmu.udam.repository.BeneficiaireRepository;
import sn.cmu.udam.service.*;
import sn.cmu.udam.service.dto.*;
import sn.cmu.udam.service.mapper.*;
import sn.cmu.udam.web.rest.errors.BadRequestAlertException;
import sn.cmu.udam.web.rest.util.URLConfigs;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link sn.cmu.udam.domain.Beneficiaire}.
 */
@RestController
@RequestMapping("/api")
public class BeneficiaireResource {

    private final Logger log = LoggerFactory.getLogger(BeneficiaireResource.class);

    private static final String ENTITY_NAME = "udamBeneficiaire";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    @Autowired
    private ApplicationProperties applicationProperties;

    @Autowired
    private HttpServletRequest request;

    private final BeneficiaireService beneficiaireService;

    private final BeneficiaireRepository beneficiaireRepository;

    private final TypeBeneficiairePaquetSoinService typeBeneficiairePaquetSoinService;

    private final TypeBeneficiaireForfaitService typeBeneficiaireForfaitService;

    private final ForfaitService forfaitService;

    private final ConventionForfaitService conventionForfaitService;

    private final CotisationService cotisationService;

    private final ConventionPaquetBenService conventionPaquetBenService;

    private final PaquetSoinUnitePrestationService paquetSoinUnitePrestationService;

    private final RelationService relationService;
    private final TypeBeneficiaireService typeBeneficiaireService;

    private final AdhesionService adhesionService;

    private final TitulaireService titulaireService;

    private final HistoriqueService historiqueService;

    public static final String AUTHORIZATION_HEADER = "Authorization";

    private static final String STRUCTURE_CODE = "CSU";

    public BeneficiaireResource(
            BeneficiaireService beneficiaireService,
            BeneficiaireRepository beneficiaireRepository,
            TypeBeneficiairePaquetSoinService typeBeneficiairePaquetSoinService,
            TypeBeneficiaireForfaitService typeBeneficiaireForfaitService,
            ForfaitService forfaitService,
            ConventionForfaitService conventionForfaitService,
            ConventionPaquetBenService conventionPaquetBenService,
            PaquetSoinUnitePrestationService paquetSoinUnitePrestationService,
            RelationService relationService,
            CotisationService cotisationService,
            TypeBeneficiaireService typeBeneficiaireService, AdhesionService adhesionService,
            HistoriqueService historiqueService,
            TitulaireService titulaireService) {
        this.beneficiaireService = beneficiaireService;
        this.beneficiaireRepository = beneficiaireRepository;
        this.typeBeneficiairePaquetSoinService = typeBeneficiairePaquetSoinService;
        this.typeBeneficiaireForfaitService = typeBeneficiaireForfaitService;
        this.forfaitService = forfaitService;
        this.conventionForfaitService = conventionForfaitService;
        this.conventionPaquetBenService = conventionPaquetBenService;
        this.paquetSoinUnitePrestationService = paquetSoinUnitePrestationService;
        this.relationService = relationService;
        this.cotisationService = cotisationService;
        this.typeBeneficiaireService = typeBeneficiaireService;
        this.adhesionService = adhesionService;
        this.titulaireService = titulaireService;
        this.historiqueService = historiqueService;
    }

    /**
     * {@code POST  /beneficiaires} : Create a new beneficiaire.
     *
     * @param beneficiaireDTO the beneficiaireDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with
     *         body the new beneficiaireDTO, or with status
     *         {@code 400 (Bad Request)} if the beneficiaire has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @Transactional
    @PostMapping("/beneficiaires")
    public ResponseEntity<BeneficiaireDTO> createBeneficiaire(@RequestBody BeneficiaireDTO beneficiaireDTO)
            throws URISyntaxException {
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

    // Ajout beneficiaire SUNU CSU

    /**
     * {@code POST  /beneficiaires} : Create a new beneficiaire.
     *
     * @param beneficiaireDTO the beneficiaireDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with
     *         body the new beneficiaireDTO, or with status
     *         {@code 400 (Bad Request)} if the beneficiaire has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */

    @Transactional
    @PostMapping("/beneficiairesunu")
    public ResponseEntity<BeneficiaireDTO> createBeneficiaireSunu(@RequestBody BeneficiaireDTO beneficiaireDTO)
            throws URISyntaxException {
        // Étape 1 : Récupération des informations nécessaires
        List<BeneficiaireDTO> beneficiairesA = beneficiaireService.listNbreAdherent(beneficiaireDTO.getStructureId());

        List<BeneficiaireDTO> beneficiairesP = beneficiaireService.listPopulation(beneficiaireDTO.getStructureId());

        List<Long> idAdherent = beneficiaireRepository.recuperationTitulaire(
                beneficiaireDTO.getStructureId(),
                beneficiaireDTO.getAdhesion().getId());

        // Étape 2 : Gestion de l'adhérent principal (Titulaire)
        Long titulaireId;
        if (idAdherent.isEmpty()) {
            // Si aucun titulaire, création d'un nouveau titulaire
            beneficiaireDTO.setAdherent(true);
            TitulaireDTO newTitulaire = new TitulaireDTO();
            newTitulaire.setNom(beneficiaireDTO.getNom());
            newTitulaire.setPrenom(beneficiaireDTO.getPrenom());

            TitulaireDTO savedTitulaire = titulaireService.save(newTitulaire);
            titulaireId = savedTitulaire.getId();
            beneficiaireDTO.setTitulaire(savedTitulaire);
        } else {
            // Si un titulaire existe déjà
            titulaireId = idAdherent.get(0);
            beneficiaireDTO.setAdherent(false);
            TitulaireDTO existingTitulaire = new TitulaireDTO();
            existingTitulaire.setId(titulaireId);
            beneficiaireDTO.setTitulaire(existingTitulaire);
        }

        List<BeneficiaireDTO> listNbreBenefdeMAdherent = beneficiaireService.listNbreBenefdeMAdherent(
                beneficiaireDTO.getStructureId(),
                titulaireId);

        List<BeneficiaireDTO> beneficiairesSelect = beneficiaireService.listNbreAdherentSelect(
                beneficiaireDTO.getStructureId(),
                titulaireId);

        // Étape 3 : Gestion des adhésions
        Optional<AdhesionDTO> adhesionDTO = adhesionService.findOne(beneficiaireDTO.getAdhesion().getId());
        if (adhesionDTO.isEmpty()) {
            throw new BadRequestAlertException("Adhésion introuvable", ENTITY_NAME, "adhesionnotfound");
        }
        beneficiaireDTO.setAdhesion(adhesionDTO.get());
        List<BeneficiaireDTO> ensembleBeneficiaire = beneficiaireService.listNbreBenefAdhesion(
                beneficiaireDTO.getStructureId(),
                beneficiaireDTO.getAdhesion().getId());

        int newMemberCount = ensembleBeneficiaire.size() + 1;
        beneficiaireDTO.getAdhesion().setNbrMembreInsert(newMemberCount);
        adhesionService.save(beneficiaireDTO.getAdhesion());

        if (newMemberCount > beneficiaireDTO.getAdhesion().getNbrMembre()) {
            beneficiaireDTO.getAdhesion().setNbrMembre(newMemberCount);
            adhesionService.save(beneficiaireDTO.getAdhesion());
        }

        // Étape 4 : Vérification des règles de gestion
        if (beneficiaireDTO.getAdhesion().getTypeBeneficiaire().getEstFe() != null &&
                beneficiaireDTO.getAdhesion().getTypeBeneficiaire().getEstFe() &&
                beneficiaireDTO.getSexe() != Sexe.FEMININ) {
            throw new BadRequestAlertException(
                    "Le bénéficiaire doit être de sexe féminin",
                    ENTITY_NAME,
                    "gendererror");
        }

        // Étape 5 : Génération du code bénéficiaire
        String codeB;
        if (beneficiairesSelect.isEmpty()) {
            codeB = String.format(
                    "%s/%d/%d/%d",
                    beneficiaireDTO.getAdhesion().getCodeRegion(),
                    beneficiairesA.size() + 1,
                    beneficiairesP.size() + 1,
                    listNbreBenefdeMAdherent.size() + 1);
        } else {
            String[] words = beneficiairesSelect.get(0).getCode().split("/");
            codeB = String.format(
                    "%s/%s/%d/%d",
                    beneficiaireDTO.getAdhesion().getCodeRegion(),
                    words[1],
                    beneficiairesP.size() + 1,
                    listNbreBenefdeMAdherent.size() + 1);
        }

        // Vérification de l'unicité du code
        Optional<BeneficiaireDTO> existingBeneficiaire = beneficiaireService.findByCode(codeB);
        if (existingBeneficiaire.isPresent()) {
            throw new BadRequestAlertException(
                    String.format("Le code '%s' est déjà utilisé par : '%s %s'.",
                            codeB, existingBeneficiaire.get().getNom(), existingBeneficiaire.get().getPrenom()),
                    ENTITY_NAME,
                    "codeexists");
        }

        // Étape 6 : Finalisation de l'enregistrement
        Instant currentDate = Instant.now();
        beneficiaireDTO.setEtat("Active");
        beneficiaireDTO.setTypeBeneficiaire(beneficiaireDTO.getAdhesion().getTypeBeneficiaire());
        beneficiaireDTO.setQuitter(false);
        beneficiaireDTO.setCode(codeB);
        beneficiaireDTO.setDateInsert(currentDate);

        BeneficiaireDTO result = beneficiaireService.save(beneficiaireDTO);

        return ResponseEntity
                .created(new URI("/api/beneficiairesunu/" + result.getId()))
                .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME,
                        result.getId().toString()))
                .body(result);
    }

    /**
     * {@code POST  /beneficiaires/adherent} : Create a new beneficiaire.
     *
     * @param beneficiaireDTO the beneficiaireDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with
     *         body the new beneficiaireDTO, or with status
     *         {@code 400 (Bad Request)} if the beneficiaire has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @Transactional
    @PostMapping("/beneficiaires/adherent")
    public ResponseEntity<BeneficiaireDTO> createBeneficiaireAdherent(@RequestBody BeneficiaireDTO beneficiaireDTO)
            throws URISyntaxException {
        Optional<AdhesionDTO> adhesionDTO = adhesionService.findOne(beneficiaireDTO.getAdhesion().getId());
        if (!adhesionDTO.isPresent()) {
            throw new BadRequestAlertException("Adhesion introuvable", ENTITY_NAME, "Adhesion introuvable");
        }
        TitulaireDTO titulaireDTO = new TitulaireDTO();

        // Lister la taille des adhérents
        List<BeneficiaireDTO> beneficiaires = beneficiaireService
                .listNbreAdherent(adhesionDTO.get().getStructureId());
        // Lister le nombre de population dans la structure
        List<BeneficiaireDTO> beneficiairesP = beneficiaireService
                .listPopulation(adhesionDTO.get().getStructureId());
        // gestion des femmes enceintes
        Sexe sexe = Sexe.FEMININ;
        if (adhesionDTO.get().getTypeBeneficiaire().getEstFe() != null &&
                adhesionDTO.get().getTypeBeneficiaire().getEstFe() == true &&
                beneficiaireDTO.getSexe() != sexe.FEMININ) {
            throw new BadRequestAlertException(
                    "Le bénéficiaire doit être de sexe féminin",
                    ENTITY_NAME,
                    "Le bénéficiaire doit être de sexe féminin");
        }

        // Ajout dans la table titulaire
        titulaireDTO.setNom(beneficiaireDTO.getNom());
        titulaireDTO.setPrenom(beneficiaireDTO.getPrenom());
        titulaireDTO.setAdresse(beneficiaireDTO.getAdresse());
        titulaireDTO.setTelephone(beneficiaireDTO.getTelephone());
        TitulaireDTO titulaire = titulaireService.save(titulaireDTO);

        Instant dateCurrent = Instant.now();
        Date dateEnregistrement = new Date();
        Instant dateCreation = Instant.now();
        String codeB = adhesionDTO.get().getCodeRegion() +
                "/" +
                (beneficiaires.size() + 1) +
                "/" +
                (beneficiairesP.size() + 1) +
                "/" +
                (adhesionDTO.get().getNbrMembreInsert() + 1);

        // Vérif Unicité code benef pour la structure connecté
        Optional<BeneficiaireDTO> verifCodeBenefDTO = beneficiaireService
                .findByCode(codeB);
        if (verifCodeBenefDTO.isPresent()) {
            throw new BadRequestAlertException("Le code '" + codeB
                    + "' est déjà utilisé par le paquet de soins : '"
                    + verifCodeBenefDTO.get().getCode() + "'.",
                    ENTITY_NAME, "codeexists");
        }

        // String generatedStringCB = "FK1.0700.0312"+value+"." + value;
        beneficiaireDTO.setCode(codeB);
        beneficiaireDTO.setNom(beneficiaireDTO.getNom());
        beneficiaireDTO.setPrenom(beneficiaireDTO.getPrenom());
        beneficiaireDTO.setAdresse(beneficiaireDTO.getAdresse());
        beneficiaireDTO.setTypePiece(beneficiaireDTO.getTypePiece());
        beneficiaireDTO.setNumeroPiece(beneficiaireDTO.getNumeroPiece());
        beneficiaireDTO.setSexe(beneficiaireDTO.getSexe());
        beneficiaireDTO.setDateNaissance(beneficiaireDTO.getDateNaissance());
        beneficiaireDTO.setLieuNaissance(beneficiaireDTO.getLieuNaissance());
        beneficiaireDTO.setCreatewhithadhesion(true);
        beneficiaireDTO.setQuitter(false);
        // beneficiaireDTO.setEmail(null);
        beneficiaireDTO.setTelephone(beneficiaireDTO.getTelephone());
        // beneficiaireDTO.setCotisation(resultCotisation);
        beneficiaireDTO.setAdhesion(adhesionDTO.get());
        beneficiaireDTO.setDateInsert(dateCurrent);
        beneficiaireDTO.setStructureId(adhesionDTO.get().getStructureId());
        // beneficiaireDTO.setCode(generatedStringCB);
        beneficiaireDTO.setAdherent(true);
        beneficiaireDTO.setEtat("Active");
        beneficiaireDTO.setStatut(beneficiaireDTO.getStatut());
        beneficiaireDTO.setTitulaire(titulaire);

        beneficiaireDTO.setTypeBeneficiaire(adhesionDTO.get().getTypeBeneficiaire());
        beneficiaireDTO.getAdhesion()
                .setNbrMembreInsert(beneficiaireDTO.getAdhesion().getNbrMembreInsert() + 1);
        adhesionService.save(beneficiaireDTO.getAdhesion());
        BeneficiaireDTO benef = beneficiaireService.save(beneficiaireDTO);

        // Ajout historique beneficiaire
        beneficiaireDTO.setDateUpdate(dateCurrent);
        HistoriqueDTO historiqueDTO = new HistoriqueDTO();
        historiqueDTO.setBeneficiaire(beneficiaireDTO.getNom() + " " + beneficiaireDTO.getPrenom());
        historiqueDTO.setBeneficiaireId(beneficiaireDTO.getId());
        historiqueDTO.setDateAjout(dateCurrent);
        historiqueDTO.setStructureId(beneficiaireDTO.getStructureId());
        historiqueDTO.setGroupeAdhesion(beneficiaireDTO.getAdhesion().getDenomination());
        historiqueDTO.setDateDebutC(beneficiaireDTO.getDateDebutc());
        historiqueDTO.setDateFinC(beneficiaireDTO.getDateFinc());
        historiqueDTO.setStatut(beneficiaireDTO.getStatut());
        historiqueDTO.setEtat(beneficiaireDTO.getEtat());
        HistoriqueDTO resultH = historiqueService.save(historiqueDTO);

        return ResponseEntity
                .created(new URI("/api/beneficiaires/" + benef.getId()))
                .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME,
                        benef.getId().toString()))
                .body(benef);
    }

    /**
     * GET /beneficiaires/flitre : get all beneficiaire by beneficiaireIds and
     * Tranche Age.
     *
     * @param beneficiaireIds,trancheDebut,trancheFin
     * @return the ResponseEntity with status 200 (OK) and the list of
     *         typeBeneficiaires in body
     */
    @GetMapping("/beneficiaires/filtre/infos")
    public List<Beneficiaire> findInfosByBeneficiaireIdAndTrancheAge(
            @RequestParam(value = "idsBeneficiaire") String idsBeneficiaire,
            @RequestParam(value = "trancheDebut") int trancheDebut,
            @RequestParam(value = "trancheFin") int trancheFin) {
        log.debug("REST request to get List of PersonPhysiqueIds and Tranche Age : {}-{}-{}", idsBeneficiaire,
                trancheDebut, trancheFin);
        String[] tabIds = idsBeneficiaire.split("@");
        List<Long> beneficiaireIds = new ArrayList<Long>();
        for (int i = 0; i < tabIds.length; i++) {
            if (tabIds[i] != null) {
                beneficiaireIds.add(Long.parseLong(tabIds[i]));
            }
        }
        LocalDate today = LocalDate.now();
        LocalDate dateDebut = null;
        LocalDate dateFin = null;
        if (trancheDebut > 0) {
            dateDebut = today.minusYears(trancheDebut);
            dateFin = today.minusYears(trancheFin);
        }

        return beneficiaireService.findInfosByBeneficiaireIdAndTrancheAge(beneficiaireIds, dateDebut, dateFin);
    }

    /**
     * {@code POST  /adhesion-beneficiaires/importation} : Create a new
     * beneficiaire.
     *
     * @param beneficiaireDTO the beneficiaireDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with
     *         body the new beneficiaireDTO, or with status
     *         {@code 400 (Bad Request)} if the beneficiaire has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    // @PostMapping("/adhesion-beneficiaires/importation")
    // @Transactional
    /*
     * ResponseEntity<BeneficiaireDTO> createBeneficiaireAdhesion(@RequestBody
     * BeneficiaireDTO beneficiaireDTO)
     * throws URISyntaxException {
     * log.debug("REST request to save Beneficiaire : {}", beneficiaireDTO);
     *
     * if (beneficiaireDTO.getId() != null) {
     * throw new
     * BadRequestAlertException("A new beneficiaire cannot already have an ID",
     * ENTITY_NAME,
     * "idexists");
     * }
     * // Lister le nombre d'adherents
     * List<BeneficiaireDTO> beneficiairesA = beneficiaireService
     * .listNbreAdherent(beneficiaireDTO.getStructureId());
     * log.debug("taillle des adherents dans benefff : {}", beneficiairesA);
     * // Lister le nombre de population dans la structure
     * List<BeneficiaireDTO> beneficiairesP = beneficiaireService
     * .listPopulation(beneficiaireDTO.getStructureId());
     * log.debug("taillle Population benef : {}", beneficiairesP.size());
     *
     * // controle sur les beneficiaires d'un groupe
     * List<BeneficiaireDTO> ensembleBeneficiaire =
     * beneficiaireService.listNbreBenefAdhesion(
     * beneficiaireDTO.getStructureId(), beneficiaireDTO.getAdhesion().getId());
     * // log.debug("obtenir la taille : {}", ensembleBeneficiaire.size());
     * if (beneficiaireDTO.getAdhesion().getNbrMembre() <
     * (ensembleBeneficiaire.size() + 1)) {
     * throw new BadRequestAlertException(
     * "Vous avez atteint le nombre maximal de membre dans le groupe", ENTITY_NAME,
     * "Vous avez atteint le nombre maximal de membre dans le groupe");
     * }
     *
     * // Lister l'adherent selectionné
     * List<BeneficiaireDTO> beneficiairesSelect =
     * beneficiaireService.listNbreAdherentSelect(
     * beneficiaireDTO.getStructureId(), beneficiaireDTO.getTitulaire().getId());
     *
     * log.debug("adherent en coursjdjjjj : {}",
     * beneficiairesSelect.get(0).getCode());
     *
     * // Lister la position du beneficiaire
     * List<BeneficiaireDTO> listNbreBenefdeMAdherent =
     * beneficiaireService.listNbreBenefdeMAdherent(
     * beneficiaireDTO.getStructureId(), beneficiaireDTO.getTitulaire().getId());
     *
     * // Tableau pour delimiter le code de l'adherent
     * String[] words = beneficiairesSelect.get(0).getCode().split("/");
     * // codification code beneficiaire
     * String codeB = beneficiaireDTO.getAdhesion().getCodeRegion() + "/" + words[1]
     * + "/"
     * + (beneficiairesP.size() + 1) + "/" + listNbreBenefdeMAdherent.size();
     * beneficiaireDTO.setCode(codeB);
     * beneficiaireDTO.setNom(beneficiaireDTO.getNom());
     * beneficiaireDTO.setSexe(beneficiaireDTO.getSexe());
     * beneficiaireDTO.setPrenom(beneficiaireDTO.getPrenom());
     * beneficiaireDTO.setAdresse(beneficiaireDTO.getAdresse());
     * beneficiaireDTO.setDateNaissance(beneficiaireDTO.getDateNaissance());
     * beneficiaireDTO.setAutreRelation(beneficiaireDTO.getAutreRelation());
     * beneficiaireDTO.setLieuNaissance(beneficiaireDTO.getLieuNaissance());
     * beneficiaireDTO.setNumeroPiece(beneficiaireDTO.getNumeroPiece());
     * beneficiaireDTO.setTypePiece(beneficiaireDTO.getTypePiece());
     * beneficiaireDTO.setTelephone(beneficiaireDTO.getTelephone());
     * // beneficiaireDTO.setAdhesion(beneficiaireDTO.getAdhesion());
     * beneficiaireDTO.setAdherent(false);
     * Instant dateCurrent = Instant.now();
     * beneficiaireDTO.setEtat("Active");
     * // beneficiaireDTO.setAdherent(false);
     * beneficiaireDTO.setDateInsert(dateCurrent);
     *
     * BeneficiaireDTO result = beneficiaireService.save(beneficiaireDTO);
     *
     * return ResponseEntity
     * .created(new URI("/api/adhesion-beneficiaires/importation/" +
     * result.getId()))
     * .headers(HeaderUtil.createEntityCreationAlert(applicationName, true,
     * ENTITY_NAME,
     * result.getId().toString()))
     * .body(result);
     * }
     */
    //

    /**
     * {@code POST  /adhesion-beneficiaires/importation} : Create a new
     * beneficiaire.
     *
     * @param beneficiaireDTO the beneficiaireDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with
     *         body the new beneficiaireDTO, or with status
     *         {@code 400 (Bad Request)} if the beneficiaire has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */

    // version corrigé sans control nb benef
    @PostMapping("/adhesion-beneficiaires/importation")
    @Transactional
    public @ResponseBody List<BeneficiaireDTO> createBeneficiaireAdhesion(
            @RequestBody List<BeneficiaireDTO> beneficiaireDTO) {
        List<BeneficiaireDTO> listBen = new ArrayList<>();
        log.debug("REST request to save Beneficiaire : {}", beneficiaireDTO);

        for (int i = 0; i < beneficiaireDTO.size(); i++) {
            if (beneficiaireDTO.get(i).getId() != null) {
                throw new BadRequestAlertException("A new beneficiaire cannot already have an ID",
                        ENTITY_NAME,
                        "idexists");
            }

            // Gestion des femmes enceintes
            if (beneficiaireDTO.get(i).getAdhesion() != null &&
                    beneficiaireDTO.get(i).getAdhesion().getTypeBeneficiaire() != null &&
                    beneficiaireDTO.get(i).getAdhesion().getTypeBeneficiaire().getEstFe() != null &&
                    beneficiaireDTO.get(i).getAdhesion().getTypeBeneficiaire().getEstFe() &&
                    beneficiaireDTO.get(i).getSexe() != null &&
                    beneficiaireDTO.get(i).getSexe() != Sexe.FEMININ) {

                int j = i + 1;
                throw new BadRequestAlertException(
                        "Le bénéficiaire de la ligne " + j + " doit être de sexe féminin",
                        ENTITY_NAME,
                        "Le bénéficiaire de la ligne " + j + " doit être de sexe féminin");
            }

            // Lister le nombre d'adhérents
            List<BeneficiaireDTO> beneficiairesA = beneficiaireService
                    .listNbreAdherent(beneficiaireDTO.get(i).getStructureId());
            log.debug("Taille des adhérents dans benefff : {}", beneficiairesA);

            // Lister le nombre de population dans la structure
            List<BeneficiaireDTO> beneficiairesP = beneficiaireService
                    .listPopulation(beneficiaireDTO.get(i).getStructureId());
            log.debug("Taille Population beneficiairesP : {}", beneficiairesP.size());

            log.debug("beneficiaireDTO.get(i).getStructureId() : {},{}",
                    beneficiaireDTO.get(i).getStructureId(),
                    beneficiaireDTO.get(i).getAdhesion().getId());

            // Contrôle sur les bénéficiaires d'un groupe
            List<BeneficiaireDTO> ensembleBeneficiaire = beneficiaireService.listNbreBenefAdhesion(
                    beneficiaireDTO.get(i).getStructureId(),
                    beneficiaireDTO.get(i).getAdhesion().getId());

            // Lister l'adhérent sélectionné
            List<BeneficiaireDTO> beneficiairesSelect = beneficiaireService.listNbreAdherentSelect(
                    beneficiaireDTO.get(i).getStructureId(),
                    beneficiaireDTO.get(i).getTitulaire().getId());

            // Lister la position du bénéficiaire
            List<BeneficiaireDTO> listNbreBenefdeMAdherent = beneficiaireService.listNbreBenefdeMAdherent(
                    beneficiaireDTO.get(i).getStructureId(),
                    beneficiaireDTO.get(i).getTitulaire().getId());

            log.debug("Taille listNbreBenefdeMAdherent : {}", listNbreBenefdeMAdherent.size());

            // Tableau pour délimiter le code de l'adhérent
            String[] words = beneficiairesSelect.get(0).getCode().split("/");

            // Codification code bénéficiaire
            String codeB = beneficiaireDTO.get(i).getAdhesion().getCodeRegion() +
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
                throw new BadRequestAlertException("Le code '" + codeB
                        + "' est déjà utilisé par le paquet de soins : '"
                        + verifCodeBenefDTO.get().getCode() + "'.",
                        ENTITY_NAME, "codeexists");
            }
            beneficiaireDTO.get(i).setCode(codeB);

            // Condition pour définir le numéro RNU
            if (beneficiaireDTO.get(i).getAdhesion().getTypeBeneficiaire().getCode().equals("BSF") ||
                    beneficiaireDTO.get(i).getAdhesion().getTypeBeneficiaire().getCode()
                            .equals("CEC")) {
                beneficiaireDTO.get(i).setNumRNU(beneficiaireDTO.get(i).getNumRNU());
            } else {
                beneficiaireDTO.get(i).setNumRNU(null);
            }

            beneficiaireDTO.get(i).getAdhesion().setNbrMembreInsert(ensembleBeneficiaire.size() + 1);
            adhesionService.save(beneficiaireDTO.get(i).getAdhesion());

            log.debug(
                    "Taille testttttt : {}, {}, {}, {}",
                    i,
                    beneficiaireDTO.get(i).getAdhesion().getNbrMembre(),
                    beneficiaireDTO.get(i).getAdhesion().getNbrMembreInsert(),
                    ensembleBeneficiaire.size());

            if (beneficiaireDTO.get(i).getAdhesion().getNbrMembre() < (ensembleBeneficiaire.size() + 1)) {
                beneficiaireDTO.get(i).getAdhesion()
                        .setNbrMembre(beneficiaireDTO.get(i).getAdhesion()
                                .getNbrMembreInsert());
                adhesionService.save(beneficiaireDTO.get(i).getAdhesion());
            }

            beneficiaireDTO.get(i).setAdherent(false);
            Instant dateCurrent = Instant.now();
            beneficiaireDTO.get(i).setEtat("Active");
            beneficiaireDTO.get(i).setQuitter(false);
            beneficiaireDTO.get(i).setDateInsert(dateCurrent);

            BeneficiaireDTO result = beneficiaireService.save(beneficiaireDTO.get(i));
            listBen.add(result);
        }
        return listBen;
    }

    // Avec control nb benef
    /*
     * @PostMapping("/adhesion-beneficiaires/importation")
     *
     * @Transactional
     * public @ResponseBody List<BeneficiaireDTO>
     * createBeneficiaireAdhesion(@RequestBody List<BeneficiaireDTO>
     * beneficiaireDTO) {
     * List<BeneficiaireDTO> listBen = new ArrayList<BeneficiaireDTO>();
     * log.debug("REST request to save Beneficiaire : {}", beneficiaireDTO);
     * for (int i = 0; i < beneficiaireDTO.size(); i++) {
     * if (beneficiaireDTO.get(i).getId() != null) {
     * throw new
     * BadRequestAlertException("A new beneficiaire cannot already have an ID",
     * ENTITY_NAME, "idexists");
     *
     * }
     *
     * // gestion des femmes enceintes
     * Sexe sexe = Sexe.FEMININ;
     * int j = i + 1;
     * if (
     * beneficiaireDTO.get(i).getAdhesion().getTypeBeneficiaire().getEstFe() != null
     * &&
     * beneficiaireDTO.get(i).getAdhesion().getTypeBeneficiaire().getEstFe() == true
     * &&
     * beneficiaireDTO.get(i).getSexe() != sexe.FEMININ
     * ) {
     * throw new BadRequestAlertException(
     * "Le bénéficiaire de la ligne " + j + " doit être de sexe féminin",
     * ENTITY_NAME,
     * "Le bénéficiaire de la ligne " + j + " doit être de sexe féminin"
     * );
     * }
     *
     *
     *
     * // Lister le nombre d'adherents
     * List<BeneficiaireDTO> beneficiairesA =
     * beneficiaireService.listNbreAdherent(beneficiaireDTO.get(i).getStructureId())
     * ;
     * log.debug("taillle des adherents dans benefff : {}", beneficiairesA);
     * // Lister le nombre de population dans la structure
     * List<BeneficiaireDTO> beneficiairesP =
     * beneficiaireService.listPopulation(beneficiaireDTO.get(i).getStructureId());
     * log.debug("taillle Population beneficiairesP : {}", beneficiairesP.size());
     *
     * // controle sur les beneficiaires d'un groupe
     * List<BeneficiaireDTO> ensembleBeneficiaire =
     * beneficiaireService.listNbreBenefAdhesion(
     * beneficiaireDTO.get(i).getStructureId(),
     * beneficiaireDTO.get(i).getAdhesion().getId()
     * );
     *
     * // Lister l'adherent selectionné
     * List<BeneficiaireDTO> beneficiairesSelect =
     * beneficiaireService.listNbreAdherentSelect(
     * beneficiaireDTO.get(i).getStructureId(),
     * beneficiaireDTO.get(i).getTitulaire().getId()
     * );
     *
     * // Lister la position du beneficiaire
     * List<BeneficiaireDTO> listNbreBenefdeMAdherent =
     * beneficiaireService.listNbreBenefdeMAdherent(
     * beneficiaireDTO.get(i).getStructureId(),
     * beneficiaireDTO.get(i).getTitulaire().getId()
     * );
     *
     * log.debug("taillle listNbreBenefdeMAdherent : {}", beneficiairesP.size());
     *
     * // Tableau pour delimiter le code de l'adherent
     * String[] words = beneficiairesSelect.get(0).getCode().split("/");
     * // codification code beneficiaire
     *
     * String codeB =
     * beneficiaireDTO.get(i).getAdhesion().getCodeRegion() +
     * "/" +
     * words[1] +
     * "/" +
     * (beneficiairesP.size() + 1) +
     * "/" +
     * (listNbreBenefdeMAdherent.size() + 1);
     * beneficiaireDTO.get(i).setCode(codeB);
     * /* beneficiaireDTO.get(i).setTypeBeneficiaire(beneficiaireDTO.get(i).
     * getTypeBeneficiaire());
     * beneficiaireDTO.get(i).setNom(beneficiaireDTO.get(i).getNom());
     * beneficiaireDTO.get(i).setSexe(beneficiaireDTO.get(i).getSexe());
     * beneficiaireDTO.get(i).setPrenom(beneficiaireDTO.get(i).getPrenom());
     * beneficiaireDTO.get(i).setAdresse(beneficiaireDTO.get(i).getAdresse());
     * beneficiaireDTO.get(i).setDateNaissance(beneficiaireDTO.get(i).
     * getDateNaissance());
     *
     *
     * log.debug(" beneficiaireDTO.get(i).dateNaissance : {}",
     * beneficiaireDTO.get(i).dateNaissance);
     *
     *
     *
     *
     *
     *
     * beneficiaireDTO.get(i).setAutreRelation(beneficiaireDTO.get(i).
     * getAutreRelation());
     * beneficiaireDTO.get(i).setLieuNaissance(beneficiaireDTO.get(i).
     * getLieuNaissance());
     * beneficiaireDTO.get(i).setNumeroPiece(beneficiaireDTO.get(i).getNumeroPiece()
     * );
     * beneficiaireDTO.get(i).setTypePiece(beneficiaireDTO.get(i).getTypePiece());
     * beneficiaireDTO.get(i).setTelephone(beneficiaireDTO.get(i).getTelephone());
     * beneficiaireDTO.get(i).setAdherent(beneficiaireDTO.get(i).getAdherent());
     * beneficiaireDTO.get(i).setEnceinte(beneficiaireDTO.get(i).getEnceinte());
     * beneficiaireDTO.get(i).setAligner(beneficiaireDTO.get(i).getAligner());
     * beneficiaireDTO.get(i).setEnceinte(beneficiaireDTO.get(i).getEnceinte());
     * beneficiaireDTO.get(i).setEmail(beneficiaireDTO.get(i).getEmail());
     * beneficiaireDTO.get(i).setActivitePrincipal(beneficiaireDTO.get(i).
     * getActivitePrincipal());
     * beneficiaireDTO.get(i).setCommune(beneficiaireDTO.get(i).getCommune());
     */
    /*
     * if (
     * beneficiaireDTO.get(i).getAdhesion().getTypeBeneficiaire().getCode() !=
     * "BSF"||
     * beneficiaireDTO.get(i).getAdhesion().getTypeBeneficiaire().getCode()!="CEC"
     * ) {
     * beneficiaireDTO.get(i).setNumRNU(null);
     * }else{
     * beneficiaireDTO.get(i).setNumRNU(beneficiaireDTO.get(i).getNumRNU());
     *
     * }
     *
     * beneficiaireDTO.get(i).getAdhesion().setNbrMembreInsert(ensembleBeneficiaire.
     * size() + 1);
     * adhesionService.save(beneficiaireDTO.get(i).getAdhesion());
     *
     * log.debug(
     * "taillle testttttt :{},{}, {},{}",
     * i,
     * beneficiaireDTO.get(i).getAdhesion().getNbrMembre(),
     * beneficiaireDTO.get(i).getAdhesion().getNbrMembreInsert(),
     * ensembleBeneficiaire.size()
     * );
     * if (beneficiaireDTO.get(i).getAdhesion().getNbrMembre() <
     * (ensembleBeneficiaire.size() + 1)) {
     * beneficiaireDTO.get(i).getAdhesion().setNbrMembre(beneficiaireDTO.get(i).
     * getAdhesion().getNbrMembreInsert());
     *
     * adhesionService.save(beneficiaireDTO.get(i).getAdhesion());
     * }
     * beneficiaireDTO.get(i).setAdherent(false);
     * Instant dateCurrent = Instant.now();
     * beneficiaireDTO.get(i).setEtat("Active");
     * beneficiaireDTO.get(i).setQuitter(false);
     * // beneficiaireDTO.setAdherent(false);
     * beneficiaireDTO.get(i).setDateInsert(dateCurrent);
     *
     * BeneficiaireDTO result = beneficiaireService.save(beneficiaireDTO.get(i));
     * listBen.add(result);
     * }
     * return listBen;
     * }
     */
    //

    /**
     * {@code PUT  /beneficiaires/:id} : Updates an existing beneficiaire.
     *
     * @param id              the id of the beneficiaireDTO to save.
     * @param beneficiaireDTO the beneficiaireDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body
     *         the updated beneficiaireDTO,
     *         or with status {@code 400 (Bad Request)} if the beneficiaireDTO is
     *         not valid,
     *         or with status {@code 500 (Internal Server Error)} if the
     *         beneficiaireDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/beneficiaires/{id}")
    public ResponseEntity<BeneficiaireDTO> updateBeneficiaire(
            @PathVariable(value = "id", required = false) final Long id,
            @RequestBody BeneficiaireDTO beneficiaireDTO) throws URISyntaxException {
        log.debug("REST request to update Beneficiaire : {}, {}", id, beneficiaireDTO);
        if (beneficiaireDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, beneficiaireDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!beneficiaireRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }
        // Ajout historique beneficiaire
        Instant dateCurrent = Instant.now();
        beneficiaireDTO.setDateUpdate(dateCurrent);
        if ("REJETE".equals(beneficiaireDTO.getStatut())) {
            beneficiaireDTO.setStatut("SAISI");
        }
        HistoriqueDTO historiqueDTO = new HistoriqueDTO();
        historiqueDTO.setBeneficiaire(beneficiaireDTO.getNom() + " " + beneficiaireDTO.getPrenom());
        historiqueDTO.setBeneficiaireId(beneficiaireDTO.getId());
        historiqueDTO.setDateAjout(dateCurrent);
        historiqueDTO.setStructureId(beneficiaireDTO.getStructureId());
        historiqueDTO.setGroupeAdhesion(beneficiaireDTO.getAdhesion().getDenomination());
        historiqueDTO.setDateDebutC(beneficiaireDTO.getDateDebutc());
        historiqueDTO.setDateFinC(beneficiaireDTO.getDateFinc());
        historiqueDTO.setEtat(beneficiaireDTO.getEtat());
        historiqueDTO.setStatut(beneficiaireDTO.getStatut());
        HistoriqueDTO resultH = historiqueService.save(historiqueDTO);

        // Optional<BeneficiaireDTO>
        // beneficiaireCode=beneficiaireService.findBeneficiaireByCode(beneficiaireDTO.getCode());
        // Unicité du code du beneficiaire
        /*
         * if(beneficiaireCode.isPresent()){
         * // throw new CodeException();
         * throw new BadRequestAlertException("Ce code existe deja", ENTITY_NAME,
         * "Ce code existe deja");
         * }
         */
        BeneficiaireDTO result = beneficiaireService.save(beneficiaireDTO);
        return ResponseEntity
                .ok()
                .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME,
                        beneficiaireDTO.getId().toString()))
                .body(result);
    }
    /*
    
     */
    /**
     * {@code PUT  /beneficiaires/:id} : Updates an existing beneficiaire.
     *
     * @param id              the id of the beneficiaireDTO to save.
     * @param beneficiaireDTO the beneficiaireDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body
     *         the updated beneficiaireDTO,
     *         or with status {@code 400 (Bad Request)} if the beneficiaireDTO is
     *         not valid,
     *         or with status {@code 500 (Internal Server Error)} if the
     *         beneficiaireDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     *//*
        *
        * @PutMapping("/quitter-beneficiaires/{id}")
        * public ResponseEntity<BeneficiaireDTO> quitterBeneficiaire(
        *
        * @PathVariable(value = "id", required = false) final Long id,
        *
        * @RequestBody BeneficiaireDTO beneficiaireDTO
        * ) throws URISyntaxException {
        * log.debug("REST request to update Beneficiaire : {}, {}", id,
        * beneficiaireDTO);
        * if (beneficiaireDTO.getId() == null) {
        * throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        * }
        * if (!Objects.equals(id, beneficiaireDTO.getId())) {
        * throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        * }
        *
        * if (!beneficiaireRepository.existsById(id)) {
        * throw new BadRequestAlertException("Entity not found", ENTITY_NAME,
        * "idnotfound");
        * }
        * // Ajout historique beneficiaire
        * Instant dateCurrent = Instant.now();
        * beneficiaireDTO.setDateUpdate(dateCurrent);
        * HistoriqueDTO historiqueDTO = new HistoriqueDTO();
        * historiqueDTO.setBeneficiaire(beneficiaireDTO.getNom() + " " +
        * beneficiaireDTO.getPrenom());
        * historiqueDTO.setBeneficiaireId(beneficiaireDTO.getId());
        * historiqueDTO.setDateAjout(dateCurrent);
        * historiqueDTO.setStructureId(beneficiaireDTO.getStructureId());
        * historiqueDTO.setGroupeAdhesion(beneficiaireDTO.getAdhesion().getDenomination
        * ());
        * historiqueDTO.setDateDebutC(beneficiaireDTO.getDateDebutc());
        * historiqueDTO.setDateFinC(beneficiaireDTO.getDateFinc());
        * historiqueDTO.setStatut(beneficiaireDTO.getEtat());
        * HistoriqueDTO resultH = historiqueService.save(historiqueDTO);
        *
        * beneficiaireDTO.setQuitter(true);
        * BeneficiaireDTO result = beneficiaireService.save(beneficiaireDTO);
        * return ResponseEntity
        * .ok()
        * .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true,
        * ENTITY_NAME, beneficiaireDTO.getId().toString()))
        * .body(result);
        * }
        */

    /*
     * @GetMapping("/beneficiaires-cotise")
     * public List<BeneficiaireCotisationDto> findAllBeneficiaireCotise(
     *
     * @RequestParam(value = "structureId") Long structureId,
     *
     * @RequestParam(value = "today") LocalDate today) {
     * log.debug("REST request to get a page of beneficiares");
     * List<BeneficiaireCotisationDto> page =
     * beneficiaireService.findAllBeneficiaireCotise(structureId,
     * today);
     * // log.debug("REST page.getContent():{}",
     * // page.getContent().get(0).getIdBeneficiaire());
     * if (page.size() > 0) {
     * for (int i = 0; i < page.size(); i++) {
     * log.debug("REST i:{}", i);
     * Optional<BeneficiaireDTO> beneficiaireDTO = beneficiaireService
     * .findOne(page.get(i).getIdBeneficiaire());
     *
     * if (beneficiaireDTO.get().getAligner() == null) {
     * log.debug("REST dans if null:");
     * beneficiaireDTO.get().setDateDebutc(page.get(i).getDateDebut());
     * beneficiaireDTO.get().setDateFinc(page.get(i).getDateFin());
     * beneficiaireService.save(beneficiaireDTO.get());
     *
     * } else {
     * log.debug("dans le else :{}", beneficiaireDTO.get().getAligner());
     *
     * Optional<BeneficiaireDTO> adherentDTO = beneficiaireService
     * .getAdherentByBenef(beneficiaireDTO.get().getStructureId(),
     * beneficiaireDTO.get().getTitulaire().getId());
     * beneficiaireDTO.get().setDateDebutc(adherentDTO.get().getDateDebutc());
     * beneficiaireDTO.get().setDateFinc(adherentDTO.get().getDateFinc());
     * beneficiaireService.save(beneficiaireDTO.get());
     *
     * }
     *
     * }
     *
     * }
     * return page;
     * }
     */

    /**
     * {@code GET  /beneficiaires} : get all the beneficiaires.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list
     *         of beneficiaires in body.
     */

    @GetMapping("/ensemblebeneficiaires")
    public Long getNbreBeneficiaireByAdhesion(
            @RequestParam(value = "structureId") Long structureId,
            @RequestParam(value = "adhesionId") Long adhesionId) {
        log.debug("REST request to get nb ensembleBenefs:{}",
                beneficiaireService.getNbreBeneficiaireByAdhesion(structureId, adhesionId));
        return beneficiaireService.getNbreBeneficiaireByAdhesion(structureId, adhesionId);
    }

    @GetMapping("/beneficiaires/getAllByAdhesion")
    public ResponseEntity<List<BeneficiaireDTO>> getBeneficiaireByAdhesion(
            @RequestParam(value = "structureId") Long structureId,
            @RequestParam(value = "adhesionId") Long adhesionId,
            Pageable pageable) {
        log.debug("REST request to get ensembleBenefs:{}");
        Page<BeneficiaireDTO> page = beneficiaireService.getBeneficiaireByAdhesion(structureId, adhesionId,
                pageable);

        HttpHeaders headers = PaginationUtil
                .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    @GetMapping("/beneficiaires/by-adhesionId")
    public ResponseEntity<List<BeneficiaireDTO>> getBeneficiaireByAdhesionId(
            @RequestParam(value = "adhesionId") Long adhesionId,
            Pageable pageable) {
        log.debug("REST request to get ensembleBenefs:{}");
        Page<BeneficiaireDTO> page = beneficiaireService.getBeneficiaireByAdhesionId(adhesionId,
                pageable);

        HttpHeaders headers = PaginationUtil
                .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    @GetMapping("/beneficiaires/by-region")
    public ResponseEntity<List<BeneficiaireDTO>> getBeneficiaireByRegionId(

            @RequestParam(value = "regionId") Long regionId,
            Pageable pageable) {
        log.debug("REST request to get ensembleBenefs:{}");
        Page<BeneficiaireDTO> page = beneficiaireService.getBeneficiaireByRegion(regionId,
                pageable);

        HttpHeaders headers = PaginationUtil
                .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    @GetMapping("/beneficiaires/getAllByStructure")
    public ResponseEntity<List<BeneficiaireDTO>> getNbreBeneficiaireByStructure(
            @RequestParam(value = "structureId") Long structureId,
            Pageable pageable) {
        Page<BeneficiaireDTO> page = beneficiaireService.listBenefByStructure(structureId, pageable);

        HttpHeaders headers = PaginationUtil
                .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    @GetMapping("/beneficiaires/getAllByStructure/inList")
    public ResponseEntity<List<BeneficiaireAllExportDTO>> getBeneficiaireByStructureInList(
            @RequestParam(value = "structureId") Long structureId,
            Pageable pageable) {
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();

        List<BeneficiaireAllExportDTO> page = beneficiaireService.listBenefByStructureInList(structureId);

        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        log.info("TOKEN TOKEN ------------------------ : {}", request.getHeader(AUTHORIZATION_HEADER));
        headers.set("Accept", "application/json");
        headers.add(AUTHORIZATION_HEADER, bearerToken);

        for (BeneficiaireAllExportDTO p : page) {
            BeneficiaireDTO ben = beneficiaireService.findByCode(p.getCode())
                    .orElseThrow(() -> new BadRequestAlertException("Beneficiaire not found", ENTITY_NAME,
                            "beneficiaire_not_found"));

            p.setDepartementId(ben.getDepartementId());
            p.setRegionId(ben.getRegionId());

            try {
                // Get Region
                if (p.getRegionId() != null) {
                    String regionUrl = this.applicationProperties.getRestUrlAdmin() + "/api/localites/"
                            + p.getRegionId();
                    LocaliteDTO region = restTemplate.exchange(
                            regionUrl,
                            HttpMethod.GET,
                            new HttpEntity<>(headers),
                            LocaliteDTO.class).getBody();
                    p.setRegion(region != null ? region.getLibelle() : "N/A");
                }

                // Get Department
                if (p.getDepartementId() != null) {
                    String deptUrl = this.applicationProperties.getRestUrlAdmin() + "/api/localites/"
                            + p.getDepartementId();
                    LocaliteDTO department = restTemplate.exchange(
                            deptUrl,
                            HttpMethod.GET,
                            new HttpEntity<>(headers),
                            LocaliteDTO.class).getBody();
                    p.setDepartement(department != null ? department.getLibelle() : "N/A");
                }

            } catch (Exception e) {
                log.error("Error fetching localite information", e);
                p.setRegion("Error");
                p.setDepartement("Error");
                // Continue processing other records rather than failing the entire request
            }
        }
        return ResponseEntity.ok().body(page);
    }
    /*
     * @GetMapping("/ensemblebeneficiaires")
     * public ResponseEntity<List<Beneficiaire>> findAllBeneficiaireByAdhesion(
     *
     * @RequestParam(value = "structureId") Long structureId,
     *
     * @RequestParam(value = "adhesionId") Long adhesionId,
     * Pageable pageable) {
     * log.debug("REST request to get a page of beneficiares:{},{}", structureId,
     * adhesionId);
     * Page<Beneficiaire> page =
     * beneficiaireService.findAllBeneficiaireByAdhesion(structureId, adhesionId,
     * pageable);
     * log.debug("REST page.getContent(size):{}", page.getContent().size());
     *
     * HttpHeaders headers = PaginationUtil
     * .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest
     * (), page);
     * return ResponseEntity.ok().headers(headers).body(page.getContent());
     * }
     */

    /**
     * {@code GET  /adherents} : get all the adherents.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list
     *         of adherents in body.
     */

    @GetMapping("/ensembleadherents")
    public Long getNbreAdherentByAdhesion(
            @RequestParam(value = "structureId") Long structureId,
            @RequestParam(value = "adhesionId") Long adhesionId) {
        log.debug("REST request to get nb ensembleadherents");
        return beneficiaireService.getNbreAdherentByAdhesion(structureId, adhesionId);
    }

    /*
     * public ResponseEntity<List<Beneficiaire>> getNbreAdherentByAdhesion(
     *
     * @RequestParam(value = "structureId") Long structureId,
     *
     * @RequestParam(value = "adhesionId") Long adhesionId,
     * Pageable pageable) {
     * log.debug("REST request to get a page of beneficiares");
     * Long<Beneficiaire> page =
     * beneficiaireService.getNbreAdherentByAdhesion(structureId, adhesionId,
     * pageable);
     * log.debug("REST page.getContent(size):{}", page.getContent().size());
     *
     * HttpHeaders headers = PaginationUtil
     * .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest
     * (), page);
     * return ResponseEntity.ok().headers(headers).body(page.getContent());
     * }
     */

    /**
     * {@code PATCH  /beneficiaires/:id} : Partial updates given fields of an
     * existing beneficiaire, field will ignore if it is null
     *
     * @param id              the id of the beneficiaireDTO to save.
     * @param beneficiaireDTO the beneficiaireDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body
     *         the updated beneficiaireDTO,
     *         or with status {@code 400 (Bad Request)} if the beneficiaireDTO is
     *         not valid,
     *         or with status {@code 404 (Not Found)} if the beneficiaireDTO is not
     *         found,
     *         or with status {@code 500 (Internal Server Error)} if the
     *         beneficiaireDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/beneficiaires/{id}", consumes = "application/merge-patch+json")
    public ResponseEntity<BeneficiaireDTO> partialUpdateBeneficiaire(
            @PathVariable(value = "id", required = false) final Long id,
            @RequestBody BeneficiaireDTO beneficiaireDTO) throws URISyntaxException {
        log.debug("REST request to partial update Beneficiaire partially : {}, {}", id, beneficiaireDTO);
        if (beneficiaireDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, beneficiaireDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!beneficiaireRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<BeneficiaireDTO> result = beneficiaireService.partialUpdate(beneficiaireDTO);

        return ResponseUtil.wrapOrNotFound(
                result,
                HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME,
                        beneficiaireDTO.getId().toString()));
    }

    /**
     * {@code GET  /beneficiaires} : get all the beneficiaires.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list
     *         of beneficiaires in body.
     */
    @GetMapping("/beneficiaires")
    public ResponseEntity<List<BeneficiaireDTO>> getAllBeneficiaires(Pageable pageable) {
        log.debug("REST request to get a page of Beneficiaires");
        Page<BeneficiaireDTO> page = beneficiaireService.findAll(pageable);
        HttpHeaders headers = PaginationUtil
                .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /beneficiaires/:id} : get the "id" beneficiaire.
     *
     * @param id the id of the beneficiaireDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body
     *         the beneficiaireDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/beneficiaires/{id}")
    public ResponseEntity<BeneficiaireDTO> getBeneficiaire(@PathVariable Long id) {
        log.debug("REST request to get Beneficiaire : {}", id);
        Optional<BeneficiaireDTO> beneficiaireDTO = beneficiaireService.findOne(id);
        return ResponseUtil.wrapOrNotFound(beneficiaireDTO);
    }

    /**
     * {@code GET  /adhesion/search} : get all the adhesion by PersonneMorale.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list
     *         of adhesions by PersonneMorale in body.
     */
    /*
     * @GetMapping("/beneficiaires/search")
     * public ResponseEntity<List<BeneficiaireDTO>>
     * getBeneficiairePartcipantByMultiCriteres(Long groupe, Pageable pageable) {
     * log.debug("REST request to get a page of  Id {}: ", groupe);
     * // Epuration des critères de recherches
     *
     * Page<BeneficiaireDTO> page = beneficiaireService.findByMultiCriteres(groupe,
     * pageable);
     * HttpHeaders headers =
     * PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.
     * fromCurrentRequest(), page);
     * return ResponseEntity.ok().headers(headers).body(page.getContent());
     * }
     */

    /**
     * GET /beneficiaires : get all fields of beneficiaire.
     *
     * @return the ResponseEntity with status 200 (OK) and the list of structures in
     *         body
     */
    @GetMapping("/beneficiaires/getInfoAdherent")
    public ResponseEntity<Optional<BeneficiaireDTO>> getInfoAdherent(
            Long structureId,
            Long adhesionId

    ) {
        // log.debug("REST request to get all beneficiaires Fields {}: ",);

        Optional<BeneficiaireDTO> page = beneficiaireService.getBeneficiaireByAdherent(structureId, adhesionId);

        // HttpHeaders headers =
        // PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(),
        // page);
        return ResponseEntity.ok().body(page);
    }

    @GetMapping("/beneficiaires/select")
    public ResponseEntity<List<BeneficiaireDTO>> getFieldRecherche(
            Long structureId,
            Long adhesionId,
            String code,
            String prenom,
            String nom,
            String numeroPiece,
            Pageable pageable) {
        // log.debug("REST request to get all beneficiaires Fields {}: ",);

        Page<BeneficiaireDTO> page = beneficiaireService.recherches(structureId, adhesionId, code, prenom, nom,
                numeroPiece, pageable);

        HttpHeaders headers = PaginationUtil
                .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * GET /beneficiaires : get all fields of beneficiaire.
     *
     * @return the ResponseEntity with status 200 (OK) and the list of structures in
     *         body
     */
    @GetMapping("/beneficiaires/benef")
    public ResponseEntity<List<BeneficiaireDTO>> getRechercheBeneficiaire(
            Long structureId,
            Long titulaireId,
            String code,
            String numero,
            Pageable pageable) {
        // log.debug("REST request to get all beneficiaires Fields {}: ",);

        Page<BeneficiaireDTO> page = beneficiaireService.recherchesBenef(structureId, titulaireId, code, numero,
                pageable);

        HttpHeaders headers = PaginationUtil
                .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code DELETE  /beneficiaires/:id} : delete the "id" beneficiaire.
     *
     * @param id the id of the beneficiaireDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/beneficiaires/{id}")
    public ResponseEntity<Void> deleteBeneficiaire(@PathVariable Long id) {
        log.debug("REST request to delete Beneficiaire : {}", id);
        beneficiaireService.delete(id);
        return ResponseEntity
                .noContent()
                .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME,
                        id.toString()))
                .build();
    }

    // ---------------------------------- Méthodes pour la facturation de l'UDAM au
    // niveau de SITFAC ----------------------------------------------------- //

    /**
     * GET /beneficiaire/cotisation-convention : Create a new adhesion with a new
     * personnePhysique.
     *
     * @param structureId,codeAssure
     * @return the ResponseEntity with status 201 (Created) and with body the new
     *         beneficiaireDTO, or with status 400 (Bad Request) if the adhesion has
     *         already an ID
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */

    @Transactional
    @GetMapping("/beneficiaire/cotisation-convention-forfait")
    public InfosFactureIndividuelleUdamDTO getInfosBeneficiaires(
            @RequestParam(value = "codeAssure") String codeAssure,
            @RequestParam(value = "assureurId") Long assureurId,
            @RequestParam(value = "prestataireId") Long structureId) throws URISyntaxException {
        log.debug(
                "REST request to get a Beneficiaire , Adhesion With Cotisation and Convention by codeAssure and assureurId : {} - {} - {}",
                codeAssure,
                assureurId,
                structureId);

        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();

        Long prestataireId;
        // ON VA DANS ADMIN
        PrestataireDTO prestataireDTO = new PrestataireDTO();

        try {
            String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
            log.info("TOKEN TOKEN ------------------------ : {}", bearerToken);
            headers.set("Accept", "application/json");
            headers.add(AUTHORIZATION_HEADER, bearerToken);

            HttpEntity entity = new HttpEntity(headers);

            UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl(
                    this.applicationProperties.getRestUrlAdmin() + "/api/prestataires/structure/"
                            + structureId);

            HttpEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
                    builder.toUriString(),
                    HttpMethod.GET,
                    entity,
                    PrestataireDTO.class);
            prestataireDTO = responseEntityPrestataire.getBody();

            prestataireId = prestataireDTO.getId();

            log.debug("NOTRE FAMEUX PRESTATAIRE {}", prestataireDTO);

            log.debug("Et on recupère ce dont on a besoin {}", prestataireId);
        } catch (Exception e) {
            throw new BadRequestAlertException(
                    "ERREUR_LISTE_PRESTATAIRE",
                    ENTITY_NAME,
                    "Une erreur est survenue lors de la récupération de la liste des Prestataires.");
        }
        InfosFactureIndividuelleUdamDTO infos = new InfosFactureIndividuelleUdamDTO();
        InfosPayeBeneficiaireDTO infosPaye = beneficiaireService.findEtatPayeBeneficiaire(codeAssure,
                assureurId,
                prestataireId);
        if (infosPaye == null) {
            throw new BadRequestAlertException(
                    "Non paiement : Ce bénéficiaire n'est pas à jour.",
                    ENTITY_NAME,
                    "Non paiement :  Ce bénéficiaire n'est pas à jour.");
        }
        log.debug("NOTRE kkkkkkkkkkkkk {}", infosPaye);
        if (!(infosPaye.getEstPayeAdhesion())) {
            throw new BadRequestAlertException(
                    "Ce bénéficiaire n'a pas payé ses droits d'adhesion",
                    ENTITY_NAME,
                    "Ce bénéficiaire n'a pas payé ses droits d'adhesion");
        } else {
            if (!(infosPaye.getEstPayeCotisation())) {
                throw new BadRequestAlertException("Ce bénéficiaire n'a pas encore Cotisé ",
                        ENTITY_NAME,
                        "Ce bénéficiaire n'a pas cotisé");
            } else {
                List<InfosFactureIndividuelleUdamDTO> infosFactureIndividuelleNewDTO = beneficiaireService
                        .findInfosBeneficiaires(
                                codeAssure,
                                assureurId,
                                prestataireId);
                String msg = "";

                try {
                    if (infosFactureIndividuelleNewDTO.size() > 0) {
                        infos = infosFactureIndividuelleNewDTO.get(0);
                        LocalDate currentDate = LocalDate.now();
                        LocalDate dateCreationPlusPeriodeObservation = (((infos
                                .getDateAdhesion()).toInstant())
                                .atZone(ZoneId.systemDefault())).toLocalDate()
                                .plusDays(infos.getPeriodeObservation());

                        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

                        // Vérification si la période d'observation n'est pas en cours
                        if (currentDate.isAfter(dateCreationPlusPeriodeObservation)
                                || infos.getPeriodeObservation() == 0) {
                            String debutPeriode = formatter
                                    .format(infos.getDateDebutCotisation());

                            String finPeriode = formatter
                                    .format(infos.getDateFinCotisation());

                            infos.setPeriodeCouverture(debutPeriode + " - " + finPeriode);

                            // List<ForfaitDTO> forfaitConventionnes = new
                            // List<ForfaitDTO>();

                            List<ConventionForfaitDTO> conventionForfaits = conventionForfaitService
                                    .getForfaitByConvention(
                                            infos.getConventionId());

                            List<Long> forfaitIds = new ArrayList<Long>();
                            for (int i = 0; i < conventionForfaits.size(); i++) {
                                if (conventionForfaits.get(i) != null) {
                                    forfaitIds.add(conventionForfaits.get(i)
                                            .getForfaitId());
                                }
                            }

                            List<ForfaitDTO> forfaitConventionne = forfaitService
                                    .getForfaitsByIds(forfaitIds);

                            // log.debug("Liste des forfaits
                            // ---------------**********--------- : {}",
                            // forfaitConventionnes);
                            int taille = forfaitConventionne.size();

                            for (int i = 0; i < forfaitConventionne.size(); i++) {
                                // forfaitConventionnes.setForfaits(forfaitConventionne);
                                infos.setForConv(forfaitConventionne);
                            }

                            // log.debug("Liste des forfaits
                            // ---------------*************--------- :
                            // {}",forfaitConventionnes);
                            StructureDTO structur = new StructureDTO();

                            UnitePrestationPrestationListDto listSopsDTO = new UnitePrestationPrestationListDto();

                            // récupération des conventionspaquets de benefice pour se
                            // servir de leurs idsAssure

                            List<ConventionPaquetBenDTO> copbn = conventionPaquetBenService
                                    .getPaquetBenByConvention(
                                            infos.getConventionId());

                            List<Long> paquetBenId = new ArrayList<Long>();

                            try {
                                if (copbn.size() > 0) {
                                    String paquetBenIds = "";
                                    for (int i = 0; i < copbn.size(); i++) {
                                        if (paquetBenIds.equals("")) {
                                            paquetBenIds = "" + copbn.get(i)
                                                    .getPaquetBenId();
                                        } else {
                                            paquetBenIds += "@" + copbn
                                                    .get(i)
                                                    .getPaquetBenId();
                                        }
                                    }

                                    String[] tabIds = paquetBenIds.split("@");
                                    paquetBenId = new ArrayList<Long>();
                                    for (int i = 0; i < tabIds.length; i++) {
                                        if (tabIds[i] != null) {
                                            paquetBenId.add(Long.parseLong(
                                                    tabIds[i]));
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
                                            serviceIds = "" + psso.get(i)
                                                    .getUniteId();
                                        } else {
                                            serviceIds += "@" + psso.get(i)
                                                    .getUniteId();
                                        }
                                    }

                                    if (!serviceIds.equals("")) {
                                        try {
                                            String bearerToken = request
                                                    .getHeader(AUTHORIZATION_HEADER);
                                            log.info("TOKEN TOKEN ------------------------ : {}",
                                                    bearerToken);

                                            headers.set("Accept",
                                                    "application/json");
                                            headers.add(AUTHORIZATION_HEADER,
                                                    bearerToken);

                                            HttpEntity entity = new HttpEntity(
                                                    headers);

                                            UriComponentsBuilder builder = UriComponentsBuilder
                                                    .fromHttpUrl(
                                                            this.applicationProperties
                                                                    .getRestUrlAdmin()
                                                                    +
                                                                    "/api/uniteprestation-prestations/services-structure/"
                                                                    +
                                                                    infos.getStructureAffiliationId()
                                                                    +
                                                                    "/"
                                                                    +
                                                                    serviceIds);
                                            log.debug("BUILDER ------------------------ : {}",
                                                    builder.toUriString());
                                            HttpEntity<UnitePrestationPrestationListDto> responseEntityStructure = restTemplate
                                                    .exchange(
                                                            builder.toUriString(),
                                                            HttpMethod.GET,
                                                            entity,
                                                            UnitePrestationPrestationListDto.class);
                                            listSopsDTO = responseEntityStructure
                                                    .getBody();
                                            log.debug("listSopsDTO ------------------------ : {}",
                                                    listSopsDTO.getUpps());

                                            infos.setRegime(listSopsDTO
                                                    .getRegime());
                                            infos.setUpps(listSopsDTO
                                                    .getUpps());

                                            infos.setStructureAffiliation(
                                                    listSopsDTO.getStructureLibelle());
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

                                String bearerToken = request
                                        .getHeader(AUTHORIZATION_HEADER);
                                log.info("TOKEN TOKEN ------------------------ : {}",
                                        bearerToken);

                                headers.set("Accept", "application/json");
                                headers.add(AUTHORIZATION_HEADER, bearerToken);

                                HttpEntity entity = new HttpEntity(headers);

                                UriComponentsBuilder builder = UriComponentsBuilder
                                        .fromHttpUrl(
                                                this.applicationProperties
                                                        .getRestUrlAdmin()
                                                        + "/api/structures/"
                                                        + infos.getStructureAffiliationId());
                                log.debug("BUILDER ------------------------ : {}",
                                        builder.toUriString());
                                HttpEntity<StructureDTO> responseEntityStructure = restTemplate
                                        .exchange(
                                                builder.toUriString(),
                                                HttpMethod.GET,
                                                entity,
                                                StructureDTO.class);

                                structur = responseEntityStructure.getBody();
                                log.debug("STRUCTURERRRRRR ------------------------ : {}",
                                        structur);
                                infos.setRegime(structur.getType().getLibelle());
                                // infos.setSops(sopsDTO.getSops());
                                infos.setStructureAffiliation(structur.getLibelle());
                            } catch (Exception e) {
                                throw new BadRequestAlertException(
                                        "ERREUR_RECHERCHE_STRUCTURE",
                                        ENTITY_NAME,
                                        "Une erreur est survenue lors de la récupération de la structure.");
                            }
                        } else {
                            msg = "Votre couverture sera active à partir du : " +
                                    (dateCreationPlusPeriodeObservation.plusDays(1))
                                            .format(formatter);
                            throw new BadRequestAlertException(
                                    "",
                                    ENTITY_NAME,
                                    "Votre couverture sera active à partir du " +
                                            (dateCreationPlusPeriodeObservation
                                                    .plusDays(1))
                                                    .format(formatter));
                        }
                    } else {
                        msg = "Assuré introuvable.";
                        throw new BadRequestAlertException("", ENTITY_NAME,
                                "Assuré introuvable.");
                    }
                } catch (Exception e) {
                    // throw new BadRequestAlertException(e.getMessage(), ENTITY_NAME, "Echec
                    // enregistrement vérifier les données saisies");
                    if (!msg.equals("")) {
                        throw new BadRequestAlertException("", ENTITY_NAME, msg);
                    }
                }
            }
        }

        return infos;
    }

    private StructureDTO getStructureCSU() {
        try {
            String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
            RestTemplate restTemplate = new RestTemplate();

            if (bearerToken == null || bearerToken.isEmpty()) {
                throw new BadRequestAlertException("Token manquant", ENTITY_NAME, "token.missing");
            }

            HttpHeaders headers = new HttpHeaders();
            headers.set("Accept", "application/json");
            headers.add(AUTHORIZATION_HEADER, bearerToken);

            HttpEntity<Void> entity = new HttpEntity<>(headers);

            String url = UriComponentsBuilder
                    .fromHttpUrl(applicationProperties.getRestUrlAdmin() + "/api/structures/by-code")
                    .queryParam("code", STRUCTURE_CODE)
                    .toUriString();

            log.debug("Requête GET vers {}", url);

            ResponseEntity<StructureDTO> response = restTemplate.exchange(
                    url,
                    HttpMethod.GET,
                    entity,
                    StructureDTO.class);

            return Optional.ofNullable(response.getBody())
                    .orElseThrow(() -> new BadRequestAlertException(
                            "Structure CSU introuvable",
                            ENTITY_NAME,
                            "structure.csu.notfound"));

        } catch (Exception e) {
            log.error("Erreur lors de la récupération de la structure CSU", e);
            throw new BadRequestAlertException(
                    "Erreur lors de la récupération de la structure CSU",
                    ENTITY_NAME,
                    "structure.csu.error");
        }
    }

    /**
     * Post /adhesions/recherche-infos-assure/criteres : get all the adhesions By
     * criteres.
     *
     * @param bodyDTO
     * @return the ResponseEntity with status 200 (OK) and the list of adhesions in
     *         body
     */
    @PostMapping("/beneficiaire/recherche-infos-beneficiaire/criteres")
    public List<InfosAssureRechercheFactureIndivUdamDTO> findInfosBeneficiaireByCriteres(
            @RequestBody CriteresRechercheFactureIndivUdamDTO bodyDTO) {
        log.debug("REST request to get All InfosAssureRechercheOrdonnances By criteres : {}", bodyDTO);
        return beneficiaireService.findInfosBeneficiaireByCriteres(
                !bodyDTO.getTypePiece().equals("") ? bodyDTO.getTypePiece() : null,
                !bodyDTO.getPiece().equals("") ? bodyDTO.getPiece() : null,
                !bodyDTO.getSexe().equals("") ? bodyDTO.getSexe() : null,
                !bodyDTO.getCodeAssure().equals("") ? bodyDTO.getCodeAssure() : null,
                !bodyDTO.getTelephone().equals("") ? bodyDTO.getTelephone() : null);
    }

    /**
     * GET /adhesions/recherche-infos-beneficiaire/mots-cles/:codeAssureIna : get
     * the
     * "codeAssureIna"
     *
     * @param codeAssureIna
     * @return the ResponseEntity with status 200 (OK) and with body the
     *         InfosAssureRechercheOrdonnanceDto, or with status 404 (Not Found)
     */
    @GetMapping("/beneficaire/recherche-infos-assure/mots-cles/{codeAssure}")
    public ResponseEntity<InfosBeneficiaireRechercheOrdonnanceDTO> getInfosAssureByCodeAssureIna(
            @PathVariable String codeAssure) {
        log.debug("REST request to get InfosAssureRechercheOrdonnance By CodeAssure Ina : {}", codeAssure);
        Optional<InfosBeneficiaireRechercheOrdonnanceDTO> adhesionDTO = beneficiaireService
                .findInfosBeneficaireByCodeAssureIna(codeAssure);
        /*
         * if (!adhesionDTO.isPresent()) { throw new BadRequestAlertException("",
         * ENTITY_NAME, "Assuré introuvable."); }
         */
        return ResponseUtil.wrapOrNotFound(adhesionDTO);
    }

    /**
     * GET /adhesions/recherche-infos-beneficiaire/mots-cles/:codeAssureIna : get
     * the
     * "codeAssureIna"
     *
     * @param codeAssureIna
     * @return the ResponseEntity with status 200 (OK) and with body the
     *         InfosAssureRechercheOrdonnanceDto, or with status 404 (Not Found)
     */
    @GetMapping("/beneficaire/recherche-infos-assure/code")
    public ResponseEntity<InfosBeneficiaireRechercheOrdonnanceDTO> getInfosAssureByCodeAssureInaCode(
            @RequestParam String codeAssure) {
        log.debug("REST request to get InfosAssureRechercheOrdonnance By CodeAssure Ina : {}", codeAssure);
        Optional<InfosBeneficiaireRechercheOrdonnanceDTO> adhesionDTO = beneficiaireService
                .findInfosBeneficaireByCodeAssureIna(codeAssure);
        /*
         * if (!adhesionDTO.isPresent()) { throw new BadRequestAlertException("",
         * ENTITY_NAME, "Assuré introuvable."); }
         */
        return ResponseUtil.wrapOrNotFound(adhesionDTO);
    }

    /**
     * GET /adherent by benef : get
     *
     * @param titulaireId
     * @return the ResponseEntity with status 200 (OK) and with body the
     *         InfosAssureRechercheOrdonnanceDto, or with status 404 (Not Found)
     */
    @GetMapping("/adherent/beneficaire")
    public ResponseEntity<BeneficiaireDTO> getAdherentByBeneficiaire(@RequestParam Long structureId,
            Long titulaireId) {
        log.debug("REST request to get titulaireId : {}", titulaireId);
        Optional<BeneficiaireDTO> adherentDTO = beneficiaireService.getAdherentByBenef(structureId,
                titulaireId);
        return ResponseUtil.wrapOrNotFound(adherentDTO);
    }

    // Recuperer la liste des carte beneficiaires par famille

    /**
     * GET /adherent by benef : get
     *
     * @param titulaireId
     * @param structureId
     * @return the ResponseEntity with status 200 (OK) and with body the
     *         ListeCarteBeneficiaireDTO, or with status 404 (Not Found)
     */
    @GetMapping("/beneficiaires/carte/{structureId}/{titulaireId}")
    public ResponseEntity<List<ListeCarteBeneficiaireDTO>> findListeCarteBeneficiaire(
            @PathVariable Long structureId,
            @PathVariable Long titulaireId) {

        List<ListeCarteBeneficiaireDTO> listeCarteBeneficiaires = new ArrayList<>();

        List<CarteBeneficiaireDTO> page = beneficiaireRepository.findListeCarteBeneficiaire(structureId,
                titulaireId);

        ListeCarteBeneficiaireDTO listeCarteBeneficiaireDTO = new ListeCarteBeneficiaireDTO(page.size() / 4,
                page);

        listeCarteBeneficiaires.add(listeCarteBeneficiaireDTO);
        return ResponseEntity.ok().body(listeCarteBeneficiaires);
    }

    /**
     * GET /adhesions/recherche-infos-assure/all : get the "idsAssure"
     *
     * @param idsAssure
     * @return the ResponseEntity with status 200 (OK) and with body the
     *         InfosAssureRechercheOrdonnanceDto, or with status 404 (Not Found)
     */
    @RequestMapping(value = "/beneficiaire/recherche-infos-assure/all/{ids}", method = RequestMethod.GET)
    @ResponseBody
    public List<InfosBeneficiaireRechercheOrdonnanceDTO> findInfosBeneficiaireByIdsAssure(
            @PathVariable String ids) {
        log.debug("REST request to get All InfosBeneficiaireRechercheOrdonnance By idsAssure : {}", ids);
        String[] tabIds = ids.split("@");
        List<Long> idsAssure = new ArrayList<Long>();
        for (int i = 0; i < tabIds.length; i++) {
            if (tabIds[i] != null) {
                idsAssure.add(Long.parseLong(tabIds[i]));
            }
        }

        return beneficiaireRepository.findInfosBeneficiaireByIdsAssure(idsAssure);
    }

    /**
     * GET /beneficiaires/recherche-infos-beneficiaire/beneficiaire/:beneficiaireId
     * :
     * get the "beneficiaireId"
     *
     * @param beneficiaireId
     * @return the ResponseEntity with status 200 (OK) and with body the
     *         InfosAssureRechercheOrdonnanceDto, or with status 404 (Not Found)
     */
    @GetMapping("/beneficiaires/recherche-infos-beneficiaire/beneficiaire/{beneficiaireId}")
    public ResponseEntity<InfosBeneficiaireRechercheOrdonnanceDTO> getInfosBeneficiaireByPersonnePhysiqueId(
            @PathVariable Long beneficiaireId) {
        log.debug("REST request to get InfosBeneficiaireRechercheOrdonnance By beneficiaireId : {}",
                beneficiaireId);
        Optional<InfosBeneficiaireRechercheOrdonnanceDTO> infos = beneficiaireService
                .findInfosBeneficiaireByBeneficiaireId(
                        beneficiaireId);
        return ResponseUtil.wrapOrNotFound(infos);
    }

    /**
     * Post /beneficiaire/adhesions/recherche/with-cotisation : get all the
     * adhesions By
     * Titulaire.
     *
     * @param bodyDTO the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of adhesions in
     *         body
     */

    @PostMapping("/beneficiaire/adhesions/recherche/with-cotisation")
    public InfosBeneficiairesCotisationsListDTO getAdhesionsByCodeAssure(@RequestBody CriteresRechercheDTO bodyDTO) {
        log.debug("REST request to get All of Adhesions By Personne-physique With Cotisation", bodyDTO.toString());

        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        InfosBeneficiairesCotisationsListDTO infosBeneficiairesCotisationsListDTO = new InfosBeneficiairesCotisationsListDTO();
        List<InfosBeneficiairesCotisationDTO> infosBeneficiairesCotisationDTOs = beneficiaireService
                .findInfosBeneficiaireWithAdhesionCotisation(bodyDTO.getStructureId(), bodyDTO.getPersonnePhysiqueId());

        List<Long> servicesIds;
        List<Long> assureursIds = new ArrayList<Long>();
        // Parcours des Adhesions d'une personne
        for (int i = 0; i < infosBeneficiairesCotisationDTOs.size(); i++) {
            InfosBeneficiairesCotisationDTO ibcDTO = new InfosBeneficiairesCotisationDTO();
            ibcDTO = infosBeneficiairesCotisationDTOs.get(i);

            try {
                if (ibcDTO.getStructureAffiliationId() != null) {
                    assureursIds.add(ibcDTO.getStructureAffiliationId());
                    String bearerToken = request.getHeader(AUTHORIZATION_HEADER);

                    restTemplate = new RestTemplate();
                    headers = new HttpHeaders();
                    headers.setContentType(MediaType.APPLICATION_JSON);
                    headers.add(AUTHORIZATION_HEADER, bearerToken);

                    List<ServicesDuTypeBeneficiaireDTO> ftbsDTO = typeBeneficiaireForfaitService
                            .getServicesDuTypeBeneficiaire(ibcDTO.getTypeBeneficiaireId());
                    ibcDTO.setPstbsDTO(ftbsDTO);

                    UnitePrestationPrestationListDto sopsDTO = new UnitePrestationPrestationListDto();
                    UnitePrestationMedicamentListDto somsDTO = new UnitePrestationMedicamentListDto();
                    try {
                        if (ftbsDTO.size() > 0) {
                            servicesIds = new ArrayList<Long>();
                            for (int y = 0; y < ftbsDTO.size(); y++) {
                                servicesIds.add(ftbsDTO.get(y).getMedicamentId());
                            }

                            StructureIDServicesIDDto data = new StructureIDServicesIDDto();
                            data.setServicesIds(servicesIds);
                            data.setStructureId(ibcDTO.getStructureAffiliationId());

                            HttpEntity<StructureIDServicesIDDto> entityStructureIDServicesID = new HttpEntity<StructureIDServicesIDDto>(
                                    data, headers);

                            // Service Offert Prestations
                            sopsDTO = restTemplate.postForObject(URLConfigs.REST_URI_SERVICEOFFERT_PRESTATIONS,
                                    entityStructureIDServicesID, UnitePrestationPrestationListDto.class);
                            ibcDTO.setSops(sopsDTO.getUpps());

                            // Service Offert Medicaments
                            somsDTO = restTemplate.postForObject(URLConfigs.REST_URI_SERVICEOFFERT_MEDICAMENTS,
                                    entityStructureIDServicesID, UnitePrestationMedicamentListDto.class);
                            ibcDTO.setSoms(somsDTO.getUpps());

                            ibcDTO.setStructureAffiliation(sopsDTO.getStructureLibelle());
                            ibcDTO.setRegime(sopsDTO.getRegime());

                        } else {
                            throw new BadRequestAlertException("", ENTITY_NAME,
                                    "Structure d'affiliation introuvable.");
                        }

                    } catch (Exception e) {
                        // throw new BadRequestAlertException(e.getMessage(), ENTITY_NAME, "Echec
                        // enregistrement vérifier les données saisies");
                    }

                } else {
                    throw new BadRequestAlertException("", ENTITY_NAME,
                            "Structure d'affiliation introuvable.");
                }

            } catch (Exception e) {
                // throw new BadRequestAlertException(e.getMessage(), ENTITY_NAME, "Echec
                // enregistrement vérifier les données saisies");
            }

        }
        if (assureursIds.size() > 0) {
            String bearerToken = request.getHeader(AUTHORIZATION_HEADER);

            restTemplate = new RestTemplate();
            headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.add(AUTHORIZATION_HEADER, bearerToken);
            HttpEntity<List<Long>> entityIdsAssureur = new HttpEntity<List<Long>>(assureursIds, headers);
            StructureDTO[] infosAssureurs = restTemplate.postForObject(this.applicationProperties.getRestUrlAdmin() +
                    "/api/structures/assureurs", entityIdsAssureur, StructureDTO[].class);
            log.debug("REST infosBeneficiairesCotisationDTOsAAAA :{}", infosBeneficiairesCotisationDTOs);

            /*
             * for (int i = 0; i < infosBeneficiairesCotisationDTOs.size(); i++) {
             * for (int j = 0; j < infosAssureurs.length; j++) {
             * if (infosBeneficiairesCotisationDTOs.get(i).getStructureAffiliationId() ==
             * infosAssureurs[i].getId()) {
             * infosBeneficiairesCotisationDTOs.get(i).setStructureAffiliation(
             * infosAssureurs[i].getLibelle()); }
             * }
             * }
             */
        }
        log.debug("infosBeneficiairesCotisationsListDTO :{}", infosBeneficiairesCotisationDTOs);

        infosBeneficiairesCotisationsListDTO.setInfosAdhesionsCotisation(infosBeneficiairesCotisationDTOs);
        log.debug("infosBeneficiairesCotisationsListDTOXXXX :{}",
                infosBeneficiairesCotisationsListDTO.getInfosAdhesionsCotisation());
        return infosBeneficiairesCotisationsListDTO;
    }

    /**
     * GET /BeneficiaireAjour : get all the
     * beneficiaire-cotisation By Structure .
     *
     * @param structureId id Structure
     * @return list of Beneficiaire
     */
    /*
     * @GetMapping("/beneficiairesAjour")
     * public ResponseEntity<List<BeneficiaireDTO>> getBeneficiaireAjour(Long
     * structureId, String motCle, Pageable pageable) {
     * //log.debug("REST request to get all beneficiaires Fields {}: ",);
     * LocalDate currentDate = LocalDate.now();
     * Page<BeneficiaireDTO> page =
     * beneficiaireService.searchBeneficiaireCotisationAjour(structureId, motCle,
     * currentDate, pageable);
     *
     * HttpHeaders headers =
     * PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.
     * fromCurrentRequest(), page);
     * return ResponseEntity.ok().headers(headers).body(page.getContent());
     *
     * }
     */

    /**
     * GET /BeneficiaireNonAjour : get all the
     * beneficiaire-cotisation By Structure .
     *
     * @param structureId id Structure
     * @return list of Beneficiaire
     */
    /*
     * @GetMapping("/beneficiairesNonAjour")
     * public ResponseEntity<List<BeneficiaireDTO>> getBeneficiaireNonAjour(Long
     * structureId, String motCle, Pageable pageable) {
     * //log.debug("REST request to get all beneficiaires Fields {}: ",);
     * LocalDate currentDate = LocalDate.now();
     * Page<BeneficiaireDTO> page =
     * beneficiaireService.searchBeneficiaireCotisationNonAjour(structureId, motCle,
     * currentDate, pageable);
     *
     * HttpHeaders headers =
     * PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.
     * fromCurrentRequest(), page);
     * return ResponseEntity.ok().headers(headers).body(page.getContent());
     *
     * }
     */

    /**
     * GET /BeneficiaireAjour : get all the
     * beneficiaire-cotisation By Structure .
     *
     * @param structureId id Structure
     * @return list of Beneficiaire
     */

    @GetMapping("/beneficiairesAjour")
    public ResponseEntity<List<BeneficiaireCotisationAjourDto>> findAllBeneficiaireAjour(
            @RequestParam(value = "structureId") Long structureId,
            @RequestParam(value = "today") LocalDate today,
            Pageable pageable) {
        log.debug("REST request to get a page of beneficiares");
        Page<BeneficiaireCotisationAjourDto> page = beneficiaireService.findAllBeneficiaireAjour(structureId,
                today,
                pageable);
        log.debug("REST request to get a page:{} ", page.getContent());

        HttpHeaders headers = PaginationUtil
                .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    @GetMapping("/beneficiairesAjour/inList")
    public ResponseEntity<List<BeneficiaireExportDTO>> findAllBeneficiaireAjourInList(
            @RequestParam(value = "structureId") Long structureId,
            @RequestParam(value = "today") LocalDate today) {
        log.debug("REST request to get a page of beneficiares");
        List<BeneficiaireExportDTO> page = beneficiaireService.findAllBeneficiaireAjourInList(structureId,
                today);
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        log.info("TOKEN TOKEN ------------------------ : {}", request.getHeader(AUTHORIZATION_HEADER));
        headers.set("Accept", "application/json");
        headers.add(AUTHORIZATION_HEADER, bearerToken);

        for (BeneficiaireExportDTO p : page) {
            BeneficiaireDTO ben = beneficiaireService.findByCode(p.getCode())
                    .orElseThrow(() -> new BadRequestAlertException("Beneficiaire not found", ENTITY_NAME,
                            "beneficiaire_not_found"));

            p.setDepartementId(ben.getDepartementId());
            p.setRegionId(ben.getRegionId());

            try {
                // Get Region
                if (p.getRegionId() != null) {
                    String regionUrl = this.applicationProperties.getRestUrlAdmin() + "/api/localites/"
                            + p.getRegionId();
                    LocaliteDTO region = restTemplate.exchange(
                            regionUrl,
                            HttpMethod.GET,
                            new HttpEntity<>(headers),
                            LocaliteDTO.class).getBody();
                    p.setRegion(region != null ? region.getLibelle() : "N/A");
                }

                // Get Department
                if (p.getDepartementId() != null) {
                    String deptUrl = this.applicationProperties.getRestUrlAdmin() + "/api/localites/"
                            + p.getDepartementId();
                    LocaliteDTO department = restTemplate.exchange(
                            deptUrl,
                            HttpMethod.GET,
                            new HttpEntity<>(headers),
                            LocaliteDTO.class).getBody();
                    p.setDepartement(department != null ? department.getLibelle() : "N/A");
                }

            } catch (Exception e) {
                log.error("Error fetching localite information", e);
                p.setRegion("Error");
                p.setDepartement("Error");
                // Continue processing other records rather than failing the entire request
            }
        }
        return ResponseEntity.ok().body(page);
    }

    @GetMapping("/beneficiairesAjour/byType")
    public ResponseEntity<List<BeneficiaireCotisationAjourDto>> findAllBeneficiaireAjourByType(
            @RequestParam(value = "structureId") Long structureId,
            @RequestParam(value = "today") LocalDate today,
            @RequestParam(value = "typeBeneficiaire") String typeBeneficiaire,
            Pageable pageable

    ) {
        log.debug("REST request to get a page of beneficiares");
        Page<BeneficiaireCotisationAjourDto> page = beneficiaireService.findAllBeneficiaireAjourByType(
                structureId,
                today, typeBeneficiaire, pageable);
        log.debug("REST request to get a page:{} ", page.getContent());
        HttpHeaders headers = PaginationUtil
                .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    @GetMapping("/beneficiairesAjour/byType/inList")
    public ResponseEntity<List<BeneficiaireExportDTO>> findAllBeneficiaireAjourByType(
            @RequestParam(value = "structureId") Long structureId,
            @RequestParam(value = "today") LocalDate today,
            @RequestParam(value = "typeBeneficiaire") String typeBeneficiaire

    ) {
        log.debug("REST request to get a page of beneficiares");
        List<BeneficiaireExportDTO> page = beneficiaireService.findAllBeneficiaireAjourByTypeInList(structureId,
                today,
                typeBeneficiaire);

        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        log.info("TOKEN TOKEN ------------------------ : {}", request.getHeader(AUTHORIZATION_HEADER));
        headers.set("Accept", "application/json");
        headers.add(AUTHORIZATION_HEADER, bearerToken);

        for (BeneficiaireExportDTO p : page) {
            BeneficiaireDTO ben = beneficiaireService.findByCode(p.getCode())
                    .orElseThrow(() -> new BadRequestAlertException("Beneficiaire not found", ENTITY_NAME,
                            "beneficiaire_not_found"));

            p.setDepartementId(ben.getDepartementId());
            p.setRegionId(ben.getRegionId());

            try {
                // Get Region
                if (p.getRegionId() != null) {
                    String regionUrl = this.applicationProperties.getRestUrlAdmin() + "/api/localites/"
                            + p.getRegionId();
                    LocaliteDTO region = restTemplate.exchange(
                            regionUrl,
                            HttpMethod.GET,
                            new HttpEntity<>(headers),
                            LocaliteDTO.class).getBody();
                    p.setRegion(region != null ? region.getLibelle() : "N/A");
                }

                // Get Department
                if (p.getDepartementId() != null) {
                    String deptUrl = this.applicationProperties.getRestUrlAdmin() + "/api/localites/"
                            + p.getDepartementId();
                    LocaliteDTO department = restTemplate.exchange(
                            deptUrl,
                            HttpMethod.GET,
                            new HttpEntity<>(headers),
                            LocaliteDTO.class).getBody();
                    p.setDepartement(department != null ? department.getLibelle() : "N/A");
                }

            } catch (Exception e) {
                log.error("Error fetching localite information", e);
                p.setRegion("Error");
                p.setDepartement("Error");
                // Continue processing other records rather than failing the entire request
            }
        }
        // log.debug("REST request to get a page:{} ", page.getContent());
        // HttpHeaders headers =
        // PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(),
        // page);
        return ResponseEntity.ok().body(page);
    }

    @GetMapping("/beneficiairesAjour/byMotCle")
    public ResponseEntity<List<BeneficiaireCotisationAjourDto>> findAllBeneficiaireAjourByMotCle(
            @RequestParam(value = "structureId") Long structureId,
            @RequestParam(value = "today") LocalDate today,
            @RequestParam(value = "motCle") String motCle,
            Pageable pageable) {
        log.debug("REST request to get a page of beneficiares");
        Page<BeneficiaireCotisationAjourDto> page = beneficiaireService.findAllBeneficiaireAjourByMotCle(
                structureId,
                today, motCle, pageable);
        log.debug("REST request to get a page:{} ", page.getContent());
        HttpHeaders headers = PaginationUtil
                .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    @GetMapping("/beneficiairesAjour/byMotCle/inList")
    public ResponseEntity<List<BeneficiaireExportDTO>> findAllBeneficiaireAjourByMotCleInList(
            @RequestParam(value = "structureId") Long structureId,
            @RequestParam(value = "today") LocalDate today,
            @RequestParam(value = "motCle") String motCle) {
        log.debug("REST request to get a page of beneficiares");
        List<BeneficiaireExportDTO> page = beneficiaireService.findAllBeneficiaireAjourByMotCleInList(
                structureId,
                today, motCle);
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        log.info("TOKEN TOKEN ------------------------ : {}", request.getHeader(AUTHORIZATION_HEADER));
        headers.set("Accept", "application/json");
        headers.add(AUTHORIZATION_HEADER, bearerToken);

        for (BeneficiaireExportDTO p : page) {
            BeneficiaireDTO ben = beneficiaireService.findByCode(p.getCode())
                    .orElseThrow(() -> new BadRequestAlertException("Beneficiaire not found", ENTITY_NAME,
                            "beneficiaire_not_found"));

            p.setDepartementId(ben.getDepartementId());
            p.setRegionId(ben.getRegionId());

            try {
                // Get Region
                if (p.getRegionId() != null) {
                    String regionUrl = this.applicationProperties.getRestUrlAdmin() + "/api/localites/"
                            + p.getRegionId();
                    LocaliteDTO region = restTemplate.exchange(
                            regionUrl,
                            HttpMethod.GET,
                            new HttpEntity<>(headers),
                            LocaliteDTO.class).getBody();
                    p.setRegion(region != null ? region.getLibelle() : "N/A");
                }

                // Get Department
                if (p.getDepartementId() != null) {
                    String deptUrl = this.applicationProperties.getRestUrlAdmin() + "/api/localites/"
                            + p.getDepartementId();
                    LocaliteDTO department = restTemplate.exchange(
                            deptUrl,
                            HttpMethod.GET,
                            new HttpEntity<>(headers),
                            LocaliteDTO.class).getBody();
                    p.setDepartement(department != null ? department.getLibelle() : "N/A");
                }

            } catch (Exception e) {
                log.error("Error fetching localite information", e);
                p.setRegion("Error");
                p.setDepartement("Error");
                // Continue processing other records rather than failing the entire request
            }
        }
        // log.debug("REST request to get a page:{} ", page.getContent());
        // HttpHeaders headers =
        // PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(),
        // page);
        return ResponseEntity.ok().body(page);
    }

    @GetMapping("/beneficiairesAjour/byCommune")
    public ResponseEntity<List<BeneficiaireCotisationAjourDto>> findAllBeneficiaireAjourByCommune(
            @RequestParam(value = "structureId") Long structureId,
            @RequestParam(value = "today") LocalDate today,
            @RequestParam(value = "commune") String commune,
            Pageable pageable) {
        log.debug("REST request to get a page of beneficiares");
        Page<BeneficiaireCotisationAjourDto> page = beneficiaireService.findAllBeneficiaireAjourByCommune(
                structureId,
                today, commune, pageable);
        log.debug("REST request to get a page:{} ", page.getContent());
        HttpHeaders headers = PaginationUtil
                .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    @GetMapping("/beneficiairesAjour/byCommune/inList")
    public ResponseEntity<List<BeneficiaireExportDTO>> findAllBeneficiaireAjourByCommune(
            @RequestParam(value = "structureId") Long structureId,
            @RequestParam(value = "today") LocalDate today,
            @RequestParam(value = "commune") String commune) {
        log.debug("REST request to get a page of beneficiares");
        List<BeneficiaireExportDTO> page = beneficiaireService.findAllBeneficiaireAjourByCommuneInList(
                structureId,
                today, commune);
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        log.info("TOKEN TOKEN ------------------------ : {}", request.getHeader(AUTHORIZATION_HEADER));
        headers.set("Accept", "application/json");
        headers.add(AUTHORIZATION_HEADER, bearerToken);

        for (BeneficiaireExportDTO p : page) {
            BeneficiaireDTO ben = beneficiaireService.findByCode(p.getCode())
                    .orElseThrow(() -> new BadRequestAlertException("Beneficiaire not found", ENTITY_NAME,
                            "beneficiaire_not_found"));

            p.setDepartementId(ben.getDepartementId());
            p.setRegionId(ben.getRegionId());

            try {
                // Get Region
                if (p.getRegionId() != null) {
                    String regionUrl = this.applicationProperties.getRestUrlAdmin() + "/api/localites/"
                            + p.getRegionId();
                    LocaliteDTO region = restTemplate.exchange(
                            regionUrl,
                            HttpMethod.GET,
                            new HttpEntity<>(headers),
                            LocaliteDTO.class).getBody();
                    p.setRegion(region != null ? region.getLibelle() : "N/A");
                }

                // Get Department
                if (p.getDepartementId() != null) {
                    String deptUrl = this.applicationProperties.getRestUrlAdmin() + "/api/localites/"
                            + p.getDepartementId();
                    LocaliteDTO department = restTemplate.exchange(
                            deptUrl,
                            HttpMethod.GET,
                            new HttpEntity<>(headers),
                            LocaliteDTO.class).getBody();
                    p.setDepartement(department != null ? department.getLibelle() : "N/A");
                }

            } catch (Exception e) {
                log.error("Error fetching localite information", e);
                p.setRegion("Error");
                p.setDepartement("Error");
                // Continue processing other records rather than failing the entire request
            }
        }
        return ResponseEntity.ok().body(page);
    }

    @GetMapping("/beneficiairesAjour/byDateDebut")
    public ResponseEntity<List<BeneficiaireCotisationAjourDto>> findAllBeneficiaireAjourByDateDebut(
            @RequestParam(value = "structureId") Long structureId,
            @RequestParam(value = "today") LocalDate today,
            @RequestParam(value = "dateDebut") String dateDebut,
            Pageable pageable) {
        log.debug("REST request to get a page of beneficiares");
        Page<BeneficiaireCotisationAjourDto> page = beneficiaireService.findAllBeneficiaireAjourByDateDebut(
                structureId,
                today, dateDebut, pageable);
        log.debug("REST request to get a page:{} ", page.getContent());
        HttpHeaders headers = PaginationUtil
                .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    @GetMapping("/beneficiairesAjour/byDateDebut/inList")
    public ResponseEntity<List<BeneficiaireExportDTO>> findAllBeneficiaireAjourByDateDebutInList(
            @RequestParam(value = "structureId") Long structureId,
            @RequestParam(value = "today") LocalDate today,
            @RequestParam(value = "dateDebut") String dateDebut

    ) {
        log.debug("REST request to get a page of beneficiares");
        List<BeneficiaireExportDTO> page = beneficiaireService.findAllBeneficiaireAjourByDateDebutInList(
                structureId,
                today, dateDebut);
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        log.info("TOKEN TOKEN ------------------------ : {}", request.getHeader(AUTHORIZATION_HEADER));
        headers.set("Accept", "application/json");
        headers.add(AUTHORIZATION_HEADER, bearerToken);

        for (BeneficiaireExportDTO p : page) {
            BeneficiaireDTO ben = beneficiaireService.findByCode(p.getCode())
                    .orElseThrow(() -> new BadRequestAlertException("Beneficiaire not found", ENTITY_NAME,
                            "beneficiaire_not_found"));

            p.setDepartementId(ben.getDepartementId());
            p.setRegionId(ben.getRegionId());

            try {
                // Get Region
                if (p.getRegionId() != null) {
                    String regionUrl = this.applicationProperties.getRestUrlAdmin() + "/api/localites/"
                            + p.getRegionId();
                    LocaliteDTO region = restTemplate.exchange(
                            regionUrl,
                            HttpMethod.GET,
                            new HttpEntity<>(headers),
                            LocaliteDTO.class).getBody();
                    p.setRegion(region != null ? region.getLibelle() : "N/A");
                }

                // Get Department
                if (p.getDepartementId() != null) {
                    String deptUrl = this.applicationProperties.getRestUrlAdmin() + "/api/localites/"
                            + p.getDepartementId();
                    LocaliteDTO department = restTemplate.exchange(
                            deptUrl,
                            HttpMethod.GET,
                            new HttpEntity<>(headers),
                            LocaliteDTO.class).getBody();
                    p.setDepartement(department != null ? department.getLibelle() : "N/A");
                }

            } catch (Exception e) {
                log.error("Error fetching localite information", e);
                p.setRegion("Error");
                p.setDepartement("Error");
                // Continue processing other records rather than failing the entire request
            }
        }
        return ResponseEntity.ok().body(page);
    }

    @GetMapping("/beneficiairesAjour/byDateFin")
    public ResponseEntity<List<BeneficiaireCotisationAjourDto>> findAllBeneficiaireAjourByDateFin(
            @RequestParam(value = "structureId") Long structureId,
            @RequestParam(value = "today") LocalDate today,
            @RequestParam(value = "dateFin") String dateFin,
            Pageable pageable) {
        log.debug("REST request to get a page of beneficiares");
        Page<BeneficiaireCotisationAjourDto> page = beneficiaireService.findAllBeneficiaireAjourByDateFin(
                structureId,
                today, dateFin, pageable);
        log.debug("REST request to get a page:{} ", page.getContent());
        HttpHeaders headers = PaginationUtil
                .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    @GetMapping("/beneficiairesAjour/byDateFin/inList")
    public ResponseEntity<List<BeneficiaireExportDTO>> findAllBeneficiaireAjourByDateFinInList(
            @RequestParam(value = "structureId") Long structureId,
            @RequestParam(value = "today") LocalDate today,
            @RequestParam(value = "dateFin") String dateFin) {
        log.debug("REST request to get a page of beneficiares");
        List<BeneficiaireExportDTO> page = beneficiaireService.findAllBeneficiaireAjourByDateFinInList(
                structureId,
                today, dateFin);
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        log.info("TOKEN TOKEN ------------------------ : {}", request.getHeader(AUTHORIZATION_HEADER));
        headers.set("Accept", "application/json");
        headers.add(AUTHORIZATION_HEADER, bearerToken);

        for (BeneficiaireExportDTO p : page) {
            BeneficiaireDTO ben = beneficiaireService.findByCode(p.getCode())
                    .orElseThrow(() -> new BadRequestAlertException("Beneficiaire not found", ENTITY_NAME,
                            "beneficiaire_not_found"));

            p.setDepartementId(ben.getDepartementId());
            p.setRegionId(ben.getRegionId());

            try {
                // Get Region
                if (p.getRegionId() != null) {
                    String regionUrl = this.applicationProperties.getRestUrlAdmin() + "/api/localites/"
                            + p.getRegionId();
                    LocaliteDTO region = restTemplate.exchange(
                            regionUrl,
                            HttpMethod.GET,
                            new HttpEntity<>(headers),
                            LocaliteDTO.class).getBody();
                    p.setRegion(region != null ? region.getLibelle() : "N/A");
                }

                // Get Department
                if (p.getDepartementId() != null) {
                    String deptUrl = this.applicationProperties.getRestUrlAdmin() + "/api/localites/"
                            + p.getDepartementId();
                    LocaliteDTO department = restTemplate.exchange(
                            deptUrl,
                            HttpMethod.GET,
                            new HttpEntity<>(headers),
                            LocaliteDTO.class).getBody();
                    p.setDepartement(department != null ? department.getLibelle() : "N/A");
                }

            } catch (Exception e) {
                log.error("Error fetching localite information", e);
                p.setRegion("Error");
                p.setDepartement("Error");
                // Continue processing other records rather than failing the entire request
            }
        }
        return ResponseEntity.ok().body(page);
    }

    @GetMapping("/beneficiairesAjour/byMulticritere/inList")
    public ResponseEntity<List<BeneficiaireExportDTO>> findAllBeneficiaireAjourByMulticritereInList(
            @RequestParam(value = "structureId") Long structureId,
            @RequestParam(value = "today") LocalDate today,
            @RequestParam(value = "dateFin") String dateFin,
            @RequestParam(value = "dateDebut") String dateDebut,
            @RequestParam(value = "motCle") String motCle,
            @RequestParam(value = "typeBeneficiaire") String typeBeneficiaire,
            @RequestParam(value = "commune") String commune) {
        log.debug("REST request to get a page of beneficiares");
        List<BeneficiaireExportDTO> page = beneficiaireService.findAllBeneficiaireAjourByMulticritereInList(
                structureId,
                today, motCle, typeBeneficiaire, commune, dateDebut, dateFin);
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        log.info("TOKEN TOKEN ------------------------ : {}", request.getHeader(AUTHORIZATION_HEADER));
        headers.set("Accept", "application/json");
        headers.add(AUTHORIZATION_HEADER, bearerToken);

        for (BeneficiaireExportDTO p : page) {
            BeneficiaireDTO ben = beneficiaireService.findByCode(p.getCode())
                    .orElseThrow(() -> new BadRequestAlertException("Beneficiaire not found", ENTITY_NAME,
                            "beneficiaire_not_found"));

            p.setDepartementId(ben.getDepartementId());
            p.setRegionId(ben.getRegionId());

            try {
                // Get Region
                if (p.getRegionId() != null) {
                    String regionUrl = this.applicationProperties.getRestUrlAdmin() + "/api/localites/"
                            + p.getRegionId();
                    LocaliteDTO region = restTemplate.exchange(
                            regionUrl,
                            HttpMethod.GET,
                            new HttpEntity<>(headers),
                            LocaliteDTO.class).getBody();
                    p.setRegion(region != null ? region.getLibelle() : "N/A");
                }

                // Get Department
                if (p.getDepartementId() != null) {
                    String deptUrl = this.applicationProperties.getRestUrlAdmin() + "/api/localites/"
                            + p.getDepartementId();
                    LocaliteDTO department = restTemplate.exchange(
                            deptUrl,
                            HttpMethod.GET,
                            new HttpEntity<>(headers),
                            LocaliteDTO.class).getBody();
                    p.setDepartement(department != null ? department.getLibelle() : "N/A");
                }

            } catch (Exception e) {
                log.error("Error fetching localite information", e);
                p.setRegion("Error");
                p.setDepartement("Error");
                // Continue processing other records rather than failing the entire request
            }
        }
        return ResponseEntity.ok().body(page);
    }

    @GetMapping("/beneficiairesAjour/byMulticritere")
    public ResponseEntity<List<BeneficiaireCotisationAjourDto>> findAllBeneficiaireAjourByMulticritere(
            @RequestParam(value = "structureId") Long structureId,
            @RequestParam(value = "today") LocalDate today,
            @RequestParam(value = "dateFin", required = false) String dateFin,
            @RequestParam(value = "regionId", required = false) String region,
            @RequestParam(value = "departementId", required = false) String departement,
            @RequestParam(value = "dateDebut", required = false) String dateDebut,
            @RequestParam(value = "motCle", required = false) String motCle,
            @RequestParam(value = "typeBeneficiaire", required = false) String typeBeneficiaire,
            @RequestParam(value = "commune", required = false) String commune,
            Pageable pageable) {

        log.debug("REST request to get beneficiaires with structureId: {}, today: {}", structureId, today);
        Page<BeneficiaireCotisationAjourDto> page;

        try {
            Long reg = null;
            Long depart = null;

            // Handle region - check for null and "null" string
            if (region != null && !region.isEmpty() && !"null".equalsIgnoreCase(region)) {
                try {
                    reg = Long.parseLong(region);
                } catch (NumberFormatException e) {
                    log.warn("Invalid region format: {}", region);
                    // You might want to return a 400 Bad Request here
                }
            }

            // Handle departement - check for null and "null" string
            if (departement != null && !departement.isEmpty() && !"null".equalsIgnoreCase(departement)) {
                try {
                    depart = Long.parseLong(departement);
                } catch (NumberFormatException e) {
                    log.warn("Invalid departement format: {}", departement);
                    // You might want to return a 400 Bad Request here
                }
            }

            String motCleParam = (motCle == null || "null".equalsIgnoreCase(motCle)) ? null : "%" + motCle + "%";
            String typeParam = (typeBeneficiaire == null || "null".equalsIgnoreCase(typeBeneficiaire)) ? null
                    : "%" + typeBeneficiaire + "%";
            String communeParam = (commune == null || "null".equalsIgnoreCase(commune)) ? null : "%" + commune + "%";

            // Call appropriate service method based on parameters
            if (reg == null && depart == null) {
                page = beneficiaireService.findAllBeneficiaireAjourByMulticritere(
                        structureId, today, motCleParam, typeParam, communeParam,
                        dateDebut, dateFin, pageable);
            } else {
                page = beneficiaireService.findAllBeneficiaireAjourByMulticritereRegion(
                        structureId, today, motCleParam, typeParam, communeParam, reg, depart,
                        dateDebut, dateFin, pageable);
            }

            HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(
                    ServletUriComponentsBuilder.fromCurrentRequest(), page);

            return ResponseEntity.ok().headers(headers).body(page.getContent());

        } catch (Exception e) {
            log.error("Error searching beneficiaires", e);
            return ResponseEntity.badRequest().build();

        }

    }

    /**
     * GET /BeneficiaireNonAjour : get all the
     * beneficiaire-cotisation By Structure .
     *
     * @param structureId id Structure
     * @return list of Beneficiaire
     */

    @GetMapping("/beneficiairesNonAjour")
    public ResponseEntity<List<BeneficiaireDTO>> findAllBeneficiaireNonAjour(
            @RequestParam(value = "structureId") Long structureId,
            Pageable pageable) {
        log.debug("REST request to get a page of beneficiares");
        Page<BeneficiaireDTO> page = beneficiaireService.findAllBeneficiaireNonAjour(structureId, pageable);
        log.debug("REST request to get a page:{} ", page.getContent());
        HttpHeaders headers = PaginationUtil
                .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    @GetMapping("/beneficiairesNonAjour/byType")
    public ResponseEntity<List<BeneficiaireDTO>> findAllBeneficiaireNonAjourByType(
            @RequestParam(value = "structureId") Long structureId,
            @RequestParam(value = "typeBeneficiaire") String type,
            Pageable pageable) {
        log.debug("REST request to get a page of beneficiares");
        Page<BeneficiaireDTO> page = beneficiaireService.searchBeneficiaireNonAjourByType(structureId, type,
                pageable);
        log.debug("REST request to get a page:{} ", page.getContent());
        HttpHeaders headers = PaginationUtil
                .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    @GetMapping("/beneficiairesNonAjour/byMotCle")
    public ResponseEntity<List<BeneficiaireDTO>> findAllBeneficiaireNonAjourByMotCle(
            @RequestParam(value = "structureId") Long structureId,
            @RequestParam(value = "motCle") String motCle,
            Pageable pageable) {
        log.debug("REST request to get a page of beneficiares");
        Page<BeneficiaireDTO> page = beneficiaireService.searchBeneficiaireNonAjourByMotCle(structureId, motCle,
                pageable);
        log.debug("REST request to get a page:{} ", page.getContent());
        HttpHeaders headers = PaginationUtil
                .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    @GetMapping("/beneficiairesNonAjour/byCommune")
    public ResponseEntity<List<BeneficiaireDTO>> findAllBeneficiaireNonAjourByCommune(
            @RequestParam(value = "structureId") Long structureId,
            @RequestParam(value = "commune") String commune,
            Pageable pageable) {
        log.debug("REST request to get a page of beneficiares");
        Page<BeneficiaireDTO> page = beneficiaireService.searchBeneficiaireNonAjourByCommune(structureId,
                commune,
                pageable);
        log.debug("REST request to get a page:{} ", page.getContent());
        HttpHeaders headers = PaginationUtil
                .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    @GetMapping("/beneficiairesNonAjour/byMulticritere")
    public ResponseEntity<List<BeneficiaireDTO>> findAllBeneficiaireNonAjourByMulticritere(
            @RequestParam(value = "structureId") Long structureId,
            @RequestParam(value = "commune") String commune,
            @RequestParam(value = "region") String region,
            @RequestParam(value = "departement") String departement,
            @RequestParam(value = "typeBeneficiaire") String type,
            @RequestParam(value = "motCle") String motCle,
            Pageable pageable) {
        log.debug("REST request to get a page of beneficiares");

        Page<BeneficiaireDTO> page = null;
        try {
            Long reg = null;
            Long depart = null;

            // Handle region - check for null and "null" string
            if (region != null && !region.isEmpty() && !"null".equalsIgnoreCase(region)) {
                try {
                    reg = Long.parseLong(region);
                } catch (NumberFormatException e) {
                    log.warn("Invalid region format: {}", region);
                    // You might want to return a 400 Bad Request here
                }
            }

            // Handle departement - check for null and "null" string
            if (departement != null && !departement.isEmpty() && !"null".equalsIgnoreCase(departement)) {
                try {
                    depart = Long.parseLong(departement);
                } catch (NumberFormatException e) {
                    log.warn("Invalid departement format: {}", departement);
                    // You might want to return a 400 Bad Request here
                }
            }

            String motCleParam = (motCle == null || "null".equalsIgnoreCase(motCle)) ? null : "%" + motCle + "%";
            String typeParam = (type == null || "null".equalsIgnoreCase(type)) ? null : "%" + type + "%";
            String communeParam = (commune == null || "null".equalsIgnoreCase(commune)) ? null : "%" + commune + "%";

            // Call appropriate service method based on parameters
            if (reg == null && depart == null) {
                page = beneficiaireService.searchBeneficiaireNonAjourByMulticritere(structureId,
                        motCleParam,
                        typeParam, communeParam, pageable);

            } else {
                page = beneficiaireService.searchBeneficiaireNonAjourByMulticritereRegion(structureId,
                        motCleParam,
                        typeParam, communeParam, reg, depart, pageable);
            }

            HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(
                    ServletUriComponentsBuilder.fromCurrentRequest(), page);

            return ResponseEntity.ok().headers(headers).body(page.getContent());

        } catch (Exception e) {
            log.error("Error searching beneficiaires", e);
            return ResponseEntity.badRequest().build();

        }

        // return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    @GetMapping("/beneficiairesEnAttente")
    public ResponseEntity<List<BeneficiaireDTO>> findAllBeneficiaireEnAttente(
            @RequestParam(value = "structureId") Long structureId,
            Pageable pageable) {
        log.debug("REST request to get a page of beneficiares");
        Page<BeneficiaireDTO> page = beneficiaireService.findAllBeneficiaireEnAttente(structureId, pageable);
        log.debug("REST request to get a page:{} ", page.getContent());
        HttpHeaders headers = PaginationUtil
                .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    @GetMapping("/beneficiairesEnAttente/byType")
    public ResponseEntity<List<BeneficiaireDTO>> findAllBeneficiaireEnAttenteByType(
            @RequestParam(value = "structureId") Long structureId,
            @RequestParam(value = "typeBeneficiaire") String type,
            Pageable pageable) {
        log.debug("REST request to get a page of beneficiares");
        Page<BeneficiaireDTO> page = beneficiaireService.findAllBeneficiaireEnAttenteByType(structureId, type,
                pageable);
        log.debug("REST request to get a page:{} ", page.getContent());
        HttpHeaders headers = PaginationUtil
                .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    @GetMapping("/beneficiairesEnAttente/byCommune")
    public ResponseEntity<List<BeneficiaireDTO>> findAllBeneficiaireEnAttenteByCommune(
            @RequestParam(value = "structureId") Long structureId,
            @RequestParam(value = "commune") String commune,
            Pageable pageable) {
        log.debug("REST request to get a page of beneficiares");
        Page<BeneficiaireDTO> page = beneficiaireService.findAllBeneficiaireEnAttenteByCommune(structureId,
                commune,
                pageable);
        log.debug("REST request to get a page:{} ", page.getContent());
        HttpHeaders headers = PaginationUtil
                .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    @GetMapping("/beneficiairesEnAttente/byMotCle")
    public ResponseEntity<List<BeneficiaireDTO>> findAllBeneficiaireEnAttenteByMotCle(
            @RequestParam(value = "structureId") Long structureId,
            @RequestParam(value = "motCle") String motCle,
            Pageable pageable) {
        log.debug("REST request to get a page of beneficiares");
        Page<BeneficiaireDTO> page = beneficiaireService.findAllBeneficiaireEnAttenteByMotCle(structureId,
                motCle,
                pageable);
        log.debug("REST request to get a page:{} ", page.getContent());
        HttpHeaders headers = PaginationUtil
                .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    @GetMapping("/beneficiairesEnAttente/byMulticritere")
    public ResponseEntity<List<BeneficiaireDTO>> findAllBeneficiaireEnAttenteByMulticritere(
            @RequestParam(value = "structureId") Long structureId,
            @RequestParam(value = "motCle") String motCle,
            @RequestParam(value = "typeBeneficiaire") String type,
            @RequestParam(value = "commune") String commune,
            @RequestParam(value = "region") String region,
            @RequestParam(value = "departement") String departement,
            Pageable pageable) {
        log.debug("REST request to get a page of beneficiares");

        Page<BeneficiaireDTO> page = null;
        try {
            Long reg = null;
            Long depart = null;

            // Handle region - check for null and "null" string
            if (region != null && !region.isEmpty() && !"null".equalsIgnoreCase(region)) {
                try {
                    reg = Long.parseLong(region);
                } catch (NumberFormatException e) {
                    log.warn("Invalid region format: {}", region);
                    // You might want to return a 400 Bad Request here
                }
            }

            // Handle departement - check for null and "null" string
            if (departement != null && !departement.isEmpty() && !"null".equalsIgnoreCase(departement)) {
                try {
                    depart = Long.parseLong(departement);
                } catch (NumberFormatException e) {
                    log.warn("Invalid departement format: {}", departement);
                    // You might want to return a 400 Bad Request here
                }
            }

            String motCleParam = (motCle == null || "null".equalsIgnoreCase(motCle)) ? null : "%" + motCle + "%";
            String typeParam = (type == null || "null".equalsIgnoreCase(type)) ? null : "%" + type + "%";
            String communeParam = (commune == null || "null".equalsIgnoreCase(commune)) ? null : "%" + commune + "%";

            // Call appropriate service method based on parameters
            if (reg == null && depart == null) {
                page = beneficiaireService.findAllBeneficiaireEnAttenteByMulticritere(structureId,
                        motCleParam,
                        typeParam, communeParam, pageable);

            } else {
                page = beneficiaireService.findAllBeneficiaireEnAttenteByMulticritereRegion(structureId,
                        motCleParam,
                        typeParam, communeParam, reg, depart, pageable);
            }

            HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(
                    ServletUriComponentsBuilder.fromCurrentRequest(), page);

            return ResponseEntity.ok().headers(headers).body(page.getContent());

        } catch (Exception e) {
            log.error("Error searching beneficiaires", e);
            return ResponseEntity.badRequest().build();

        }

    }

    @GetMapping("/beneficiairesRejete")
    public ResponseEntity<List<BeneficiaireDTO>> findAllBeneficiaireRejete(
            @RequestParam(value = "structureId") Long structureId,
            Pageable pageable) {
        log.debug("REST request to get a page of beneficiares");
        Page<BeneficiaireDTO> page = beneficiaireService.findAllBeneficiaireRejete(structureId, pageable);
        log.debug("REST request to get a page:{} ", page.getContent());
        HttpHeaders headers = PaginationUtil
                .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    @GetMapping("/beneficiairesRejete/byType")
    public ResponseEntity<List<BeneficiaireDTO>> findAllBeneficiaireRejeteByType(
            @RequestParam(value = "structureId") Long structureId,
            @RequestParam(value = "typeBeneficiaire") String type,
            Pageable pageable) {
        log.debug("REST request to get a page of beneficiares");
        Page<BeneficiaireDTO> page = beneficiaireService.findAllBeneficiaireRejeteByType(structureId, type,
                pageable);
        log.debug("REST request to get a page:{} ", page.getContent());
        HttpHeaders headers = PaginationUtil
                .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    @GetMapping("/beneficiairesRejete/byCommune")
    public ResponseEntity<List<BeneficiaireDTO>> findAllBeneficiaireRejeteByCommune(
            @RequestParam(value = "structureId") Long structureId,
            @RequestParam(value = "commune") String commune,
            Pageable pageable) {
        log.debug("REST request to get a page of beneficiares");
        Page<BeneficiaireDTO> page = beneficiaireService.findAllBeneficiaireRejeteByCommune(structureId,
                commune,
                pageable);
        log.debug("REST request to get a page:{} ", page.getContent());
        HttpHeaders headers = PaginationUtil
                .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    @GetMapping("/beneficiairesRejete/byMotCle")
    public ResponseEntity<List<BeneficiaireDTO>> findAllBeneficiaireRejeteByMotCle(
            @RequestParam(value = "structureId") Long structureId,
            @RequestParam(value = "motCle") String motCle,
            Pageable pageable) {
        log.debug("REST request to get a page of beneficiares");
        Page<BeneficiaireDTO> page = beneficiaireService.findAllBeneficiaireRejeteByMotCle(structureId, motCle,
                pageable);
        log.debug("REST request to get a page:{} ", page.getContent());
        HttpHeaders headers = PaginationUtil
                .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    @GetMapping("/beneficiairesRejete/byMulticritere")
    public ResponseEntity<List<BeneficiaireDTO>> findAllBeneficiaireRejeteByMulticritere(
            @RequestParam(value = "structureId") Long structureId,
            @RequestParam(value = "motCle") String motCle,
            @RequestParam(value = "typeBeneficiaire") String type,
            @RequestParam(value = "commune") String commune,
            Pageable pageable) {
        log.debug("REST request to get a page of beneficiares");
        Page<BeneficiaireDTO> page = beneficiaireService.findAllBeneficiaireRejeteByMulticritere(structureId,
                motCle,
                type, commune, pageable);
        log.debug("REST request to get a page:{} ", page.getContent());
        HttpHeaders headers = PaginationUtil
                .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    @GetMapping("/beneficiairesAEcheance")
    public ResponseEntity<List<BeneficiaireDTO>> findAllBeneficiaireAEcheance(
            @RequestParam(value = "structureId") Long structureId,
            Pageable pageable) {
        log.debug("REST request to get a page of beneficiares");
        Page<BeneficiaireDTO> page = beneficiaireService.findAllBeneficiaireAEcheance(structureId, pageable);
        log.debug("REST request to get a page:{} ", page.getContent());
        HttpHeaders headers = PaginationUtil
                .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    @GetMapping("/beneficiairesAEcheance/byType")
    public ResponseEntity<List<BeneficiaireDTO>> findAllBeneficiaireAEcheanceByType(
            @RequestParam(value = "structureId") Long structureId,
            @RequestParam(value = "typeBeneficiaire") String type,
            Pageable pageable) {
        log.debug("REST request to get a page of beneficiares");
        Page<BeneficiaireDTO> page = beneficiaireService.findAllBeneficiaireAEcheanceByType(structureId, type,
                pageable);
        log.debug("REST request to get a page:{} ", page.getContent());
        HttpHeaders headers = PaginationUtil
                .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    @GetMapping("/beneficiairesAEcheance/byCommune")
    public ResponseEntity<List<BeneficiaireDTO>> findAllBeneficiaireAEcheanceByCommune(
            @RequestParam(value = "structureId") Long structureId,
            @RequestParam(value = "commune") String commune,
            Pageable pageable) {
        log.debug("REST request to get a page of beneficiares");
        Page<BeneficiaireDTO> page = beneficiaireService.findAllBeneficiaireAEcheanceByCommune(structureId,
                commune,
                pageable);
        log.debug("REST request to get a page:{} ", page.getContent());
        HttpHeaders headers = PaginationUtil
                .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    @GetMapping("/beneficiairesAEcheance/byMotCle")
    public ResponseEntity<List<BeneficiaireDTO>> findAllBeneficiaireAEcheanceByMotCle(
            @RequestParam(value = "structureId") Long structureId,
            @RequestParam(value = "motCle") String motCle,
            Pageable pageable) {
        log.debug("REST request to get a page of beneficiares");
        Page<BeneficiaireDTO> page = beneficiaireService.findAllBeneficiaireAEcheanceByMotCle(structureId,
                motCle,
                pageable);
        log.debug("REST request to get a page:{} ", page.getContent());
        HttpHeaders headers = PaginationUtil
                .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    @GetMapping("/beneficiairesAEcheance/byMulticritere")
    public ResponseEntity<List<BeneficiaireDTO>> findAllBeneficiaireAEcheanceByMulticritere(
            @RequestParam(value = "structureId") Long structureId,
            @RequestParam(value = "motCle") String motCle,
            @RequestParam(value = "typeBeneficiaire") String type,
            @RequestParam(value = "commune") String commune,
            @RequestParam(value = "region") String region,
            @RequestParam(value = "departement") String departement,
            Pageable pageable) {
        log.debug("REST request to get a page of beneficiares");

        Page<BeneficiaireDTO> page = null;
        try {
            Long reg = null;
            Long depart = null;

            // Handle region - check for null and "null" string
            if (region != null && !region.isEmpty() && !"null".equalsIgnoreCase(region)) {
                try {
                    reg = Long.parseLong(region);
                } catch (NumberFormatException e) {
                    log.warn("Invalid region format: {}", region);
                    // You might want to return a 400 Bad Request here
                }
            }

            // Handle departement - check for null and "null" string
            if (departement != null && !departement.isEmpty() && !"null".equalsIgnoreCase(departement)) {
                try {
                    depart = Long.parseLong(departement);
                } catch (NumberFormatException e) {
                    log.warn("Invalid departement format: {}", departement);
                    // You might want to return a 400 Bad Request here
                }
            }

            String motCleParam = (motCle == null || "null".equalsIgnoreCase(motCle)) ? null : "%" + motCle + "%";
            String typeParam = (type == null || "null".equalsIgnoreCase(type)) ? null : "%" + type + "%";
            String communeParam = (commune == null || "null".equalsIgnoreCase(commune)) ? null : "%" + commune + "%";

            // Call appropriate service method based on parameters
            if (reg == null && depart == null) {
                page = beneficiaireService.findAllBeneficiaireAEcheanceByMulticritere(structureId,
                        motCleParam,
                        typeParam, communeParam, pageable);

            } else {
                page = beneficiaireService.findAllBeneficiaireAEcheanceByMulticritereRegion(structureId,
                        motCleParam,
                        typeParam, communeParam, reg, depart, pageable);
            }

            HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(
                    ServletUriComponentsBuilder.fromCurrentRequest(), page);

            return ResponseEntity.ok().headers(headers).body(page.getContent());

        } catch (Exception e) {
            log.error("Error searching beneficiaires", e);
            return ResponseEntity.badRequest().build();

        }

    }

    /**
     * GET /Beneficiaire/count : get all the
     * beneficiaire-cotisation By Structure .
     *
     * @param structureId id Structure
     * @return list of Beneficiaire
     */

    @GetMapping("/beneficiaires/count")
    public List<BeneficiaireCotisationAjourDto> countBeneficiaireAjour(
            @RequestParam(value = "structureId") Long structureId) {
        LocalDate today = LocalDate.now();

        List<BeneficiaireCotisationAjourDto> page = beneficiaireService.countBeneficiaireAjour(structureId,
                today);

        return page;
    }

    /**
     * GET /Beneficiaire/count : get all the
     * beneficiaire-cotisation By Structure .
     *
     * @param structureId id Structure
     * @return list of Beneficiaire
     */

    @GetMapping("/beneficiaires/countNonAjour")
    public List<Beneficiaire> countBeneficiaireNonAjour(@RequestParam(value = "structureId") Long structureId) {
        LocalDate today = LocalDate.now();

        List<Beneficiaire> page = beneficiaireService.countBeneficiaireNonAjour(structureId, today);

        return page;
    }

    @GetMapping("/beneficiaires/countAEcheance")
    public Long countBeneficiaireAEcheance(@RequestParam(value = "structureId") Long structureId) {
        LocalDate today = LocalDate.now().plusMonths(1);

        Long page = beneficiaireService.countBeneficiaireAEcheance(structureId, today);

        return page;
    }

    @GetMapping("/beneficiaires/countEnAttente")
    public Long countBeneficiaireEnAttente(@RequestParam(value = "structureId") Long structureId) {
        LocalDate today = LocalDate.now().plusMonths(3);

        Long page = beneficiaireService.countBeneficiaireEnAttente(structureId);

        return page;
    }

    @GetMapping("/beneficiaires/countRejete")
    public Long countBeneficiaireRejete(@RequestParam(value = "structureId") Long structureId) {
        LocalDate today = LocalDate.now().plusMonths(3);

        Long page = beneficiaireService.countBeneficiaireRejete(structureId);

        return page;
    }

    @GetMapping("/beneficiairesAll/search")
    public ResponseEntity<List<BeneficiaireDTO>> searchBeneficiaireAll(
            @RequestParam(value = "structureId") Long structureId,
            @RequestParam(value = "motcle") String motcle,
            Pageable pageable) {
        log.debug("REST request  to search for beneficiaire and get a page of beneficiares");
        Page<BeneficiaireDTO> page = beneficiaireService.searchBeneficiaireAll(structureId, motcle, pageable);
        log.debug("REST request to search for beneficiaire a page:{} ", page.getContent());
        HttpHeaders headers = PaginationUtil
                .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    @GetMapping("/beneficiairesAll/searchInList")
    public ResponseEntity<List<BeneficiaireAllExportDTO>> searchBeneficiaireAllInList(
            @RequestParam(value = "structureId") Long structureId,
            @RequestParam(value = "motcle") String motcle,
            Pageable pageable) {
        log.debug("REST request  to search for beneficiaire and get a page of beneficiares");

        List<BeneficiaireAllExportDTO> page = beneficiaireService.searchBeneficiaireAllInList(structureId,
                motcle);
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        log.info("TOKEN TOKEN ------------------------ : {}", request.getHeader(AUTHORIZATION_HEADER));
        headers.set("Accept", "application/json");
        headers.add(AUTHORIZATION_HEADER, bearerToken);

        for (BeneficiaireAllExportDTO p : page) {
            BeneficiaireDTO ben = beneficiaireService.findByCode(p.getCode())
                    .orElseThrow(() -> new BadRequestAlertException("Beneficiaire not found", ENTITY_NAME,
                            "beneficiaire_not_found"));

            p.setDepartementId(ben.getDepartementId());
            p.setRegionId(ben.getRegionId());

            try {
                // Get Region
                if (p.getRegionId() != null) {
                    String regionUrl = this.applicationProperties.getRestUrlAdmin() + "/api/localites/"
                            + p.getRegionId();
                    LocaliteDTO region = restTemplate.exchange(
                            regionUrl,
                            HttpMethod.GET,
                            new HttpEntity<>(headers),
                            LocaliteDTO.class).getBody();
                    p.setRegion(region != null ? region.getLibelle() : "N/A");
                }

                // Get Department
                if (p.getDepartementId() != null) {
                    String deptUrl = this.applicationProperties.getRestUrlAdmin() + "/api/localites/"
                            + p.getDepartementId();
                    LocaliteDTO department = restTemplate.exchange(
                            deptUrl,
                            HttpMethod.GET,
                            new HttpEntity<>(headers),
                            LocaliteDTO.class).getBody();
                    p.setDepartement(department != null ? department.getLibelle() : "N/A");
                }

            } catch (Exception e) {
                log.error("Error fetching localite information", e);
                p.setRegion("Error");
                p.setDepartement("Error");
                // Continue processing other records rather than failing the entire request
            }
        }
        log.debug("REST request to search for beneficiaire a page:{} ", page);
        // HttpHeaders headers =
        // PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(),
        // page);
        return ResponseEntity.ok().body(page);
    }

    @GetMapping("/beneficiairesAll/searchByType")
    public ResponseEntity<List<BeneficiaireDTO>> searchBeneficiaireAllByType(
            @RequestParam(value = "structureId") Long structureId,
            @RequestParam(value = "typeBeneficiaire") String typeBeneficiaire,
            Pageable pageable) {
        log.debug("REST request  to search for beneficiaire and get a page of beneficiares");
        Page<BeneficiaireDTO> page = beneficiaireService.searchBeneficiaireAllByTypeBenef(structureId,
                typeBeneficiaire,
                pageable);
        log.debug("REST request to search for beneficiaire a page:{} ", page.getContent());
        HttpHeaders headers = PaginationUtil
                .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    @GetMapping("/beneficiairesAll/searchByTypeInList")
    public ResponseEntity<List<BeneficiaireAllExportDTO>> searchBeneficiaireAllByTypeInList(
            @RequestParam(value = "structureId") Long structureId,
            @RequestParam(value = "typeBeneficiaire") String typeBeneficiaire,
            Pageable pageable) {
        log.debug("REST request  to search for beneficiaire and get a page of beneficiares");
        List<BeneficiaireAllExportDTO> page = beneficiaireService.searchBeneficiaireAllByTypeBenefInList(
                structureId,
                typeBeneficiaire);

        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        log.info("TOKEN TOKEN ------------------------ : {}", request.getHeader(AUTHORIZATION_HEADER));
        headers.set("Accept", "application/json");
        headers.add(AUTHORIZATION_HEADER, bearerToken);

        for (BeneficiaireAllExportDTO p : page) {
            BeneficiaireDTO ben = beneficiaireService.findByCode(p.getCode())
                    .orElseThrow(() -> new BadRequestAlertException("Beneficiaire not found", ENTITY_NAME,
                            "beneficiaire_not_found"));

            p.setDepartementId(ben.getDepartementId());
            p.setRegionId(ben.getRegionId());

            try {
                // Get Region
                if (p.getRegionId() != null) {
                    String regionUrl = this.applicationProperties.getRestUrlAdmin() + "/api/localites/"
                            + p.getRegionId();
                    LocaliteDTO region = restTemplate.exchange(
                            regionUrl,
                            HttpMethod.GET,
                            new HttpEntity<>(headers),
                            LocaliteDTO.class).getBody();
                    p.setRegion(region != null ? region.getLibelle() : "N/A");
                }

                // Get Department
                if (p.getDepartementId() != null) {
                    String deptUrl = this.applicationProperties.getRestUrlAdmin() + "/api/localites/"
                            + p.getDepartementId();
                    LocaliteDTO department = restTemplate.exchange(
                            deptUrl,
                            HttpMethod.GET,
                            new HttpEntity<>(headers),
                            LocaliteDTO.class).getBody();
                    p.setDepartement(department != null ? department.getLibelle() : "N/A");
                }

            } catch (Exception e) {
                log.error("Error fetching localite information", e);
                p.setRegion("Error");
                p.setDepartement("Error");
                // Continue processing other records rather than failing the entire request
            }
        }
        // HttpHeaders headers =
        // PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(),
        // page);
        return ResponseEntity.ok().body(page);
    }

    @GetMapping("/beneficiairesAll/searchByCommune")
    public ResponseEntity<List<BeneficiaireDTO>> searchBeneficiaireAllByCommune(
            @RequestParam(value = "structureId") Long structureId,
            @RequestParam(value = "commune") String commune,
            Pageable pageable) {
        log.debug("REST request  to search for beneficiaire and get a page of beneficiares");
        Page<BeneficiaireDTO> page = beneficiaireService.searchBeneficiaireAllByCommune(structureId, commune,
                pageable);
        log.debug("REST request to search for beneficiaire a page:{} ", page.getContent());
        HttpHeaders headers = PaginationUtil
                .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    @GetMapping("/beneficiairesAll/searchByCommuneInList")
    public ResponseEntity<List<BeneficiaireAllExportDTO>> searchBeneficiaireAllByCommuneInList(
            @RequestParam(value = "structureId") Long structureId,
            @RequestParam(value = "commune") String commune,
            Pageable pageable) {
        log.debug("REST request  to search for beneficiaire and get a page of beneficiares");
        List<BeneficiaireAllExportDTO> page = beneficiaireService.searchBeneficiaireAllByCommuneInList(
                structureId,
                commune);
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        log.info("TOKEN TOKEN ------------------------ : {}", request.getHeader(AUTHORIZATION_HEADER));
        headers.set("Accept", "application/json");
        headers.add(AUTHORIZATION_HEADER, bearerToken);

        for (BeneficiaireAllExportDTO p : page) {
            BeneficiaireDTO ben = beneficiaireService.findByCode(p.getCode())
                    .orElseThrow(() -> new BadRequestAlertException("Beneficiaire not found", ENTITY_NAME,
                            "beneficiaire_not_found"));

            p.setDepartementId(ben.getDepartementId());
            p.setRegionId(ben.getRegionId());

            try {
                // Get Region
                if (p.getRegionId() != null) {
                    String regionUrl = this.applicationProperties.getRestUrlAdmin() + "/api/localites/"
                            + p.getRegionId();
                    LocaliteDTO region = restTemplate.exchange(
                            regionUrl,
                            HttpMethod.GET,
                            new HttpEntity<>(headers),
                            LocaliteDTO.class).getBody();
                    p.setRegion(region != null ? region.getLibelle() : "N/A");
                }

                // Get Department
                if (p.getDepartementId() != null) {
                    String deptUrl = this.applicationProperties.getRestUrlAdmin() + "/api/localites/"
                            + p.getDepartementId();
                    LocaliteDTO department = restTemplate.exchange(
                            deptUrl,
                            HttpMethod.GET,
                            new HttpEntity<>(headers),
                            LocaliteDTO.class).getBody();
                    p.setDepartement(department != null ? department.getLibelle() : "N/A");
                }

            } catch (Exception e) {
                log.error("Error fetching localite information", e);
                p.setRegion("Error");
                p.setDepartement("Error");
                // Continue processing other records rather than failing the entire request
            }
        }
        // HttpHeaders headers =
        // PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(),
        // page);
        return ResponseEntity.ok().body(page);
    }

    @GetMapping("/beneficiairesAll/searchByTypeAssureur")
    public ResponseEntity<List<BeneficiaireDTO>> searchBeneficiaireAllByTypeAssureur(
            @RequestParam(value = "structureId") Long structureId,
            @RequestParam(value = "typeAssureurId") Long typeAssureurId,
            Pageable pageable) {

        Page<BeneficiaireDTO> page = beneficiaireService.searchBeneficiaireAllByTypeAssureur(structureId,
                typeAssureurId, pageable);
        HttpHeaders headers = PaginationUtil
                .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    @GetMapping("/beneficiairesAll/searchByTypeAssureurInList")
    public ResponseEntity<List<BeneficiaireAllExportDTO>> searchBeneficiaireAllByTypeAssureurInList(
            @RequestParam(value = "structureId") Long structureId,
            @RequestParam(value = "typeAssureurId") Long typeAssureurId) {

        List<BeneficiaireAllExportDTO> list = beneficiaireService.searchBeneficiaireAllByTypeBenefInList(structureId,
                typeAssureurId);

        // Enrichissement région et département
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        headers.set("Accept", "application/json");
        headers.add(AUTHORIZATION_HEADER, bearerToken);

        list.forEach(p -> {
            BeneficiaireDTO ben = beneficiaireService.findByCode(p.getCode())
                    .orElseThrow(() -> new BadRequestAlertException("Beneficiaire not found", ENTITY_NAME,
                            "beneficiaire_not_found"));

            p.setDepartementId(ben.getDepartementId());
            p.setRegionId(ben.getRegionId());

            try {
                if (p.getRegionId() != null) {
                    String regionUrl = applicationProperties.getRestUrlAdmin() + "/api/localites/" + p.getRegionId();
                    LocaliteDTO region = restTemplate
                            .exchange(regionUrl, HttpMethod.GET, new HttpEntity<>(headers), LocaliteDTO.class)
                            .getBody();
                    p.setRegion(region != null ? region.getLibelle() : "N/A");
                }
                if (p.getDepartementId() != null) {
                    String deptUrl = applicationProperties.getRestUrlAdmin() + "/api/localites/" + p.getDepartementId();
                    LocaliteDTO department = restTemplate
                            .exchange(deptUrl, HttpMethod.GET, new HttpEntity<>(headers), LocaliteDTO.class).getBody();
                    p.setDepartement(department != null ? department.getLibelle() : "N/A");
                }
            } catch (Exception e) {
                log.error("Error fetching localite info", e);
                p.setRegion("Error");
                p.setDepartement("Error");
            }
        });

        return ResponseEntity.ok().body(list);
    }

    @GetMapping("/beneficiairesAll/searchByMulticritere")
    public ResponseEntity<List<BeneficiaireDTO>> searchBeneficiaireAllByMulticritere(
            @RequestParam(value = "structureId") Long structureId,
            @RequestParam(value = "commune", required = false) String commune,
            @RequestParam(value = "typeBeneficiaire", required = false) String type,
            @RequestParam(value = "motCle", required = false) String motCle,
            @RequestParam(value = "region", required = false) String region,
            @RequestParam(value = "departement", required = false) String departement,
            Pageable pageable) {

        log.debug("REST request to search beneficiaires with structureId: {}", structureId);

        try {
            Page<BeneficiaireDTO> page;
            Integer reg = null;
            Integer depart = null;

            // Handle region - check for null and "null" string
            if (region != null && !region.isEmpty() && !"null".equalsIgnoreCase(region)) {
                try {
                    reg = Integer.parseInt(region);
                } catch (NumberFormatException e) {
                    log.warn("Invalid region format: {}", region);
                    // You might want to return a 400 Bad Request here
                }
            }

            // Handle departement - check for null and "null" string
            if (departement != null && !departement.isEmpty() && !"null".equalsIgnoreCase(departement)) {
                try {
                    depart = Integer.parseInt(departement);
                } catch (NumberFormatException e) {
                    log.warn("Invalid departement format: {}", departement);
                    // You might want to return a 400 Bad Request here
                }
            }

            // In your repository or service:
            String motCleParam = (motCle == null || "null".equalsIgnoreCase(motCle)) ? null : "%" + motCle + "%";
            String typeParam = (type == null || "null".equalsIgnoreCase(type)) ? null : "%" + type + "%";
            String communeParam = (commune == null || "null".equalsIgnoreCase(commune)) ? null : "%" + commune + "%";

            if (reg == null && depart == null) {
                page = beneficiaireService.searchBeneficiaireAllByMulticritere(
                        structureId,
                        motCleParam,
                        typeParam,
                        communeParam,
                        pageable);
            } else {
                page = beneficiaireService.searchBeneficiaireAllByMulticritereRegionAndDepartement(
                        structureId,
                        motCleParam,
                        typeParam,
                        communeParam,
                        reg,
                        depart,
                        pageable);
            }

            HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(
                    ServletUriComponentsBuilder.fromCurrentRequest(), page);
            return ResponseEntity.ok().headers(headers).body(page.getContent());
        } catch (Exception e) {
            log.error("Error searching beneficiaires", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/beneficiairesAll/searchByMulticritereInList")
    public ResponseEntity<List<BeneficiaireAllExportDTO>> searchBeneficiaireAllByMulticritereInList(
            @RequestParam(value = "structureId") Long structureId,
            @RequestParam(value = "commune") String commune,
            @RequestParam(value = "region") String region,
            @RequestParam(value = "departement") String departement,
            @RequestParam(value = "typeBeneficiaire") String type,
            @RequestParam(value = "motCle") String motCle,
            Pageable pageable) {
        log.debug("REST request  to search for beneficiaire and get a page of beneficiares");
        List<BeneficiaireAllExportDTO> page = null;

        try {
            Long reg = null;
            Long depart = null;

            // Handle region - check for null and "null" string
            if (region != null && !region.isEmpty() && !"null".equalsIgnoreCase(region)) {
                try {
                    reg = Long.parseLong(region);
                } catch (NumberFormatException e) {
                    log.warn("Invalid region format: {}", region);
                    // You might want to return a 400 Bad Request here
                }
            }

            // Handle departement - check for null and "null" string
            if (departement != null && !departement.isEmpty() && !"null".equalsIgnoreCase(departement)) {
                try {
                    depart = Long.parseLong(departement);
                } catch (NumberFormatException e) {
                    log.warn("Invalid departement format: {}", departement);
                    // You might want to return a 400 Bad Request here
                }
            }

            String motCleParam = (motCle == null || "null".equalsIgnoreCase(motCle)) ? null : "%" + motCle + "%";
            String typeParam = (type == null || "null".equalsIgnoreCase(type)) ? null : "%" + type + "%";
            String communeParam = (commune == null || "null".equalsIgnoreCase(commune)) ? null : "%" + commune + "%";

            // Call appropriate service method based on parameters
            if (reg == null && depart == null) {
                page = beneficiaireService.searchBeneficiaireAllByMulticritereInList(
                        structureId,
                        motCle, type, commune);
            } else {
                page = beneficiaireService.searchBeneficiaireAllByMulticritereInListRegion(
                        structureId,
                        motCle, type, commune, reg, depart);
            }

        } catch (Exception e) {
            log.error("Error searching beneficiaires", e);
            return ResponseEntity.badRequest().build();

        }

        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        log.info("TOKEN TOKEN ------------------------ : {}", request.getHeader(AUTHORIZATION_HEADER));
        headers.set("Accept", "application/json");
        headers.add(AUTHORIZATION_HEADER, bearerToken);

        for (BeneficiaireAllExportDTO p : page) {
            BeneficiaireDTO ben = beneficiaireService.findByCode(p.getCode())
                    .orElseThrow(() -> new BadRequestAlertException("Beneficiaire not found", ENTITY_NAME,
                            "beneficiaire_not_found"));

            p.setDepartementId(ben.getDepartementId());
            p.setRegionId(ben.getRegionId());

            try {
                // Get Region
                if (p.getRegionId() != null) {
                    String regionUrl = this.applicationProperties.getRestUrlAdmin() + "/api/localites/"
                            + p.getRegionId();
                    LocaliteDTO region1 = restTemplate.exchange(
                            regionUrl,
                            HttpMethod.GET,
                            new HttpEntity<>(headers),
                            LocaliteDTO.class).getBody();
                    p.setRegion(region1 != null ? region1.getLibelle() : "N/A");
                }

                // Get Department
                if (p.getDepartementId() != null) {
                    String deptUrl = this.applicationProperties.getRestUrlAdmin() + "/api/localites/"
                            + p.getDepartementId();
                    LocaliteDTO department = restTemplate.exchange(
                            deptUrl,
                            HttpMethod.GET,
                            new HttpEntity<>(headers),
                            LocaliteDTO.class).getBody();
                    p.setDepartement(department != null ? department.getLibelle() : "N/A");
                }

            } catch (Exception e) {
                log.error("Error fetching localite information", e);
                p.setRegion("Error");
                p.setDepartement("Error");
                // Continue processing other records rather than failing the entire request
            }
        }
        // HttpHeaders headers =
        // PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(),
        // page);
        return ResponseEntity.ok().body(page);
    }

    /**
     * GET /Beneficiaire/count : get all the benef actif a jour
     * beneficiaire-cotisation By Structure .
     *
     * @param structureId id Structure
     * @return list of Beneficiaire
     */

    @GetMapping("/beneficiaires/benAjourActif")
    public List<Beneficiaire> benAjourActif(
            @RequestParam(value = "structureId") Long structureId,
            @RequestParam(value = "adhesionId") Long adhesionId) {
        List<Beneficiaire> page = beneficiaireService.benAjourActif(structureId, adhesionId);
        log.debug("REST request to get a page:{} ", page);
        return page;
    }

    /**
     * GET /Beneficiaire/etat : get all the benef by etat
     * beneficiaire-cotisation By Structure .
     *
     * @param structureId id Structure
     * @return list of Beneficiaire
     */

    @GetMapping("/beneficiaires/etat")
    public List<Beneficiaire> findBeneficiaireByEtat(
            @RequestParam(value = "etat") String etat,
            @RequestParam(value = "structureId") Long structureId,
            Pageable pageable) {
        List<Beneficiaire> page = beneficiaireService.findBeneficiaireByEtat(etat, structureId, pageable);
        log.debug("REST request to get a page:{} ", page);
        return page;
    }

    @GetMapping("beneficiaires/nombreTypeBeneficiaire/ByLibelle")
    public ResponseEntity<String> getNombreTypeBeneficiaire(
            @RequestParam(value = "categorieId") Long categorieId,
            @RequestParam(value = "structureId") Long structureId

    ) {

        // log.debug("Typeeeeeee : ", type);
        // log.debug("Structureeeeee : ", structureId);

        Long page = beneficiaireService.getNombreTypeBeneficiaire(structureId, categorieId);
        log.debug("REST request to get a page:{} ", page);
        return ResponseEntity.ok().body(Long.toString(page));
    }

    @GetMapping("beneficiaires/nombreTypeBeneficiaire/Autre")
    public ResponseEntity<String> getNombreTypeBeneficiaireAutre(
            @RequestParam(value = "structureId") long structureId,
            @RequestParam(value = "idBsf") long idBsf,
            @RequestParam(value = "idClassique") long idClassique

    ) {

        // log.debug("Typeeeeeee : ", type);
        // log.debug("Structureeeeee : ", structureId);

        Long page = beneficiaireService.getNombreTypeBeneficiaireAutre(structureId, idBsf, idClassique);
        log.debug("REST request to get a page:{} ", page);
        return ResponseEntity.ok().body(Long.toString(page));
    }

    @GetMapping("/beneficiairess")
    public ResponseEntity<BeneficiaireDTO> getBeneficiaire(String code) {
        log.debug("REST request to get Beneficiaire : {}", code);
        Optional<BeneficiaireDTO> beneficiaireDTO = beneficiaireService.findBeneficiaireByCode(code);
        return ResponseUtil.wrapOrNotFound(beneficiaireDTO);
    }

    @GetMapping("/beneficiaires/synchronisation")
    public List<BeneficiaireDTO> benSynchronisation(@RequestParam(value = "structureId") Long structureId) {
        List<BeneficiaireDTO> page = beneficiaireService.benSynchronisation(structureId);

        for (BeneficiaireDTO ben : page) {
            ben.setPhoto(null);
            ben.setPhotoContentType(null);
        }

        return page;
    }

    @GetMapping("/beneficiaires/Ajour")
    public Object getBeneficiaireAjour(@RequestParam(value = "code") String code) {
        return beneficiaireService.findBeneficiaireAjourByCode(code);
    }

    /*
     * @GetMapping("/beneficiaires/idBeneficiaire")
     * public op getIdBeneficiaireByCode(@RequestParam(value = "code") String code)
     * {
     * return beneficiaireRepository.findIdBeneficiaireByCode(code);
     * }
     */
    @GetMapping("/beneficiaires/idBeneficiaire")
    public ResponseEntity<BeneficiaireDTO> getInfosBeneficiaire(@RequestParam(value = "code") String code) {

        Optional<BeneficiaireDTO> adhesionDTO = beneficiaireService.findIdBeneficiaireByCode(code);

        return ResponseUtil.wrapOrNotFound(adhesionDTO);
    }

    /**
     * GET /beneficiaires/structure/total-beneficiaire : get total adhesion Par
     * Structure.
     *
     * @param structureID id de la Structure
     * @return nombre total adhesion in body
     */
    @GetMapping("/beneficiaires/structure/total-beneficiaire")
    public Long findTotalBeneficiaireByStructure(@RequestParam(value = "structureID") Long structureID) {

        log.debug("REST request to get Total of Adhesions By structure ", structureID);
        return beneficiaireService.findTotalBeneficiaireByStructure(structureID);
    }

    /**
     * GET /beneficiaires/structure : get total adhesion Par Structure et Par année
     * .
     *
     * @param structureID id de la Structure et l'annee
     * @return nombre total adhesion in body
     */
    @GetMapping("/beneficiaires/structure/totalAnnee")
    public Long getTotalBenefByStructureByAnne(@RequestParam(value = "structureID") Long structureID) {

        LocalDate currentDate = LocalDate.now();
        int annee = currentDate.getYear();
        log.debug("REST request to get All of Adhesions By structure and annee ", annee);
        return beneficiaireService.findTotalBenefByStructureByAnne(structureID, annee);
    }

    /**
     * GET /adhesions/structure/total-adherent-valide : get total adhesion Par
     * Structure.
     *
     * @param structureID id de la Structure
     * @return nombre total adhesion valide in body
     */
    @GetMapping("/beneficiaires/structure/total-beneficiaire-valide")
    public Long findTotalAdherentValidByStructure(@RequestParam(value = "structureID") Long structureID) {
        LocalDate today = LocalDate.now();
        log.debug("REST request to get Total of Valid Adhesions By structure ", structureID);
        return beneficiaireService.findTotalAdherentValidByStructure(structureID, today);
    }

    /**
     * GET /adhesions/structure : get total adhesion Par Structure et Par année .
     *
     * @param structureID id de la Structure et l'annee
     * @return nombre total adhesion in body
     */
    @GetMapping("/beneficiaires/structure/totalJour")
    public Long getTotalBeneficiaireByStructureByDay(@RequestParam(value = "structureID") Long structureID) {

        LocalDate currentDate = LocalDate.now();
        int jour = currentDate.getDayOfMonth();
        log.debug("REST request to get All of Adhesions By structure and jour ", jour);
        return beneficiaireService.findTotalBeneficiaireByStructureByDay(structureID, jour);
    }

    @GetMapping("/beneficiaires/beneficiairebg")
    public List<BeneficiaireWithAdhesionDTO> getBeneficiairesByAdhesion(
            @RequestParam(value = "structureId") Long structureId,
            @RequestParam(value = "adhesionId") Long adhesionId) {
        List<BeneficiaireWithAdhesionDTO> page = beneficiaireService.getBeneficiairesByAdhesion(structureId,
                adhesionId);
        return page;
    }

}
