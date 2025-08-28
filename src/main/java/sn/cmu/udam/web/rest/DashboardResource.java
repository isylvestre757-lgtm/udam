package sn.cmu.udam.web.rest;

import java.net.URI;
import java.net.URISyntaxException;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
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
import org.springframework.core.ParameterizedTypeReference;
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
import sn.cmu.udam.domain.enumeration.EtatFactureGlobale;
import sn.cmu.udam.service.dto.*;
import sn.cmu.udam.web.rest.errors.BadRequestAlertException;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;
/**
 * REST controller for managing {@link sn.cmu.udam.domain.Convention}.
 */
@RestController
@RequestMapping("/api")
public class DashboardResource {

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
    private final TypeBeneficiaireService typeBeneficiaireService;
    private final AdhesionService adhesionService;
    private final BeneficiaireService beneficiaireService;

    public DashboardResource(
        ConventionService conventionService,
        TypeBeneficiaireService typeBeneficiaireService,
        AdhesionService adhesionService,
        BeneficiaireService beneficiaireService
    ) {
        this.conventionService = conventionService;
        this.typeBeneficiaireService = typeBeneficiaireService;
        this.adhesionService = adhesionService;
        this.beneficiaireService = beneficiaireService;
    }


/*
    @GetMapping("/infoDashboardMsd/filtre")
    public InfosDashboardDto getInfosDashboardMSDFiltre(
        @RequestParam(value = "idStructure", defaultValue = "", required = false) Long idStructure,
        @RequestParam(value = "fromDate", defaultValue = "") String fromDate,
        @RequestParam(value = "toDate", defaultValue = "") String toDate) {

        LocalDate dateDebut = null;
        LocalDate dateFin = null;
        Instant dateDebutInstant = null;
        Instant dateFinInstant = null;
        ZoneId zoneId = ZoneId.systemDefault();

        InfosDashboardDto infosDashboardDto = new InfosDashboardDto();
        if (!fromDate.isEmpty()) {
            dateDebut = LocalDate.parse(fromDate);
            dateDebutInstant = dateDebut.atStartOfDay(zoneId).toInstant();
        }

        if (!toDate.isEmpty()) {
            dateFin = LocalDate.parse(toDate);
            dateFinInstant = dateFin.atStartOfDay(zoneId).toInstant();
        }

        LocalDate aujourdhui = LocalDate.now();

        try {

            RestTemplate restTemplate = new RestTemplate();
            HttpHeaders headers = new HttpHeaders();
            String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.add(AUTHORIZATION_HEADER, bearerToken);
            // log.info("TOKEN TOKEN ------------------------ : {}", bearerToken);

            HttpEntity<CategorieTBDTO> requestEntityStructure = new HttpEntity<>(headers);
            HttpEntity<CategorieTBDTO> responseEntityStructure = restTemplate.exchange(
                this.applicationProperties.getRestUrlAdmin() + "/api/categoriesTBByLibelle/CLASSIQUE",
                HttpMethod.GET,
                requestEntityStructure,
                CategorieTBDTO.class);
            CategorieTBDTO categorieTBDTOClassique = responseEntityStructure.getBody();

            // log.info("categorieTBDTOClass-------------- : {}",categorieTBDTOClassique);

            Long tbClassic = typeBeneficiaireService.nbTBClassiqueFiltre(
                idStructure, dateDebutInstant, dateFinInstant, categorieTBDTOClassique.getId());
            infosDashboardDto.setNbTBClassique(tbClassic);
            //log.debug("====== tbClassic============= : {}", tbClassic);

            HttpEntity<CategorieTBDTO> responseEntityStructureBSF = restTemplate.exchange(
                this.applicationProperties.getRestUrlAdmin() + "/api/categoriesTBByLibelle/BSF",
                HttpMethod.GET,
                requestEntityStructure,
                CategorieTBDTO.class);
            CategorieTBDTO categorieTBDTOBSF = responseEntityStructureBSF.getBody();
            Long tbBSF = typeBeneficiaireService.nbTBClassiqueFiltre(
                idStructure, dateDebutInstant, dateFinInstant, categorieTBDTOBSF.getId());
            infosDashboardDto.setNbTBBSF(tbBSF);

            HttpEntity<CategorieTBDTO> responseEntityStructureCEC = restTemplate.exchange(
                this.applicationProperties.getRestUrlAdmin() + "/api/categoriesTBByLibelle/CEC",
                HttpMethod.GET,
                requestEntityStructure,
                CategorieTBDTO.class);

            CategorieTBDTO categorieTBDTOCEC = responseEntityStructureCEC.getBody();
            Long tbCEC = typeBeneficiaireService.nbTBClassiqueFiltre(
                idStructure, dateDebutInstant, dateFinInstant, categorieTBDTOCEC.getId());
            infosDashboardDto.setNbTBCEC(tbCEC);


            ResponseEntity<List<CategorieTBDTO>> responseEntityStructureCmuEleve = restTemplate.exchange(
                this.applicationProperties.getRestUrlAdmin() + "/api/categoriesTBCmuEleve",
                HttpMethod.GET,
                requestEntityStructure,
                new ParameterizedTypeReference<List<CategorieTBDTO>>() {
                }
            );
            List<CategorieTBDTO> categorieTBDTOCMUELEVEs = responseEntityStructureCmuEleve.getBody();
            log.debug("categorieTBDTOCMUELEVEs: {}", categorieTBDTOCMUELEVEs);

            List<Long> tbIds = new ArrayList<Long>();
            for (int i = 0; i < categorieTBDTOCMUELEVEs.size(); i++) {
                if (categorieTBDTOCMUELEVEs.get(i) != null) {
                    tbIds.add(categorieTBDTOCMUELEVEs.get(i).getId());
                }
            }

            log.debug("tbIds: {}", tbIds);

            Long tbcmuEleve = typeBeneficiaireService.nbTBCmuEleveFiltre(
                idStructure, dateDebutInstant, dateFinInstant, tbIds);
            infosDashboardDto.setNbTBCmuEleve(tbcmuEleve);
            log.debug("tbcmuEleve: {}", tbcmuEleve);


            ResponseEntity<List<CategorieTBDTO>> responseEntityStructureCmuDaara = restTemplate.exchange(
                this.applicationProperties.getRestUrlAdmin() + "/api/categoriesTBCmuDaara",
                HttpMethod.GET,
                requestEntityStructure,
                new ParameterizedTypeReference<List<CategorieTBDTO>>() {
                }
            );
            List<CategorieTBDTO> categorieTBDTOCMUDAARAS = responseEntityStructureCmuDaara.getBody();
            log.debug("categorieTBDTOCMUDAARAS: {}", categorieTBDTOCMUDAARAS);

            List<Long> tbIdDas = new ArrayList<Long>();
            for (int i = 0; i < categorieTBDTOCMUDAARAS.size(); i++) {
                if (categorieTBDTOCMUDAARAS.get(i) != null) {
                    tbIdDas.add(categorieTBDTOCMUDAARAS.get(i).getId());
                }
            }

            log.debug("tbIdDas: {}", tbIdDas);

            Long tbcmuDaara = typeBeneficiaireService.nbTBCmuDaaraFiltre(
                idStructure, dateDebutInstant, dateFinInstant, tbIdDas);
            infosDashboardDto.setNbTBCmuDaara(tbcmuDaara);
            log.debug("tbcmuDaara: {}", tbcmuDaara);


            Long tbAutre = typeBeneficiaireService.nbTBAutreFiltre(
                idStructure, dateDebutInstant, dateFinInstant, categorieTBDTOClassique.getId(), categorieTBDTOBSF.getId(), categorieTBDTOCEC.getId(), tbIds, tbIdDas);
            infosDashboardDto.setNbTBAutre(tbAutre);


        } catch (Exception e) {
            throw new BadRequestAlertException("ERREUR_LISTE_CATEGORIETB", ENTITY_NAME,
                "Une erreur est survenue lors de la récupération de la liste des catégories de types de bénéficiaire.");
        }


        Long benefAJour = beneficiaireService.nbBeneficiaireAjourFiltre(
            idStructure, aujourdhui,
            dateDebutInstant, dateFinInstant);
        infosDashboardDto.setNbBenefAjour(benefAJour);
        //log.debug("====== vnbBenefAJour============= : {}", benefAJour);

        Long benefNonAJour = beneficiaireService.nbBeneficiaireNonAjourFiltre(
            idStructure, dateDebutInstant, dateFinInstant);
        infosDashboardDto.setNbBenefNonAjour(benefNonAJour);
//log.debug("====== vnbBenefBinAJour============= : {}", benefNonAJour);

        Long adhesionFamille = adhesionService.nbAdhesionFamilleFiltre(
            idStructure, dateDebutInstant, dateFinInstant);
        infosDashboardDto.setNbAdhesionFamille(adhesionFamille);
//log.debug("====== adhesionFamille============= : {}", adhesionFamille);

        Long adhesionGroupe = adhesionService.nbAdhesionGroupeFiltre(
            idStructure, dateDebutInstant, dateFinInstant);
        infosDashboardDto.setNbAdhesionGroupe(adhesionGroupe);
//log.debug("====== adhesionGroupe============= : {}", adhesionGroupe);
        Long convActe = conventionService.nbConvActe(idStructure, dateDebutInstant, dateFinInstant);
        infosDashboardDto.setNbConvActe(convActe);
//log.debug("====== adhesionGroupe============= : {}", adhesionGroupe);
        Long convForfait = conventionService.nbConvForfait(
            idStructure, dateDebutInstant, dateFinInstant);
        infosDashboardDto.setNbConvForfait(convForfait);
//log.debug("====== adhesionGroupe============= : {}", adhesionGroupe);
        return infosDashboardDto;
    }
*/


    @GetMapping("/infoDashboardMsd/filtre")
    public InfosDashboardDto getInfosDashboardMSDFiltre(
        @RequestParam(value = "idStructure", defaultValue = "", required = false) Long idStructure,
        @RequestParam(value = "fromDate", defaultValue = "") String fromDate,
        @RequestParam(value = "toDate", defaultValue = "") String toDate) {

        LocalDate dateDebut = null;
        LocalDate dateFin = null;
        Instant dateDebutInstant = null;
        Instant dateFinInstant = null;
        ZoneId zoneId = ZoneId.systemDefault();

        InfosDashboardDto infosDashboardDto = new InfosDashboardDto();
        if (!fromDate.isEmpty()) {
            dateDebut = LocalDate.parse(fromDate);
            dateDebutInstant = dateDebut.atStartOfDay(zoneId).toInstant();
        }

        if (!toDate.isEmpty()) {
            dateFin = LocalDate.parse(toDate);
            dateFinInstant = dateFin.atStartOfDay(zoneId).toInstant();
        }

        LocalDate aujourdhui = LocalDate.now();

        try {
            // Configuration des requêtes pour récupérer les catégories
            RestTemplate restTemplate = new RestTemplate();
            HttpHeaders headers = new HttpHeaders();
            String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.add(AUTHORIZATION_HEADER, bearerToken);

            HttpEntity<CategorieTBDTO> requestEntity = new HttpEntity<>(headers);

            // Récupération des catégories
            Map<String, Long> categoryIds = new HashMap<>();
            categoryIds.put("CLASSIQUE", getCategorieIdByLibelle(restTemplate, "CLASSIQUE", requestEntity));
            categoryIds.put("BSF", getCategorieIdByLibelle(restTemplate, "BSF", requestEntity));
            categoryIds.put("CEC", getCategorieIdByLibelle(restTemplate, "CEC", requestEntity));

            // Récupération des IDs pour CMU Élevé et CMU Daara
            List<Long> cmuEleveIds = getCategorieIdsByEndpoint(restTemplate, "/api/categoriesTBCmuEleve", requestEntity);
            List<Long> cmuDaaraIds = getCategorieIdsByEndpoint(restTemplate, "/api/categoriesTBCmuDaara", requestEntity);

            // Appel de la méthode centralisée
            Map<Long, Long> categoryCounts = typeBeneficiaireService.countByCategories(
                idStructure, dateDebutInstant, dateFinInstant,
                Stream.concat(
                    categoryIds.values().stream(),
                    Stream.concat(cmuEleveIds.stream(), cmuDaaraIds.stream())
                ).collect(Collectors.toList())
            );

            // Mapping des résultats aux DTO
            infosDashboardDto.setNbTBClassique(categoryCounts.getOrDefault(categoryIds.get("CLASSIQUE"), 0L));
            infosDashboardDto.setNbTBBSF(categoryCounts.getOrDefault(categoryIds.get("BSF"), 0L));
            infosDashboardDto.setNbTBCEC(categoryCounts.getOrDefault(categoryIds.get("CEC"), 0L));
            infosDashboardDto.setNbTBCmuEleve(sumCounts(categoryCounts, cmuEleveIds));
            infosDashboardDto.setNbTBCmuDaara(sumCounts(categoryCounts, cmuDaaraIds));

            Long autre =typeBeneficiaireService.nbreTB(idStructure)- (categoryCounts.getOrDefault(categoryIds.get("CLASSIQUE"), 0L) +categoryCounts.getOrDefault(categoryIds.get("BSF"), 0L)
                + categoryCounts.getOrDefault(categoryIds.get("CEC"), 0L) +sumCounts(categoryCounts, cmuEleveIds)+
                sumCounts(categoryCounts, cmuDaaraIds)
                );
            // Calcul des autres bénéficiaires
            infosDashboardDto.setNbTBAutre(autre);

        } catch (Exception e) {
            throw new BadRequestAlertException("ERREUR_LISTE_CATEGORIETB", ENTITY_NAME,
                "Une erreur est survenue lors de la récupération des données.");
        }

        // Autres métriques
        infosDashboardDto.setNbBenefAjour(beneficiaireService.nbBeneficiaireAjourFiltre(
            idStructure, aujourdhui, dateDebutInstant, dateFinInstant
        ));
        infosDashboardDto.setNbBenefNonAjour(beneficiaireService.nbBeneficiaireNonAjourFiltre(
            idStructure, dateDebutInstant, dateFinInstant
        ));
        infosDashboardDto.setNbAdhesionFamille(adhesionService.nbAdhesionFamilleFiltre(
            idStructure, dateDebutInstant, dateFinInstant
        ));
        infosDashboardDto.setNbAdhesionGroupe(adhesionService.nbAdhesionGroupeFiltre(
            idStructure, dateDebutInstant, dateFinInstant
        ));
        infosDashboardDto.setNbConvActe(conventionService.nbConvActe(
            idStructure, dateDebutInstant, dateFinInstant
        ));
        infosDashboardDto.setNbConvForfait(conventionService.nbConvForfait(
            idStructure, dateDebutInstant, dateFinInstant
        ));

        return infosDashboardDto;
    }

    // Méthode pour récupérer une catégorie par libellé
    private Long getCategorieIdByLibelle(RestTemplate restTemplate, String libelle, HttpEntity<?> requestEntity) {
        ResponseEntity<CategorieTBDTO> response = restTemplate.exchange(
            this.applicationProperties.getRestUrlAdmin() + "/api/categoriesTBByLibelle/" + libelle,
            HttpMethod.GET,
            requestEntity,
            CategorieTBDTO.class
        );
        return response.getBody().getId();
    }

    // Méthode pour récupérer une liste d'IDs de catégories à partir d'un endpoint
    private List<Long> getCategorieIdsByEndpoint(RestTemplate restTemplate, String endpoint, HttpEntity<?> requestEntity) {
        ResponseEntity<List<CategorieTBDTO>> response = restTemplate.exchange(
            this.applicationProperties.getRestUrlAdmin() + endpoint,
            HttpMethod.GET,
            requestEntity,
            new ParameterizedTypeReference<List<CategorieTBDTO>>() {}
        );
        return response.getBody().stream()
            .map(CategorieTBDTO::getId)
            .collect(Collectors.toList());
    }

    // Méthode pour sommer les résultats pour une liste d'IDs
    private Long sumCounts(Map<Long, Long> categoryCounts, List<Long> ids) {
        return ids.stream()
            .map(id -> categoryCounts.getOrDefault(id, 0L))
            .reduce(0L, Long::sum);
    }



    @GetMapping("/infoDashboardGes/filtre")
    public InfosDashboardGesDto getInfosDashboardGesFiltre(
        @RequestParam(value = "fromDate", defaultValue = "") String fromDate,
        @RequestParam(value = "toDate", defaultValue = "") String toDate) {

        LocalDate dateDebut = null;
        LocalDate dateFin = null;
        Instant dateDebutInstant = null;
        Instant dateFinInstant = null;
        ZoneId zoneId = ZoneId.systemDefault();

        InfosDashboardGesDto infosDashboardGesDto = new InfosDashboardGesDto();
        if (!fromDate.isEmpty()) {
            dateDebut = LocalDate.parse(fromDate);
            dateDebutInstant = dateDebut.atStartOfDay(zoneId).toInstant();
        }

        if (!toDate.isEmpty()) {
            dateFin = LocalDate.parse(toDate);
            dateFinInstant = dateFin.atStartOfDay(zoneId).toInstant();
        }

        Long nbBenef = beneficiaireService.nbBeneficiaireFiltre(
            dateDebutInstant, dateFinInstant);
        infosDashboardGesDto.setNbBenef(nbBenef);


        Long adhesion = adhesionService.nbAdhesionFiltre(
            dateDebutInstant, dateFinInstant);
        infosDashboardGesDto.setNbAdhesion(adhesion);

        return infosDashboardGesDto;
    }


}
