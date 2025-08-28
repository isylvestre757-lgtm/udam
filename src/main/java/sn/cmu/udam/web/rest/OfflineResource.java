package sn.cmu.udam.web.rest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.dao.DataAccessException;
import org.springframework.http.*;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;
import sn.cmu.udam.config.ApplicationProperties;
import sn.cmu.udam.domain.TypeCotisation;
import sn.cmu.udam.domain.enumeration.Sexe;
import sn.cmu.udam.security.jwt.TokenProvider;
import sn.cmu.udam.service.*;
import sn.cmu.udam.service.dto.*;
import sn.cmu.udam.service.dto.offline.*;

import javax.servlet.http.HttpServletRequest;
import java.net.URISyntaxException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
public class OfflineResource {

    private final Logger log = LoggerFactory.getLogger(AdhesionResource.class);

    private static final String ENTITY_NAME = "udamOffline";

    private static final String URL_FINANCE = "http://localhost:6061/";

    private static final String REST_URI_FINANCE = "http://localhost:6061/api/operations";

    private static final String REST_URI_NATUREOPERATION = "http://localhost:6061/api/nature-operations/codeNature/";

    private static final String REST_URI_ADMIN = "http://localhost:8081/api/structures/details";

    private static final String REST_URI_ADMIN2 = "http://localhost:8081/api/serviceoffert-prestations/services";

    private static final String REST_URI_ADMIN3 = "http://localhost:8081/api/serviceoffert-medicaments/services";

    private static final String REST_URI_BASE_ADMIN = "http://localhost:8081";

    @Autowired
    private HttpServletRequest request;

    @Autowired
    private ApplicationProperties applicationProperties;

    @Autowired
    private TokenProvider tokenProvider;

    public static final String AUTHORIZATION_HEADER = "Authorization";


    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final AdhesionService adhesionService;
    private final BeneficiaireService beneficiaireService;
    private final TypeBeneficiaireService typeBeneficiaireService;
    private final TitulaireService titulaireService;
    private final RelationService relationService;
    private final TypePieceService typePieceService;
    private final TypeCotisationService typeCotisationService;



    private String formatFrench = "yyyy/MM/dd";
    private String formatEng = "yyyy-MM-dd";


    ZoneId zoneId = ZoneId.of("America/New_York");

    public OfflineResource(AdhesionService adhesionService, BeneficiaireService beneficiaireService, TypeBeneficiaireService typeBeneficiaireService, TitulaireService titulaireService, RelationService relationService, TypePieceService typePieceService, TypeCotisationService typeCotisationService) {
        this.adhesionService = adhesionService;
        this.beneficiaireService = beneficiaireService;
        this.typeBeneficiaireService = typeBeneficiaireService;
        this.titulaireService = titulaireService;
        this.relationService = relationService;
        this.typePieceService = typePieceService;
        this.typeCotisationService = typeCotisationService;
    }



   /* @PostMapping("/synchronise/data/offline")
    @Transactional
    public ResponseEntity<SaveDataOfflineResponse> saveDataOffline(@RequestBody OfflineObject offlineObject) throws URISyntaxException {
        log.debug("list OfflineObject  ",offlineObject);
        HttpHeaders headers = createHeaders(request.getHeader(AUTHORIZATION_HEADER));
        List<AdhesionImportDTO> adhesionImportDTOList = new ArrayList<>();
        List<AdhesionImportDTO> listAdhesionSvaved = new ArrayList<>();

        try {
            log.debug("list offlineObject.getAdhesionBeneficiaireList()  ",offlineObject.getAdhesionBeneficiaireList());
            if (!CollectionUtils.isEmpty(offlineObject.getAdhesionBeneficiaireList())) {
                log.debug("list adh benef not empty");
                for (AdhesionBeneficiaire adhesionBenef : offlineObject.getAdhesionBeneficiaireList()) {
                    AdhesionImportDTO adhesionImportDTO = new AdhesionImportDTO();
                    AdhesionOffline adho = adhesionBenef.getAdhesion();

                    if (adho != null) {
                        AdhesionDTO adhesionDTO1 = createAdhesionDTOFromAdhesionOffline(adho);
                        adhesionImportDTO.setAdhesion(adhesionDTO1);
                        log.debug("adho not empty");


                        List<BeneficiaireOffline> benefo = adhesionBenef.getBeneficiaire();
                        if (!CollectionUtils.isEmpty(benefo)) {
                            log.debug("list  benef not empty");

                            if (adhesionDTO1.getAdhesionType().equals("GROUPE")){
                                List<BeneficiaireDTO> beneficiaireDTOS = new ArrayList<>();

                                for (BeneficiaireOffline ben : benefo){
                                    if (ben.getAdherent() == 1){
                                        beneficiaireDTOS.add(createBeneficiaireDTOFromBeneficiaireOffline(ben));
                                        for (BeneficiaireOffline benf : benefo){
                                            if (benf.getAdherent() == 0 && Long.parseLong(benf.getTitulaire_id()) == ben.getId()){
                                                beneficiaireDTOS.add(createBeneficiaireDTOFromBeneficiaireOffline(benf));
                                            }
                                        }
                                    }
                                }

                                adhesionImportDTO.setBeneficiaireDTOS(beneficiaireDTOS);
                                adhesionImportDTO.setTypeBeneficiaire(fetchTypeBeneficiaire(adho.getType_beneficiaire_id()));
                                log.debug("Processing adhesion import: {}", adhesionImportDTO);
                                adhesionImportDTOList.add(adhesionImportDTO);

                            }else{
                                List<BeneficiaireDTO> beneficiaireDTOS = benefo.stream()
                                    .map(this::createBeneficiaireDTOFromBeneficiaireOffline)
                                    .sorted(Comparator.comparing(BeneficiaireDTO::isAdherent).reversed())
                                    .collect(Collectors.toList());
                                adhesionImportDTO.setBeneficiaireDTOS(beneficiaireDTOS);
                                adhesionImportDTO.setTypeBeneficiaire(fetchTypeBeneficiaire(adho.getType_beneficiaire_id()));
                                log.debug("Processing adhesion import: {}", adhesionImportDTO);
                                adhesionImportDTOList.add(adhesionImportDTO);
                            }
                             // Add to the list
                        } else {
                            log.debug("list  benef  empty");

                            log.info("No beneficiaries found for adhesion. Saving adhesion only: {}", adhesionDTO1);
                            adhesionDTO1.setTypeBeneficiaire(fetchTypeBeneficiaireObject(adho.getType_beneficiaire_id()));
                            if (adhesionDTO1.getAdhesionType().equals("GROUPE")){
                                adhesionService.save(adhesionDTO1);
                            }
                        }
                    }
                }
            }

            // Send all collected data
            if (!adhesionImportDTOList.isEmpty()) {
                listAdhesionSvaved = sendToGestudam(adhesionImportDTOList, headers);
            } else {
                log.warn("No adhesion data to send to Gestudam.");
            }

        } catch (DataAccessException dae) {
            log.error("Data access error while posting adhesion with beneficiaries: {}", dae.getMessage(), dae);
        } catch (Exception e) {
            log.error("Unexpected error while posting adhesion with beneficiaries: {}", e.getMessage(), e);
        }

        List<BeneficiaireDTO> beneficiaireSavedList = processBeneficiairesWithoutAdhesion(offlineObject.getBeneficiaireOfflineList(), headers);

        SaveDataOfflineResponse response = new SaveDataOfflineResponse(listAdhesionSvaved, beneficiaireSavedList);

        return ResponseEntity.ok().body(response);
    }
*/

@PostMapping("/synchronise/data/offline")
@Transactional
public ResponseEntity<SaveDataOfflineResponse> saveDataOffline(@RequestBody OfflineObject offlineObject) throws URISyntaxException {
    HttpHeaders headers = createHeaders(request.getHeader(AUTHORIZATION_HEADER));
    List<AdhesionImportDTO> adhesionImportDTOList = new ArrayList<>();
    List<AdhesionImportDTO> listAdhesionSvaved = new ArrayList<>();

    try {
        if (!CollectionUtils.isEmpty(offlineObject.getAdhesionBeneficiaireList())) {
            log.debug("list adh benef not empty");
            for (AdhesionBeneficiaire adhesionBenef : offlineObject.getAdhesionBeneficiaireList()) {
                AdhesionImportDTO adhesionImportDTO = new AdhesionImportDTO();
                AdhesionOffline adho = adhesionBenef.getAdhesion();

                if (adho != null) {
                    AdhesionDTO adhesionDTO1 = createAdhesionDTOFromAdhesionOffline(adho);
                    adhesionImportDTO.setAdhesion(adhesionDTO1);
                    log.debug("adho not empty");


                    List<BeneficiaireOffline> benefo = adhesionBenef.getBeneficiaire();
                    if (!CollectionUtils.isEmpty(benefo)) {
                        log.debug("list  benef not empty");

                        if (adhesionDTO1.getAdhesionType().equals("GROUPE")){
                            List<BeneficiaireDTO> beneficiaireDTOS = new ArrayList<>();

                            for (BeneficiaireOffline ben : benefo){
                                if (ben.getAdherent() == 1){
                                    beneficiaireDTOS.add(createBeneficiaireDTOFromBeneficiaireOffline(ben));
                                    for (BeneficiaireOffline benf : benefo){
                                        if (benf.getAdherent() == 0 && Long.parseLong(benf.getTitulaire_id()) == ben.getId()){
                                            beneficiaireDTOS.add(createBeneficiaireDTOFromBeneficiaireOffline(benf));
                                        }
                                    }
                                }
                            }

                            adhesionImportDTO.setBeneficiaireDTOS(beneficiaireDTOS);
                            adhesionImportDTO.setTypeBeneficiaire(fetchTypeBeneficiaire(adho.getType_beneficiaire_id()));
                            log.debug("Processing adhesion import: {}", adhesionImportDTO);
                            adhesionImportDTOList.add(adhesionImportDTO);

                        }else{
                            List<BeneficiaireDTO> beneficiaireDTOS = benefo.stream()
                                .map(this::createBeneficiaireDTOFromBeneficiaireOffline)
                                .sorted(Comparator.comparing(BeneficiaireDTO::isAdherent).reversed())
                                .collect(Collectors.toList());
                            adhesionImportDTO.setBeneficiaireDTOS(beneficiaireDTOS);
                            adhesionImportDTO.setTypeBeneficiaire(fetchTypeBeneficiaire(adho.getType_beneficiaire_id()));
                            log.debug("Processing adhesion import: {}", adhesionImportDTO);
                            adhesionImportDTOList.add(adhesionImportDTO);
                        }
                         // Add to the list
                    } else {
                        log.debug("list  benef  empty");

                        log.info("No beneficiaries found for adhesion. Saving adhesion only: {}", adhesionDTO1);
                        adhesionDTO1.setTypeBeneficiaire(fetchTypeBeneficiaireObject(adho.getType_beneficiaire_id()));
                        if (adhesionDTO1.getAdhesionType().equals("GROUPE")){
                            adhesionService.save(adhesionDTO1);
                        }
                    }
                }
            }
        }

        // Send all collected data
        if (!adhesionImportDTOList.isEmpty()) {
            listAdhesionSvaved = sendToGestudam(adhesionImportDTOList, headers);
        } else {
            log.warn("No adhesion data to send to Gestudam.");
        }

    } catch (DataAccessException dae) {
        log.error("Data access error while posting adhesion with beneficiaries: {}", dae.getMessage(), dae);
    } catch (Exception e) {
        log.error("Unexpected error while posting adhesion with beneficiaries: {}", e.getMessage(), e);
    }

    List<BeneficiaireDTO> beneficiaireSavedList = processBeneficiairesWithoutAdhesion(offlineObject.getBeneficiaireOfflineList(), headers);

    SaveDataOfflineResponse response = new SaveDataOfflineResponse(listAdhesionSvaved, beneficiaireSavedList);

    return ResponseEntity.ok().body(response);
}


    @PostMapping("/synchronise/data/offline/operation")
    @Transactional
    public ResponseEntity<OperationCotisationSaved> saveDataOperationOffline(@RequestBody OperationCotisation operationCotisation) throws URISyntaxException {
        HttpHeaders headers = createHeaders(request.getHeader(AUTHORIZATION_HEADER));
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        RestTemplate restTemplate = new RestTemplate();

        OperationCotisationSaved operationCotisationSaved = new OperationCotisationSaved();

        List<OperationDTO> operationDTOList = new ArrayList<>();
        List<AdhesionDTO> adhesionDTOList = new ArrayList<>();
        List<OperationCotisation> listTosave = new ArrayList<>();

        List<OperationCotisation> listSaved = new ArrayList<>();

        if (operationCotisation == null || operationCotisation.getOperationOfflineList() == null) {
            log.error("Invalid operationCotisation data received");
            return ResponseEntity.badRequest().body(null);
        }

        for (OperationOffline operation : operationCotisation.getOperationOfflineList()) {
            try {
                if ("ADHESION".equals(operation.getType_operation())) {
                    processAdhesionOperation(operation, operationDTOList, adhesionDTOList, headers, bearerToken, restTemplate);
                } else if ("COTISATION".equals(operation.getType_operation())) {
                    processCotisationOperation(operation, operationCotisation, listTosave , headers, bearerToken, restTemplate);
                } else {
                    log.debug("Invalid operation type: {}", operation.getType_operation());
                }
            } catch (Exception e) {
                log.error("Error processing operation: {}", operation, e);
            }
        }

        // Optionally save any accumulated Cotisation data
        List<CotisationDTO> cotisationSaved = saveCotisationOperations(listTosave, headers, bearerToken, restTemplate);

        operationCotisationSaved.setCotisationDTOList(cotisationSaved);
        operationCotisationSaved.setOperationDTOList(operationDTOList);

        log.info("Synchronized operations: {}", operationDTOList);
        return ResponseEntity.ok().body(operationCotisationSaved);
    }

    private void processAdhesionOperation(OperationOffline operation, List<OperationDTO> operationDTOList,
                                          List<AdhesionDTO> adhesionDTOList, HttpHeaders headers,
                                          String bearerToken, RestTemplate restTemplate) {
        Optional<AdhesionDTO> optionalAdhesionDTO = adhesionService.findOne(operation.getAdhesion_id());
        if (!optionalAdhesionDTO.isPresent()) {
            log.error("No AdhesionDTO found for id: {}", operation.getAdhesion_id());
            return;
        }

        AdhesionDTO adhesionDTO = optionalAdhesionDTO.get();
        try {
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.add(AUTHORIZATION_HEADER, bearerToken);
            HttpEntity<OperationOffline> entityOperationDTO = new HttpEntity<>(operation, headers);

            OperationDTO usrdto = restTemplate.postForObject(
                applicationProperties.getRestUrlFinance() + "/api/operations/offline",
                entityOperationDTO,
                OperationDTO.class
            );

            log.info("Received operation response: {}", usrdto);

            if (usrdto != null && usrdto.getId() != null) {
                adhesionDTO.setEcritureComptable(true);
                operationDTOList.add(usrdto);
            }
        } catch (Exception e) {
            log.error("Error sending adhesion operation to remote service: {}", e.getMessage(), e);
            adhesionDTO.setEcritureComptable(false);
        }

        if (!adhesionDTO.getEstPaye()) {
            adhesionDTO.setEstPaye(true);
        }
        adhesionDTOList.add(adhesionService.save(adhesionDTO));
    }

    private void processCotisationOperation(OperationOffline operation, OperationCotisation operationCotisation,
                                            List<OperationCotisation> listTosave , HttpHeaders headers,
                                            String bearerToken, RestTemplate restTemplate) {
        if (operationCotisation.getCotisationOfflines() == null || operationCotisation.getCotisationOfflines().isEmpty()) {
            log.warn("No CotisationOffline data found for operation: {}", operation.getId());
            return;
        }

        OperationCotisation object = new OperationCotisation();
        List<OperationOffline> operationsList = new ArrayList<>();
        List<CotisationOffline> cotisationList = new ArrayList<>();

        operationsList.add(operation);
        for (CotisationOffline cotisationOffline : operationCotisation.getCotisationOfflines()) {
            if (cotisationOffline != null && cotisationOffline.getOperation_id() != null
                && operation.getId().equals(cotisationOffline.getOperation_id())) {
                cotisationList.add(cotisationOffline);
            }
        }

        object.setOperationOfflineList(operationsList);
        object.setCotisationOfflines(cotisationList);
        listTosave.add(object);
    }


    private List<CotisationDTO> saveCotisationOperations(List<OperationCotisation> listTosave, HttpHeaders headers,
                                          String bearerToken, RestTemplate restTemplate) {

        List<CotisationDTO> cotisationDTOList = new ArrayList<>();
        if (listTosave.isEmpty()) {
            log.info("No Cotisation operations to save");
            return null;
        }

        for (OperationCotisation operationCotisation : listTosave) {
            CotisationDTO cotisationDTO = new CotisationDTO();
            OperationOffline op = operationCotisation.getOperationOfflineList().get(0);
            CotisationOffline co = operationCotisation.getCotisationOfflines().get(0);

            // Set headers for the request
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.add(AUTHORIZATION_HEADER, bearerToken);

            // Create the entity for the OperationOffline object to be sent in the request
            HttpEntity<OperationOffline> entityOperationDTO = new HttpEntity<>(op, headers);

            // Make the POST request to create an operation
            OperationDTO usrdto = restTemplate.postForObject(
                applicationProperties.getRestUrlFinance() + "/api/operations/createObject/offline",
                entityOperationDTO,
                OperationDTO.class
            );

            log.info("Received operation response: {}", usrdto);
            if (usrdto == null) {
                log.error("Error: OperationDTO response is null. Skipping this operation.");
                continue;
            }

            // Set CotisationDTO fields based on the OperationDTO response
            cotisationDTO.setMontant(usrdto.getMontant());
            cotisationDTO.setDateCotisation(parseToLocalDate(op.getDate_cotisation(), formatEng));
            cotisationDTO.setDateDebut(cotisationDTO.getDateCotisation());
            cotisationDTO.setStructureId(usrdto.getStructureId());

            // Get TypeBeneficiaireDTO and TypeCotisationDTO from the service
            TypeBeneficiaireDTO typeBeneficiaireDTO = typeBeneficiaireService.findOne(co.getType_beneficiaire_id()).get();
            cotisationDTO.setTypeBeneficiaire(typeBeneficiaireDTO);

            TypeCotisationDTO typeCotisationDTO = typeCotisationService.findOne(co.getType_cotisation_id()).get();
            cotisationDTO.setTypeCotisation(typeCotisationDTO);

            cotisationDTO.setUserInsertId(usrdto.getUserInsert());
            cotisationDTO.setOperation(usrdto);
            cotisationDTO.setId(null); // Ensure ID is null for a new entry

            // Create the HttpEntity for CotisationDTO
            HttpEntity<CotisationDTO> entityCotisation = new HttpEntity<>(cotisationDTO, headers);

            // Make the POST request to save the CotisationDTO
            cotisationDTOList = restTemplate.exchange(
                applicationProperties.getRestUrlGestudam() + "/api/cotisations/" + usrdto.getSourceOperationId(),
                HttpMethod.POST,
                entityCotisation,
                new ParameterizedTypeReference<List<CotisationDTO>>() {}
            ).getBody();

            AdhesionDTO adhesionDTO = adhesionService.findOne(usrdto.getSourceOperationId()).get();

            // Log and process the received CotisationDTO list
            if (cotisationDTOList != null && !cotisationDTOList.isEmpty()) {
                log.info("CotisationDTO list successfully received and processed.");
                if (adhesionDTO != null && adhesionDTO.getId() != null){
                    adhesionDTO.setDateFinc(cotisationDTOList.get(0).getDateFin());
                    adhesionDTO.setDateDebutc(cotisationDTOList.get(0).getDateDebut());

                    adhesionDTO = adhesionService.save(adhesionDTO);
                }

                return cotisationDTOList;
            } else {
                log.error("Error: No CotisationDTO list received for operation: {}", usrdto.getSourceOperationId());
                return  null ;
            }
        }

        // Add logic to persist the cotisation data to the database
        log.info("Saving {} cotisation operations", listTosave.size());
        // Uncomment and use this if you want to persist the CotisationDTO list to the database
        // cotisationService.saveAll(cotisationDTOList);

        return cotisationDTOList;
    }



    private HttpHeaders createHeaders(String bearerToken) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(AUTHORIZATION_HEADER, bearerToken);
        return headers;
    }

    private AdhesionDTO createAdhesionDTOFromAdhesionOffline(AdhesionOffline adho) {
        AdhesionDTO adhesionDTO = new AdhesionDTO();

        if (adho.getAdhesion_type().equals("FAMILLE")) {
            adhesionDTO.setAdhesionType(adho.getAdhesion_type());
            adhesionDTO.setAdresse(adho.getAdresse());
            adhesionDTO.setAdhesionType(adho.getAdhesion_type());
            adhesionDTO.setAdresse(adho.getAdresse());
            adhesionDTO.setCodeRegion(adho.getCode_region());
            adhesionDTO.setNbrMembre((int)adho.getNbr_membre());
            adhesionDTO.setNbrMembreInsert( adho.getNbr_membre_insert().intValue());
            adhesionDTO.setNbrAdherent( adho.getAdhesion_type().trim().equals("FAMILLE") ? 0 : adho.getNbr_adherent().intValue());
            adhesionDTO.setPrenom(adho.getPrenom());
            adhesionDTO.setNom(adho.getNom());
            adhesionDTO.setAdresse(adho.getAdresse());
            adhesionDTO.setSexe(adho.getSexe().trim().equals(Sexe.FEMININ) ? Sexe.FEMININ : Sexe.MASCULIN);
            adhesionDTO.setEmail(adho.getEmail());
            adhesionDTO.setTelephone(adho.getTelephone());
            adhesionDTO.setLieuNaissance(adho.getLieu_naissance());
            adhesionDTO.setTypePiece(adho.getType_piece());
            adhesionDTO.setNumeroPiece(adho.getNumero_piece());
            adhesionDTO.setNumeroRNU(adho.getNumero_rnu());
            adhesionDTO.setDenomination(adho.getDenomination());
            adhesionDTO.setCodeRegion(adho.getCode_region());
            adhesionDTO.setCodeRegion(adho.getCode_region());
            adhesionDTO.setEstPaye(adho.getEst_paye() != 0);

            adhesionDTO.setEcritureComptable(false);

            adhesionDTO.setStructureId(adho.getStructure_id());
            adhesionDTO.setIdOffLine(adho.getId_off_line());
            // adhesionDTO.setUserInsertId(Long.parseLong(adho.getUser_insert_id()));
            //adhesionDTO.setUserInsertId(Long.parseLong(adho.getUser_update_id()));
            adhesionDTO.setReference("OFFLINE");
            adhesionDTO.setIdOffLine(adho.getId());

// Safely parse dateAdhesion
            if (adho.getDate_adhesion() != null) {
                adhesionDTO.setDateAdhesion(parseAndFormatDate(adho.getDate_adhesion(), formatEng));
            } else {
                adhesionDTO.setDateAdhesion(null); // Optional: Set a default or leave it as null
            }

// Safely parse dateDebutc
           /* if (adho.getDate_debutc() != null) {
                adhesionDTO.setDateDebutc(parseToLocalDate(adho.getDate_debutc(), formatEng));
            } else {
                adhesionDTO.setDateDebutc(null);
            }

// Safely parse dateFinc
            if (adho.getDate_finc() != null) {
                adhesionDTO.setDateFinc(parseToLocalDate(adho.getDate_finc(), formatEng));
            } else {
                adhesionDTO.setDateFinc(null);
            }
*/
// Safely parse dateInsert
            if (adho.getDate_insert() != null) {
                adhesionDTO.setDateInsert(parseToInstant(adho.getDate_insert(), formatEng, ZoneId.systemDefault()));
            } else {
                adhesionDTO.setDateInsert(null);
            }

// Safely parse dateNaissance
            if (adho.getDate_naissance() != null) {
                adhesionDTO.setDateNaissance(parseToLocalDate(adho.getDate_naissance(), formatEng));
            } else {
                adhesionDTO.setDateNaissance(null);
            }

        }else{
            adhesionDTO.setAdhesionType(adho.getAdhesion_type());


            adhesionDTO.setCodeRegion(adho.getCode_region());
            adhesionDTO.setNbrMembre((int)adho.getNbr_membre());
            adhesionDTO.setNbrMembreInsert( adho.getNbr_membre_insert().intValue());
            adhesionDTO.setNbrAdherent( adho.getAdhesion_type().trim().equals("FAMILLE") ? 0 : adho.getNbr_adherent().intValue());


            adhesionDTO.setNumeroPiece(adho.getNumero_piece());
            adhesionDTO.setNumeroRNU(adho.getNumero_rnu());
            adhesionDTO.setDenomination(adho.getDenomination());
            adhesionDTO.setCodeRegion(adho.getCode_region());

            adhesionDTO.setEstPaye(adho.getEst_paye() != 0);

            adhesionDTO.setEcritureComptable(false);

            adhesionDTO.setStructureId(adho.getStructure_id());

            adhesionDTO.setReference("OFFLINE");

            adhesionDTO.setIdOffLine(adho.getId());


// Safely parse dateAdhesion
            if (adho.getDate_adhesion() != null) {
                adhesionDTO.setDateAdhesion(parseAndFormatDate(adho.getDate_adhesion(), formatEng));
            } else {
                adhesionDTO.setDateAdhesion(null); // Optional: Set a default or leave it as null
            }

// Safely parse dateDebutc
            if (adho.getDate_debutc() != null) {
                adhesionDTO.setDateDebutc(parseToLocalDate(adho.getDate_debutc(), formatEng));
            } else {
                adhesionDTO.setDateDebutc(null);
            }

// Safely parse dateFinc
            if (adho.getDate_finc() != null) {
                adhesionDTO.setDateFinc(parseToLocalDate(adho.getDate_finc(), formatEng));
            } else {
                adhesionDTO.setDateFinc(null);
            }

// Safely parse dateInsert
            if (adho.getDate_insert() != null) {
                adhesionDTO.setDateInsert(parseToInstant(adho.getDate_insert(), formatEng, ZoneId.systemDefault()));
            } else {
                adhesionDTO.setDateInsert(null);
            }

// Safely parse dateNaissance
            if (adho.getDate_naissance() != null) {
                adhesionDTO.setDateNaissance(parseToLocalDate(adho.getDate_naissance(), formatEng));
            } else {
                adhesionDTO.setDateNaissance(null);
            }


        }


        return adhesionDTO;
    }


    private OperationDTO createOperation(OperationOffline operationOffline){
        OperationDTO operationDTO = new OperationDTO();
        operationDTO.setMontant(Double.parseDouble(operationOffline.getMontant()));
    operationDTO.setObservation(operationOffline.getObservation());
    operationDTO.setNumeroPiece(operationOffline.getNumero_piece());
        return  operationDTO;
    }
    private BeneficiaireDTO createBeneficiaireDTOFromBeneficiaireOffline(BeneficiaireOffline ben) {
        BeneficiaireDTO beneficiaire = new BeneficiaireDTO();
        beneficiaire.setId(beneficiaire.getId());
        beneficiaire.setAdherent(ben.getAdherent() != 0);
        beneficiaire.setNom(ben.getNom());

        beneficiaire.setNom(ben.getNom());
        beneficiaire.setPrenom(ben.getPrenom());
        beneficiaire.setAdresse(ben.getAdresse());
        beneficiaire.setEnceinte(false);
        beneficiaire.setAligner(ben.getAligner() != 0);
        beneficiaire.setLieuNaissance(ben.getLieu_naissance());
        beneficiaire.setTelephone(ben.getTelephone());
        beneficiaire.setEmail(ben.getEmail());
        beneficiaire.setSexe(ben.getSexe().trim().equals("FEMININ") ? Sexe.FEMININ : Sexe.MASCULIN);
        beneficiaire.setEtat(ben.getEtat());
        beneficiaire.setStatut(ben.getStatut());
        beneficiaire.setNumeroPiece(ben.getNumero_piece());
        beneficiaire.setActivitePrincipal(ben.getActivite_principal());
        beneficiaire.setStructureId(Long.parseLong(ben.getStructure_id()));
        beneficiaire.setTypePiece(ben.getType_piece());
        beneficiaire.setCommune(ben.getCommune());

        beneficiaire.setTitulaire_adherent(beneficiaire.getTitulaire_adherent());
        beneficiaire.setIdOffLine(ben.getId_off_line());



        try {
            if (beneficiaire.getRelation() != null) {
                Long relationId = Long.parseLong(ben.getRelation().trim());
                RelationDTO relationDTO = relationService.findOne(relationId).get();
                if (relationDTO != null) {
                    beneficiaire.setRelation(relationDTO);
                } else {
                    log.warn("Relation with ID {} not found", relationId);
                    // Optional: handle cases where the relation is not found
                    beneficiaire.setRelation(null);

                }
            }



        } catch (NumberFormatException e) {
            log.error("Invalid relation ID: {}", ben.getRelation(), e);
            // Optional: handle the invalid ID format, possibly by setting a default relation or throwing an error
        }
        beneficiaire.setReference("OFFLINE");
        beneficiaire.setIdOffLine(ben.getId());

// Parse dateDebutc safely
        if (ben.getDate_debutc() != null) {
            beneficiaire.setDateDebutc(parseToLocalDate(ben.getDate_debutc(), formatEng));
        } else {
            beneficiaire.setDateDebutc(null); // Optional: Set a default value if required
        }

// Parse dateFinc safely
        if (ben.getDate_finc() != null) {
            beneficiaire.setDateFinc(parseToLocalDate(ben.getDate_finc(), formatEng));
        } else {
            beneficiaire.setDateFinc(null);
        }

// Parse dateInsert safely
        if (ben.getDate_insert() != null) {
            beneficiaire.setDateInsert(parseToInstant(ben.getDate_insert(), formatEng, ZoneId.systemDefault()));
        } else {
            beneficiaire.setDateInsert(null);
        }

// Parse dateNaissance safely
        if (ben.getDate_naissance() != null) {
            beneficiaire.setDateNaissance(parseToLocalDate(ben.getDate_naissance(), formatEng));
        } else {
            beneficiaire.setDateNaissance(null);
        }

        return beneficiaire;
    }

    private String fetchTypeBeneficiaire(Long typeId) {
        return typeBeneficiaireService.findOne(typeId)
            .map(TypeBeneficiaireDTO::getLibelle)
            .orElse("Unknown Type");
    }

    private TypeBeneficiaireDTO fetchTypeBeneficiaireObject(Long typeId) {
        return typeBeneficiaireService.findOne(typeId).get()
            ;
    }

    private List<AdhesionImportDTO> sendToGestudam(List<AdhesionImportDTO> adhesionImportDTOList, HttpHeaders headers) {
        RestTemplate restTemplate = new RestTemplate();
        List<AdhesionImportDTO> responseList = null;

        try {
            // Create an HttpEntity with the list of DTOs and headers
            HttpEntity<List<AdhesionImportDTO>> entity = new HttpEntity<>(adhesionImportDTOList, headers);

            // Send POST request to the Gestudam API and capture the response
            ResponseEntity<List<AdhesionImportDTO>> response = restTemplate.exchange(
                this.applicationProperties.getRestUrlGestudam() + "/api/adhesion-beneficiaires/importationAllInOne/offline",
                HttpMethod.POST,
                entity,
                new ParameterizedTypeReference<List<AdhesionImportDTO>>() {}
            );

            // If the response is successful, return the list of DTOs
            if (response.getStatusCode().is2xxSuccessful()) {
                responseList = response.getBody();
                log.info("Data successfully sent to Gestudam and response received.");
            } else {
                log.error("Failed to send data to Gestudam. Status code: {}", response.getStatusCode());
            }

        } catch (Exception e) {
            log.error("Error posting to adhesion beneficiaires Gestudam: {}", e.getMessage(), e);
        }

        return responseList;
    }

    @Transactional
    protected List<BeneficiaireDTO> processBeneficiairesWithoutAdhesion(List<BeneficiaireOffline> beneficiaries, HttpHeaders headers) {
        List<BeneficiaireDTO> beneficiiaareSavedList = new ArrayList<>();

        if (!CollectionUtils.isEmpty(beneficiaries)) {
            beneficiaries.forEach(ben -> {
                BeneficiaireDTO beneficiaireDTO = createBeneficiaireDTOFromBeneficiaireOffline(ben);

                // Fetch adhesion once to avoid duplicate calls
                Optional<AdhesionDTO> adhesionOpt = adhesionService.findOne(Long.parseLong(ben.getAdhesion_id()));
                adhesionOpt.ifPresent(adhesion -> {
                    BeneficiaireDTO beneficiaireDTO1 = null;

                    if ("FAMILLE".equals(adhesion.getAdhesionType())) {
                        beneficiaireDTO1 = processFamilyBeneficiary(ben, beneficiaireDTO, adhesion, headers, beneficiiaareSavedList);
                    } else {
                        beneficiaireDTO1 = processOtherBeneficiary(ben, beneficiaireDTO, adhesion, beneficiiaareSavedList);
                    }

                    // Safely add to the list if beneficiaireDTO1 is valid
                    if (beneficiaireDTO1 != null && beneficiaireDTO1.getId() != null) {
                        beneficiiaareSavedList.add(beneficiaireDTO1);
                    }
                });

            });
        }

        return beneficiiaareSavedList;
    }

    private BeneficiaireDTO processFamilyBeneficiary(BeneficiaireOffline ben, BeneficiaireDTO beneficiaireDTO, AdhesionDTO adhesion, HttpHeaders headers, List<BeneficiaireDTO> beneficiiaareSavedList) {

        BeneficiaireDTO benefSaved = new BeneficiaireDTO();
        titulaireService.findByName(adhesion.getNom(), adhesion.getPrenom(), adhesion.getTelephone())
            .ifPresentOrElse(
                beneficiaireDTO::setTitulaire,
                () -> {
                    // Create a new Titulaire
                    TitulaireDTO newTitulaire = new TitulaireDTO();
                    newTitulaire.setNom(adhesion.getNom());
                    newTitulaire.setPrenom(adhesion.getPrenom());
                    newTitulaire.setTelephone(adhesion.getTelephone());

                    // Save the new Titulaire (assuming a save method exists)
                    TitulaireDTO savedTitulaire = titulaireService.save(newTitulaire);

                    // Set the newly created Titulaire
                    beneficiaireDTO.setAdherent(true);
                    beneficiaireDTO.setTitulaire(savedTitulaire);
                }
            );


        typeBeneficiaireService.findOne(Long.parseLong(ben.getType_beneficiaire_id()))
            .ifPresent(beneficiaireDTO::setTypeBeneficiaire);
        beneficiaireDTO.setAdhesion(adhesion);

        try {

             benefSaved = sendToGestudam(beneficiaireDTO, headers);
            beneficiiaareSavedList.add(benefSaved);
        } catch (Exception e) {
            log.error("Error sending beneficiary to Gestudam for {}: {}", ben, e.getMessage());
        }
        return benefSaved;
    }

    private BeneficiaireDTO processOtherBeneficiary(BeneficiaireOffline ben, BeneficiaireDTO beneficiaireDTO, AdhesionDTO adhesion, List<BeneficiaireDTO> beneficiiaareSavedList) {
        BeneficiaireDTO benefSaved = new BeneficiaireDTO();
        beneficiaireDTO.setAdhesion(adhesion);

        List<BeneficiaireDTO> beneficiaireDTOList = beneficiaireService.getAdherentByIdAdhesionId(adhesion.getStructureId(), adhesion.getId());
        if (beneficiaireDTOList != null && !beneficiaireDTOList.isEmpty()) {
            beneficiaireDTO.setTitulaire(beneficiaireDTOList.get(0).getTitulaire());
        } else {
            List<BeneficiaireDTO> beneficiaires = beneficiaireService.listNbreAdherent(adhesion.getStructureId());
            List<BeneficiaireDTO> beneficiairesP = beneficiaireService.listPopulation(adhesion.getStructureId());

            String codeAdherent = adhesion.getCodeRegion() + "/" + (beneficiaires.size() + 1) + "/"
                + (beneficiairesP.size() + 1) + "/" + (1);
            beneficiaireDTO.setCode(codeAdherent);

            typeBeneficiaireService.findOne(Long.parseLong(ben.getType_beneficiaire_id()))
                .ifPresent(beneficiaireDTO::setTypeBeneficiaire);



            if (beneficiaireDTO.getTitulaire_adherent() == null) {
                try {
                     benefSaved = beneficiaireService.save(beneficiaireDTO);
                    beneficiiaareSavedList.add(benefSaved);
                } catch (Exception e) {
                    log.error("Error saving beneficiary for {}: {}", ben, e.getMessage());
                }
            }else {
                try {
                    BeneficiaireDTO b = beneficiaireService.findOne(beneficiaireDTO.getTitulaire_adherent()).get();

                    if (b != null && b.getTitulaire() != null) {
                        beneficiaireDTO.setTitulaire(b.getTitulaire());
                    }else {
                        beneficiaireDTO.setTitulaire(null);
                    }
                     benefSaved = beneficiaireService.save(beneficiaireDTO);
                    beneficiiaareSavedList.add(benefSaved);
                } catch (Exception e) {
                    log.error("Error saving beneficiary for {}: {}", ben, e.getMessage());
                }
            }

        }

        return benefSaved;
    }

    private BeneficiaireDTO sendToGestudam(BeneficiaireDTO beneficiaireDTO, HttpHeaders headers) {
        RestTemplate restTemplate = new RestTemplate();
        int retryCount = 0;
        int maxRetries = 3;
        long backoffTime = 1000; // Initial backoff time in milliseconds

        while (retryCount < maxRetries) {
            try {
                HttpEntity<BeneficiaireDTO> entity = new HttpEntity<>(beneficiaireDTO, headers);
                ResponseEntity<BeneficiaireDTO> response = restTemplate.exchange(
                    this.applicationProperties.getRestUrlGestudam() + "/api/beneficiaires",
                    HttpMethod.POST,
                    entity,
                    BeneficiaireDTO.class);

                // Check if the response was successful
                if (response.getStatusCode().is2xxSuccessful()) {
                    log.info("Successfully posted Beneficiaire to Gestudam.");
                    return response.getBody(); // Return the response body (BeneficiaireDTO)
                } else {
                    log.error("Failed to post Beneficiaire. HTTP Status: {}", response.getStatusCode());
                    break; // Exit loop on failure (non-2xx status)
                }

            } catch (HttpClientErrorException.Conflict e) {
                retryCount++;
                log.warn("Conflict when posting Beneficiaire. Attempt {} of {}", retryCount, maxRetries);
                if (retryCount == maxRetries) {
                    log.error("Max retries reached. Unable to post Beneficiaire: {}", e.getMessage());
                    return null; // Return null if the maximum retries are reached
                }

                // Exponential backoff (double the delay after each retry)
                try {
                    Thread.sleep(backoffTime);
                    backoffTime *= 2; // Double the backoff time for the next retry
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt(); // Restore interrupted status
                }

            } catch (Exception e) {
                log.error("Error posting Beneficiaire to Gestudam: {}", e.getMessage(), e);
                return null; // Return null if an error occurs
            }
        }

        return null; // Return null if all retries failed
    }


    public static Date parseAndFormatDate(String dateString, String currentFormat) {
        try {
            SimpleDateFormat formatter = new SimpleDateFormat(currentFormat);
            // Parse the input date string to a Date object
            return formatter.parse(dateString);
        } catch (ParseException e) {
            // Handle parsing errors
            System.err.println("Error parsing date: " + e.getMessage());
            return null;
        }
    }

    public static LocalDate parseToLocalDate(String dateString, String currentFormat) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern(currentFormat);
            // Parse the input date string to a LocalDate object
            return LocalDate.parse(dateString, formatter);
        } catch (DateTimeParseException e) {
            // Handle parsing errors
            System.err.println("Error parsing date: " + e.getMessage());
            return null;
        }}

    public static Instant parseToInstant(String dateString, String currentFormat, ZoneId zoneId) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern(currentFormat);
            // Parse the string to LocalDate
            LocalDate localDate = LocalDate.parse(dateString, formatter);
            // Convert LocalDate to Instant at start of day in the given zone
            return localDate.atStartOfDay(zoneId).toInstant();
        } catch (DateTimeParseException e) {
            // Handle parsing errors
            System.err.println("Error parsing date: " + e.getMessage());
            return null;
        }
    }


    public  ZonedDateTime parseToZonedDateTime(String dateString, String currentFormat, ZoneId zoneId) {
            if (dateString == null || dateString.isEmpty()) {
                throw new IllegalArgumentException("Date string cannot be null or empty");
            }
            if (currentFormat == null || currentFormat.isEmpty()) {
                throw new IllegalArgumentException("Current format cannot be null or empty");
            }
            if (zoneId == null) {
                throw new IllegalArgumentException("ZoneId cannot be null");
            }

            try {
                // Create a formatter with the specified format and locale
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern(currentFormat, Locale.ENGLISH);

                // Parse the string into a LocalDateTime
                LocalDateTime localDateTime = LocalDateTime.parse(dateString, formatter);

                // Combine the LocalDateTime with the ZoneId to create a ZonedDateTime
                return ZonedDateTime.of(localDateTime, zoneId);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException(
                    "Error parsing date: " + dateString + " with format: " + currentFormat, e
                );
            }
        }

}
