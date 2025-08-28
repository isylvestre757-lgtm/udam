package sn.cmu.udam.web.rest;
import sn.cmu.udam.service.BeneficiaireRejetService;
import sn.cmu.udam.service.BeneficiaireService;
import sn.cmu.udam.web.rest.errors.BadRequestAlertException;
import sn.cmu.udam.web.rest.util.HeaderUtil;
import sn.cmu.udam.service.dto.BeneficiaireRejetDTO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.net.URISyntaxException;
import java.time.Instant;

import javax.transaction.Transactional;
import javax.validation.Valid;

/**
 * REST controller for managing BeneficiaireRejet.
 */
@RestController
@RequestMapping("/api")
public class BeneficiaireRejetResource {

    private final Logger log = LoggerFactory.getLogger(BeneficiaireRejetResource.class);

    private static final String ENTITY_NAME = "udamBeneficiaireRejet";

    private final BeneficiaireRejetService beneficiaireRejetService;
    private final BeneficiaireService beneficiaireService;

    public BeneficiaireRejetResource(BeneficiaireRejetService beneficiaireRejetService, BeneficiaireService beneficiaireService) {
        this.beneficiaireRejetService = beneficiaireRejetService;
        this.beneficiaireService = beneficiaireService;

    }



    //////////////////////////////// udam benef rejet/////////////////////////////////

    /**
     * POST /beneficiaireRejetUdams : Create a new beneficiaire.
     *
     * @param beneficiaireRejetDTO the beneficiaireRejetDTO to create
     * @return the ResponseEntity with status 201 (Created) and with body the new
     *         beneficiaireRejetDTO, or with status 400 (Bad Request) if the
     *         beneficiaireRejet has already an ID
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PostMapping("/beneficiairecollecte-rejet")
    @Transactional
    public ResponseEntity<BeneficiaireRejetDTO> createBeneficiaireRejetUdam(
        @Valid @RequestBody BeneficiaireRejetDTO inFosBeneficiaireRejetDTO) throws URISyntaxException {
         log.debug("REST request to save inFosBeneficiaireRejetDTO : {}", inFosBeneficiaireRejetDTO);
        if (inFosBeneficiaireRejetDTO.getId() != null) {
            throw new BadRequestAlertException("A new beneficiaire cannot already have an ID",
                ENTITY_NAME, "idexists");
        }
        BeneficiaireRejetDTO beneficiaireRejetDTO = new BeneficiaireRejetDTO();

       // beneficiaireRejetDTO.setCommentaire(this.get()); //FG-xxxx
        beneficiaireRejetDTO.setDateRejet(Instant.now());
        beneficiaireRejetDTO.setCommentaire(inFosBeneficiaireRejetDTO.getCommentaire());
        beneficiaireRejetDTO.setBeneficiaire(inFosBeneficiaireRejetDTO.getBeneficiaire());
        beneficiaireRejetDTO.setMotifRejetBenef(inFosBeneficiaireRejetDTO.getMotifRejetBenef());
        log.debug("REST request to save beneficiaireRejetDTO : {}", beneficiaireRejetDTO);
        beneficiaireRejetDTO.getBeneficiaire().setStatut("REJETE");
        beneficiaireService.save(beneficiaireRejetDTO.getBeneficiaire());
        BeneficiaireRejetDTO resultBeneficiaireRejetDTO = beneficiaireRejetService.save(beneficiaireRejetDTO);
        return ResponseEntity.created(new URI("/api/beneficiaire-rejetUdams/" + resultBeneficiaireRejetDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME, resultBeneficiaireRejetDTO.getId().toString()))
            .body(resultBeneficiaireRejetDTO);
    }


    //////////////////////////// fin ///////////////////////////////////////////////////


}
