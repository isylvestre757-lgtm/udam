package sn.cmu.udam.service;

import java.time.Instant;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.stream.Collectors;

import liquibase.pro.packaged.S;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import sn.cmu.udam.domain.Beneficiaire;
import sn.cmu.udam.domain.Convention;
import sn.cmu.udam.domain.Relation;
import sn.cmu.udam.repository.BeneficiaireRepository;
import sn.cmu.udam.service.dto.*;
import sn.cmu.udam.service.mapper.BeneficiaireMapper;

/**
 * Service Implementation for managing {@link sn.cmu.udam.domain.Beneficiaire}.
 */
@Service
@Transactional
public class BeneficiaireService {

    private final Logger log = LoggerFactory.getLogger(BeneficiaireService.class);

    private final BeneficiaireRepository beneficiaireRepository;
    private final RelationService relationService;

    private final BeneficiaireMapper beneficiaireMapper;

    public BeneficiaireService(BeneficiaireRepository beneficiaireRepository, RelationService relationService,
            BeneficiaireMapper beneficiaireMapper) {
        this.beneficiaireRepository = beneficiaireRepository;
        this.relationService = relationService;
        this.beneficiaireMapper = beneficiaireMapper;
    }

    /**
     * Save a beneficiaire.
     *
     * @param beneficiaireDTO the entity to save.
     * @return the persisted entity.
     */
    public BeneficiaireDTO save(BeneficiaireDTO beneficiaireDTO) {
        log.debug("Request to save Beneficiaire : {}", beneficiaireDTO);
        Beneficiaire beneficiaire = beneficiaireMapper.toEntity(beneficiaireDTO);
        beneficiaire = beneficiaireRepository.save(beneficiaire);
        return beneficiaireMapper.toDto(beneficiaire);
    }

    /**
     * Partially update a beneficiaire.
     *
     * @param beneficiaireDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<BeneficiaireDTO> partialUpdate(BeneficiaireDTO beneficiaireDTO) {
        log.debug("Request to partially update Beneficiaire : {}", beneficiaireDTO);

        return beneficiaireRepository
                .findById(beneficiaireDTO.getId())
                .map(
                        existingBeneficiaire -> {
                            beneficiaireMapper.partialUpdate(existingBeneficiaire, beneficiaireDTO);
                            return existingBeneficiaire;
                        })
                .map(beneficiaireRepository::save)
                .map(beneficiaireMapper::toDto);
    }

    /**
     * Get one beneficiaire by code.
     *
     * @param typeStructureId the id of the structure.
     * @param code            the code of the paquetSoins.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<BeneficiaireDTO> findByCode(String code) {
        return beneficiaireRepository.findByCode(code)
                .map(beneficiaireMapper::toDto);
    }

    /*
     * Get convention.
     *
     * @param structureId,
     *
     * @return the entitie
     */

    @Transactional(readOnly = true)
    public Optional<Convention> findInfosConvBeneficiaireGratuit(Long assureurId,
            Long prestataireId) {
        log.debug(
                "Request to get a Beneficiaire With Cotisation and Convention by structureId and codeAssure  {} - {}",

                assureurId,
                prestataireId);
        return beneficiaireRepository.findInfosConvBeneficiairegratuit(assureurId, prestataireId);
    }

    /**
     * Get all the beneficiaires.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<BeneficiaireDTO> findAll(Pageable pageable) {
        log.debug("Request to get all Beneficiaires");
        return beneficiaireRepository.findAll(pageable).map(beneficiaireMapper::toDto);
    }

    /**
     * Get one beneficiaire by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<BeneficiaireDTO> findOne(Long id) {
        log.debug("Request to get Beneficiaire : {}", id);
        return beneficiaireRepository.findById(id).map(beneficiaireMapper::toDto);
    }

    /**
     * Get List beneficiaire
     *
     * @param beneficiaireIds,trancheDebut,trancheFin
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<Beneficiaire> findInfosByBeneficiaireIdAndTrancheAge(List<Long> beneficiaireIds, LocalDate dateDebut,
            LocalDate dateFin) {
        log.debug("Request to get all beneficiaires By beneficiaireIds and Age : {}-{}", dateDebut, dateFin);
        return beneficiaireRepository.findInfosBybeneficiaireIdAndTrancheAge(beneficiaireIds, dateDebut, dateFin);
    }

    /**
     * Get adherent By titulaire beneficiaire .
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<BeneficiaireDTO> getAdherentByBenef(Long structureId, Long titulaireId) {
        // log.debug("Request to get Beneficiaire : {}", structureId);
        return beneficiaireRepository.getAdherentByBenef(structureId, titulaireId).map(beneficiaireMapper::toDto);
    }

    /**
     * Get page adhesionPersonneMorale by multi-critères
     *
     * @param groupe
     */
    /*
     * public Page<BeneficiaireDTO> findByMultiCriteres(Long groupe, Pageable
     * pageable) {
     * return beneficiaireRepository.findByMultiCriteres(groupe,
     * pageable).map(beneficiaireMapper::toDto);
     * }
     */

    /**
     * Get all the field research.
     *
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<BeneficiaireDTO> recherches(Long structureId, Long adhesionId, String code, String prenom, String nom,
            String numeroPiece,
            Pageable pageable) {
        log.debug("Request to get all beneficiaires");
        if (prenom != null) {
            prenom = prenom.toUpperCase();
        }
        if (nom != null) {
            nom = nom.toUpperCase();
        }
        return beneficiaireRepository.recherches(structureId, adhesionId, code, prenom, nom, numeroPiece, pageable)
                .map(beneficiaireMapper::toDto);
    }

    @Transactional(readOnly = true)
    public Optional<BeneficiaireDTO> getBeneficiaireByAdherent(Long structureId, Long adhesionId) {
        log.debug("Request to get all beneficiaires");
        return beneficiaireRepository.getBeneficiaireByAdherent(structureId, adhesionId)
                .map(beneficiaireMapper::toDto);
    }

    /**
     * Get all the beneficiaires.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */

    /*
     * @Transactional(readOnly = true)
     * public List<BeneficiaireCotisationDto> findAllBeneficiaireCotise(Long
     * structureId, LocalDate today) {
     * log.debug("Request to get all Beneficiaires");
     * return beneficiaireRepository.findAllBeneficiaireCotise(structureId, today);
     * }
     */

    /**
     * Get all the beneficiaires.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */

    @Transactional(readOnly = true)
    public Long getNbreBeneficiaireByAdhesion(Long structureId, Long adhesionId) {
        log.debug("Request to get nb adherent : {},{}", structureId, adhesionId);
        return beneficiaireRepository.getNbreBeneficiaireByAdhesion(structureId, adhesionId);
    }

    @Transactional(readOnly = true)
    public Page<BeneficiaireDTO> getBeneficiaireByAdhesion(Long structureId, Long adhesionId, Pageable pageable) {
        log.debug("Request to get all benef by adhesion : {},{}", structureId, adhesionId);
        return beneficiaireRepository.getBeneficiaireByAdhesion(structureId, adhesionId, pageable)
                .map(beneficiaireMapper::toDto);
    }

    @Transactional(readOnly = true)
    public Page<BeneficiaireDTO> getBeneficiaireByAdhesionId(Long adhesionId, Pageable pageable) {
        return beneficiaireRepository.getBeneficiaireByAdhesionId(adhesionId, pageable).map(beneficiaireMapper::toDto);
    }

    /*
     * @Transactional(readOnly = true)
     * public Page<Beneficiaire> findAllBeneficiaireByAdhesion(Long structureId,
     * Long adhesionId,
     * Pageable pageable) {
     * log.debug("Request to get all Beneficiaires: {},{}", structureId,
     * adhesionId);
     * return beneficiaireRepository.findAllBeneficiaireByAdhesion(structureId,
     * adhesionId, pageable);
     * }
     */

    /**
     * Get all the beneficiaires.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */

    @Transactional(readOnly = true)
    public Long getNbreAdherentByAdhesion(Long structureId, Long adhesionId) {
        log.debug("Request to get nb adherent : {},{}", structureId, adhesionId);
        return beneficiaireRepository.getNbreAdherentByAdhesion(structureId, adhesionId);
    }

    /**
     * Get all the beneficiaires.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */

    @Transactional(readOnly = true)
    public Page<BeneficiaireCotisationAjourDto> findAllBeneficiaireAjour(Long structureId, LocalDate today,
            Pageable pageable) {
        log.debug("Request to get all Beneficiaires à jour");
        return beneficiaireRepository.findAllBeneficiaireAjour(structureId, today, pageable);
    }

    /**
     * Get all the beneficiaires à jour.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */

    @Transactional(readOnly = true)
    public Long nbBeneficiaireAjourFiltre(Long structureId, LocalDate today, Instant dateDebut, Instant dateFin) {
        log.debug("Request to get all Beneficiaires à jour");
        return beneficiaireRepository.nbBeneficiaireAjourFiltre(structureId, today, dateDebut, dateFin);
    }

    /**
     * Get all the beneficiaires.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */

    @Transactional(readOnly = true)
    public Long nbBeneficiaireFiltre(Instant dateDebut, Instant dateFin) {
        log.debug("Request to get all Beneficiaires à jour");
        return beneficiaireRepository.nbBeneficiaireFiltre(dateDebut, dateFin);
    }

    /**
     * Get all the beneficiaires non à jour .
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */

    @Transactional(readOnly = true)
    public Long nbBeneficiaireNonAjourFiltre(Long structureId, Instant dateDebut, Instant dateFin) {
        log.debug("Request to get all Beneficiaires à jour");
        return beneficiaireRepository.nbBeneficiaireNonAjourFiltre(structureId, dateDebut, dateFin);
    }

    private List<BeneficiaireExportDTO> setRelation(List<BeneficiaireExportDTO> list) {
        if (!list.isEmpty()) {
            for (BeneficiaireExportDTO b : list) {
                BeneficiaireDTO ben = new BeneficiaireDTO();

                List<Beneficiaire> l = beneficiaireRepository.findBeneficiaireByCodeAndNom(b.getCode(), b.getNom());

                if (l != null && l.size() > 0) {
                    ben = beneficiaireMapper.toDto(l.get(0));
                } else {
                    ben = null;
                }

                if (ben != null) {
                    if (ben.getRelation() != null) {
                        RelationDTO rel = relationService.findOne(ben.getRelation().getId()).get();
                        if (rel != null) {
                            b.setRelation(rel.getLibelle());
                        } else {
                            b.setRelation(null);
                        }
                    }

                } else {
                    b.setRelation(null);
                }
            }
        }
        return list;
    }

    private List<BeneficiaireAllExportDTO> setRelationAll(List<BeneficiaireAllExportDTO> list) {
        log.debug("Request set relation");

        if (!list.isEmpty()) {
            for (BeneficiaireAllExportDTO b : list) {

                BeneficiaireDTO ben = new BeneficiaireDTO();

                List<Beneficiaire> l = beneficiaireRepository.findBeneficiaireByCodeAndNom(b.getCode(), b.getNom());

                if (l != null && l.size() > 0) {
                    ben = beneficiaireMapper.toDto(l.get(0));
                } else {
                    ben = null;
                }

                log.debug("Request set relation", ben);

                if (ben != null) {
                    if (ben.getRelation() != null) {
                        RelationDTO rel = relationService.findOne(ben.getRelation().getId()).get();
                        if (rel != null) {
                            b.setRelation(rel.getLibelle());
                        } else {
                            b.setRelation(null);
                        }
                    }

                } else {
                    b.setRelation(null);
                }
            }
        }
        return list;
    }

    @Transactional(readOnly = true)
    public List<BeneficiaireExportDTO> findAllBeneficiaireAjourInList(Long structureId, LocalDate today) {
        log.debug("Request to get all Beneficiaires à jour");

        List<Beneficiaire> listBen = beneficiaireRepository.listBenefAJourByInListOpt(structureId, today);
        // Transformer Beneficiaire en BeneficiaireExportDTO en vérifiant les conditions
        List<BeneficiaireExportDTO> list = listBen.stream()
                .map(beneficiaire -> {
                    Date dateAdhesion = (beneficiaire.getAdhesion() != null)
                            ? beneficiaire.getAdhesion().getDateAdhesion()
                            : null;
                    String typeBeneficiaire = (beneficiaire.getTypeBeneficiaire() != null)
                            ? beneficiaire.getTypeBeneficiaire().getLibelle()
                            : null;

                    // Construction de BeneficiaireExportDTO
                    return new BeneficiaireExportDTO(
                            beneficiaire.getCode(),
                            beneficiaire.getNom(),
                            beneficiaire.getPrenom(),
                            typeBeneficiaire,
                            beneficiaire.getNumRNU(),
                            beneficiaire.getSexe(),
                            beneficiaire.getDateNaissance(),
                            beneficiaire.getLieuNaissance(),
                            beneficiaire.getTypePiece(),
                            beneficiaire.getNumeroPiece(),
                            dateAdhesion,
                            beneficiaire.getTelephone(),
                            beneficiaire.getAdherent(),
                            beneficiaire.getDateDebutc(),
                            beneficiaire.getDateFinc(),
                            beneficiaire.getEtat(),
                            beneficiaire.getCommune(),
                            (beneficiaire.getTypeBeneficiaire() != null)
                                    ? beneficiaire.getTypeBeneficiaire().getMontantCotisation()
                                    : null // Vérification pour éviter NullPointerException
                    );
                })
                .collect(Collectors.toList());

        list = setRelation(list);

        return list;
    }

    @Transactional(readOnly = true)
    public Page<BeneficiaireCotisationAjourDto> findAllBeneficiaireAjourByType(Long structureId, LocalDate today,
            String type, Pageable pageable) {
        log.debug("Request to get all Beneficiaires à jour");
        type = type.toUpperCase();
        return beneficiaireRepository.findAllBeneficiaireAjourByType(structureId, today, type, pageable);
    }

    /*
     * @Transactional(readOnly = true)
     * public List<BeneficiaireExportDTO> findAllBeneficiaireAjourByTypeInList(Long
     * structureId, LocalDate today,
     * String type ) {
     * log.debug("Request to get all Beneficiaires à jour");
     * type = type.toUpperCase();
     * List<BeneficiaireExportDTO> list =
     * beneficiaireRepository.findAllBeneficiaireAjourByTypeInList(structureId,
     * today, type);
     * list = setRelation(list);
     * return list;
     * }
     */
    @Transactional(readOnly = true)
    public List<BeneficiaireExportDTO> findAllBeneficiaireAjourByTypeInList(Long structureId, LocalDate today,
            String type) {
        log.debug("Request to get all Beneficiaires à jour");

        type = type.toUpperCase();

        // Récupération des bénéficiaires depuis la base de données
        List<Beneficiaire> listBen = beneficiaireRepository.findAllBeneficiaireAjourByTypeInList(structureId, today,
                type);

        // Transformation en BeneficiaireExportDTO avec vérifications null
        List<BeneficiaireExportDTO> list = listBen.stream()
                .map(beneficiaire -> {
                    Date dateAdhesion = (beneficiaire.getAdhesion() != null)
                            ? beneficiaire.getAdhesion().getDateAdhesion()
                            : null;
                    String typeBeneficiaire = (beneficiaire.getTypeBeneficiaire() != null)
                            ? beneficiaire.getTypeBeneficiaire().getLibelle()
                            : null;
                    Double montantCotisation = (beneficiaire.getTypeBeneficiaire() != null)
                            ? beneficiaire.getTypeBeneficiaire().getMontantCotisation()
                            : null;

                    // Construction de BeneficiaireExportDTO
                    return new BeneficiaireExportDTO(
                            beneficiaire.getCode(),
                            beneficiaire.getNom(),
                            beneficiaire.getPrenom(),
                            typeBeneficiaire,
                            beneficiaire.getNumRNU(),
                            beneficiaire.getSexe(),
                            beneficiaire.getDateNaissance(),
                            beneficiaire.getLieuNaissance(),
                            beneficiaire.getTypePiece(),
                            beneficiaire.getNumeroPiece(),
                            dateAdhesion,
                            beneficiaire.getTelephone(),
                            beneficiaire.getAdherent(),
                            beneficiaire.getDateDebutc(),
                            beneficiaire.getDateFinc(),
                            beneficiaire.getEtat(),
                            beneficiaire.getCommune(),
                            montantCotisation);
                })
                .collect(Collectors.toList());

        // Appliquer d'autres transformations si nécessaire
        list = setRelation(list);

        return list;
    }

    @Transactional(readOnly = true)
    public Page<BeneficiaireCotisationAjourDto> findAllBeneficiaireAjourByMotCle(Long structureId, LocalDate today,
            String motCle, Pageable pageable) {
        log.debug("Request to get all Beneficiaires à jour");
        motCle = motCle.toUpperCase();
        return beneficiaireRepository.findAllBeneficiaireAjourByMotCle(structureId, today, motCle, pageable);
    }

    @Transactional(readOnly = true)
    public List<BeneficiaireExportDTO> findAllBeneficiaireAjourByMotCleInList(Long structureId, LocalDate today,
            String motCle) {
        log.debug("Request to get all Beneficiaires à jour");

        motCle = motCle.toUpperCase();

        // Récupération des bénéficiaires depuis la base de données
        List<Beneficiaire> listBen = beneficiaireRepository.findAllBeneficiaireAjourByMotCleInList(structureId, today,
                motCle);

        List<BeneficiaireExportDTO> list = listBen.stream()
                .map(beneficiaire -> {

                    Date dateAdhesion = (beneficiaire.getAdhesion() != null)
                            ? beneficiaire.getAdhesion().getDateAdhesion()
                            : null;
                    String typeBeneficiaire = (beneficiaire.getTypeBeneficiaire() != null)
                            ? beneficiaire.getTypeBeneficiaire().getLibelle()
                            : null;
                    Double montantCotisation = (beneficiaire.getTypeBeneficiaire() != null)
                            ? beneficiaire.getTypeBeneficiaire().getMontantCotisation()
                            : null;

                    // Construction de BeneficiaireExportDTO
                    return new BeneficiaireExportDTO(
                            beneficiaire.getCode(),
                            beneficiaire.getNom(),
                            beneficiaire.getPrenom(),
                            typeBeneficiaire,
                            beneficiaire.getNumRNU(),
                            beneficiaire.getSexe(),
                            beneficiaire.getDateNaissance(),
                            beneficiaire.getLieuNaissance(),
                            beneficiaire.getTypePiece(),
                            beneficiaire.getNumeroPiece(),
                            dateAdhesion,
                            beneficiaire.getTelephone(),
                            beneficiaire.getAdherent(),
                            beneficiaire.getDateDebutc(),
                            beneficiaire.getDateFinc(),
                            beneficiaire.getEtat(),
                            beneficiaire.getCommune(),
                            montantCotisation);
                })
                .collect(Collectors.toList());

        // Appliquer d'autres transformations si nécessaire
        list = setRelation(list);

        return list;
    }

    @Transactional(readOnly = true)
    public Page<BeneficiaireCotisationAjourDto> findAllBeneficiaireAjourByCommune(Long structureId, LocalDate today,
            String commune, Pageable pageable) {
        log.debug("Request to get all Beneficiaires à jour");
        commune = commune.toUpperCase();
        return beneficiaireRepository.findAllBeneficiaireAjourByCommune(structureId, today, commune, pageable);
    }

    @Transactional(readOnly = true)
    public List<BeneficiaireExportDTO> findAllBeneficiaireAjourByCommuneInList(Long structureId, LocalDate today,
            String commune) {
        log.debug("Request to get all Beneficiaires à jour");

        commune = commune.toUpperCase();

        // Récupération des bénéficiaires depuis la base de données
        List<Beneficiaire> listBen = beneficiaireRepository.findAllBeneficiaireAjourByCommuneInList(structureId, today,
                commune);

        // Transformation en BeneficiaireExportDTO avec gestion des null
        List<BeneficiaireExportDTO> list = listBen.stream()
                .map(beneficiaire -> {

                    Date dateAdhesion = (beneficiaire.getAdhesion() != null)
                            ? beneficiaire.getAdhesion().getDateAdhesion()
                            : null;
                    String typeBeneficiaire = (beneficiaire.getTypeBeneficiaire() != null)
                            ? beneficiaire.getTypeBeneficiaire().getLibelle()
                            : null;
                    Double montantCotisation = (beneficiaire.getTypeBeneficiaire() != null)
                            ? beneficiaire.getTypeBeneficiaire().getMontantCotisation()
                            : null;

                    return new BeneficiaireExportDTO(
                            beneficiaire.getCode(),
                            beneficiaire.getNom(),
                            beneficiaire.getPrenom(),
                            typeBeneficiaire,
                            beneficiaire.getNumRNU(),
                            beneficiaire.getSexe(),
                            beneficiaire.getDateNaissance(),
                            beneficiaire.getLieuNaissance(),
                            beneficiaire.getTypePiece(),
                            beneficiaire.getNumeroPiece(),
                            dateAdhesion,
                            beneficiaire.getTelephone(),
                            beneficiaire.getAdherent(),
                            beneficiaire.getDateDebutc(),
                            beneficiaire.getDateFinc(),
                            beneficiaire.getEtat(),
                            beneficiaire.getCommune(),
                            montantCotisation);
                })
                .collect(Collectors.toList());

        list = setRelation(list);

        return list;
    }

    @Transactional(readOnly = true)
    public Page<BeneficiaireCotisationAjourDto> findAllBeneficiaireAjourByDateDebut(Long structureId, LocalDate today,
            String dateDebut, Pageable pageable) {
        log.debug("Request to get all Beneficiaires à jour");
        LocalDate d = LocalDate.parse(dateDebut);
        return beneficiaireRepository.findAllBeneficiaireAjourByDateDebut(structureId, today, d, pageable);
    }

    @Transactional(readOnly = true)
    public List<BeneficiaireExportDTO> findAllBeneficiaireAjourByDateDebutInList(Long structureId, LocalDate today,
            String dateDebut) {
        log.debug("Request to get all Beneficiaires à jour");

        LocalDate d = LocalDate.parse(dateDebut);

        // Récupération des bénéficiaires depuis la base de données
        List<Beneficiaire> listBen = beneficiaireRepository.findAllBeneficiaireAjourByDateDebutInList(structureId,
                today, d);

        List<BeneficiaireExportDTO> list = listBen.stream()
                .map(beneficiaire -> {
                    // Vérifications null pour éviter NullPointerException
                    Date dateAdhesion = (beneficiaire.getAdhesion() != null)
                            ? beneficiaire.getAdhesion().getDateAdhesion()
                            : null;
                    String typeBeneficiaire = (beneficiaire.getTypeBeneficiaire() != null)
                            ? beneficiaire.getTypeBeneficiaire().getLibelle()
                            : null;
                    Double montantCotisation = (beneficiaire.getTypeBeneficiaire() != null)
                            ? beneficiaire.getTypeBeneficiaire().getMontantCotisation()
                            : null;

                    // Construction de BeneficiaireExportDTO
                    return new BeneficiaireExportDTO(
                            beneficiaire.getCode(),
                            beneficiaire.getNom(),
                            beneficiaire.getPrenom(),
                            typeBeneficiaire,
                            beneficiaire.getNumRNU(),
                            beneficiaire.getSexe(),
                            beneficiaire.getDateNaissance(),
                            beneficiaire.getLieuNaissance(),
                            beneficiaire.getTypePiece(),
                            beneficiaire.getNumeroPiece(),
                            dateAdhesion,
                            beneficiaire.getTelephone(),
                            beneficiaire.getAdherent(),
                            beneficiaire.getDateDebutc(),
                            beneficiaire.getDateFinc(),
                            beneficiaire.getEtat(),
                            beneficiaire.getCommune(),
                            montantCotisation);
                })
                .collect(Collectors.toList());

        // Appliquer d'autres transformations si nécessaire
        list = setRelation(list);

        return list;
    }

    @Transactional(readOnly = true)
    public Page<BeneficiaireCotisationAjourDto> findAllBeneficiaireAjourByDateFin(Long structureId, LocalDate today,
            String dateFin, Pageable pageable) {
        log.debug("Request to get all Beneficiaires à jour");
        LocalDate d = LocalDate.parse(dateFin);
        return beneficiaireRepository.findAllBeneficiaireAjourByDateFin(structureId, today, d, pageable);
    }

    @Transactional(readOnly = true)
    public List<BeneficiaireExportDTO> findAllBeneficiaireAjourByDateFinInList(Long structureId, LocalDate today,
            String dateFin) {
        log.debug("Request to get all Beneficiaires à jour");

        LocalDate d = LocalDate.parse(dateFin);

        // Récupération des bénéficiaires depuis la base de données
        List<Beneficiaire> listBen = beneficiaireRepository.findAllBeneficiaireAjourByDateFinInList(structureId, today,
                d);

        List<BeneficiaireExportDTO> list = listBen.stream()
                .map(beneficiaire -> {
                    Date dateAdhesion = (beneficiaire.getAdhesion() != null)
                            ? beneficiaire.getAdhesion().getDateAdhesion()
                            : null;
                    String typeBeneficiaire = (beneficiaire.getTypeBeneficiaire() != null)
                            ? beneficiaire.getTypeBeneficiaire().getLibelle()
                            : null;
                    Double montantCotisation = (beneficiaire.getTypeBeneficiaire() != null)
                            ? beneficiaire.getTypeBeneficiaire().getMontantCotisation()
                            : null;

                    // Construction de BeneficiaireExportDTO
                    return new BeneficiaireExportDTO(
                            beneficiaire.getCode(),
                            beneficiaire.getNom(),
                            beneficiaire.getPrenom(),
                            typeBeneficiaire,
                            beneficiaire.getNumRNU(),
                            beneficiaire.getSexe(),
                            beneficiaire.getDateNaissance(),
                            beneficiaire.getLieuNaissance(),
                            beneficiaire.getTypePiece(),
                            beneficiaire.getNumeroPiece(),
                            dateAdhesion,
                            beneficiaire.getTelephone(),
                            beneficiaire.getAdherent(),
                            beneficiaire.getDateDebutc(),
                            beneficiaire.getDateFinc(),
                            beneficiaire.getEtat(),
                            beneficiaire.getCommune(),
                            montantCotisation);
                })
                .collect(Collectors.toList());

        list = setRelation(list);

        return list;
    }

    @Transactional(readOnly = true)
    public Page<BeneficiaireCotisationAjourDto> findAllBeneficiaireAjourByMulticritere(Long structureId,
            LocalDate today, String motcle, String type, String commune, String datedebut, String dateFin,
            Pageable pageable) {
        log.debug("Request to get search all Beneficiaires à jour by multicritere : ");
        LocalDate db = null;
        LocalDate df = null;
        if (!datedebut.isEmpty()) {
            db = LocalDate.parse(datedebut);
        }
        if (!dateFin.isEmpty()) {
            df = LocalDate.parse(dateFin);
        }
        // motcle = motcle.toUpperCase();

        /*
         * if (motcle == null ){ motcle = "";}
         * if (type == null){ type = "";}
         * if (commune == null){ commune = "";}
         */

        return beneficiaireRepository.findAllBeneficiaireAjourMultiCritere(
                structureId, today, motcle, type,
                commune, db, df, pageable);
    }

    @Transactional(readOnly = true)
    public Page<BeneficiaireCotisationAjourDto> findAllBeneficiaireAjourByMulticritereRegion(
            Long structureId,
            LocalDate today,
            String motcle,
            String type,
            String commune,
            Long region,
            Long departement,
            String datedebut,
            String dateFin,
            Pageable pageable) {

        log.debug("Request to search beneficiaries with criteria - structureId: {}, region: {}, departement: {}",
                structureId, region, departement);

        try {
            // Handle date parsing with null safety
            LocalDate db = StringUtils.hasText(datedebut) ? LocalDate.parse(datedebut) : null;
            LocalDate df = StringUtils.hasText(dateFin) ? LocalDate.parse(dateFin) : null;

            // Normalize search strings
            String normalizedMotCle = (StringUtils.hasText(motcle)) ? motcle.trim() : null;
            String normalizedType = StringUtils.hasText(type) ? type.trim() : null;
            String normalizedCommune = StringUtils.hasText(commune) ? commune.trim() : null;

            return beneficiaireRepository.findAllBeneficiaireAjourMultiCritereRegion(
                    structureId,
                    today,
                    normalizedMotCle,
                    normalizedType,
                    normalizedCommune,
                    region,
                    departement,
                    db,
                    df,
                    pageable);

        } catch (DateTimeParseException e) {
            log.error("Invalid date format - datedebut: {}, dateFin: {}", datedebut, dateFin, e);
            throw new IllegalArgumentException("Invalid date format. Expected format: yyyy-MM-dd");
        } catch (Exception e) {
            log.error("Error searching beneficiaries", e);
            throw new DataAccessException("Failed to search beneficiaries") {
            };
        }
    }

    /*
     * @Transactional(readOnly = true)
     * public List<BeneficiaireExportDTO>
     * findAllBeneficiaireAjourByMulticritereInList(Long structureId, LocalDate
     * today, String motcle , String type , String commune , String datedebut ,
     * String dateFin) {
     * log.debug("Request to get search all Beneficiaires à jour by multicritere : "
     * );
     * LocalDate db = null;
     * LocalDate df = null;
     * if (!datedebut.isEmpty()){
     * db = LocalDate.parse(datedebut);
     * }
     * if (!dateFin.isEmpty()){
     * df = LocalDate.parse(dateFin);
     * }
     * 
     * List<BeneficiaireExportDTO> list =
     * beneficiaireRepository.findAllBeneficiaireAjourMultiCritereInList(
     * structureId, today, motcle,type,
     * commune, db, df);
     * list = setRelation(list);
     * return list ;
     * }
     */

    @Transactional(readOnly = true)
    public List<BeneficiaireExportDTO> findAllBeneficiaireAjourByMulticritereInList(
            Long structureId, LocalDate today, String motcle, String type,
            String commune, String datedebut, String dateFin) {

        log.debug("Request to get Beneficiaires à jour by multicritère");

        LocalDate db = (datedebut != null && !datedebut.isEmpty()) ? LocalDate.parse(datedebut) : null;
        LocalDate df = (dateFin != null && !dateFin.isEmpty()) ? LocalDate.parse(dateFin) : null;

        List<Beneficiaire> listBen = beneficiaireRepository.findAllBeneficiaireAjourMultiCritereInList(
                structureId, today, motcle != null ? motcle.toUpperCase() : null,
                type != null ? type.toUpperCase() : null,
                commune != null ? commune.toUpperCase() : null,
                db, df);

        // Transformation en BeneficiaireExportDTO avec gestion des null
        List<BeneficiaireExportDTO> list = listBen.stream()
                .map(beneficiaire -> {
                    Date dateAdhesion = (beneficiaire.getAdhesion() != null)
                            ? beneficiaire.getAdhesion().getDateAdhesion()
                            : null;
                    String typeBeneficiaire = (beneficiaire.getTypeBeneficiaire() != null)
                            ? beneficiaire.getTypeBeneficiaire().getLibelle()
                            : null;
                    Double montantCotisation = (beneficiaire.getTypeBeneficiaire() != null)
                            ? beneficiaire.getTypeBeneficiaire().getMontantCotisation()
                            : null;

                    // Construction de BeneficiaireExportDTO
                    return new BeneficiaireExportDTO(
                            beneficiaire.getCode(),
                            beneficiaire.getNom(),
                            beneficiaire.getPrenom(),
                            typeBeneficiaire,
                            beneficiaire.getNumRNU(),
                            beneficiaire.getSexe(),
                            beneficiaire.getDateNaissance(),
                            beneficiaire.getLieuNaissance(),
                            beneficiaire.getTypePiece(),
                            beneficiaire.getNumeroPiece(),
                            dateAdhesion,
                            beneficiaire.getTelephone(),
                            beneficiaire.getAdherent(),
                            beneficiaire.getDateDebutc(),
                            beneficiaire.getDateFinc(),
                            beneficiaire.getEtat(),
                            beneficiaire.getCommune(),
                            montantCotisation);
                })
                .collect(Collectors.toList());

        list = setRelation(list);

        return list;
    }

    /**
     * Get all the beneficiaires.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */

    @Transactional(readOnly = true)
    public Page<BeneficiaireDTO> findAllBeneficiaireNonAjour(Long structureId, Pageable pageable) {
        log.debug("Request to get all Beneficiaires");
        return beneficiaireRepository.findAllBeneficiaireNonAjour(structureId, pageable).map(beneficiaireMapper::toDto);
    }

    @Transactional(readOnly = true)
    public Page<BeneficiaireDTO> searchBeneficiaireNonAjourByType(Long structureId, String type, Pageable pageable) {
        log.debug("Request to get all Beneficiaires");
        return beneficiaireRepository.searchBeneficiaireNonAjourByType(structureId, type, pageable)
                .map(beneficiaireMapper::toDto);
    }

    @Transactional(readOnly = true)
    public Page<BeneficiaireDTO> searchBeneficiaireNonAjourByCommune(Long structureId, String commune,
            Pageable pageable) {
        log.debug("Request to get all Beneficiaires");
        return beneficiaireRepository.searchBeneficiaireNonAjourByCommune(structureId, commune, pageable)
                .map(beneficiaireMapper::toDto);
    }

    @Transactional(readOnly = true)
    public Page<BeneficiaireDTO> searchBeneficiaireNonAjourByMotCle(Long structureId, String motCle,
            Pageable pageable) {
        log.debug("Request to get all Beneficiaires");
        return beneficiaireRepository.searchBeneficiaireNonAjourByMotCle(structureId, motCle, pageable)
                .map(beneficiaireMapper::toDto);
    }

    @Transactional(readOnly = true)
    public Page<BeneficiaireDTO> searchBeneficiaireNonAjourByMulticritere(Long structureId, String motCle, String type,
            String commune, Pageable pageable) {
        log.debug("Request to get all Beneficiaires");
        return beneficiaireRepository
                .searchBeneficiaireNonAjourMultiCritere(structureId, motCle, type, commune, pageable)
                .map(beneficiaireMapper::toDto);
    }

    @Transactional(readOnly = true)
    public Page<BeneficiaireDTO> searchBeneficiaireNonAjourByMulticritereRegion(Long structureId, String motCle,
            String type, String commune, Long region, Long departement, Pageable pageable) {
        log.debug("Request to get all Beneficiaires");
        return beneficiaireRepository.searchBeneficiaireNonAjourMultiCritereRegion(structureId, motCle, type, commune,
                region, departement, pageable).map(beneficiaireMapper::toDto);
    }

    @Transactional(readOnly = true)
    public Page<BeneficiaireDTO> findAllBeneficiaireEnAttente(Long structureId, Pageable pageable) {
        log.debug("Request to get all Beneficiaires");
        // LocalDate today = LocalDate.now().plusMonths(3);
        return beneficiaireRepository.listBeneficiaireEnAttente(structureId, pageable).map(beneficiaireMapper::toDto);
    }

    @Transactional(readOnly = true)
    public Page<BeneficiaireDTO> findAllBeneficiaireEnAttenteByMotCle(Long structureId, String motCle,
            Pageable pageable) {
        log.debug("Request to get all Beneficiaires");
        // LocalDate today = LocalDate.now().plusMonths(3);
        return beneficiaireRepository.listBeneficiaireEnAttenteByMotCle(structureId, motCle, pageable)
                .map(beneficiaireMapper::toDto);
    }

    @Transactional(readOnly = true)
    public Page<BeneficiaireDTO> findAllBeneficiaireEnAttenteByType(Long structureId, String type, Pageable pageable) {
        log.debug("Request to get all Beneficiaires");
        // LocalDate today = LocalDate.now().plusMonths(3);
        return beneficiaireRepository.listBeneficiaireEnAttenteBytype(structureId, type, pageable)
                .map(beneficiaireMapper::toDto);
    }

    @Transactional(readOnly = true)
    public Page<BeneficiaireDTO> findAllBeneficiaireEnAttenteByCommune(Long structureId, String commune,
            Pageable pageable) {
        log.debug("Request to get all Beneficiaires");
        // LocalDate today = LocalDate.now().plusMonths(3);
        return beneficiaireRepository.listBeneficiaireEnAttenteByCommune(structureId, commune, pageable)
                .map(beneficiaireMapper::toDto);
    }

    @Transactional(readOnly = true)
    public Page<BeneficiaireDTO> findAllBeneficiaireEnAttenteByMulticritere(Long structureId, String motCle,
            String type, String commune, Pageable pageable) {
        log.debug("Request to get all Beneficiaires");
        // LocalDate today = LocalDate.now().plusMonths(3);
        return beneficiaireRepository
                .listBeneficiaireEnAttenteByMulticritere(structureId, motCle, type, commune, pageable)
                .map(beneficiaireMapper::toDto);
    }

    @Transactional(readOnly = true)
    public Page<BeneficiaireDTO> findAllBeneficiaireEnAttenteByMulticritereRegion(Long structureId, String motCle,
            String type, String commune, Long region, Long departement, Pageable pageable) {
        log.debug("Request to get all Beneficiaires");
        // LocalDate today = LocalDate.now().plusMonths(3);
        return beneficiaireRepository.listBeneficiaireEnAttenteByMulticritereRegion(structureId, motCle, type, commune,
                region, departement, pageable).map(beneficiaireMapper::toDto);
    }

    @Transactional(readOnly = true)
    public Page<BeneficiaireDTO> findAllBeneficiaireRejete(Long structureId, Pageable pageable) {
        log.debug("Request to get all Beneficiaires");
        // LocalDate today = LocalDate.now().plusMonths(3);
        return beneficiaireRepository.listBeneficiaireRejete(structureId, pageable).map(beneficiaireMapper::toDto);
    }

    @Transactional(readOnly = true)
    public Page<BeneficiaireDTO> findAllBeneficiaireRejeteByMotCle(Long structureId, String motCle, Pageable pageable) {
        log.debug("Request to get all Beneficiaires");
        // LocalDate today = LocalDate.now().plusMonths(3);
        return beneficiaireRepository.listBeneficiaireRejeteByMotCle(structureId, motCle, pageable)
                .map(beneficiaireMapper::toDto);
    }

    @Transactional(readOnly = true)
    public Page<BeneficiaireDTO> findAllBeneficiaireRejeteByType(Long structureId, String type, Pageable pageable) {
        log.debug("Request to get all Beneficiaires");
        // LocalDate today = LocalDate.now().plusMonths(3);
        return beneficiaireRepository.listBeneficiaireRejeteBytype(structureId, type, pageable)
                .map(beneficiaireMapper::toDto);
    }

    @Transactional(readOnly = true)
    public Page<BeneficiaireDTO> findAllBeneficiaireRejeteByCommune(Long structureId, String commune,
            Pageable pageable) {
        log.debug("Request to get all Beneficiaires");
        // LocalDate today = LocalDate.now().plusMonths(3);
        return beneficiaireRepository.listBeneficiaireRejeteByCommune(structureId, commune, pageable)
                .map(beneficiaireMapper::toDto);
    }

    @Transactional(readOnly = true)
    public Page<BeneficiaireDTO> findAllBeneficiaireRejeteByMulticritere(Long structureId, String motCle, String type,
            String commune, Pageable pageable) {
        log.debug("Request to get all Beneficiaires");
        // LocalDate today = LocalDate.now().plusMonths(3);
        return beneficiaireRepository.listBeneficiaireRejeteByMulticritere(structureId, motCle, type, commune, pageable)
                .map(beneficiaireMapper::toDto);
    }

    @Transactional(readOnly = true)
    public Page<BeneficiaireDTO> findAllBeneficiaireAEcheance(Long structureId, Pageable pageable) {
        log.debug("Request to get all Beneficiaires");
        LocalDate today = LocalDate.now().plusMonths(1);
        return beneficiaireRepository.listBeneficiaireAEcheance(structureId, today, pageable)
                .map(beneficiaireMapper::toDto);
    }

    @Transactional(readOnly = true)
    public Page<BeneficiaireDTO> findAllBeneficiaireAEcheanceByMotCle(Long structureId, String motCle,
            Pageable pageable) {
        log.debug("Request to get all Beneficiaires");
        LocalDate today = LocalDate.now().plusMonths(1);
        return beneficiaireRepository.listBeneficiaireAEcheanceByMotCle(structureId, today, motCle, pageable)
                .map(beneficiaireMapper::toDto);
    }

    @Transactional(readOnly = true)
    public Page<BeneficiaireDTO> findAllBeneficiaireAEcheanceByType(Long structureId, String type, Pageable pageable) {
        log.debug("Request to get all Beneficiaires");
        LocalDate today = LocalDate.now().plusMonths(1);
        return beneficiaireRepository.listBeneficiaireAEcheanceBytype(structureId, today, type, pageable)
                .map(beneficiaireMapper::toDto);
    }

    @Transactional(readOnly = true)
    public Page<BeneficiaireDTO> findAllBeneficiaireAEcheanceByCommune(Long structureId, String commune,
            Pageable pageable) {
        log.debug("Request to get all Beneficiaires");
        LocalDate today = LocalDate.now().plusMonths(1);
        return beneficiaireRepository.listBeneficiaireAEcheanceByCommune(structureId, today, commune, pageable)
                .map(beneficiaireMapper::toDto);
    }

    @Transactional(readOnly = true)
    public Page<BeneficiaireDTO> findAllBeneficiaireAEcheanceByMulticritere(Long structureId, String motCle,
            String type, String commune, Pageable pageable) {
        log.debug("Request to get all Beneficiaires");
        LocalDate today = LocalDate.now().plusMonths(1);
        return beneficiaireRepository
                .listBeneficiaireAEcheanceByMulticritere(structureId, today, motCle, type, commune, pageable)
                .map(beneficiaireMapper::toDto);
    }

    @Transactional(readOnly = true)
    public Page<BeneficiaireDTO> findAllBeneficiaireAEcheanceByMulticritereRegion(Long structureId, String motCle,
            String type, String commune, Long region, Long departement, Pageable pageable) {
        log.debug("Request to get all Beneficiaires");
        LocalDate today = LocalDate.now().plusMonths(1);
        return beneficiaireRepository.listBeneficiaireAEcheanceByMulticritereRegion(structureId, today, motCle, type,
                commune, region, departement, pageable).map(beneficiaireMapper::toDto);
    }

    @Transactional(readOnly = true)
    public Page<BeneficiaireDTO> searchBeneficiaireAll(Long structureId, String motCle, Pageable pageable) {
        log.debug("Request to search in all Beneficiaires by structureID");

        return beneficiaireRepository.searchBeneficiaireAll(structureId, motCle, pageable)
                .map(beneficiaireMapper::toDto);
    }

    @Transactional(readOnly = true)
    public List<BeneficiaireAllExportDTO> searchBeneficiaireAllInList(Long structureId, String motCle) {
        log.debug("Request to search in all Beneficiaires by structureID in list");
        LocalDate today = LocalDate.now().plusMonths(3);
        List<BeneficiaireAllExportDTO> list = beneficiaireRepository.searchBeneficiaireAllInList(structureId, motCle);
        list = setRelationAll(list);
        return list;
    }

    @Transactional(readOnly = true)
    public Page<BeneficiaireDTO> searchBeneficiaireAllByTypeBenef(Long structureId, String typeBeneficiaire,
            Pageable pageable) {
        log.debug("Request to search in all Beneficiaires by structureID");
        // LocalDate today = LocalDate.now().plusMonths(3);
        return beneficiaireRepository.searchBeneficiaireAllByTypeBenef(structureId, typeBeneficiaire, pageable)
                .map(beneficiaireMapper::toDto);
    }

    @Transactional(readOnly = true)
    public List<BeneficiaireAllExportDTO> searchBeneficiaireAllByTypeBenefInList(Long structureId,
            String typeBeneficiaire) {
        log.debug("Request to search in all Beneficiaires by type");

        String typeBeneficiaireUpper = (typeBeneficiaire != null) ? typeBeneficiaire.toUpperCase() : null;

        List<Beneficiaire> listBen = beneficiaireRepository.searchBeneficiaireAllByTypeBenefInList(structureId,
                typeBeneficiaireUpper);

        // Transformation en BeneficiaireAllExportDTO avec gestion des valeurs nulles
        List<BeneficiaireAllExportDTO> list = listBen.stream()
                .map(beneficiaire -> {
                    Date dateAdhesion = (beneficiaire.getAdhesion() != null)
                            ? beneficiaire.getAdhesion().getDateAdhesion()
                            : null;
                    String typeBenef = (beneficiaire.getTypeBeneficiaire() != null)
                            ? beneficiaire.getTypeBeneficiaire().getLibelle()
                            : null;

                    // Construction de BeneficiaireAllExportDTO
                    return new BeneficiaireAllExportDTO(
                            beneficiaire.getCode(),
                            beneficiaire.getNom(),
                            beneficiaire.getPrenom(),
                            typeBenef,
                            beneficiaire.getNumRNU(),
                            beneficiaire.getSexe(),
                            beneficiaire.getDateNaissance(),
                            beneficiaire.getLieuNaissance(),
                            beneficiaire.getTypePiece(),
                            beneficiaire.getNumeroPiece(),
                            dateAdhesion,
                            beneficiaire.getTelephone(),
                            beneficiaire.getAdherent(),
                            beneficiaire.getEtat(),
                            beneficiaire.getCommune());
                })
                .collect(Collectors.toList());

        list = setRelationAll(list);

        return list;
    }

    @Transactional(readOnly = true)
    public Page<BeneficiaireDTO> searchBeneficiaireAllByCommune(Long structureId, String commune, Pageable pageable) {
        log.debug("Request to search in all Beneficiaires by structureID");
        // LocalDate today = LocalDate.now().plusMonths(3);
        return beneficiaireRepository.searchBeneficiaireAllByCommune(structureId, commune, pageable)
                .map(beneficiaireMapper::toDto);
    }

    @Transactional(readOnly = true)
    public List<BeneficiaireAllExportDTO> searchBeneficiaireAllByCommuneInList(Long structureId, String commune) {

        String communeUpper = (commune != null) ? commune.toUpperCase() : null;

        List<Beneficiaire> listBen = beneficiaireRepository.searchBeneficiaireAllByCommuneInList(structureId,
                communeUpper);

        List<BeneficiaireAllExportDTO> list = listBen.stream()
                .map(beneficiaire -> {
                    Date dateAdhesion = (beneficiaire.getAdhesion() != null)
                            ? beneficiaire.getAdhesion().getDateAdhesion()
                            : null;
                    String typeBenef = (beneficiaire.getTypeBeneficiaire() != null)
                            ? beneficiaire.getTypeBeneficiaire().getLibelle()
                            : null;

                    return new BeneficiaireAllExportDTO(
                            beneficiaire.getCode(),
                            beneficiaire.getNom(),
                            beneficiaire.getPrenom(),
                            typeBenef,
                            beneficiaire.getNumRNU(),
                            beneficiaire.getSexe(),
                            beneficiaire.getDateNaissance(),
                            beneficiaire.getLieuNaissance(),
                            beneficiaire.getTypePiece(),
                            beneficiaire.getNumeroPiece(),
                            dateAdhesion,
                            beneficiaire.getTelephone(),
                            beneficiaire.getAdherent(),
                            beneficiaire.getEtat(),
                            beneficiaire.getCommune());
                })
                .collect(Collectors.toList());

        list = setRelationAll(list);

        return list;
    }

    @Transactional(readOnly = true)
    public Page<BeneficiaireDTO> searchBeneficiaireAllByMulticritere(
            Long structureId,
            String motCle,
            String type,
            String commune,
            Pageable pageable) {

        log.debug("Search without region/departement");

        String motCleLike = prepareLikeParameter(motCle);
        String typeLike = prepareLikeParameter(type);
        String communeLike = prepareLikeParameter(commune);

        return beneficiaireRepository
                .searchBeneficiaireAllByMulticritere(
                        structureId,
                        motCleLike,
                        typeLike,
                        communeLike,
                        pageable)
                .map(beneficiaireMapper::toDto);
    }

    @Transactional(readOnly = true)
    public Page<BeneficiaireDTO> searchBeneficiaireAllByMulticritereRegionAndDepartement(
            Long structureId,
            String motCle,
            String type,
            String commune,
            Integer region,
            Integer departement,
            Pageable pageable) {

        log.debug("Search with region/departement");

        String motCleLike = prepareLikeParameter(motCle);
        String typeLike = prepareLikeParameter(type);
        String communeLike = prepareLikeParameter(commune);

        // Convert to Long or null
        Long regionId = region != null ? region.longValue() : null;
        Long departementId = departement != null ? departement.longValue() : null;

        return beneficiaireRepository
                .searchBeneficiaireAllByMulticritereRegionAndDepartement(
                        structureId,
                        motCleLike,
                        typeLike,
                        communeLike,
                        regionId,
                        departementId,
                        pageable)
                .map(beneficiaireMapper::toDto);
    }

    // Helper method for LIKE parameters
    private String prepareLikeParameter(String value) {
        if (value == null || value.trim().isEmpty()) {
            return null;
        }
        return "%" + value.trim().toLowerCase() + "%";
    }

    @Transactional(readOnly = true)
    public List<BeneficiaireAllExportDTO> searchBeneficiaireAllByMulticritereInList(Long structureId, String motCle,
            String type, String commune) {
        log.debug("Request to search in all Beneficiaires by structureID");

        String motCleUpper = (motCle != null) ? motCle.toUpperCase() : null;
        String typeUpper = (type != null) ? type.toUpperCase() : null;
        String communeUpper = (commune != null) ? commune.toUpperCase() : null;

        List<Beneficiaire> listBen = beneficiaireRepository.searchBeneficiaireAllByMulticritereInList(structureId,
                motCleUpper, typeUpper, communeUpper);

        List<BeneficiaireAllExportDTO> list = listBen.stream()
                .map(beneficiaire -> {

                    Date dateAdhesion = (beneficiaire.getAdhesion() != null)
                            ? beneficiaire.getAdhesion().getDateAdhesion()
                            : null;
                    String typeBenef = (beneficiaire.getTypeBeneficiaire() != null)
                            ? beneficiaire.getTypeBeneficiaire().getLibelle()
                            : null;

                    return new BeneficiaireAllExportDTO(
                            beneficiaire.getCode(),
                            beneficiaire.getNom(),
                            beneficiaire.getPrenom(),
                            typeBenef,
                            beneficiaire.getNumRNU(),
                            beneficiaire.getSexe(),
                            beneficiaire.getDateNaissance(),
                            beneficiaire.getLieuNaissance(),
                            beneficiaire.getTypePiece(),
                            beneficiaire.getNumeroPiece(),
                            dateAdhesion,
                            beneficiaire.getTelephone(),
                            beneficiaire.getAdherent(),
                            beneficiaire.getEtat(),
                            beneficiaire.getCommune());
                })
                .collect(Collectors.toList());

        list = setRelationAll(list);

        return list;
    }

    @Transactional(readOnly = true)
    public List<BeneficiaireAllExportDTO> searchBeneficiaireAllByMulticritereInListRegion(
            Long structureId, String motCle, String type, String commune, Long regionId, Long departementId) {
        log.debug(
                "Searching Beneficiaires for structureId={}, motCle={}, type={}, commune={}, regionId={}, departementId={}",
                structureId, motCle, type, commune, regionId, departementId);

        String motCleUpper = (motCle != null) ? motCle.toUpperCase().trim() : "";
        String typeUpper = (type != null) ? type.toUpperCase().trim() : "";
        String communeUpper = (commune != null) ? commune.toUpperCase().trim() : "";

        List<Beneficiaire> listBen = beneficiaireRepository
                .searchBeneficiaireAllByMulticritereInListRegion(structureId, motCleUpper, typeUpper, communeUpper,
                        regionId, departementId);

        List<BeneficiaireAllExportDTO> list = listBen.stream()
                .map(b -> new BeneficiaireAllExportDTO(
                        b.getCode(),
                        b.getNom(),
                        b.getPrenom(),
                        (b.getTypeBeneficiaire() != null) ? b.getTypeBeneficiaire().getLibelle() : null,
                        b.getNumRNU(),
                        b.getSexe(),
                        b.getDateNaissance(),
                        b.getLieuNaissance(),
                        b.getTypePiece(),
                        b.getNumeroPiece(),
                        (b.getAdhesion() != null) ? b.getAdhesion().getDateAdhesion() : null,
                        b.getTelephone(),
                        b.getAdherent(),
                        b.getEtat(),
                        b.getCommune()))
                .collect(Collectors.toList());

        return setRelationAll(list);
    }

    /**
     * Get all the field research.
     *
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<BeneficiaireDTO> recherchesBenef(Long structureId, Long titulaireId, String code, String numero,
            Pageable pageable) {
        log.debug("Request to get all beneficiaires");
        return beneficiaireRepository.recherchesBenef(structureId, titulaireId, code, numero, pageable)
                .map(beneficiaireMapper::toDto);
    }

    /**
     * Delete the beneficiaire by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        log.debug("Request to delete Beneficiaire : {}", id);
        beneficiaireRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public Optional<BeneficiaireDTO> findBeneficiaireByCode(String code) {
        log.debug("Request to get Beneficiaire : {}", code);
        return beneficiaireRepository.findByCode(code).map(beneficiaireMapper::toDto);
    }

    // ---------------------------------- Méthodes pour la facturation de l'UDAM au
    // niveau de SITFAC ----------------------------------------------------- //

    /**
     * Get all the adhesion and cotisation and convention.
     *
     * @param structureId,typePiece,piece
     * @return the entitie
     */

    @Transactional(readOnly = true)
    public List<InfosFactureIndividuelleDto> findInfoBeneficiaire(String codeAssure, Long assureurId) {
        log.debug("Request to get a Adhesion With Cotisation and Convention by structureId and codeAssure");
        log.debug("TEST DU SERVICE ----- {} ",
                beneficiaireRepository.findInfoBeneficiaire(codeAssure, assureurId).size());
        return beneficiaireRepository.findInfoBeneficiaire(codeAssure, assureurId);
    }

    /*
     * Get all the adhesion and cotisation and convention.
     *
     * @param structureId,typePiece,piece
     *
     * @return the entitie
     */

    @Transactional(readOnly = true)
    public List<InfosFactureIndividuelleUdamDTO> findInfosBeneficiaires(String codeAssure, Long assureurId,
            Long prestataireId) {
        log.debug(
                "Request to get a Beneficiaire With Cotisation and Convention by structureId and codeAssure {}- {} - {}",
                codeAssure,
                assureurId,
                prestataireId);
        return beneficiaireRepository.findInfosBeneficiaires(codeAssure, assureurId, prestataireId);
    }

    /**
     * Get all InfosAssureRechercheOrdonnance by Criteres.
     *
     * @param typePiece,piece,ina,codeAssure,telephone
     * @return the entity
     */
    @Transactional(readOnly = true)
    public List<InfosAssureRechercheFactureIndivUdamDTO> findInfosBeneficiaireByCriteres(
            String typePiece,
            String piece,
            String sexe,
            String codeAssure,
            String telephone) {
        log.debug(
                "Request to get InfosAssureRechercheOrdonnance By Criteres : {}, {}, {}, {}, {}",
                typePiece,
                piece,
                sexe,
                codeAssure,
                telephone);
        return beneficiaireRepository.findInfosBeneficiaireByCriteres(typePiece, piece, sexe, codeAssure, telephone);
    }

    /**
     * Get one InfosBeneficiaireRechercheOrdonnance by beneficiaireId.
     *
     * @param beneficiaireId
     * @return the entity
     */
    /*
     * @Transactional(readOnly = true)
     * public Optional<InfosBeneficiaireRechercheOrdonnanceDTO>
     * findInfosBeneficiaireBybeneficiaireId(
     * Long beneficiaireId) {
     * log.
     * debug("Request to get InfosBeneficiaireRechercheOrdonnance By beneficiaireId : {}"
     * , beneficiaireId);
     * return
     * beneficiaireRepository.findInfosBeneficiaireBybeneficiaireId(beneficiaireId);
     * }
     */

    /**
     * Get one InfosAssureRechercheOrdonnance by codeAssureIna.
     *
     * @param codeAssureIna
     * @return the entity
     */
    @Transactional(readOnly = true)
    public Optional<InfosBeneficiaireRechercheOrdonnanceDTO> findInfosBeneficaireByCodeAssureIna(String codeAssure) {
        log.debug("Request to get InfosBeneficaireRechercheOrdonnance By CodeAssure : {}", codeAssure);
        return beneficiaireRepository.findInfosBeneficiaireByCodeAssureIna(codeAssure);
    }

    /**
     * Get all InfosAssureRechercheOrdonnance by idsAssure.
     *
     * @param idsAssure
     * @return the entity
     */
    @Transactional(readOnly = true)
    public List<InfosBeneficiaireRechercheOrdonnanceDTO> findInfosBeneficiaireByIdsAssure(List<Long> idsAssure) {
        log.debug("Request to get InfosBenficaireRechercheOrdonnance By idsAssure : {}", idsAssure);
        return beneficiaireRepository.findInfosBeneficiaireByIdsAssure(idsAssure);
    }

    /**
     * Get one InfosBeneficiaireRechercheOrdonnance by beneficiaireId.
     *
     * @param beneficiaireId
     * @return the entity
     */
    @Transactional(readOnly = true)
    public Optional<InfosBeneficiaireRechercheOrdonnanceDTO> findInfosBeneficiaireByBeneficiaireId(
            Long beneficiaireId) {
        log.debug("Request to get InfosBeneficiaireRechercheOrdonnance By beneficiaireId : {}", beneficiaireId);
        return beneficiaireRepository.findInfosBeneficiaireByBeneficiaireId(beneficiaireId);
    }

    /**
     * Get all the adhesions - cotisation By codeAssure.
     *
     * @param codeAssure
     * @return the list of entities
     */

    @Transactional(readOnly = true)
    public List<InfosBeneficiairesCotisationDTO> findInfosBeneficiaireWithAdhesionCotisation(Long structureId,
            Long beneficiaireId) {
        log.debug("Request to get all Adhesions By beneficiaireId With Cotisation");
        return beneficiaireRepository.findInfosBeneficiaireWithAdhesionCotisation(
                structureId, beneficiaireId);
    }

    /**
     * Get all the adhesion and cotisation and convention.
     *
     * @param structureId,typePiece,piece
     * @return the entitie
     */

    @Transactional(readOnly = true)
    public InfosPayeBeneficiaireDTO findEtatPayeBeneficiaire(String codeAssure, Long assureurId, Long prestataireId) {
        log.debug(
                "Request to get a Etat Adhesion and Cotisation Beneficiaire With Cotisation and Convention by structureId and codeAssure {}- {} - {}",
                codeAssure,
                assureurId,
                prestataireId);
        return beneficiaireRepository.findEtatPayeBeneficiaire(codeAssure, assureurId, prestataireId);
    }

    // -------- Méthodes pour la facturation de l'UDAM FIN -------- //

    /**
     * Get all beneficiaires & cotisation By structure & motCle.
     *
     * @param structureId,motCle,dateJour
     * @return the list of entities
     */
    /*
     * @Transactional(readOnly = true)
     * public Page<BeneficiaireDTO> searchBeneficiaireCotisationAjour(Long
     * structureId, String motCle, LocalDate dateJour, Pageable pageable) {
     * log.debug("Request to get all beneficiaires");
     * return beneficiaireRepository.searchBeneficiaireAjour(structureId, motCle,
     * dateJour, pageable).map(beneficiaireMapper::toDto);
     * }
     */

    /**
     * Get all the all beneficiaires
     *
     * @param structureId,motCle,dateJour
     * @return the list of entities
     */
    /*
     * @Transactional(readOnly = true)
     * public Page<BeneficiaireDTO> searchBeneficiaireCotisationNonAjour(Long
     * structureId, String motCle, LocalDate dateJour, Pageable pageable) {
     * log.debug("Request to get all beneficiaires");
     * return beneficiaireRepository.searchBeneficiaireNonAjour(structureId, motCle,
     * dateJour, pageable).map(beneficiaireMapper::toDto);
     * }
     */

    public List<BeneficiaireDTO> verifUniciteCodeAvantCreation(String beneficiaire) {
        log.debug("Request to check code Structure before update : {}", beneficiaire);
        return beneficiaireRepository
                .verifUniciteCodeAvantCreation(beneficiaire)
                .stream()
                .map(beneficiaireMapper::toDto)
                .collect(Collectors.toCollection(LinkedList::new));
    }

    // lister le nombre d'adherent
    public List<BeneficiaireDTO> listNbreAdherent(Long structureId) {
        return beneficiaireRepository
                .listNbreAdherent(structureId)
                .stream()
                .map(beneficiaireMapper::toDto)
                .collect(Collectors.toCollection(LinkedList::new));
    }

    // lister le nombre de beneficiaire (population) dans la structure
    public List<BeneficiaireDTO> listPopulation(Long structureId) {
        return beneficiaireRepository
                .listPopulation(structureId)
                .stream()
                .map(beneficiaireMapper::toDto)
                .collect(Collectors.toCollection(LinkedList::new));
    }

    @Transactional(readOnly = true)
    public Page<BeneficiaireDTO> listBenefByStructure(Long structureId, Pageable pageable) {
        log.debug("Request to get all beneficiaires");
        return beneficiaireRepository.listBenefByStructure(structureId, pageable)
                .map(beneficiaireMapper::toDto);
    }

    @Transactional(readOnly = true)
    public Page<BeneficiaireDTO> getBeneficiaireByRegion(Long regionId, Pageable pageable) {
        log.debug("Request to get all beneficiaires");
        return beneficiaireRepository.getBeneficiaireByRegion(regionId, pageable)
                .map(beneficiaireMapper::toDto);
    }

    @Transactional(readOnly = true)
    public List<BeneficiaireAllExportDTO> listBenefByStructureInList(Long structureId) {
        // Récupération des bénéficiaires depuis la base de données
        List<Beneficiaire> listBen = beneficiaireRepository.listBenefByStructureInListOpt(structureId);

        List<BeneficiaireAllExportDTO> list = listBen.stream()
                .map(beneficiaire -> {
                    // Vérification des valeurs null avant assignation
                    Date dateAdhesion = (beneficiaire.getAdhesion() != null)
                            ? beneficiaire.getAdhesion().getDateAdhesion()
                            : null;
                    String typeBeneficiaire = (beneficiaire.getTypeBeneficiaire() != null)
                            ? beneficiaire.getTypeBeneficiaire().getLibelle()
                            : null;

                    // Construction de BeneficiaireAllExportDTO
                    return new BeneficiaireAllExportDTO(
                            beneficiaire.getCode(),
                            beneficiaire.getNom(),
                            beneficiaire.getPrenom(),
                            typeBeneficiaire,
                            beneficiaire.getNumRNU(),
                            beneficiaire.getSexe(),
                            beneficiaire.getDateNaissance(),
                            beneficiaire.getLieuNaissance(),
                            beneficiaire.getTypePiece(),
                            beneficiaire.getNumeroPiece(),
                            dateAdhesion,
                            beneficiaire.getTelephone(),
                            beneficiaire.getAdherent(),
                            beneficiaire.getEtat(),
                            beneficiaire.getCommune());
                })
                .collect(Collectors.toList());

        list = setRelationAll(list);

        return list;
    }

    // lister l'adherent selectionné
    public List<BeneficiaireDTO> listNbreAdherentSelect(Long structureId, Long titulaireId) {

        return beneficiaireRepository
                .listNbreAdherentSelect(structureId, titulaireId)
                .stream()
                .map(beneficiaireMapper::toDto)
                .collect(Collectors.toCollection(LinkedList::new));
    }

    public List<BeneficiaireDTO> getAdherentByIdTitulaire(Long structureId, Long titulaireId) {

        return beneficiaireRepository
                .getAdherentByIdTitulaire(structureId, titulaireId)
                .stream()
                .map(beneficiaireMapper::toDto).collect(Collectors.toList());

    }

    public List<BeneficiaireDTO> getAdherentByIdAdhesionId(Long structureId, Long adhesionId) {

        return beneficiaireRepository
                .getAdherentByAdhesion(structureId, adhesionId)
                .stream()
                .map(beneficiaireMapper::toDto).collect(Collectors.toList());

    }

    // lister la taille des adherents de meme titulaire pour les besoins de la
    // codification
    public List<BeneficiaireDTO> listNbreBenefdeMAdherent(Long structureId, Long titulaireId) {
        return beneficiaireRepository
                .listNbreBenefdeMAdherent(structureId, titulaireId)
                .stream()
                .map(beneficiaireMapper::toDto)
                .collect(Collectors.toCollection(LinkedList::new));
    }

    // lister la taille des membres d'un groupe
    public List<BeneficiaireDTO> listNbreBenefAdhesion(Long structureId, Long adhesionId) {
        return beneficiaireRepository
                .listNbreBenefAdhesion(structureId, adhesionId)
                .stream()
                .map(beneficiaireMapper::toDto)
                .collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     * Get all the beneficiaires.
     *
     * @param structureId.
     * @param today.
     * @return the list of update benef entities.
     */

    @Transactional(readOnly = true)
    public List<BeneficiaireCotisationAjourDto> countBeneficiaireAjour(Long structureId, LocalDate today) {
        return beneficiaireRepository.countBeneficiaireAjour(structureId, today);
    }

    /**
     * Get all the beneficiaires.
     *
     * @param structureId.
     * @param today.
     * @return the list of update benef entities.
     */
    @Transactional(readOnly = true)
    public List<Beneficiaire> countBeneficiaireNonAjour(Long structureId, LocalDate today) {
        return beneficiaireRepository.countBeneficiaireNonAjour(structureId, today);
    }

    @Transactional(readOnly = true)
    public Long countBeneficiaireAEcheance(Long structureId, LocalDate today) {
        // today.plusMonths(3);
        return beneficiaireRepository.countBeneficiaireAEcheance(structureId, today);
    }

    @Transactional(readOnly = true)
    public Long countBeneficiaireEnAttente(Long structureId) {
        // today.plusMonths(3);
        return beneficiaireRepository.countBeneficiaireEnAttente(structureId);
    }

    @Transactional(readOnly = true)
    public Long countBeneficiaireRejete(Long structureId) {
        // today.plusMonths(3);
        return beneficiaireRepository.countBeneficiaireRejete(structureId);
    }

    /**
     * Get all the beneficiaires à jour actif.
     *
     * @param structureId.
     * @param adhesionId.
     * @return the list of update benef entities.
     */
    @Transactional(readOnly = true)
    public List<Beneficiaire> benAjourActif(Long structureId, Long adhesionId) {
        return beneficiaireRepository.benAjourActif(structureId, adhesionId);
    }

    // recap benef by etat

    /**
     * Get all the beneficiaires par etat.
     *
     * @param structureId.
     * @param etat.
     * @return the list of update benef entities.
     */
    @Transactional(readOnly = true)
    public List<Beneficiaire> findBeneficiaireByEtat(String etat, Long structureId, Pageable pageable) {
        return beneficiaireRepository.findBeneficiaireByEtat(etat, structureId, pageable);
    }

    @Transactional(readOnly = true)
    public Long getNombreTypeBeneficiaire(Long structureId, Long categorieId) {
        // type = type.toUpperCase();
        return beneficiaireRepository.getNombreTypeBeneficiaire(structureId, categorieId);
    }

    @Transactional(readOnly = true)
    public Long getNombreTypeBeneficiaireAutre(Long structureId, Long idBsf, Long idClassique) {
        return beneficiaireRepository.getNombreTypeBeneficiaireAutre(structureId, idBsf, idClassique);
    }

    /**
     * Get one InfosBeneficiaireRechercheOrdonnance by beneficiaireId.
     *
     * @param beneficiaireId
     * @return the entity
     */
    @Transactional(readOnly = true)
    public Optional<InfosBeneficiaireRechercheOrdonnanceDTO> findInfosBeneficiaireBybeneficiaireId(
            Long beneficiaireId) {
        log.debug("Request to get InfosBeneficiaireRechercheOrdonnance By beneficiaireId : {}", beneficiaireId);
        return beneficiaireRepository.findInfosBeneficiaireBybeneficiaireId(beneficiaireId);
    }

    /**
     * Get one InfosBeneficiaireRechercheOrdonnance by code.
     *
     * @param code
     * @return the entity
     */
    @Transactional(readOnly = true)
    public Optional<BeneficiaireDTO> findIdBeneficiaireByCode(String code) {
        return beneficiaireRepository.findIdBeneficiaireByCode(code).map(beneficiaireMapper::toDto);
    }

    /**
     * Get List Beneficiaire
     *
     * @param beneficiaireIds,trancheDebut,trancheFin
     * @return the list of entities
     */
    /*
     * @Transactional(readOnly = true)
     * public List<Beneficiaire> findInfosByBeneficiaireIdAndTrancheAge(List<Long>
     * beneficiaireIds, LocalDate dateDebut, LocalDate dateFin) {
     * log.
     * debug("Request to get all Beneficiaires By beneficiaireIds and Age : {}-{}",
     * dateDebut, dateFin);
     * return beneficiaireRepository.findInfosByBeneficiaireIdAndTrancheAge(
     * beneficiaireIds, dateDebut, dateFin);
     * }
     */

    public List<BeneficiaireDTO> benSynchronisation(Long structureId) {
        return beneficiaireRepository
                .benSynchronisation(structureId)
                .stream()
                .map(beneficiaireMapper::toDto)
                .collect(Collectors.toCollection(LinkedList::new));
    }

    public Object findBeneficiaireAjourByCode(String code) {
        Optional<BeneficiaireAjourDTO> optionalBeneficiaire = beneficiaireRepository.findBeneficiaireAjourByCode(code);

        if (optionalBeneficiaire.isPresent()) {
            BeneficiaireAjourDTO beneficiaire = optionalBeneficiaire.get();
            LocalDate today = LocalDate.now();

            if (beneficiaire.getDateFinc() == null) {
                return new StatusMessageDTO("Le bénéficiaire n'a pas cotisé.");
            } else if (beneficiaire.getDateFinc().isAfter(today)) {
                return beneficiaire;
            } else {
                return new StatusMessageDTO("Le bénéficiaire n'est pas à jour.");
            }
        } else {
            return new StatusMessageDTO("Le bénéficiaire n'a pas été trouvé.");
        }
    }

    /**
     * Get all the adhesions data By Structure .
     *
     * @param structureId
     * @return the total number
     */
    public Long findTotalBeneficiaireByStructure(Long structureID) {
        return beneficiaireRepository.findTotalBeneficiaireByStructure(structureID);
    }

    /**
     * Get all the adhesions data By Structure by year.
     *
     * @param structureId
     * @return the total number
     */
    public Long findTotalBenefByStructureByAnne(Long structureID, int annee) {
        return beneficiaireRepository.findTotalBenefByStructureByAnne(structureID, annee);
    }

    /**
     * Get all the adhesions data By Structure .
     *
     * @param structureId
     * @return the total number
     */
    public Long findTotalAdherentValidByStructure(Long structureID, LocalDate today) {
        return beneficiaireRepository.findTotalAdherentValidByStructure(structureID, today);
    }

    /**
     * Get all the adhesions data By Structure by year.
     *
     * @param structureId
     * @return the total number
     */
    public Long findTotalBeneficiaireByStructureByDay(Long structureID, int jour) {
        return beneficiaireRepository.findTotalBeneficiaireByStructureByDay(structureID, jour);
    }

    /**
     * Get all the adhesions data By Structure .
     *
     * @param structureId
     * @return the total number
     */
    public Long findCotisationEmiseStructure(Long structureID) {
        return beneficiaireRepository.montantTotalCotisationEmise(structureID);
    }

    public List<BeneficiaireDTO> listBeneficiaireSunu(Long structureId, Long adhesionId) {
        return beneficiaireRepository
                .listBeneficiaireSunu(structureId, adhesionId)
                .stream()
                .map(beneficiaireMapper::toDto)
                .collect(Collectors.toCollection(LinkedList::new));
    }

    public List<BeneficiaireWithAdhesionDTO> getBeneficiairesByAdhesion(Long structureId, Long adhesionId) {
        List<BeneficiaireDTO> beneficiaireDTOList = beneficiaireRepository
                .getBeneficiairesByAdhesion(structureId, adhesionId)
                .stream()
                .map(beneficiaireMapper::toDto)
                .collect(Collectors.toCollection(LinkedList::new));

        List<BeneficiaireWithAdhesionDTO> result = new ArrayList<>();

        for (BeneficiaireDTO dto : beneficiaireDTOList) {
            BeneficiaireWithAdhesionDTO customDto = new BeneficiaireWithAdhesionDTO();
            customDto.setCode(dto.getCode());
            customDto.setNom(dto.getNom());
            customDto.setPrenom(dto.getPrenom());
            customDto.setAdresse(dto.getAdresse());
            customDto.setDateNaissance(dto.getDateNaissance());
            customDto.setLieuNaissance(dto.getLieuNaissance());
            customDto.setSexe(dto.getSexe());

            // Si tu as une logique métier pour "adherent", mets-la ici
            customDto.setAdherent(dto.getAdherent()); // ou false, selon ton besoin

            result.add(customDto);
        }

        return result;
    }

    // Pagination pour API principale
    @Transactional(readOnly = true)
    public Page<BeneficiaireDTO> searchBeneficiaireAllByTypeAssureur(
            Long structureId,
            Long typeAssureurId,
            Pageable pageable) {

        Page<Beneficiaire> page = beneficiaireRepository.findAllByTypeAssureur(structureId, typeAssureurId,
                pageable);
        return page.map(beneficiaireMapper::toDto);
    }

    // Export complet
    @Transactional(readOnly = true)
    public List<BeneficiaireAllExportDTO> searchBeneficiaireAllByTypeBenefInList(
            Long structureId,
            Long typeAssureurId) {

        return beneficiaireRepository.findAllByTypeAssureurInList(structureId, typeAssureurId);
    }


}