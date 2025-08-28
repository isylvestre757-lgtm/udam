package sn.cmu.udam.web.rest;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

//import io.github.jhipster.web.util.ResponseUtil;
import sn.cmu.udam.service.ParrainService;
import sn.cmu.udam.service.dto.ParrainDTO;
import sn.cmu.udam.service.dto.SunuCmuResponseDTO;
import sn.cmu.udam.web.rest.errors.BadRequestAlertException;
import sn.cmu.udam.web.rest.util.HeaderUtil;
import sn.cmu.udam.web.rest.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing Parrain.
 */
@RestController
@RequestMapping("/api")
public class ParrainResource {

    private final Logger log = LoggerFactory.getLogger(ParrainResource.class);

    private static final String ENTITY_NAME = "udamParrain";

    private final ParrainService parrainService;

    public ParrainResource(ParrainService parrainService) {
        this.parrainService = parrainService;
    }

    /**
     * POST  /parrains : Create a new parrain.
     *
     * @param parrainDTO the parrainDTO to create
     * @return the ResponseEntity with status 201 (Created) and with body the new parrainDTO, or with status 400 (Bad Request) if the parrain has already an ID
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */

   /* @PostMapping("/parrains")
    public ResponseEntity<ParrainDTO> createParrain(@RequestBody ParrainDTO parrainDTO) throws URISyntaxException {
        log.debug("REST request to save Parrain : {}", parrainDTO);
        if (parrainDTO.getId() != null) {
            throw new BadRequestAlertException("A new parrain cannot already have an ID", ENTITY_NAME, "idexists");
        }
        ParrainDTO result = parrainService.save(parrainDTO);
        return ResponseEntity.created(new URI("/api/parrains/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME, result.getId().toString()))
            .body(result);
    }*/

    /**
     * PUT  /parrains : Updates an existing parrain.
     *
     * @param parrainDTO the parrainDTO to update
     * @return the ResponseEntity with status 200 (OK) and with body the updated parrainDTO,
     * or with status 400 (Bad Request) if the parrainDTO is not valid,
     * or with status 500 (Internal Server Error) if the parrainDTO couldn't be updated
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
  /*  @PutMapping("/parrains")
    public ResponseEntity<ParrainDTO> updateParrain(@RequestBody ParrainDTO parrainDTO) throws URISyntaxException {
        log.debug("REST request to update Parrain : {}", parrainDTO);
        if (parrainDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        ParrainDTO result = parrainService.save(parrainDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(ENTITY_NAME, parrainDTO.getId().toString()))
            .body(result);
    }*/

    /**
     * GET  /parrains : get all the parrains.
     *
     * @param pageable the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of parrains in body
     */
    @GetMapping("/parrains")
    public ResponseEntity<List<ParrainDTO>> getAllParrains(Pageable pageable) {
        log.debug("REST request to get a page of Parrains");
        Page<ParrainDTO> page = parrainService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/parrains");
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * GET  /parrains/:id : get the "id" parrain.
     *
     * @param id the id of the parrainDTO to retrieve
     * @return the ResponseEntity with status 200 (OK) and with body the parrainDTO, or with status 404 (Not Found)
     */
    @GetMapping("/parrains/{id}")
    public ResponseEntity<ParrainDTO> getParrain(@PathVariable Long id) {
        log.debug("REST request to get Parrain : {}", id);
        Optional<ParrainDTO> parrainDTO = parrainService.findOne(id);
        return ResponseUtil.wrapOrNotFound(parrainDTO);
    }

    /**
     * DELETE  /parrains/:id : delete the "id" parrain.
     *
     * @param id the id of the parrainDTO to delete
     * @return the ResponseEntity with status 200 (OK)
     */
    @DeleteMapping("/parrains/{id}")
    public ResponseEntity<Void> deleteParrain(@PathVariable Long id) {
        log.debug("REST request to delete Parrain : {}", id);
        parrainService.delete(id);
        return ResponseEntity.ok().headers(HeaderUtil.createEntityDeletionAlert(ENTITY_NAME, id.toString())).build();
    }


    /**
     * POST  /parrain : Create a new parrain.
     *
     * @param parrainDTO the parrainDTO to create
     * @return the ResponseEntity with status 201 (Created) and with body the new parrainDTO, or with status 400 (Bad Request) if the parrain has already an ID
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PostMapping("/parrain")
    public ResponseEntity<SunuCmuResponseDTO> createParrainSunuCmu(@RequestBody ParrainDTO parrainDTO) {
        log.debug("REST request to save Parrain : {}", parrainDTO);
        if (parrainDTO.getId() != null) {
            throw new BadRequestAlertException("A new parrain cannot already have an ID", ENTITY_NAME, "idexists");
        }

        SunuCmuResponseDTO sunuCmuResponseDTO=new SunuCmuResponseDTO();



        if(parrainDTO.getPrenom()==null || parrainDTO.getPrenom().trim().equalsIgnoreCase(""))
        {

        		sunuCmuResponseDTO.setReturnCode(104);
				sunuCmuResponseDTO.setReturnMsgSystem("Champ prenom null.");
				sunuCmuResponseDTO.setReturnMsgUser("Le champ prenom n'est pas renseigné.");
				 return new ResponseEntity<>(sunuCmuResponseDTO,HttpStatus.PRECONDITION_FAILED);
        }

        if(parrainDTO.getNom()==null || parrainDTO.getNom().trim().equalsIgnoreCase(""))
        {

        		sunuCmuResponseDTO.setReturnCode(105);
				sunuCmuResponseDTO.setReturnMsgSystem("Champ nom null.");
				sunuCmuResponseDTO.setReturnMsgUser("Le champ nom n'est pas renseigné.");
				 return new ResponseEntity<>(sunuCmuResponseDTO,HttpStatus.PRECONDITION_FAILED);
        }

        if(parrainDTO.getTelephone()==null || parrainDTO.getTelephone().trim().equalsIgnoreCase(""))
        {

        		sunuCmuResponseDTO.setReturnCode(106);
				sunuCmuResponseDTO.setReturnMsgSystem("Champ telephone null");
				sunuCmuResponseDTO.setReturnMsgUser("Le champ telephone n'est pas renseigné.");
				 return new ResponseEntity<>(sunuCmuResponseDTO,HttpStatus.PRECONDITION_FAILED);
        }

        try {
        	parrainDTO.setDateInscription(Instant.now());
        	parrainDTO = parrainService.save(parrainDTO);
        	sunuCmuResponseDTO.setReturnCode(0);
        	sunuCmuResponseDTO.setReturnMsgUser("Un parrain a été crée avec succès !");
        	sunuCmuResponseDTO.setReturnMsgSystem("A new parrain was created");

			return ResponseEntity.created(new URI("/api/parrains/" + parrainDTO.getId()))
			    .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME, parrainDTO.getId().toString()))
			    .body(sunuCmuResponseDTO);

		}catch (Exception e) {
			// TODO Auto-generated catch block
			sunuCmuResponseDTO.setReturnCode(99);
			sunuCmuResponseDTO.setReturnMsgSystem(e.getMessage());
			sunuCmuResponseDTO.setReturnMsgUser("Echec de la création du parrain.");
			return ResponseEntity.badRequest()
					.headers(HeaderUtil.createFailureAlert(ENTITY_NAME, "", e.getMessage()))
				    .body(sunuCmuResponseDTO);
		}




    }
}
