package sn.cmu.udam.service;

import java.time.Instant;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

import java.time.format.DateTimeFormatter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.cmu.udam.domain.Adhesion;
import sn.cmu.udam.repository.AdhesionRepository;
import sn.cmu.udam.service.dto.AdhesionBenefDto;
import sn.cmu.udam.service.dto.AdhesionCotisationDto;
import sn.cmu.udam.service.dto.AdhesionDTO;
import sn.cmu.udam.service.dto.GroupeDTO;
import sn.cmu.udam.service.mapper.AdhesionMapper;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;

import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import org.springframework.web.util.UriComponentsBuilder;
import java.util.Base64;

import sn.cmu.udam.config.ApplicationProperties;
import sn.cmu.udam.domain.Adhesion;
import sn.cmu.udam.domain.Convention;
import sn.cmu.udam.domain.enumeration.Sexe;
import sn.cmu.udam.repository.AdhesionRepository;
import sn.cmu.udam.security.jwt.TokenProvider;
import sn.cmu.udam.service.*;
import sn.cmu.udam.service.dto.*;
import sn.cmu.udam.web.rest.errors.BadRequestAlertException;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;


import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.ZonedDateTime;
import java.time.LocalDate;

import java.time.ZoneId;
import java.util.Date;


/**
 * Service Implementation for managing {@link Adhesion}.
 */
@Service
@Transactional
public class AdhesionService {

    private final Logger log = LoggerFactory.getLogger(AdhesionService.class);

    private final AdhesionRepository adhesionRepository;

    private final AdhesionMapper adhesionMapper;

  /*  @Autowired
    private RestTemplate restTemplate;*/


    private final String AUTH_URL = "https://www.dgas-sn.org:9130/authenticate";
    private final String DATA_URL = "https://www.dgas-sn.org:9130";

    public AdhesionService(AdhesionRepository adhesionRepository, AdhesionMapper adhesionMapper) {
        this.adhesionRepository = adhesionRepository;
        this.adhesionMapper = adhesionMapper;

    }

    /**
     * Save a adhesion.
     *
     * @param adhesionDTO the entity to save.
     * @return the persisted entity.
     */
    public AdhesionDTO save(AdhesionDTO adhesionDTO) {
        Adhesion adhesion = adhesionMapper.toEntity(adhesionDTO);
        adhesion = adhesionRepository.save(adhesion);
        return adhesionMapper.toDto(adhesion);
    }

    /**
     * Partially update a adhesion.
     *
     * @param adhesionDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<AdhesionDTO> partialUpdate(AdhesionDTO adhesionDTO) {
        log.debug("Request to partially update Adhesion : {}", adhesionDTO);

        return adhesionRepository
                .findById(adhesionDTO.getId())
                .map(
                        existingAdhesion -> {
                            adhesionMapper.partialUpdate(existingAdhesion, adhesionDTO);
                            return existingAdhesion;
                        })
                .map(adhesionRepository::save)
                .map(adhesionMapper::toDto);
    }

    /**
     * Get all the adhesions.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<AdhesionDTO> findAllFamille(Pageable pageable) {
        log.debug("Request to get all Adhesions");
        return adhesionRepository.findAllFamille(pageable).map(adhesionMapper::toDto);
    }


    @Transactional(readOnly = true)
    public Page<AdhesionDTO> getAdhesionByRegion(Long regionId  , Pageable pageable) {
        log.debug("Request to get all Adhesions");
        return adhesionRepository.getAdhesionByRegion(regionId , pageable).map(adhesionMapper::toDto);
    }

    @Transactional(readOnly = true)
    public Page<AdhesionDTO> findAllFamilleByStructureId(Long id, Pageable pageable) {
        log.debug("Request to get all Adhesions");
        return adhesionRepository.findAllFamilleByStructureId(id, pageable).map(adhesionMapper::toDto);
    }

    /**
     * Get all the adhesions.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<AdhesionDTO> findAll(Pageable pageable) {
        log.debug("Request to get all Adhesions");
        return adhesionRepository.findAll(pageable).map(adhesionMapper::toDto);
    }

    /**
     * Get all the adhesions.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<AdhesionDTO> findAllGroupe(Pageable pageable) {
        log.debug("Request to get all Adhesions");
        return adhesionRepository.findAllGroupe(pageable).map(adhesionMapper::toDto);
    }

    @Transactional(readOnly = true)
    public Page<AdhesionDTO> findAllGroupeByStructureId(Long id, Pageable pageable) {
        log.debug("Request to get all Adhesions");
        return adhesionRepository.findAllGroupeByStructureId(id, pageable).map(adhesionMapper::toDto);
    }

    /**
     * Get all the adhesions.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<AdhesionDTO> findAllVillage(Pageable pageable) {
        log.debug("Request to get all Adhesions");
        return adhesionRepository.findAllVillage(pageable).map(adhesionMapper::toDto);
    }

    /**
     * Get all the adhesions.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */

    /*
     * @Transactional(readOnly = true)
     * public List<AdhesionCotisationDto> findAlladhesionCotise(Long structureId,
     * LocalDate today) {
     * log.debug("Request to get all Adhesions");
     * return adhesionRepository.findAlladhesionCotise(structureId, today);
     * }
     */

    /*
     * @Transactional(readOnly = true)
     * public Page<AdhesionCotisationDto> findAlladhesionCotise(Long structureId,
     * LocalDate today,
     * Pageable pageable) {
     * log.debug("Request to get all Adhesions");
     * return adhesionRepository.findAlladhesionCotise(structureId, today,
     * pageable);
     * }
     */

    /**
     * Get page adhesionPersonneMorale by multi-critères
     *
     * @param groupeId
     * @param pageable
     */
    public Page<AdhesionDTO> findByMultiCriteres(Long groupeId, Pageable pageable) {
        return adhesionRepository.findByMultiCriteres(groupeId, pageable).map(adhesionMapper::toDto);
    }

    /**
     * Get one adhesion by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<AdhesionDTO> findOne(Long id) {
        log.debug("Request to get Adhesion : {}", id);
        return adhesionRepository.findById(id).map(adhesionMapper::toDto);
    }

    /**
     * Delete the adhesion by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        log.debug("Request to delete Adhesion : {}", id);
        adhesionRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public Page<AdhesionDTO> findAdhesionByDenomination(Long structureId, String denomination, String dateAdhesion,
            Pageable pageable) {
        log.debug("Request to get list type groupes By motCles ");

        return adhesionRepository.findAdhesionByDenomination(structureId, denomination, dateAdhesion, pageable)
                .map(adhesionMapper::toDto);
    }


    @Transactional(readOnly = true)
    public Page<AdhesionDTO> findAdhesionByDenominationAndRegion(Long structureId, String denomination, String dateAdhesion,
                                                       Long regionId, Pageable pageable) {
        log.debug("Request to get list type groupes By motCles ");

        return adhesionRepository.findAdhesionByDenominationAndRegion( denomination, dateAdhesion,regionId, pageable)
            .map(adhesionMapper::toDto);
    }

    @Transactional(readOnly = true)
    public Optional<AdhesionDTO> findAdhesionByGroupe(GroupeDTO groupe) {
        log.debug("Request to get adhesion By Groupe : {}", groupe);
        return adhesionRepository.findByGroupe(groupe).map(adhesionMapper::toDto);
    }

    // ---------------------------------- Méthodes pour la facturation de l'UDAM au
    // niveau de SITFAC ----------------------------------------------------- //

    // get adhesion by bénef et structure

    /**
     * Get the adhesion By beneficiaire and Assureur.
     *
     * @param beneficiaireId ,structureId
     * @return the entitie
     */

    /*
     * @Transactional(readOnly = true)
     * public Optional<AdhesionBenefDto> findByBeneficiaireAndStructure(Long
     * beneficiaireId, Long structureId) {
     * log.debug("Request to get adhesion By Titulaire and Assure");
     * return
     * adhesionRepository.findAdhesionByBeneficiaireAndStructure(beneficiaireId,
     * structureId);
     *
     * }
     */

    /**
     * Get the adhesion Type family .
     *
     * @param structureId
     * @return the entitie
     */

    @Transactional(readOnly = true)
    public List<Adhesion> findFamilleAdhesion(Long structureId) {
        return adhesionRepository.familleAdhesion(structureId);
    }

    /**
     * Get the adhesion Type groupe .
     *
     * @param structureId
     * @return the entitie
     */

    @Transactional(readOnly = true)
    public List<Adhesion> findGroupeAdhesion(Long structureId) {
        return adhesionRepository.groupeAdhesion(structureId);
    }

    /**
     * Get the adhesion Type village.
     *
     * @param structureId
     * @return the entitie
     */

    @Transactional(readOnly = true)
    public List<Adhesion> findVillageAdhesion(Long structureId) {
        return adhesionRepository.villageAdhesion(structureId);
    }

    @Transactional(readOnly = true)
    public List<AdhesionDTO> findAdhesionByStructureId(Long structureId) {
        return adhesionRepository.findAdhesionByStructureId(structureId).stream()
                .map(adhesionMapper::toDto)
                .collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     * Get the adhesion Type village.
     *
     * @param structureId
     * @return the entitie
     */

    @Transactional(readOnly = true)
    public List<Adhesion> adhesionSynchronisation(Long structureId) {
        return adhesionRepository.adhesionSynchronisation(structureId);
    }

    /**
     * Get all adhsion Famille.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */

    @Transactional(readOnly = true)
    public Long nbAdhesionFamilleFiltre(Long structureId, Instant dateDebut, Instant dateFin) {
        log.debug("Request to get all Beneficiaires à jour");
        return adhesionRepository.nbAdhesionFamilleFiltre(structureId, dateDebut, dateFin);
    }

    /**
     * Get all adhsion.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */

    @Transactional(readOnly = true)
    public Long nbAdhesionFiltre(Instant dateDebut, Instant dateFin) {
        log.debug("Request to get all Beneficiaires à jour");
        return adhesionRepository.nbAdhesionFiltre(dateDebut, dateFin);
    }

    /**
     * Get all adhsion Groupe.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */

    @Transactional(readOnly = true)
    public Long nbAdhesionGroupeFiltre(Long structureId, Instant dateDebut, Instant dateFin) {
        log.debug("Request to get all Beneficiaires à jour");
        return adhesionRepository.nbAdhesionGroupeFiltre(structureId, dateDebut, dateFin);
    }

    //venant de la DGAIS


}
