package sn.cmu.udam.web.rest;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import sn.cmu.udam.repository.ForfaitRepository;
import sn.cmu.udam.service.ForfaitService;
import sn.cmu.udam.service.ForfaitMedicamentService;
import sn.cmu.udam.service.ForfaitPrestationService;
import sn.cmu.udam.service.dto.CriteresRechercheForfaitDto;
import sn.cmu.udam.service.dto.ForfaitDTO;
import sn.cmu.udam.service.dto.ForfaitListDTO;
import sn.cmu.udam.web.rest.errors.BadRequestAlertException;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;
import java.time.Instant;
import javax.validation.Valid;
import sn.cmu.udam.service.dto.InfosForfaitDTO;
import sn.cmu.udam.service.dto.ForfaitMedicamentDTO;
import sn.cmu.udam.service.dto.ForfaitPrestationDTO;
import org.springframework.transaction.annotation.Transactional;


/**
 * REST controller for managing {@link sn.cmu.udam.domain.Forfait}.
 */
@RestController
@RequestMapping("/api")
public class ForfaitResource {

    private final Logger log = LoggerFactory.getLogger(ForfaitResource.class);

    private static final String ENTITY_NAME = "udamForfait";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final ForfaitService forfaitService;

    private final ForfaitRepository forfaitRepository;

    private final ForfaitMedicamentService forfaitMedicamentService;

    private final ForfaitPrestationService forfaitPrestationService;

    public ForfaitResource(ForfaitService forfaitService, ForfaitRepository forfaitRepository, ForfaitMedicamentService forfaitMedicamentService,ForfaitPrestationService forfaitPrestationService) {
        this.forfaitService = forfaitService;
        this.forfaitRepository = forfaitRepository;
        this.forfaitMedicamentService = forfaitMedicamentService;
        this.forfaitPrestationService = forfaitPrestationService;
    }

    // /**
    //  * {@code POST  /forfait} : Create a new forfait.
    //  *
    //  * @param forfaitDTO the forfaitDTO to create.
    //  * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new forfaitDTO, or with status {@code 400 (Bad Request)} if the forfait has already an ID.
    //  * @throws URISyntaxException if the Location URI syntax is incorrect.
    //  */

    // @PostMapping("/forfait")
    // public ResponseEntity<ForfaitDTO> createForfait(@RequestBody ForfaitDTO forfaitDTO) throws URISyntaxException {
    //     log.debug("REST request to save Forfait : {}", forfaitDTO);
    //     if (forfaitDTO.getId() != null) {
    //         throw new BadRequestAlertException("A new forfait cannot already have an ID", ENTITY_NAME, "idexists");
    //     }
    //     Instant dateCurrent = Instant.now();
    //     forfaitDTO.setDateUpdate(dateCurrent);
    //     forfaitDTO.setDateInsert(dateCurrent);
    //     ForfaitDTO result = forfaitService.save(forfaitDTO);
    //     return ResponseEntity
    //         .created(new URI("/api/forfait/" + result.getId()))
    //         .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
    //         .body(result);
    // }


    /**
     * {@code POST  /forfait} : Create a new forfait.
     *
     * @param infosforfaitDTO the forfaitDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new forfaitDTO, or with status {@code 400 (Bad Request)} if the forfait has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
  @Transactional
    @PostMapping("/forfait")
    public ResponseEntity<ForfaitDTO> createForfait(@Valid @RequestBody InfosForfaitDTO infosforfaitDTO) throws URISyntaxException {
        log.debug("REST request to save Forfait : {}", infosforfaitDTO);
        if (infosforfaitDTO.getId() != null) {
            throw new BadRequestAlertException("A new forfait cannot already have an ID", ENTITY_NAME, "idexists");
        }
        // Vérif Validité code forfait pour la structure connectée
        if (infosforfaitDTO.getCode() == null) {
            throw new BadRequestAlertException("Code Invalid", ENTITY_NAME, "Veuillez entrer un code valide !");
        } else {
             // Vérif Unicité code forfait pour la structure connectée
         Optional<ForfaitDTO> verifCodeForfaitDTO = forfaitService.findByCode(infosforfaitDTO.getStructureId(), infosforfaitDTO.getCode());
         if (verifCodeForfaitDTO.isPresent()) {
             throw new BadRequestAlertException("Le code '"+infosforfaitDTO.getCode()+"' est déjà utilisé par le forfait : '"+verifCodeForfaitDTO.get().getCode()+"'", ENTITY_NAME, "Le code '"+infosforfaitDTO.getCode()+"' est déjà utilisé par le forfait  : '"+verifCodeForfaitDTO.get().getLibelle()+"'.");
         }
        }

        // Vérif Validité code forfait pour la structure connectée
        if (infosforfaitDTO.getLibelle() == null) {
            throw new BadRequestAlertException("Libelle Invalid", ENTITY_NAME, "Veuillez entrer un Libelle valide !");
        } else{
                 // Vérif Unicité libelle forfait pour la structure connectée
         Optional<ForfaitDTO> verifLibelleForfaitDTO = forfaitService.findByLibelle(infosforfaitDTO.getStructureId(), infosforfaitDTO.getLibelle());
         if (verifLibelleForfaitDTO.isPresent()) {
             throw new BadRequestAlertException("Le libelle '"+infosforfaitDTO.getLibelle()+"' est déjà utilisé  '", ENTITY_NAME, "Le libelle '"+infosforfaitDTO.getLibelle()+"' est déjà utilisé . '");
         }
        }

        if (infosforfaitDTO.getMontant() == null || infosforfaitDTO.getMontant() < 0) {
            throw new BadRequestAlertException("Montant Invalid", ENTITY_NAME, "Le montant saisi est incorret ! ");
        }


        if (infosforfaitDTO.getTaux() == null || infosforfaitDTO.getTaux() < 0 ) {
            throw new BadRequestAlertException("Taux Invalid", ENTITY_NAME, "Le taux saisi est incorret ! ");
        }

        if (infosforfaitDTO.getTicketModerateur() == 0 ) {
            if(infosforfaitDTO.getTaux() != 100)
            {
                throw new BadRequestAlertException("Taux et Ticket Moderateur invalid", ENTITY_NAME, "Ticket Moderateur ou Taux est incorret ! ");
            }
        }
        if (infosforfaitDTO.getTicketModerateur() < 0 ) {
                throw new BadRequestAlertException("Taux et Ticket Moderateur invalid", ENTITY_NAME, "Ticket Moderateur est incorret ! ");
        }

        if (infosforfaitDTO.getTicketModerateur() != 0 ) {
            if(infosforfaitDTO.getTaux() == 100)
            {
                throw new BadRequestAlertException("Taux et Ticket Moderateur invalid", ENTITY_NAME, "Ticket Moderateur ou Taux est incorret ! ");
            }
        }

        if ((infosforfaitDTO.getTicketModerateur() + infosforfaitDTO.getTiersPayant()) != infosforfaitDTO.getMontant() ) {
                throw new BadRequestAlertException("TicketModerateur, TierPayant ou Montant", ENTITY_NAME, "La somme du TicketModerateur et du TiersPayant ne donne pas le montant ! ");
        }

        if (infosforfaitDTO.getPrestationsChoisis().length == 0 ) {
            if(infosforfaitDTO.getMedicamentsChoisis().length == 0)
            {
                throw new BadRequestAlertException("Prestation et Medicament vide ", ENTITY_NAME, "Votre forfait ne peut pas être vide, Ajoutez prestation(s) ou medicament(s) ! ");
            }
        }

        Instant dateCurrent = Instant.now();
        infosforfaitDTO.setDateUpdate(dateCurrent);
        infosforfaitDTO.setDateInsert(dateCurrent);
        ForfaitDTO forfaitDTO = new ForfaitDTO();

        forfaitDTO.setCode(infosforfaitDTO.getCode());
        forfaitDTO.setLibelle(infosforfaitDTO.getLibelle());
        forfaitDTO.setMontant(infosforfaitDTO.getMontant());
        forfaitDTO.setTicketModerateur(infosforfaitDTO.getTicketModerateur());
        forfaitDTO.setTiersPayant(infosforfaitDTO.getTiersPayant());
        forfaitDTO.setStructureId(infosforfaitDTO.getStructureId());
        forfaitDTO.setTypeStructureId(infosforfaitDTO.getTypeStructureId());
        forfaitDTO.setUserInsertId(infosforfaitDTO.getUserUpdateId());
        forfaitDTO.setUserUpdateId(infosforfaitDTO.getUserUpdateId());
        forfaitDTO.setDateInsert(dateCurrent);
        forfaitDTO.setDateUpdate(dateCurrent);
        forfaitDTO.setEtat(infosforfaitDTO.getEtat());
        forfaitDTO.setStatut(infosforfaitDTO.getStatut());
        forfaitDTO.setTaux(infosforfaitDTO.getTaux());
        ForfaitDTO result = forfaitService.save(forfaitDTO);
        ForfaitMedicamentDTO forfaitMedicamentDTO;
        ForfaitPrestationDTO forfaitPrestationDTO;

           /**** Savuegarde des prestations Choisies *****/
        for (int i = 0; i<infosforfaitDTO.getPrestationsChoisis().length; i++){
            forfaitPrestationDTO = new ForfaitPrestationDTO();
            forfaitPrestationDTO.setDateCreation(dateCurrent);
            forfaitPrestationDTO.setForfait(result);
            forfaitPrestationDTO.setPrestationId(infosforfaitDTO.getPrestationsChoisis()[i].getId());
            forfaitPrestationDTO.setEtat(forfaitDTO.getEtat());
            forfaitPrestationDTO.setUserInsertId(forfaitDTO.getUserInsertId());
            forfaitPrestationService.save(forfaitPrestationDTO);
        }


         /**** Savuegarde des medicaments Choisis *****/

        for (int i = 0; i<infosforfaitDTO.getMedicamentsChoisis().length; i++){
            forfaitMedicamentDTO = new ForfaitMedicamentDTO();
            forfaitMedicamentDTO.setDateCreation(dateCurrent);
            forfaitMedicamentDTO.setForfait(result);
            forfaitMedicamentDTO.setMedicamentId(infosforfaitDTO.getMedicamentsChoisis()[i].getId());
            forfaitMedicamentDTO.setEtat(forfaitDTO.getEtat());
            forfaitMedicamentDTO.setUserInsertId(forfaitDTO.getUserInsertId());
            forfaitMedicamentService.save(forfaitMedicamentDTO);
        }





        return ResponseEntity
            .created(new URI("/api/forfait/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * {@code PUT  /forfait/:id} : Updates an existing forfait.
     *
     * @param id the id of the forfaitDTO to save.
     * @param forfaitDTO the forfaitDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated forfaitDTO,
     * or with status {@code 400 (Bad Request)} if the forfaitDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the forfaitDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
  /*  @PutMapping("/forfait/{id}")
    public ResponseEntity<ForfaitDTO> updateForfait(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody ForfaitDTO forfaitDTO
    ) throws URISyntaxException {
        log.debug("REST request to update Forfait : {}, {}", id, forfaitDTO);
        if (forfaitDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, forfaitDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!forfaitRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        ForfaitDTO result = forfaitService.save(forfaitDTO);
        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, forfaitDTO.getId().toString()))
            .body(result);
    }*/

     /**
     * {@code PUT  /forfaits/:id} : Updates an existing forfait.
     *
     * @param id the id of the forfaitDTO to save.
     * @param infosForfaitDto the forfaitDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated forfaitDTO,
     * or with status {@code 400 (Bad Request)} if the forfaitDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the forfaitDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/forfait/{id}")
    public ResponseEntity<ForfaitDTO> updateForfait(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody InfosForfaitDTO infosForfaitDto
    ) throws URISyntaxException {
        log.debug("REST request to update Forfait : {}, {}", id, infosForfaitDto);
        if (infosForfaitDto.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, infosForfaitDto.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }


        // Vérif Validité code forfait pour la structure connectée
        if (infosForfaitDto.getCode() == null) {
            throw new BadRequestAlertException("Code Invalid", ENTITY_NAME, "Veuillez entrer un code valide !");
        }

        // Vérif Validité code forfait pour la structure connectée
        if (infosForfaitDto.getLibelle() == null) {
            throw new BadRequestAlertException("Libelle Invalid", ENTITY_NAME, "Veuillez entrer un Libelle valide !");
        }

        if (infosForfaitDto.getMontant() == null || infosForfaitDto.getMontant() < 0) {
            throw new BadRequestAlertException("Montant Invalid", ENTITY_NAME, "Le montant saisi est incorret ! ");
        }


        if (infosForfaitDto.getTaux() == null || infosForfaitDto.getTaux() < 0 ) {
            throw new BadRequestAlertException("Taux Invalid", ENTITY_NAME, "Le taux saisi est incorret ! ");
        }

        if (infosForfaitDto.getTicketModerateur() == 0 ) {
            if(infosForfaitDto.getTaux() != 100)
            {
                throw new BadRequestAlertException("Taux et Ticket Moderateur invalid", ENTITY_NAME, "Ticket Moderateur ou Taux est incorret ! ");
            }
        }
        if (infosForfaitDto.getTicketModerateur() < 0 ) {
                throw new BadRequestAlertException("Taux et Ticket Moderateur invalid", ENTITY_NAME, "Ticket Moderateur est incorret ! ");
        }

        if (infosForfaitDto.getTicketModerateur() != 0 ) {
            if(infosForfaitDto.getTaux() == 100)
            {
                throw new BadRequestAlertException("Taux et Ticket Moderateur invalid", ENTITY_NAME, "Ticket Moderateur ou Taux est incorret ! ");
            }
        }

        if ((infosForfaitDto.getTicketModerateur() + infosForfaitDto.getTiersPayant()) != infosForfaitDto.getMontant() ) {
                throw new BadRequestAlertException("TicketModerateur, TierPayant ou Montant", ENTITY_NAME, "La somme du TicketModerateur et du TiersPayant ne donne pas le montant ! ");
        }

        if (infosForfaitDto.getPrestationsChoisis().length == 0 ) {
            if(infosForfaitDto.getMedicamentsChoisis().length == 0)
            {
                throw new BadRequestAlertException("Prestation et Medicament vide ", ENTITY_NAME, "Votre forfait ne peut pas être vide, Ajoutez prestation(s) ou medicament(s) ! ");
            }
        }

        /* if (!forfaitRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        } */

        Optional<ForfaitDTO> forfaitDTO = forfaitService.findOne(id);
        if (!forfaitDTO.isPresent()) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        // Vérif Unicité code forfait pour la structure connecté
        Optional<ForfaitDTO> verifCodeForfaitDTO = forfaitService.findByCodeBeforeUpdate(infosForfaitDto.getTypeStructureId(), infosForfaitDto.getId(), infosForfaitDto.getCode());
        if (verifCodeForfaitDTO.isPresent()) {
            throw new BadRequestAlertException("Le code '"+infosForfaitDto.getCode()+"' est déjà utilisé par le Forfait  : '"+verifCodeForfaitDTO.get().getCode()+"'.", ENTITY_NAME, "codeexists");
        }
        /* // Vérif Unicité libelle forfait pour la structure connecté
        Optional<ForfaitDTO> verifLibelleForfaitDTO = forfaitService.findByLibelleBeforeUpdate(infosForfaitDto.getTypeStructureId(), infosForfaitDto.getId(), infosForfaitDto.getLibelle());
        if (verifLibelleForfaitDTO.isPresent()) {
            throw new BadRequestAlertException("Le libellé '"+infosForfaitDto.getLibelle()+"' est déjà utilisé par le Forfait  : '"+verifLibelleForfaitDTO.get().getLibelle()+"'.", ENTITY_NAME, "libelleexists");
        } */
        Instant dateCurrent = Instant.now();
        forfaitDTO.get().setCode(infosForfaitDto.getCode());
        forfaitDTO.get().setLibelle(infosForfaitDto.getLibelle());
        forfaitDTO.get().setUserUpdateId(infosForfaitDto.getUserUpdateId());
        forfaitDTO.get().setDateUpdate(dateCurrent);

        forfaitDTO.get().setMontant(infosForfaitDto.getMontant());
        forfaitDTO.get().setTicketModerateur(infosForfaitDto.getTicketModerateur());
        forfaitDTO.get().setTiersPayant(infosForfaitDto.getTiersPayant());


        // forfaitDTO.get().setEtat(infosforfaitDTO.getEtat());
        forfaitDTO.get().setStatut(infosForfaitDto.getStatut());
        forfaitDTO.get().setTaux(infosForfaitDto.getTaux());

        ForfaitDTO result = forfaitService.save(forfaitDTO.get());

        // Suppression des prestations décocher
        List<ForfaitPrestationDTO> forfaitPrestationDTOs = forfaitPrestationService.getPrestationByForfait(forfaitDTO.get().getId());

        // Suppression des medicaments décocher
        List<ForfaitMedicamentDTO> forfaitMedicamentDTOs = forfaitMedicamentService.getMedicamentByForfait(forfaitDTO.get().getId());
        int temoin = 0;
        for (int i = 0; i < forfaitPrestationDTOs.size(); i++) {

            temoin = 0;
            for (int j = 0; j < infosForfaitDto.getPrestationsChoisis().length; j++) {
                //if (infosForfaitDto.getPrestationsChoisis()[j].getPrestationId() != null) {
                    if (forfaitPrestationDTOs.get(i).getPrestationId().compareTo(infosForfaitDto.getPrestationsChoisis()[j].getPrestationId()) == 0) {
                        temoin = 1;
                        // Mis à jour des informations

                        // forfaitPrestationDTOs.get(i).setTauxCouverture(infosForfaitDto.getPrestationsChoisis()[j].getTauxCouverture());
                        // forfaitPrestationDTOs.get(i).setPlafondActe(infosForfaitDto.getPrestationsChoisis()[j].getPlafondActe());
                        // forfaitPrestationDTOs.get(i).setPlafondParPeriode(infosForfaitDto.getPrestationsChoisis()[j].getPlafondParPeriode());
                        // forfaitPrestationDTOs.get(i).setDureePlafond(infosForfaitDto.getPrestationsChoisis()[j].getDureePlafond());
                        forfaitPrestationService.save(forfaitPrestationDTOs.get(i));
                    }

            }
            if (temoin == 0) {
                forfaitPrestationDTOs.get(i).setEtat(false);
                forfaitPrestationDTOs.get(i).setUserDeleteId(infosForfaitDto.getUserUpdateId());
                forfaitPrestationDTOs.get(i).setDateSuppression(dateCurrent);
                forfaitPrestationService.save(forfaitPrestationDTOs.get(i));
            }
        }

        temoin = 0;
        for (int i = 0; i < forfaitMedicamentDTOs.size(); i++) {

            temoin = 0;
            for (int j = 0; j < infosForfaitDto.getMedicamentsChoisis().length; j++) {
                //if (infosForfaitDto.getPrestationsChoisis()[j].getPrestationId() != null) {
                    if (forfaitMedicamentDTOs.get(i).getMedicamentId().compareTo(infosForfaitDto.getMedicamentsChoisis()[j].getMedicamentId()) == 0) {
                        temoin = 1;
                        // Mis à jour des informations

                        // forfaitPrestationDTOs.get(i).setTauxCouverture(infosForfaitDto.getPrestationsChoisis()[j].getTauxCouverture());
                        // forfaitPrestationDTOs.get(i).setPlafondActe(infosForfaitDto.getPrestationsChoisis()[j].getPlafondActe());
                        // forfaitPrestationDTOs.get(i).setPlafondParPeriode(infosForfaitDto.getPrestationsChoisis()[j].getPlafondParPeriode());
                        // forfaitPrestationDTOs.get(i).setDureePlafond(infosForfaitDto.getPrestationsChoisis()[j].getDureePlafond());
                        forfaitMedicamentService.save(forfaitMedicamentDTOs.get(i));
                    }

            }
            if (temoin == 0) {
                forfaitMedicamentDTOs.get(i).setEtat(false);
                forfaitMedicamentDTOs.get(i).setUserDeleteId(infosForfaitDto.getUserUpdateId());
                forfaitMedicamentDTOs.get(i).setDateSuppression(dateCurrent);
                forfaitMedicamentService.save(forfaitMedicamentDTOs.get(i));
            }
        }

        // Enregistrement des nouvelles prestations
        for (int i = 0; i < infosForfaitDto.getPrestationsChoisis().length; i++) {
            //if (infosForfaitDto.getPrestationsChoisis()[i].getPrestationId() == null) {
                temoin = 0;
                for (int j = 0; j < forfaitPrestationDTOs.size(); j++) {
                    if (forfaitPrestationDTOs.get(j).getPrestationId().compareTo(infosForfaitDto.getPrestationsChoisis()[i].getPrestationId()) == 0) {
                        temoin = 1;
                    }
                }
                if (temoin == 0) {
                    infosForfaitDto.getPrestationsChoisis()[i].setForfait(result);
                    infosForfaitDto.getPrestationsChoisis()[i].setPrestationId(infosForfaitDto.getPrestationsChoisis()[i].getPrestationId());
                    infosForfaitDto.getPrestationsChoisis()[i].setEtat(true);
                    infosForfaitDto.getPrestationsChoisis()[i].setUserInsertId(infosForfaitDto.getUserInsertId());
                    infosForfaitDto.getPrestationsChoisis()[i].setDateCreation(dateCurrent);
                    forfaitPrestationService.save(infosForfaitDto.getPrestationsChoisis()[i]);
                }
            //}

        }

         // Enregistrement des nouveaux medicaments
         for (int i = 0; i < infosForfaitDto.getMedicamentsChoisis().length; i++) {
            //if (infosForfaitDto.getMedicamentsChoisis()[i].getMedicamentId() == null) {
                temoin = 0;
                for (int j = 0; j < forfaitMedicamentDTOs.size(); j++) {
                    if (forfaitMedicamentDTOs.get(j).getMedicamentId().compareTo(infosForfaitDto.getMedicamentsChoisis()[i].getMedicamentId()) == 0) {
                        temoin = 1;
                    }
                }
                if (temoin == 0) {
                    infosForfaitDto.getMedicamentsChoisis()[i].setForfait(result);
                    infosForfaitDto.getMedicamentsChoisis()[i].setMedicamentId(infosForfaitDto.getMedicamentsChoisis()[i].getMedicamentId());
                    infosForfaitDto.getMedicamentsChoisis()[i].setEtat(true);
                    infosForfaitDto.getMedicamentsChoisis()[i].setUserInsertId(infosForfaitDto.getUserInsertId());
                    infosForfaitDto.getMedicamentsChoisis()[i].setDateCreation(dateCurrent);
                    forfaitMedicamentService.save(infosForfaitDto.getMedicamentsChoisis()[i]);
                }
            //}

        }
        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, forfaitDTO.get().getId().toString()))
            .body(result);
    }





    /**
     * {@code PUT  /forfait/:id} : Updates an existing forfait.
     *
     * @param id the id of the forfaitDTO to save.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated forfaitDTO,
     * or with status {@code 400 (Bad Request)} if the forfaitDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the forfaitDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/Supforfait/{id}")
    public ResponseEntity<ForfaitDTO> modifierForfait(
        @PathVariable(value = "id", required = false) final Long id
    ) throws URISyntaxException {
        Optional<ForfaitDTO> forfaitDTO = forfaitService.findOne(id);
        log.debug("REST request to update Forfait : {}, {}", id, forfaitDTO);
        if (forfaitDTO.get().getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, forfaitDTO.get().getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!forfaitRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        if(forfaitDTO.get().getEtat()) {
            forfaitDTO.get().setEtat(false);
        }

        ForfaitDTO result = forfaitService.save(forfaitDTO.get());
        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, forfaitDTO.get().getId().toString()))
            .body(result);
    }

    /**
     * {@code PATCH  /forfait/:id} : Partial updates given fields of an existing forfait, field will ignore if it is null
     *
     * @param id the id of the forfaitDTO to save.
     * @param forfaitDTO the forfaitDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated forfaitDTO,
     * or with status {@code 400 (Bad Request)} if the forfaitDTO is not valid,
     * or with status {@code 404 (Not Found)} if the forfaitDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the forfaitDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/forfait/{id}", consumes = "application/merge-patch+json")
    public ResponseEntity<ForfaitDTO> partialUpdateForfait(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody ForfaitDTO forfaitDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update Forfait partially : {}, {}", id, forfaitDTO);
        if (forfaitDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, forfaitDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!forfaitRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<ForfaitDTO> result = forfaitService.partialUpdate(forfaitDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, forfaitDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /forfait} : get all the forfait.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of forfait in body.
     */
    @GetMapping("/forfait")
    public ResponseEntity<List<ForfaitDTO>> getAllForfait(Pageable pageable) {
        log.debug("REST request to get a page of Forfait");
        Page<ForfaitDTO> page = forfaitService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

     /**
     * {@code GET  /forfait} : get all the forfait.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of forfait in body.
     */
    @GetMapping("/forfait/assureurs")
    public ResponseEntity<List<ForfaitDTO>> getAllForfaits(Long structureId ,Pageable pageable) {
        log.debug("REST request to get a page of Forfait");
        Page<ForfaitDTO> page = forfaitService.findAlls(structureId,pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /forfait} : get all the forfait.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of forfait in body.
     */
    @GetMapping("/forfait/structure")
    public ResponseEntity<List<ForfaitDTO>> findForfaitByStructure(Long structureId ,Pageable pageable) {
        log.debug("REST request to get a page of Forfait");
        Page<ForfaitDTO> page = forfaitService.findForfaitByStructure(structureId,pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }



    /**
     * {@code GET  /forfait/:id} : get the "id" forfait.
     *
     * @param id the id of the forfaitDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the forfaitDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/forfait/{id}")
    public ResponseEntity<ForfaitDTO> getForfait(@PathVariable Long id) {
        log.debug("REST request to get Forfait : {}", id);
        Optional<ForfaitDTO> forfaitDTO = forfaitService.findOne(id);
        return ResponseUtil.wrapOrNotFound(forfaitDTO);
    }

    /**
     * {@code DELETE  /forfait/:id} : delete the "id" forfait.
     *
     * @param id the id of the forfaitDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/forfait/{id}")
    public ResponseEntity<Void> deleteForfait(@PathVariable Long id) {
        log.debug("REST request to delete Forfait : {}", id);
        forfaitService.delete(id);
        return ResponseEntity
            .noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }

    /**
     * POST  /forfaits/ids : get all the Forfait by forfaitIds.
     *
     * @param criteresRecherche  criteresRecherche
     * @return the ResponseEntity with status 200 (OK) and the list of Forfait in body
     */
    @PostMapping("/forfaits/ids")
    public List<ForfaitDTO> getForfaitByIds(@RequestBody CriteresRechercheForfaitDto criteresRecherche) throws URISyntaxException {
        log.debug("////////////////////////////////////////////////////////////////////criteresRechercheForfait:{}",criteresRecherche);
        List<Long> forfaitIds = criteresRecherche.getForfaitIds();
        log.debug("REST request to get Prestataires  by forfaitIds : {} ", forfaitIds);
        return forfaitService.getForfaitsByIds(forfaitIds);
    }

     /**
     * GET  /forfaits/libelle : get all the forfait by libelle.
     *
     * @param libelle
     * @return the ResponseEntity with status 200 (OK) and the list of forfaits in body
     */
    @GetMapping("/forfaits/libelle")
    public ForfaitListDTO getForfaitsByLibelle( @RequestParam(value = "libelle") String libelle) {
        log.debug("REST request to get List of Forfaits by Libelle : {}", libelle);

        List<ForfaitDTO> forfaits = forfaitService.getForfaitsByLibelle(libelle);
        ForfaitListDTO forfaitListDTO =new ForfaitListDTO();
        forfaitListDTO.setForfaits(forfaits);
        return forfaitListDTO;
    }
}
