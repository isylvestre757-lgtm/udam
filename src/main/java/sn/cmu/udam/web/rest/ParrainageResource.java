package sn.cmu.udam.web.rest;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.*;
import java.util.*;

import javax.servlet.http.HttpServletRequest;
import javax.transaction.Transactional;
import javax.validation.Valid;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

//import io.github.jhipster.web.util.ResponseUtil;
import org.springframework.web.client.RestTemplate;
import sn.cmu.udam.config.ApplicationProperties;
import sn.cmu.udam.domain.TypeBeneficiaire;
import sn.cmu.udam.domain.enumeration.EtatParrainage;
import sn.cmu.udam.domain.enumeration.EtatParrainageBeneficiaire;
import sn.cmu.udam.service.*;
import sn.cmu.udam.service.dto.*;
import sn.cmu.udam.service.dto.sunucsu.ParrainageSunuDTO;
import sn.cmu.udam.service.mapper.TypeAccountCotisationMapper;
import sn.cmu.udam.service.mapper.TypeAccountCotisationMapperImpl;
import sn.cmu.udam.web.rest.errors.BadRequestAlertException;
import sn.cmu.udam.web.rest.util.HeaderUtil;
import sn.cmu.udam.web.rest.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing Parrainage.
 */
@RestController
@RequestMapping("/api")
public class ParrainageResource {

    private final Logger log = LoggerFactory.getLogger(ParrainageResource.class);

    @Autowired
    private HttpServletRequest request;

    public static final String AUTHORIZATION_HEADER = "Authorization";

    @Autowired
    private ApplicationProperties applicationProperties;

    private static final String ENTITY_NAME = "udamParrainage";

    private final ParrainageService parrainageService;
    private final ParrainService parrainService;

    private final BeneficiaireSunuService beneficiaireSunuService;

    private final AdhesionResource adhesionResource;
    private final BeneficiaireResource beneficiaireResource;
    private final CotisationResource cotisationResource;

   private TypeBeneficiaireService typeBeneficiaireService;

    private final ParrainageBeneficiaireService parrainageBeneficiaireService;

    private final TypeCotisationService  typeCotisationService;
    @Autowired
    private TypeAccountCotisationMapperImpl typeAccountCotisationMapperImpl;

    public ParrainageResource(ParrainageService parrainageService, CotisationResource cotisationResource, TypeCotisationService typeCotisationService, BeneficiaireResource beneficiaireResource, TypeBeneficiaireService typeBeneficiaireService, ParrainService parrainService, BeneficiaireSunuService beneficiaireSunuService,  ParrainageBeneficiaireService parrainageBeneficiaireService , AdhesionResource adhesionResource) {
        this.parrainageService = parrainageService;
        this.parrainService = parrainService;
        this.beneficiaireSunuService = beneficiaireSunuService;
        this.parrainageBeneficiaireService = parrainageBeneficiaireService;
        this.adhesionResource = adhesionResource;
        this.typeBeneficiaireService = typeBeneficiaireService;
        this.beneficiaireResource = beneficiaireResource;
        this.typeCotisationService = typeCotisationService;
        this.cotisationResource = cotisationResource;
    }

    /**
     * POST  /parrainages : Create a new parrainage.
     *
     * @param parrainageDTO the parrainageDTO to create
     * @return the ResponseEntity with status 201 (Created) and with body the new parrainageDTO, or with status 400 (Bad Request) if the parrainage has already an ID
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PostMapping("/parrainages")
    public ResponseEntity<ParrainageDTO> createParrainage(@Valid @RequestBody ParrainageDTO parrainageDTO) throws URISyntaxException {
        log.debug("REST request to save Parrainage : {}", parrainageDTO);
        if (parrainageDTO.getId() != null) {
            throw new BadRequestAlertException("A new parrainage cannot already have an ID", ENTITY_NAME, "idexists");
        }

        ParrainageDTO result = parrainageService.save(parrainageDTO);
        return ResponseEntity.created(new URI("/api/parrainages/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME, result.getId().toString()))
            .body(result);
    }


    @PostMapping("/parrainages/sunucsu")
    public ResponseEntity<ParrainageDTO> createParrainage(@Valid @RequestBody ParrainageSunuDTO parrainageSunuDTO) throws URISyntaxException {
        log.debug("REST request to save Parrainage : {}", parrainageSunuDTO);
        if (parrainageSunuDTO.getParrainage().getId() != null) {
            throw new BadRequestAlertException("A new parrainage cannot already have an ID", ENTITY_NAME, "idexists");
        }

        log.debug("ParrainageSunuDTO : {}", parrainageSunuDTO);

        log.debug("Parrain : {}", parrainageSunuDTO.getParrain());
        log.debug("Beneficiaires : {}", parrainageSunuDTO.getBeneficiaires());
        log.debug("Parrainage : {}", parrainageSunuDTO.getParrainage());
        ParrainDTO parrain = parrainService.save(parrainageSunuDTO.getParrain());

        parrainageSunuDTO.getParrainage().setParrain(parrain);


        List<BeneficiaireSunuDTO> benef = new ArrayList<>();

        if(parrainageSunuDTO.getBeneficiaires() != null && !parrainageSunuDTO.getBeneficiaires().isEmpty()) {
            for (BeneficiaireSunuDTO beneficiaire : parrainageSunuDTO.getBeneficiaires()) {
                BeneficiaireSunuDTO ben = beneficiaireSunuService.save(beneficiaire);
                benef.add(ben);
            }
        }



        parrainageSunuDTO.getParrainage().setBeneficiaireSunus(benef);



        parrainageSunuDTO.getParrainage().setEtatParrainage(EtatParrainage.ENREGISTRE);


        ParrainageDTO result = parrainageService.save(parrainageSunuDTO.getParrainage());


        if(!benef.isEmpty()) {

            for (BeneficiaireSunuDTO ben : benef){
            ParrainageBeneficiaireDTO parrainageBeneficiaireSunuDTO = new ParrainageBeneficiaireDTO();

            parrainageBeneficiaireSunuDTO.setParrainage(result);
            parrainageBeneficiaireSunuDTO.setBeneficiaireSunu(ben);
            parrainageBeneficiaireSunuDTO.setEtatParrainageBeneficiaire(EtatParrainageBeneficiaire.ENREGISTRE);

            parrainageBeneficiaireService.save(parrainageBeneficiaireSunuDTO);
            }


        }
        result.setParrain(parrain);

        return ResponseEntity.created(new URI("/api/parrainages/suncsu" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * PUT  /parrainages : Updates an existing parrainage.
     *
     * @param parrainageDTO the parrainageDTO to update
     * @return the ResponseEntity with status 200 (OK) and with body the updated parrainageDTO,
     * or with status 400 (Bad Request) if the parrainageDTO is not valid,
     * or with status 500 (Internal Server Error) if the parrainageDTO couldn't be updated
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PutMapping("/parrainages")
    public ResponseEntity<ParrainageDTO> updateParrainage(@Valid @RequestBody ParrainageDTO parrainageDTO) throws URISyntaxException {
        log.debug("REST request to update Parrainage : {}", parrainageDTO);
        if (parrainageDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        ParrainageDTO result = parrainageService.save(parrainageDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(ENTITY_NAME, parrainageDTO.getId().toString()))
            .body(result);
    }

    /**
     * GET  /parrainages : get all the parrainages.
     *
     * @param pageable the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of parrainages in body
     */
    @GetMapping("/parrainages")
    public ResponseEntity<List<ParrainageDTO>> getAllParrainages(Pageable pageable) {
        log.debug("REST request to get a page of Parrainages");
        Page<ParrainageDTO> page = parrainageService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/parrainages");
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * GET  /parrainages : get all the parrainages.
     *
     * @param pageable the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of parrainages in body
     */
    @GetMapping("/parrainages/etat")
    public ResponseEntity<List<ParrainageDTO>> getAllParrainagesByEtat(EtatParrainage etatParrainage,Pageable pageable) {
        log.debug("REST request to get a page of Parrainages");
        Page<ParrainageDTO> page = parrainageService.findAllByEtat(etatParrainage,pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/parrainages");
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

      /**
     * GET  /parrainages : get all the parrainages.
     *
     * @param pageable the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of parrainages in body
     */
    @GetMapping("/parrainages/etat/structure")
    public ResponseEntity<List<ParrainageDTO>> getAllParrainagesByEtatByCodeStructure(EtatParrainage etatParrainage,String codeStructure,Pageable pageable) {
        log.debug("REST request to get a page of Parrainages");
        Page<ParrainageDTO> page = parrainageService.findAllByEtatByCodeStructure(etatParrainage,codeStructure,pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/parrainages/etat/structure");
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }
    /**
     * GET  /parrainages/:id : get the "id" parrainage.
     *
     * @param id the id of the parrainageDTO to retrieve
     * @return the ResponseEntity with status 200 (OK) and with body the parrainageDTO, or with status 404 (Not Found)
     */
    @GetMapping("/parrainages/{id}")
    public ResponseEntity<ParrainageDTO> getParrainage(@PathVariable Long id) {
        log.debug("REST request to get Parrainage : {}", id);
        Optional<ParrainageDTO> parrainageDTO = parrainageService.findOne(id);
        return ResponseUtil.wrapOrNotFound(parrainageDTO);
    }

    /**
     * DELETE  /parrainages/:id : delete the "id" parrainage.
     *
     * @param id the id of the parrainageDTO to delete
     * @return the ResponseEntity with status 200 (OK)
     */
    @DeleteMapping("/parrainages/{id}")
    public ResponseEntity<Void> deleteParrainage(@PathVariable Long id) {
        log.debug("REST request to delete Parrainage : {}", id);
        parrainageService.delete(id);
        return ResponseEntity.ok().headers(HeaderUtil.createEntityDeletionAlert(ENTITY_NAME, id.toString())).build();
    }

    /**
     * POST  /parrainage : Create a new parrainage.
     *
     * @param parrainageDTO the parrainageDTO to create
     * @return the ResponseEntity with status 201 (Created) and with body the new parrainageDTO, or with status 400 (Bad Request) if the parrainage has already an ID
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PostMapping("/parrainage")
    public ResponseEntity<SunuCmuResponseDTO> createParrainage(@Valid @RequestBody ParrainageBeneficiaireSunuDTO parrainageBeneficiaireSunuDTO) throws URISyntaxException {
        log.debug("REST request to save ParrainageBeneficiaireSunuDTO : {}", parrainageBeneficiaireSunuDTO);
        SunuCmuResponseDTO sunuCmuResponseDTO=new SunuCmuResponseDTO();

        if(parrainageBeneficiaireSunuDTO.getParrainage()==null)
        {

        		sunuCmuResponseDTO.setReturnCode(102);
				sunuCmuResponseDTO.setReturnMsgSystem("Object parrainage null");
				sunuCmuResponseDTO.setReturnMsgUser("Impossible de faire un parrainage. Aucune information disponible pour le parrainage.");
				 return new ResponseEntity<>(sunuCmuResponseDTO,HttpStatus.PRECONDITION_FAILED);
        }else {

        	 if(parrainageBeneficiaireSunuDTO.getParrainage().getParrain()==null)
        	 {
        		 sunuCmuResponseDTO.setReturnCode(101);
    			 sunuCmuResponseDTO.setReturnMsgSystem("Object parrain null");
    			 sunuCmuResponseDTO.setReturnMsgUser("Impossible de créer un parrain. Aucune information disponible pour le parrain.");
    			 return new ResponseEntity<>(sunuCmuResponseDTO,HttpStatus.PRECONDITION_FAILED);
        	 }else {



        		   if(parrainageBeneficiaireSunuDTO.getParrainage().getParrain().getPrenom()==null || parrainageBeneficiaireSunuDTO.getParrainage().getParrain().getPrenom().trim().equalsIgnoreCase(""))
        	        {

        	        		sunuCmuResponseDTO.setReturnCode(104);
        					sunuCmuResponseDTO.setReturnMsgSystem("Champ prenom parrain null.");
        					sunuCmuResponseDTO.setReturnMsgUser("Le champ prenom parrain n'est pas renseigné.");
        					 return new ResponseEntity<>(sunuCmuResponseDTO,HttpStatus.PRECONDITION_FAILED);
        	        }

        	        if(parrainageBeneficiaireSunuDTO.getParrainage().getParrain().getNom()==null || parrainageBeneficiaireSunuDTO.getParrainage().getParrain().getNom().trim().equalsIgnoreCase(""))
        	        {

        	        		sunuCmuResponseDTO.setReturnCode(105);
        					sunuCmuResponseDTO.setReturnMsgSystem("Champ nom parrain null.");
        					sunuCmuResponseDTO.setReturnMsgUser("Le champ nom parrain n'est pas renseigné.");
        					 return new ResponseEntity<>(sunuCmuResponseDTO,HttpStatus.PRECONDITION_FAILED);
        	        }

        	        if(parrainageBeneficiaireSunuDTO.getParrainage().getParrain().getTelephone()==null || parrainageBeneficiaireSunuDTO.getParrainage().getParrain().getTelephone().trim().equalsIgnoreCase(""))
        	        {

        	        		sunuCmuResponseDTO.setReturnCode(106);
        					sunuCmuResponseDTO.setReturnMsgSystem("Champ telephone parrain null.");
        					sunuCmuResponseDTO.setReturnMsgUser("Le champ telephone parrain n'est pas renseigné.");
        					 return new ResponseEntity<>(sunuCmuResponseDTO,HttpStatus.PRECONDITION_FAILED);
        	        }
        	 }

        }

        if(parrainageBeneficiaireSunuDTO.getBeneficiaireSunus()==null || parrainageBeneficiaireSunuDTO.getBeneficiaireSunus().isEmpty())
        {

        	/*	sunuCmuResponseDTO.setReturnCode(103);
				sunuCmuResponseDTO.setReturnMsgSystem("Object list beneficiaireSunus null.");
				sunuCmuResponseDTO.setReturnMsgUser("Impossible de créer un bénéficiaire. La liste des bénéficiaire est vide.");
                 return new ResponseEntity<>(sunuCmuResponseDTO,HttpStatus.PRECONDITION_FAILED);*/

               /*  List<BeneficiaireSunuDTO> beneficiaireSunus= new ArrayList<BeneficiaireSunuDTO>();

                 for (int i = 0; i < parrainageBeneficiaireSunuDTO.getParrainage().getNombreBeneficiaire(); i++) {

                     BeneficiaireSunuDTO beneficiaireSunuDTO=new BeneficiaireSunuDTO();
                     beneficiaireSunus.add(beneficiaireSunuDTO);
                 }
                 parrainageBeneficiaireSunuDTO.setBeneficiaireSunus(beneficiaireSunus);*/

        }


	     try {

	    	    ParrainageDTO parrainageDTO =parrainageService.saveParrainage(parrainageBeneficiaireSunuDTO.getParrainage().getParrain(),parrainageBeneficiaireSunuDTO.getCodeMutuelle(),parrainageBeneficiaireSunuDTO.getParrainage(),parrainageBeneficiaireSunuDTO.getBeneficiaireSunus());
	    	    sunuCmuResponseDTO.setReturnCode(0);
	        	sunuCmuResponseDTO.setReturnMsgUser("Parrainage effectué avec succès !");
	        	sunuCmuResponseDTO.setReturnMsgSystem("A new parrainnage was created.");

	         return ResponseEntity.created(new URI("/api/parrainages/" + parrainageDTO.getId()))
	             .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME, parrainageDTO.getId().toString()))
	             .body(sunuCmuResponseDTO);

		}  catch (Exception e) {
			// TODO: handle exception

				sunuCmuResponseDTO.setReturnCode(99);
				sunuCmuResponseDTO.setReturnMsgSystem(e.getMessage());
				sunuCmuResponseDTO.setReturnMsgUser("Echec traitement parrainnage.");
				return ResponseEntity.badRequest()
					   .headers(HeaderUtil.createFailureAlert(ENTITY_NAME, "", e.getMessage()))
					   .body(sunuCmuResponseDTO);
		}

    }






    /**
     * GET  /parrainages : get all the parrainages.
     *
     * @param pageable the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of parrainages in body
     */
    @GetMapping("/parrainages/search")
    public ResponseEntity<List<ParrainageDTO>> getAllParrainagesByParams(
    		EtatParrainage etatParrainage,
    		@RequestParam(value = "nomPrenomParrain") String  nomPrenomParrain,
    		@RequestParam(value = "fromDate") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fromDate,
            @RequestParam(value = "toDate") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate toDate,
            Pageable pageable) {
        log.debug("REST request to get a page of Parrainages");

        Instant dateDebut = fromDate.atStartOfDay().toInstant(ZoneOffset.UTC);
        Instant dateFin = toDate.atStartOfDay().toInstant(ZoneOffset.UTC);

        Page<ParrainageDTO> page = parrainageService.findAllByParams(etatParrainage,nomPrenomParrain, dateDebut, dateFin, pageable);

        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/parrainages/search");
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

        /**
     * GET  /parrainages : get all the parrainages.
     *
     * @param pageable the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of parrainages in body
     */
    @GetMapping("/parrainages/search/structure")
    public ResponseEntity<List<ParrainageDTO>> getAllParrainagesByParams(
    		EtatParrainage etatParrainage,
    		@RequestParam(value = "nomPrenomParrain") String  nomPrenomParrain,
    		@RequestParam(value = "fromDate") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fromDate,
            @RequestParam(value = "toDate") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate toDate,
            @RequestParam(value = "codeStructure") String codeStructure,
            Pageable pageable) {
        log.debug("REST request to get a page of Parrainages");

        Instant dateDebut = fromDate.atStartOfDay().toInstant(ZoneOffset.UTC);
        Instant dateFin = toDate.atStartOfDay().toInstant(ZoneOffset.UTC);

        Page<ParrainageDTO> page = parrainageService.findAllByParamsByStructure(etatParrainage,nomPrenomParrain, dateDebut, dateFin,codeStructure, pageable);

        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/parrainages/search/structure");
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }


    @PostMapping("/parrainages/validation")
    @Transactional
    public ResponseEntity<ParrainageDTO> validationParrainage(@Valid @RequestBody ParrainageDTO parrainageDTO) throws URISyntaxException {
        log.debug("REST request to save Parrainage : {}", parrainageDTO);
        if (parrainageDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }

        if(parrainageDTO.getBeneficiaires() == null || parrainageDTO.getBeneficiaires().isEmpty() || parrainageDTO.getBeneficiaires().size() != parrainageDTO.getNombreBeneficiaire()){
            throw new BadRequestAlertException("Invalid beneficiaires list", ENTITY_NAME, "beneficiairesnull");
        }

        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);

        ObjetParrainageRetour retour  = new ObjetParrainageRetour();

        Date dateCurrent = new Date();
        Instant dateCurrent2 = Instant.now();

        //Creation adhesion
        AdhesionDTO adhesionDTO = new AdhesionDTO();
        adhesionDTO.setAdhesionType("GROUPE");
        adhesionDTO.setNbrAdherent(parrainageDTO.getBeneficiaires().size());
        adhesionDTO.setCodeRegion(parrainageDTO.getCodeMutuelle());
        adhesionDTO.setDenomination("Groupe parrainage "+parrainageDTO.getParrain().getNom() + " " + parrainageDTO.getParrain().getPrenom());
        adhesionDTO.setDateAdhesion(dateCurrent);
        adhesionDTO.setIdRegion(parrainageDTO.getIdRegion());
        adhesionDTO.setIdDepartement(parrainageDTO.getIdDepartement());
        adhesionDTO.setStructureId(parrainageDTO.getStructureId());
        adhesionDTO.setReference("SUNUCSU");
        adhesionDTO.setNbrMembre(parrainageDTO.getBeneficiaires().size());
        adhesionDTO.setNbrMembreInsert(0);
        adhesionDTO.setEstPaye(false);
        TypeBeneficiaireDTO typeBeneficiaireDTO = new TypeBeneficiaireDTO();
        if (parrainageDTO.getTypeBeneficiaireId() != null) {
            Long type = Long.parseLong(parrainageDTO.getTypeBeneficiaireId());
            typeBeneficiaireDTO = typeBeneficiaireService.findOne(type).get();

        }
        adhesionDTO.setTypeBeneficiaire(typeBeneficiaireDTO);

        adhesionDTO = adhesionResource.createAdhesiongroupeOffline(adhesionDTO);

        //creation beneficiaires
        List<BeneficiaireDTO> listeBeneficiaireAjout = parrainageDTO.getBeneficiaires();
        List<BeneficiaireDTO> listeBen = new ArrayList<>();

        if (adhesionDTO.getId() != null) {
            //retour.setAdhesionDTO(adhesionDTO);
            for (BeneficiaireDTO ben : parrainageDTO.getBeneficiaires()) {

               ben.setAdhesion(adhesionDTO);
                ben.setAdherent(true);
                ben.setCreatewhithadhesion(true);
                ben.setDateInsert(dateCurrent2);
                ben.setEtat("Active");
                ben.setStructureId(adhesionDTO.getStructureId());
                ben.setStatut("VALIDE");
                ben.setReference(adhesionDTO.getReference());

                ben.setTypeBeneficiaire(adhesionDTO.getTypeBeneficiaire());

                ben = beneficiaireResource.createBeneficiaireAdherent(ben).getBody();

                if(ben.getId() != null){
                    listeBen.add(ben);
                }

            }
            //retour.setBeneficiaireDTO(listeBen);
            retour.setIdParrainage(parrainageDTO.getId());
        }


        //paiement adhesion
        AdhesionOperationDto adhesionOperationDto = new AdhesionOperationDto();
        adhesionOperationDto.setAdhesion(adhesionDTO);


        OperationDTO operationDTO = new OperationDTO();
        HttpEntity<TypePieceDTO> entityTypePieceDTO = null;
        HttpEntity entity = new HttpEntity(headers);


        try {
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.add(AUTHORIZATION_HEADER, bearerToken);

            String typePieceUrl = this.applicationProperties.getRestUrlFinance() + "/api/type-pieces";
            ParameterizedTypeReference<List<TypePieceDTO>> responseType = new ParameterizedTypeReference<List<TypePieceDTO>>() {};
            ResponseEntity<List<TypePieceDTO>> response = restTemplate.exchange(
                typePieceUrl,
                HttpMethod.GET,
                entity,
                responseType
            );

            List<TypePieceDTO> typePieceDTOS = response.getBody();

            TypePieceDTO typePieceDTO = null;
            for (TypePieceDTO tp : typePieceDTOS) {
                if ("RECU".equalsIgnoreCase(tp.getCode())) {
                    typePieceDTO = tp;
                    break;
                }
            }

            operationDTO.setTypePiece(typePieceDTO);
            operationDTO.setMontant(parrainageDTO.getMontantAdhesion());
            operationDTO.setStructureId(adhesionDTO.getStructureId());
            operationDTO.setLibelle("Paiement droit d'adhesion "+ adhesionDTO.getDenomination());
            operationDTO.setObservation("Paiement droit d'adhesion "+ adhesionDTO.getDenomination());
            ZonedDateTime zonedDateTime = dateCurrent2.atZone(ZoneId.of("Africa/Dakar")); // ou ZoneId.systemDefault()
            operationDTO.setDateOperation(zonedDateTime);
            operationDTO.setNumeroPiece(parrainageDTO.getNumeroTransaction());


            String natureOp = this.applicationProperties.getRestUrlFinance() + "api/nature-operations/codeNature/NP001/typeStructure/35";
            ParameterizedTypeReference<List<NatureOperationDTO>> responseTypeNarueOp = new ParameterizedTypeReference<List<NatureOperationDTO>>() {};
            ResponseEntity<NatureOperationDTO> responseNatureOp = restTemplate.exchange(
                natureOp,
                HttpMethod.GET,
                entity,
                NatureOperationDTO.class
            );

            NatureOperationDTO natureOperationDTO = responseNatureOp.getBody();

            log.debug("natureOperationDTO ::::::::::::::::", natureOperationDTO);

            operationDTO.setSousCompteSecond(natureOperationDTO.getCompteSecondaire());
            operationDTO.setSousComptePrinc(natureOperationDTO.getComptePrincipal());


            String typeMoyenPaiementUrl = this.applicationProperties.getRestUrlFinance() + "api/type-moyen-paiements";
            ParameterizedTypeReference<List<TypeMoyenPaiementDTO>> responseTMPP = new ParameterizedTypeReference<List<TypeMoyenPaiementDTO>>() {};
            ResponseEntity<List<TypeMoyenPaiementDTO>> responseTMP = restTemplate.exchange(
                typeMoyenPaiementUrl,
                HttpMethod.GET,
                entity,
               responseTMPP
            );
            TypeMoyenPaiementDTO typeMoyenPaiementDTO = null;

            List<TypeMoyenPaiementDTO> typeMoyenPaiementDTOS  = responseTMP.getBody();
            for (TypeMoyenPaiementDTO tmp : typeMoyenPaiementDTOS) {
                if ("C".equalsIgnoreCase(tmp.getCode())) {
                    typeMoyenPaiementDTO = tmp;
                    break;
                }
            }

            String caisseUrl = this.applicationProperties.getRestUrlFinance() + "api/caisses/structure/"+adhesionDTO.getStructureId();
            ParameterizedTypeReference<List<CaisseDTO>> responseCaisses = new ParameterizedTypeReference<List<CaisseDTO>>() {};
            ResponseEntity<List<CaisseDTO>> responseCaisse= restTemplate.exchange(
                caisseUrl,
                HttpMethod.GET,
                entity,
                responseCaisses
            );

            List<CaisseDTO> caisseDTOS = responseCaisse.getBody();
            if (caisseDTOS != null) {
                for (CaisseDTO caisseDTO : caisseDTOS) {
                    if (caisseDTO.getTypeCaisse().getCode().equalsIgnoreCase("CP")){
                        operationDTO.setMoyenPaiementId(caisseDTO.getId());
                    }
                }
            }

           operationDTO.setNatureOperation(natureOperationDTO);
            operationDTO.setTypeMoyenPaiement(typeMoyenPaiementDTO);







        } catch (Exception e) {
                        // En cas d'erreur au niveau de finance, mettre le champ operationFinance à
                        // false
                        // temoin = false;
                        adhesionDTO.setEcritureComptable(false);
                        e.printStackTrace();
                    }

                // adhesionsDTO.get(i).setOperationFinanceExist(temoin);


        //operationDTO.sett
        adhesionOperationDto.setOperation(operationDTO);

        AdhesionDTO  adhesion = adhesionResource.paiementFraisAdhesion(adhesionOperationDto);


        //paiement cotisation
        if (adhesion != null && adhesion.getEstPaye() == true && adhesion.getEcritureComptable() == true) {

            try{
                String natureOp2 = this.applicationProperties.getRestUrlFinance() + "api/nature-operations/codeNature/NP004/typeStructure/35";
                ParameterizedTypeReference<List<NatureOperationDTO>> responseTypeNarueOp = new ParameterizedTypeReference<List<NatureOperationDTO>>() {};
                ResponseEntity<NatureOperationDTO> responseNatureOp2 = restTemplate.exchange(
                    natureOp2,
                    HttpMethod.GET,
                    entity,
                    NatureOperationDTO.class
                );

                NatureOperationDTO natureOperationDTO2 = responseNatureOp2.getBody();

                operationDTO.setNatureOperation(natureOperationDTO2);
                operationDTO.setSousCompteSecond(natureOperationDTO2.getCompteSecondaire());
                operationDTO.setSousComptePrinc(natureOperationDTO2.getComptePrincipal());

                log.debug("natureOperationDTO ::::::::::::::::", natureOperationDTO2);
            }catch (Exception e){
                e.printStackTrace();
            }


            CotisationDTO cotisationDTO = new CotisationDTO();

            cotisationDTO.setStructureId(adhesion.getStructureId());
            cotisationDTO.setDateCotisation(LocalDate.now());
            cotisationDTO.setEcritureComptable(false);
            cotisationDTO.setAdhesion(adhesion);
            cotisationDTO.setDateDebut(LocalDate.now());
            TypeCotisationDTO typeCotisationDTO = new TypeCotisationDTO();
            typeCotisationDTO =typeCotisationService.findOneByCode("Annuelle").get();

            cotisationDTO.setTypeCotisation(typeCotisationDTO);
            cotisationDTO.setMontant(adhesionDTO.getTypeBeneficiaire().getMontantCotisation());
            cotisationDTO.setDateInsert(LocalDate.now());
            cotisationDTO.setTypeBeneficiaire(adhesionDTO.getTypeBeneficiaire());
            cotisationDTO.setTotalAPayer(parrainageDTO.getMontantCotisation());

            operationDTO.setLibelle("Paiement cotisation "+adhesionDTO.getDenomination());
            ZonedDateTime zonedDateTime =  dateCurrent2.atZone(ZoneId.of("Africa/Dakar")); // ou ZoneId.systemDefault()
            operationDTO.setDateOperation(zonedDateTime);

            cotisationDTO.setOperation(operationDTO);

           List<CotisationDTO> cotisationDTOS =  cotisationResource.createCotisation(adhesion.getId(), cotisationDTO);

           if (cotisationDTOS != null && cotisationDTOS.size() > 0) {
                AdhesionDTO adh = adhesionResource.getAdhesion(adhesion.getId()).getBody();
                retour.setAdhesionDTO(adh);
               Pageable pageable = PageRequest.of(0, 100);
                List<BeneficiaireDTO> benefs = beneficiaireResource.getBeneficiaireByAdhesion(adh.getStructureId(), adh.getId(), pageable).getBody();

               if (benefs != null) {
                   retour.setBeneficiaireDTO(benefs);
               }
           }

        }

        //envoi des données a bg

        String urlConnectionBG = "https://csu-gateway.pdg-dev.com/auth/api/auth/sign-in";
        String urlPostBG = "https://csu-gateway.pdg-dev.com/beneficiaire/api/beneficiaries/partner/sponsorship-validate/"+parrainageDTO.getId();
        String token = null;
        String type = null;

        //Connection BG

        Map<String, String> credentials = new HashMap<>();
        credentials.put("username", "synapsys");
        credentials.put("password", "JbsNb0mHFy");

        // Création des headers
        HttpHeaders headers2 = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        // Création de la requête
        HttpEntity<Map<String, String>> requestConnection = new HttpEntity<>(credentials, headers2);

        // Exécution de la requête POST
        RestTemplate restTemplate2 = new RestTemplate();
        ResponseEntity<Map> response = restTemplate2.exchange(
            urlConnectionBG,
            HttpMethod.POST,
            requestConnection,
            Map.class // ou crée une classe AuthResponseDTO pour le typage fort
        );

        // Récupération du token
        if (response.getStatusCode() == HttpStatus.OK) {
            Map<String, Object> responseBody = response.getBody();
            if (responseBody != null && responseBody.containsKey("token")) {
                token = (String) responseBody.get("token");
                type = (String) responseBody.get("type");
                System.out.println("token: " + token);
                System.out.println("type: " + type);
            }
        }


        System.out.println("retour ::::::::::::::::" + retour);
        System.out.println("parrainageDTO ::::::::::::::::" + token);

        /* if (token != null && type != null) {
            headers2.set("Authorization", "Bearer " + token);

        }

        HttpEntity<ObjetParrainageRetour> requestSend = new HttpEntity<>(retour, headers2);


        ResponseEntity<String> responseRetour = restTemplate2.exchange(
            urlPostBG,
            HttpMethod.POST,
            requestSend,
            String.class // ou crée une classe AuthResponseDTO pour le typage fort
        );*/



        ParrainageDTO result = parrainageService.validation(parrainageDTO);



        return ResponseEntity.created(new URI("/api/parrainages/validation" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME, result.getId().toString()))
            .body(result);
    }



}
