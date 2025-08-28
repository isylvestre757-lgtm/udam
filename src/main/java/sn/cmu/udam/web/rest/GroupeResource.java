package sn.cmu.udam.web.rest;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Date;
import java.util.Objects;
import java.util.Optional;
import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.time.*;

import java.time.Instant;
import org.springframework.web.client.RestTemplate;
import javax.servlet.http.HttpServletRequest;

import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Value;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.MediaType;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import sn.cmu.udam.config.ApplicationProperties;
import sn.cmu.udam.repository.GroupeRepository;
import sn.cmu.udam.service.*;
import sn.cmu.udam.service.dto.GroupeDTO;
import sn.cmu.udam.service.dto.*;
import sn.cmu.udam.service.dto.TypeGroupeDTO;

import sn.cmu.udam.web.rest.errors.BadRequestAlertException;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;
import sn.cmu.udam.security.jwt.TokenProvider;
import java.lang.Math; //importing Math class in Java

import org.apache.commons.lang3.RandomStringUtils;


/**
 * REST controller for managing {@link sn.cmu.udam.domain.Groupe}.
 */
@RestController
@RequestMapping("/api")
public class GroupeResource {
private final Logger log = LoggerFactory.getLogger(GroupeResource.class);
private static final String ENTITY_NAME = "udamGroupe";
private static final String URL_FINANCE = "http://localhost:6061/";
@Value("${jhipster.clientApp.name}")
private String applicationName;
private final GroupeService groupeService;
private final GroupeRepository groupeRepository;
private final AdhesionService adhesionService;
private final CotisationService cotisationService;
private final BeneficiaireService beneficiaireService;
private final TransfertService transfertService;
@Autowired
private HttpServletRequest request;
@Autowired
private ApplicationProperties applicationProperties;
@Autowired
private TokenProvider tokenProvider;
public static final String AUTHORIZATION_HEADER = "Authorization";
public GroupeResource(GroupeService groupeService,
                      GroupeRepository groupeRepository,
                      AdhesionService adhesionService,
                      CotisationService cotisationService,
                      BeneficiaireService beneficiaireService,
                      TransfertService transfertService
) {
    this.groupeService = groupeService;
    this.groupeRepository = groupeRepository;
    this.adhesionService=adhesionService;
    this.cotisationService=cotisationService;
    this.beneficiaireService=beneficiaireService;
    this.transfertService=transfertService;
}
/**
 * {@code POST  /groupes} : Create a new groupe.
 *
 * @param groupeDTO the groupeDTO to create.
 * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new groupeDTO, or with status {@code 400 (Bad Request)} if the groupe has already an ID.
 * @throws URISyntaxException if the Location URI syntax is incorrect.
 */
@PostMapping("/groupes")
public ResponseEntity<GroupeDTO> createGroupe(@Valid @RequestBody GroupeDTO groupeDTO) throws URISyntaxException {
    log.debug("REST request to save Groupe : {}", groupeDTO);
    if (groupeDTO.getId() != null) {
        throw new BadRequestAlertException("A new groupe cannot already have an ID", ENTITY_NAME, "idexists");
    }
    if (groupeDTO.getNbrMembre() < 5){
        throw new BadRequestAlertException("A new groupe cannot already have an ID", ENTITY_NAME, " Nombre de membre doit superieur ou égale  à 5");
    }
    if (groupeDTO.getTypeGroupe().getLibelle()=="Village" && groupeDTO.getDenomination() != null){
        throw new BadRequestAlertException("A new groupe cannot already have an ID", ENTITY_NAME, " Ce village exist deja veuillez choisir un autre  village");
    }
    // AdhesionDTO adhesionDTO = new AdhesionDTO();
    Instant dateCurrent = Instant.now();
    groupeDTO.setDateUpdate(dateCurrent);
    groupeDTO.setDateInsert(dateCurrent);
    groupeDTO.setEtat(true);
    int a = groupeDTO.getNbrMembre()*1000;
    double b = a;
    groupeDTO.setMontantAdhesion(b);
    GroupeDTO result = groupeService.save(groupeDTO);

    //Instanciation des variables pour la table adhesion

    Date dateEnregistrement = new Date();
    Instant dateCreation = Instant.now();

    //Instanciation des variables pour la table cotisation
   /* CotisationDTO cotisationDTO  = new CotisationDTO();

    //Setters sur la table cotisation

    cotisationDTO.setDateInsert(dateCreation);
    cotisationDTO.setStructureId(groupeDTO.getStructureId());
    cotisationDTO.setUserInsertId(groupeDTO.getUserInsertId());
    cotisationDTO.setGroupe(result);
    cotisationDTO.setEstPaye(false);
    cotisationDTO.setEcritureComptable(false);
    cotisationDTO.setRenouvellement(false);


    // cotisationDTO.setDateCotisation(dateCreation);
    //Enregistrement dans la table cotisation
    CotisationDTO resultCotisation =cotisationService.save(cotisationDTO);*/

    // Enregistrement dans la table Beneficiaire
    // avec des cases vides pour les beneficiares consernés

    BeneficiaireDTO beneficiaireDTO = new BeneficiaireDTO();
    TransfertDTO transfertDTO = new TransfertDTO();
    //var possible = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

    for (int i = 0; i < groupeDTO.getNbrMembre(); i++) {
      //  beneficiaireDTO.setCotisation(resultCotisation);
        beneficiaireDTO.setStructureId(groupeDTO.getStructureId());
        String generatedString = RandomStringUtils.randomAlphabetic(5);

        beneficiaireDTO.setCode(generatedString);

        BeneficiaireDTO benef =beneficiaireService.save(beneficiaireDTO);

        // Transfert

        transfertDTO.setGroupe(result);
        transfertDTO.setBeneficiaire(benef);
        transfertService.save(transfertDTO);

    }

    // Setters sur la table adhesion

   /* AdhesionDTO adhesionDTO = new AdhesionDTO();
    adhesionDTO.setDateInsert(dateCreation);
    adhesionDTO.setDateAdhesion(dateEnregistrement);
    adhesionDTO.setStructureId(groupeDTO.getStructureId());
   // adhesionDTO.setMontantAdhesion(groupeDTO.getMontantAdhesion());
    adhesionDTO.setTypeBeneficiaire(groupeDTO.getTypeBeneficiaire());
    adhesionDTO.setTypeGroupe(groupeDTO.getTypeGroupe());
    adhesionDTO.setUserInsertId(groupeDTO.getUserInsertId());
    adhesionDTO.setGroupe(result);
    adhesionDTO.setEstPaye(false);
    adhesionDTO.setEcritureComptable(false);
    adhesionDTO.setCotisation(resultCotisation);
*/
    // Enregistrement dans la table adhesion

    //adhesionService.save(adhesionDTO);
    return ResponseEntity
        .created(new URI("/api/groupes/" + result.getId()))
        .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
        .body(result);
}
/**
 * {@code PUT  /groupes/:id} : Updates an existing groupe.
 *
 * @param id the id of the groupeDTO to save.
 * @param groupeDTO the groupeDTO to update.
 * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated groupeDTO,
 * or with status {@code 400 (Bad Request)} if the groupeDTO is not valid,
 * or with status {@code 500 (Internal Server Error)} if the groupeDTO couldn't be updated.
 * @throws URISyntaxException if the Location URI syntax is incorrect.
 */
@PutMapping("/groupes/{id}")
public ResponseEntity<GroupeDTO> updateGroupe(
    @PathVariable(value = "id", required = false) final Long id,
    @Valid @RequestBody GroupeDTO groupeDTO
) throws URISyntaxException {
    int a = groupeDTO.getNbrMembre()*1000;
    double b = a;
    groupeDTO.setMontantAdhesion(b);
    log.debug("REST request to update Groupe : {}, {}", id, groupeDTO);
    if (groupeDTO.getId() == null) {
        throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
    }
    if (!Objects.equals(id, groupeDTO.getId())) {
        throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
    }
    if (!groupeRepository.existsById(id)) {
        throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
    }
    GroupeDTO result = groupeService.save(groupeDTO);
    return ResponseEntity
        .ok()
        .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, groupeDTO.getId().toString()))
        .body(result);
}
/**
 * {@code PATCH  /groupes/:id} : Partial updates given fields of an existing groupe, field will ignore if it is null
 *
 * @param id the id of the groupeDTO to save.
 * @param groupeDTO the groupeDTO to update.
 * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated groupeDTO,
 * or with status {@code 400 (Bad Request)} if the groupeDTO is not valid,
 * or with status {@code 404 (Not Found)} if the groupeDTO is not found,
 * or with status {@code 500 (Internal Server Error)} if the groupeDTO couldn't be updated.
 * @throws URISyntaxException if the Location URI syntax is incorrect.
 */
@PatchMapping(value = "/groupes/{id}", consumes = "application/merge-patch+json")
public ResponseEntity<GroupeDTO> partialUpdateGroupe(
    @PathVariable(value = "id", required = false) final Long id,
    @NotNull @RequestBody GroupeDTO groupeDTO
) throws URISyntaxException {
    log.debug("REST request to partial update Groupe partially : {}, {}", id, groupeDTO);
    if (groupeDTO.getId() == null) {
        throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
    }
    if (!Objects.equals(id, groupeDTO.getId())) {
        throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
    }
    if (!groupeRepository.existsById(id)) {
        throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
    }
    Optional<GroupeDTO> result = groupeService.partialUpdate(groupeDTO);
    return ResponseUtil.wrapOrNotFound(
        result,
        HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, groupeDTO.getId().toString())
    );
}
/**
 * {@code GET  /groupes} : get all the groupes.
 *
 * @param pageable the pagination information.
 * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of groupes in body.
 */
@GetMapping("/groupes")
public ResponseEntity<List<GroupeDTO>> getAllGroupes(Pageable pageable) {
    log.debug("REST request to get a page of Groupes");
    Page<GroupeDTO> page = groupeService.findAll(pageable);
    HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
    return ResponseEntity.ok().headers(headers).body(page.getContent());
}
/**
 * {@code GET  /groupes/:id} : get the "id" groupe.
 *
 * @param id the id of the groupeDTO to retrieve.
 * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the groupeDTO, or with status {@code 404 (Not Found)}.
 */
@GetMapping("/groupes/{id}")
public ResponseEntity<GroupeDTO> getGroupe(@PathVariable Long id) {
    log.debug("REST request to get Groupe : {}", id);
    Optional<GroupeDTO> groupeDTO = groupeService.findOne(id);
    return ResponseUtil.wrapOrNotFound(groupeDTO);
}
/**
 * {@code DELETE  /groupes/:id} : delete the "id" groupe.
 *
 * @param id the id of the groupeDTO to delete.
 * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
 */
@DeleteMapping("/groupes/{id}")
public ResponseEntity<Void> deleteGroupe(@PathVariable Long id) throws URISyntaxException {
    log.debug("REST request to delete Groupe : {}", id);
    //  groupeService.delete(id);
    try
    {
        groupeService.delete(id);

    } catch (Exception e) {

        throw new BadRequestAlertException(e.getMessage(), ENTITY_NAME, "Echec Suppression : Vous ne pouvez pas supprimer ce groupe");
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
 * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of type-groupe in body.
 */
@GetMapping("/groupes/search")
public ResponseEntity<List<GroupeDTO>> getGroupeByDenomination(
    Long structureId,
    String motCles,
    Pageable pageable
) {
    log.debug("REST request to get a page of Groupe {}: ");
    // Epuration des critères de recherches
    Page<GroupeDTO> page = groupeService.findGroupeByDenomination(
        structureId,
        motCles,
        pageable
    );
    HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
    return ResponseEntity.ok().headers(headers).body(page.getContent());
}


@Transactional
@PutMapping("/groupes/paiement-droit-adhesion")
public List<GroupeDTO> paiementDroitAdhesion(@RequestBody GroupeOperationDto groupeOperationDto) throws URISyntaxException {
    log.debug("REST request to update Droit Adhesion: {}", groupeOperationDto);
    RestTemplate restTemplate = new RestTemplate();
    HttpHeaders headers = new HttpHeaders();
    List<GroupeDTO> groupesDTO = groupeOperationDto.getGroupes();
    //boolean temoin = false;
    OperationDTO usrdto = null;
    HttpEntity<OperationDTO> entityOperationDTO = null;
    String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
    try {
        for (int i=0; i < groupesDTO.size(); i++) {
            //temoin = false;
            groupesDTO.get(i).setEtat(true);
            if (groupeOperationDto.getOperation().getMontant() > 0) {
                groupeOperationDto.getOperation().setSourceOperationId(groupesDTO.get(i).getId());
                try {
                    headers.setContentType(MediaType.APPLICATION_JSON);
                    headers.add(AUTHORIZATION_HEADER, bearerToken);
                    entityOperationDTO = new HttpEntity<OperationDTO>(groupeOperationDto.getOperation(), headers);

                    usrdto = restTemplate.postForObject(this.applicationProperties.getRestUrlFinance()+"/api/operations", entityOperationDTO, OperationDTO.class);
                    if (usrdto.getId() != null) {
                        // En cas de succés au niveau de finance, mettre le champ operationFinance à true
                        //temoin = true;
                        groupesDTO.get(i).setEtat(true);

                    }
                } catch (Exception e) {
                    // En cas d'erreur au niveau de finance, mettre le champ operationFinance à false
                    //temoin = false;
                    groupesDTO.get(i).setEtat(false);

                }
            }


            //adhesionsDTO.get(i).setOperationFinanceExist(temoin);
            groupeService.save(groupesDTO.get(i));
        }
    } catch (Exception e) {
        throw new BadRequestAlertException(e.getMessage(), ENTITY_NAME, "Echec enregistrement vérifier les données saisies");
    }
    return groupesDTO;
}

}
