package sn.cmu.udam.web.rest;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import javax.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import sn.cmu.udam.domain.Titulaire;
import sn.cmu.udam.service.dto.TitulaireDTO;
import sn.cmu.udam.repository.TitulaireRepository;
import sn.cmu.udam.service.TitulaireService;
import sn.cmu.udam.web.rest.errors.BadRequestAlertException;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link sn.cmu.udam.domain.Titulaire}.
 */
@RestController
@RequestMapping("/api")
public class TitulaireResource {

    private final Logger log = LoggerFactory.getLogger(TitulaireResource.class);

    private final TitulaireService titulaireService;

    private final TitulaireRepository titulaireRepository;

    public TitulaireResource(TitulaireService titulaireService, TitulaireRepository titulaireRepository) {
        this.titulaireService = titulaireService;
        this.titulaireRepository = titulaireRepository;
    }

    /**
     * {@code GET  /titulaires} : get all the titulaires.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of titulaires in body.
     */
    @GetMapping("/titulaires")
    public ResponseEntity<List<Titulaire>> getAllTitulaires(Pageable pageable) {
        log.debug("REST request to get a page of Titulaires");
        Page<Titulaire> page = titulaireService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /titulaires/:id} : get the "id" titulaire.
     *
     * @param id the id of the titulaire to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the titulaire, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/titulaires/{id}")
    public ResponseEntity<Titulaire> getTitulaire(@PathVariable Long id) {
        log.debug("REST request to get Titulaire : {}", id);
        Optional<Titulaire> titulaire = titulaireService.findOne(id);
        return ResponseUtil.wrapOrNotFound(titulaire);
    }

    /**
     * {@code GET  /titulaires/:id} : get the "id" titulaire.
     *
     * @param id the id of the titulaire to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the titulaire, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/titulaires/synchronisation")
    public List<TitulaireDTO> getNbreTitulaire() {
        List<TitulaireDTO> titulaire = titulaireService.nbreTitulaire();
        return titulaire;
    }
}
