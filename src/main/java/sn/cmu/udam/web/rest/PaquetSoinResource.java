package sn.cmu.udam.web.rest;

import java.net.URI;
import java.net.URISyntaxException;
import java.time.Instant;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import sn.cmu.udam.repository.PaquetSoinRepository;
import sn.cmu.udam.service.PaquetSoinService;
import sn.cmu.udam.service.PaquetSoinUnitePrestationService;
import sn.cmu.udam.service.TypeBeneficiairePaquetSoinService;
import sn.cmu.udam.service.dto.*;
import sn.cmu.udam.web.rest.errors.BadRequestAlertException;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link sn.cmu.udam.domain.PaquetSoin}.
 */
@RestController
@RequestMapping("/api")
public class PaquetSoinResource {

    private static final String ENTITY_NAME = "gestamoPaquetSoin";
    private final Logger log = LoggerFactory.getLogger(PaquetSoinResource.class);
    private final PaquetSoinService paquetSoinService;
    private final PaquetSoinRepository paquetSoinRepository;
    private final PaquetSoinUnitePrestationService paquetSoinUnitePrestationService;
    //private final ServiceConventionService serviceConventionService;
    private final TypeBeneficiairePaquetSoinService typeBeneficiairePaquetSoinService;
    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    public PaquetSoinResource(PaquetSoinService paquetSoinService, PaquetSoinRepository paquetSoinRepository,
            PaquetSoinUnitePrestationService paquetSoinUnitePrestationService,
           
            TypeBeneficiairePaquetSoinService typeBeneficiairePaquetSoinService) {
        this.paquetSoinService = paquetSoinService;
        this.paquetSoinRepository = paquetSoinRepository;
        this.paquetSoinUnitePrestationService = paquetSoinUnitePrestationService;
        this.typeBeneficiairePaquetSoinService = typeBeneficiairePaquetSoinService;
    }

    /**
     * {@code POST  /paquet-soins} : Create a new paquetSoin.
     *
     * @param infosPaquetSoinDto the paquetSoinDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with
     *         body the new paquetSoinDTO, or with status {@code 400 (Bad Request)}
     *         if the paquetSoin has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @Transactional
    @PostMapping("/paquet-soins")
    public ResponseEntity<PaquetSoinDTO> createPaquetSoin(@Valid @RequestBody InfosPaquetSoinDto infosPaquetSoinDto)
            throws URISyntaxException {
        log.debug("REST request to save PaquetSoin : {}", infosPaquetSoinDto);
        if (infosPaquetSoinDto.getId() != null) {
            throw new BadRequestAlertException("L'id du paquet de bénéfice ne peut pas etre null ", ENTITY_NAME,
                    "idexists");
        }
        // Vérif Unicité code paquet-soin pour la structure connecté
        Optional<PaquetSoinDTO> verifCodePaquetSoinDTO = paquetSoinService
                .findByCode(infosPaquetSoinDto.getStructureId(), infosPaquetSoinDto.getCode());
        if (verifCodePaquetSoinDTO.isPresent()) {
            throw new BadRequestAlertException("Le code '" + infosPaquetSoinDto.getCode()
                    + "' est déjà utilisé par le paquet de soins : '" + verifCodePaquetSoinDTO.get().getCode() + "'.",
                    ENTITY_NAME, "codeexists");
        }
        // Vérif Unicité libelle paquet-soin pour la structure connecté
        Optional<PaquetSoinDTO> verifLibellePaquetSoinDTO = paquetSoinService
                .findByLibelle(infosPaquetSoinDto.getStructureId(), infosPaquetSoinDto.getLibelle());
        if (verifLibellePaquetSoinDTO.isPresent()) {
            throw new BadRequestAlertException(
                    "Le libellé '" + infosPaquetSoinDto.getLibelle() + "' est déjà utilisé par le paquet de soins : '"
                            + verifLibellePaquetSoinDTO.get().getLibelle() + "'.",
                    ENTITY_NAME, "libelleexists");
        }

        Instant dateCreation = Instant.now();
        // LocalDate dateEnregistrement = LocalDate.now();
        PaquetSoinDTO paquetSoinDTO = new PaquetSoinDTO();
        paquetSoinDTO.setLibelle(infosPaquetSoinDto.getLibelle());
        paquetSoinDTO.setCode(infosPaquetSoinDto.getCode());
        paquetSoinDTO.setDateInsert(dateCreation);
        // paquetSoinDTO.setDateEnregistrement(dateEnregistrement);
        paquetSoinDTO.setUserInsertId(infosPaquetSoinDto.getUserInsertId());
        paquetSoinDTO.setTypeStructureId(infosPaquetSoinDto.getTypeStructureId());
        paquetSoinDTO.setStructureId(infosPaquetSoinDto.getStructureId());
        paquetSoinDTO.setTaux(infosPaquetSoinDto.getTaux());
        paquetSoinDTO.setEtat(true);
        PaquetSoinDTO result = paquetSoinService.save(paquetSoinDTO);

        PaquetSoinUnitePrestationDTO paquetSoinUnitePrestationDTO;
        if(infosPaquetSoinDto.getUnitePrestationsChoisis().length>0){
        for (int i = 0; i < infosPaquetSoinDto.getUnitePrestationsChoisis().length; i++) {
            paquetSoinUnitePrestationDTO = new PaquetSoinUnitePrestationDTO();
            paquetSoinUnitePrestationDTO.setDateCreation(dateCreation);
            paquetSoinUnitePrestationDTO.setPaquetSoin(result);
            paquetSoinUnitePrestationDTO.setUniteId(infosPaquetSoinDto.getUnitePrestationsChoisis()[i].getId());
            paquetSoinUnitePrestationDTO
                    .setTauxCouverture(infosPaquetSoinDto.getUnitePrestationsChoisis()[i].getTauxCouverture());
            paquetSoinUnitePrestationDTO
                    .setPlafondActe(infosPaquetSoinDto.getUnitePrestationsChoisis()[i].getPlafondActe());
            paquetSoinUnitePrestationDTO
                    .setPlafondParPeriode(infosPaquetSoinDto.getUnitePrestationsChoisis()[i].getPlafondParPeriode());
            paquetSoinUnitePrestationDTO
                    .setDureePlafond(infosPaquetSoinDto.getUnitePrestationsChoisis()[i].getDureePlafond());
            paquetSoinUnitePrestationDTO.setEtat(true);
            paquetSoinUnitePrestationDTO.setUserInsertId(infosPaquetSoinDto.getUserInsertId());
            // paquetSoinUnitePrestationDTO.setId(infosPaquetSoinDto.getInfosPaquetSoinUnitePrestation()[i].getIdUserInsert());

            paquetSoinUnitePrestationService.save(paquetSoinUnitePrestationDTO);
        }
}
        return ResponseEntity
                .created(new URI("/api/paquet-soins/" + result.getId()))
                .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME,
                        result.getId().toString()))
                .body(result);
    }

    /**
     * {@code PUT  /paquet-soins/:id} : Updates an existing paquetSoin.
     *
     * @param id                 the id of the paquetSoinDTO to save.
     * @param infosPaquetSoinDto the paquetSoinDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body
     *         the updated paquetSoinDTO,
     *         or with status {@code 400 (Bad Request)} if the paquetSoinDTO is not
     *         valid,
     *         or with status {@code 500 (Internal Server Error)} if the
     *         paquetSoinDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/paquet-soins/{id}")
    public ResponseEntity<PaquetSoinDTO> updatePaquetSoin(
            @PathVariable(value = "id", required = false) final Long id,
            @Valid @RequestBody InfosPaquetSoinDto infosPaquetSoinDto) throws URISyntaxException {
        log.debug("REST request to update PaquetSoin : {}, {}", id, infosPaquetSoinDto);
        if (infosPaquetSoinDto.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, infosPaquetSoinDto.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        /*
         * if (!paquetSoinRepository.existsById(id)) {
         * throw new BadRequestAlertException("Entity not found", ENTITY_NAME,
         * "idnotfound");
         * }
         */

        Optional<PaquetSoinDTO> paquetSoinDTO = paquetSoinService.findOne(id);
        if (!paquetSoinDTO.isPresent()) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        // Vérif Unicité code paquet-soin pour la structure connecté
        Optional<PaquetSoinDTO> verifCodePaquetSoinDTO = paquetSoinService.findByCodeBeforeUpdate(
                infosPaquetSoinDto.getStructureId(), infosPaquetSoinDto.getId(), infosPaquetSoinDto.getCode());
        if (verifCodePaquetSoinDTO.isPresent()) {
            throw new BadRequestAlertException("Le code '" + infosPaquetSoinDto.getCode()
                    + "' est déjà utilisé par le paquet de soins : '" + verifCodePaquetSoinDTO.get().getCode() + "'.",
                    ENTITY_NAME, "codeexists");
        }
        /*
         * // Vérif Unicité libelle paquet-soin pour la structure connecté
         * Optional<PaquetSoinDTO> verifLibellePaquetSoinDTO =
         * paquetSoinService.findByLibelleBeforeUpdate(infosPaquetSoinDto.
         * getTypeStructureId(), infosPaquetSoinDto.getId(),
         * infosPaquetSoinDto.getLibelle());
         * if (verifLibellePaquetSoinDTO.isPresent()) {
         * throw new
         * BadRequestAlertException("Le libellé '"+infosPaquetSoinDto.getLibelle()
         * +"' est déjà utilisé par le paquet de soins : '"+verifLibellePaquetSoinDTO.
         * get().getLibelle()+"'.", ENTITY_NAME, "libelleexists");
         * }
         */
        Instant dateCurrent = Instant.now();
        paquetSoinDTO.get().setCode(infosPaquetSoinDto.getCode());
        paquetSoinDTO.get().setLibelle(infosPaquetSoinDto.getLibelle());
        paquetSoinDTO.get().setTaux(infosPaquetSoinDto.getTaux());
        paquetSoinDTO.get().setUserUpdateId(infosPaquetSoinDto.getUserUpdateId());
        paquetSoinDTO.get().setDateUpdate(dateCurrent);
        PaquetSoinDTO result = paquetSoinService.save(paquetSoinDTO.get());

        // Suppression des services offerts décocher
        List<PaquetSoinUnitePrestationDTO> paquetSoinUnitePrestationDTOs = paquetSoinUnitePrestationService
                .getUnitePrestationByPaquetSoin(paquetSoinDTO.get().getId());
        int temoin = 0;
        for (int i = 0; i < paquetSoinUnitePrestationDTOs.size(); i++) {

            temoin = 0;
            for (int j = 0; j < infosPaquetSoinDto.getUnitePrestationsChoisis().length; j++) {
                if (paquetSoinUnitePrestationDTOs.get(i).getUniteId()
                        .compareTo(infosPaquetSoinDto.getUnitePrestationsChoisis()[j].getUniteId()) == 0) {
                    temoin = 1;
                    // Mis à jour des informations
                    paquetSoinUnitePrestationDTOs.get(i)
                            .setTauxCouverture(infosPaquetSoinDto.getUnitePrestationsChoisis()[j].getTauxCouverture());
                    paquetSoinUnitePrestationDTOs.get(i)
                            .setPlafondActe(infosPaquetSoinDto.getUnitePrestationsChoisis()[j].getPlafondActe());
                    paquetSoinUnitePrestationDTOs.get(i).setPlafondParPeriode(
                            infosPaquetSoinDto.getUnitePrestationsChoisis()[j].getPlafondParPeriode());
                    paquetSoinUnitePrestationDTOs.get(i)
                            .setDureePlafond(infosPaquetSoinDto.getUnitePrestationsChoisis()[j].getDureePlafond());
                    paquetSoinUnitePrestationService.save(paquetSoinUnitePrestationDTOs.get(i));
                }

            }
            if (temoin == 0) {
                paquetSoinUnitePrestationDTOs.get(i).setEtat(false);
                paquetSoinUnitePrestationDTOs.get(i).setUserDeleteId(infosPaquetSoinDto.getUserUpdateId());
                paquetSoinUnitePrestationDTOs.get(i).setDateSuppression(dateCurrent);
                paquetSoinUnitePrestationService.save(paquetSoinUnitePrestationDTOs.get(i));
            }
        }
        // Enregistrement des nouveaux services offerts
        for (int i = 0; i < infosPaquetSoinDto.getUnitePrestationsChoisis().length; i++) {
            // if (infosPaquetSoinDto.getUnitePrestationsChoisis()[i].getUniteId() == null)
            // {
            temoin = 0;
            for (int j = 0; j < paquetSoinUnitePrestationDTOs.size(); j++) {
                if (paquetSoinUnitePrestationDTOs.get(j).getUniteId()
                        .compareTo(infosPaquetSoinDto.getUnitePrestationsChoisis()[i].getUniteId()) == 0) {
                    temoin = 1;
                }
            }
            if (temoin == 0) {
                infosPaquetSoinDto.getUnitePrestationsChoisis()[i].setPaquetSoin(result);
                infosPaquetSoinDto.getUnitePrestationsChoisis()[i]
                        .setUniteId(infosPaquetSoinDto.getUnitePrestationsChoisis()[i].getUniteId());
                infosPaquetSoinDto.getUnitePrestationsChoisis()[i].setEtat(true);
                infosPaquetSoinDto.getUnitePrestationsChoisis()[i].setUserInsertId(infosPaquetSoinDto.getUserInsertId());
                infosPaquetSoinDto.getUnitePrestationsChoisis()[i].setDateCreation(dateCurrent);
                paquetSoinUnitePrestationService.save(infosPaquetSoinDto.getUnitePrestationsChoisis()[i]);
            }
            // }

        }
        return ResponseEntity
                .ok()
                .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME,
                        paquetSoinDTO.get().getId().toString()))
                .body(result);
    }

    /**
     * {@code PATCH  /paquet-soins/:id} : Partial updates given fields of an
     * existing paquetSoin, field will ignore if it is null
     *
     * @param id            the id of the paquetSoinDTO to save.
     * @param paquetSoinDTO the paquetSoinDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body
     *         the updated paquetSoinDTO,
     *         or with status {@code 400 (Bad Request)} if the paquetSoinDTO is not
     *         valid,
     *         or with status {@code 404 (Not Found)} if the paquetSoinDTO is not
     *         found,
     *         or with status {@code 500 (Internal Server Error)} if the
     *         paquetSoinDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/paquet-soins/{id}", consumes = "application/merge-patch+json")
    public ResponseEntity<PaquetSoinDTO> partialUpdatePaquetSoin(
            @PathVariable(value = "id", required = false) final Long id,
            @NotNull @RequestBody PaquetSoinDTO paquetSoinDTO) throws URISyntaxException {
        log.debug("REST request to partial update PaquetSoin partially : {}, {}", id, paquetSoinDTO);
        if (paquetSoinDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, paquetSoinDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!paquetSoinRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<PaquetSoinDTO> result = paquetSoinService.partialUpdate(paquetSoinDTO);

        return ResponseUtil.wrapOrNotFound(
                result,
                HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME,
                        paquetSoinDTO.getId().toString()));
    }

    /**
     * {@code GET  /paquet-soins} : get all the paquetSoins.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list
     *         of paquetSoins in body.
     */
    @GetMapping("/paquet-soins")
    public ResponseEntity<List<PaquetSoinDTO>> getAllPaquetSoins(Pageable pageable) {
        log.debug("REST request to get a page of PaquetSoins");
        Page<PaquetSoinDTO> page = paquetSoinService.findAll(pageable);
        HttpHeaders headers = PaginationUtil
                .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

/**
 * {@code GET  /paquet-soins} : get all the paquetSoins.
 *
 * @param pageable the pagination information.
 * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list
 *         of paquetSoins in body.
 */
@GetMapping("/paquet-soins/type-beneficiaire")
public List<PaquetSoinDTO> getAllPaquetSoins(Long structureId) {
    log.debug("REST request to get a page of PaquetSoins");
    List<PaquetSoinDTO> page = paquetSoinService.findListPaquetSoinByTypeStructure(structureId);
   /* HttpHeaders headers = PaginationUtil
        .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
    return ResponseEntity.ok().headers(headers).body(page.getContent());*/
   return  page;
}


    /**
     * {@code GET  /paquet-soins/:id} : get the "id" paquetSoin.
     *
     * @param id the id of the paquetSoinDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body
     *         the paquetSoinDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/paquet-soins/{id}")
    public ResponseEntity<PaquetSoinDTO> getPaquetSoin(@PathVariable Long id) {
        log.debug("REST request to get PaquetSoin : {}", id);
        Optional<PaquetSoinDTO> paquetSoinDTO = paquetSoinService.findOne(id);
        return ResponseUtil.wrapOrNotFound(paquetSoinDTO);
    }

    /**
     * {@code DELETE  /paquet-soins/:id} : delete the "id" paquetSoin.
     *
     * @param id the id of the paquetSoinDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @Transactional
    @DeleteMapping("/paquet-soins/{id}")
    public ResponseEntity<Void> deletePaquetSoin(@PathVariable Long id) {

        log.debug("REST request to delete PaquetSoin : {}", id);
        List<TypeBeneficiairePaquetSoinsDTO> typeBeneficiairePaquetSoinsDTOS = typeBeneficiairePaquetSoinService
                .getTypeBeneficiairePaquetSoinByPaquet(id);

        if (typeBeneficiairePaquetSoinsDTOS.size() > 0) {
            throw new BadRequestAlertException(
                    "Suppression impossible, ce paquet de soins est utilisé dans une convention.", ENTITY_NAME,
                    "Suppression impossible, ce paquet de soins est utilisé dans une convention.");
        } else {

            List<PaquetSoinUnitePrestationDTO> listpaquetSoinUnitePrestationDTO = paquetSoinUnitePrestationService
                    .getUnitePrestationsupByPaquetSoin(id);
            for (int i = 0; i < listpaquetSoinUnitePrestationDTO.size(); i++) {
                paquetSoinUnitePrestationService.delete(listpaquetSoinUnitePrestationDTO.get(i).getId());
            }
            paquetSoinService.delete(id);
        }

        return ResponseEntity
                .noContent()
                .headers(HeaderUtil.createEntityDeletionAlert(applicationName, false, ENTITY_NAME, id.toString()))
                .build();
    }

    /**
     * {@code GET  /paquet-soins/search} : get all the PaquetSoin.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list
     *         of PaquetSoin in body.
     */
    @GetMapping("/paquet-soins/search")
    public ResponseEntity<List<PaquetSoinDTO>> getPaquetSoinsByMotCles(
            Long structureId,
            String motCles,
            Pageable pageable) {
        log.debug("REST request to get a page of PaquetSoins By Strucure Id {}: ", structureId);
        // Epuration des critères de recherches
        motCles = motCles.trim();
        Page<PaquetSoinDTO> page = paquetSoinService.findByMotCles(
                structureId,
                motCles,
                pageable);
        HttpHeaders headers = PaginationUtil
                .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * POST /paquet-soins/ids : get all the PaquetSoin by paquetSoinIds.
     *
     * @param criteresRecherche criteresRecherche
     * @return the ResponseEntity with status 200 (OK) and the list of PaquetSoin in
     *         body
     */
    @PostMapping("/paquet-soins/ids")
    public List<PaquetSoinDTO> getUnitePrestationsByIds(@RequestBody CriteresRecherchePaquetSoinDto criteresRecherche)
            throws URISyntaxException {
        log.debug("////////////////////////////////////////////////////////////////////criteresRecherchePaquetSoin:{}",
                criteresRecherche);
        List<Long> paquetSoinIds = criteresRecherche.getPaquetSoinIds();
        log.debug("REST request to get Prestataires  by PaquetSoinIds : {} ", paquetSoinIds);
        return paquetSoinService.getPaquetSoinsByIds(paquetSoinIds);
    }

    /**
     * {@code GET  /paquetSoin} : get all the paquetSoin.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list
     *         of paquetSoin in body.
     */
    @GetMapping("/paquet-soins/structure")
    public ResponseEntity<List<PaquetSoinDTO>> findPaquetSoinByStructure(Long structureId, Pageable pageable) {
        log.debug("REST request to get a page of PaquetSoin");
        Page<PaquetSoinDTO> page = paquetSoinService.findPaquetSoinByStructure(structureId, pageable);
        HttpHeaders headers = PaginationUtil
                .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /paquetSoin} : get all the paquetSoin.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list
     *         of paquetSoin in body.
     */
    @GetMapping("/paquet-soins/structureTB")
    public ResponseEntity<List<PaquetSoinTBDTO>> findPaquetSoinByStructureTB(Long structureId, Pageable pageable) {
        log.debug("REST request to get a page of PaquetSoin");
        Page<PaquetSoinTBDTO> page = paquetSoinService.findPaquetSoinByStructureTB(structureId, pageable);
        HttpHeaders headers = PaginationUtil
                .generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

}
