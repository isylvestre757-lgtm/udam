package sn.cmu.udam.service;

import java.time.Instant;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.cmu.udam.domain.TypeBeneficiaire;
import sn.cmu.udam.repository.TypeBeneficiaireRepository;
import sn.cmu.udam.service.dto.PaquetSoinDTO;
import sn.cmu.udam.service.dto.TypeBeneficiaireDTO;
import sn.cmu.udam.service.dto.IdLibelleTypeBeneficiaireDto;
import sn.cmu.udam.service.mapper.TypeBeneficiaireMapper;
import java.util.*;
/**
 * Service Implementation for managing {@link TypeBeneficiaire}.
 */
@Service
@Transactional
public class TypeBeneficiaireService {

    private final Logger log = LoggerFactory.getLogger(TypeBeneficiaireService.class);

    private final TypeBeneficiaireRepository typeBeneficiaireRepository;

    private final TypeBeneficiaireMapper typeBeneficiaireMapper;

    public TypeBeneficiaireService(TypeBeneficiaireRepository typeBeneficiaireRepository,
            TypeBeneficiaireMapper typeBeneficiaireMapper) {
        this.typeBeneficiaireRepository = typeBeneficiaireRepository;
        this.typeBeneficiaireMapper = typeBeneficiaireMapper;
    }

    /**
     * Save a typeBeneficiaire.
     *
     * @param typeBeneficiaireDTO the entity to save
     * @return the persisted entity
     */
    public TypeBeneficiaireDTO save(TypeBeneficiaireDTO typeBeneficiaireDTO) {
        log.debug("Request to save TypeBeneficiaire : {}", typeBeneficiaireDTO);
        TypeBeneficiaire typeBeneficiaire = typeBeneficiaireMapper.toEntity(typeBeneficiaireDTO);
        typeBeneficiaire = typeBeneficiaireRepository.save(typeBeneficiaire);
        log.debug(" typeBeneficiaireMapper.toDto(typeBeneficiaire) : {}", typeBeneficiaireMapper);
        return typeBeneficiaireMapper.toDto(typeBeneficiaire);
    }

    /**
     * Get all the typeBeneficiaires.
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<TypeBeneficiaireDTO> getAllTypeBeneficiairesByStructure(Long structureId, Pageable pageable) {
        log.debug("Request to get all TypeBeneficiaires");
        return typeBeneficiaireRepository.getAllTypeBeneficiairesByStructure(structureId, pageable)
                .map(typeBeneficiaireMapper::toDto);
    }

    /**
     * Get one typeBeneficiaire by id.
     *
     * @param id the id of the entity
     * @return the entity
     */
    @Transactional(readOnly = true)
    public Optional<TypeBeneficiaireDTO> findOne(Long id) {
        log.debug("Request to get TypeBeneficiaire : {}", id);
        return typeBeneficiaireRepository.findById(id)
                .map(typeBeneficiaireMapper::toDto);
    }

    @Transactional(readOnly = true)
    public Page<TypeBeneficiaireDTO> findByMotCles(
            Long structureId,
            String motCles,
            Pageable pageable) {
        log.debug("Request to get list PaquetSoins By motCles ");

        return typeBeneficiaireRepository
                .findByMotCles(structureId, motCles, pageable)
                .map(typeBeneficiaireMapper::toDto);
    }

    @Transactional(readOnly = true)
    public Page<TypeBeneficiaireDTO> findByLibelle(
            Long structureId,
            String motCles,
            Pageable pageable) {
        log.debug("Request to get list beneficieire By code ");

        return typeBeneficiaireRepository
                .findByLibelle(structureId, motCles, pageable)
                .map(typeBeneficiaireMapper::toDto);
    }

    /**
     * Partially update a typeBeneficiaire.
     *
     * @param typeBeneficiaireDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<TypeBeneficiaireDTO> partialUpdate(TypeBeneficiaireDTO typeBeneficiaireDTO) {
        log.debug("Request to partially update typeBeneficiaire : {}", typeBeneficiaireDTO);

        return typeBeneficiaireRepository
                .findById(typeBeneficiaireDTO.getId())
                .map(
                        existingTypeBeneficiaire -> {
                            typeBeneficiaireMapper.partialUpdate(existingTypeBeneficiaire, typeBeneficiaireDTO);
                            return existingTypeBeneficiaire;
                        })
                .map(typeBeneficiaireRepository::save)
                .map(typeBeneficiaireMapper::toDto);
    }

    /**
     * Delete the typeBeneficiaire by id.
     *
     * @param id the id of the entity
     */
    public void delete(Long id) {
        log.debug("Request to delete TypeBeneficiaire : {}", id);
        typeBeneficiaireRepository.deleteById(id);
    }

    /**
     * Get all the typeBeneficiaires by structureId.
     *
     * @param structureId the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<TypeBeneficiaireDTO> findTypeBeneficiaireByStructure(Long structureId) {
        log.debug("Request to get Type Beneficiaire By Structure : {}", structureId);
        return typeBeneficiaireRepository.findBystructureId(structureId).stream()
                .map(typeBeneficiaireMapper::toDto)
                .collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     * Get all the typeBeneficiaires by structureId.
     *
     * @param structureId the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<TypeBeneficiaireDTO> getTypeBeneficiairesByCategorie(Long structureId, Long categorieTB) {
        log.debug("Request to get Type Beneficiaire By Structure : {}", structureId);
        return typeBeneficiaireRepository.getTypeBeneficiairesByCategorie(structureId, categorieTB).stream()
                .map(typeBeneficiaireMapper::toDto)
                .collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     * Get all the typeBeneficiaires by structureId.
     *
     * @param structureId the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<TypeBeneficiaireDTO> findTypeBeneficiaireByIdCattb(Long idCattb) {
        log.debug("Request to get Type Beneficiaire By code : {}", idCattb);
        return typeBeneficiaireRepository.findTypeBeneficiaireByIdCattb(idCattb).stream()
                .map(typeBeneficiaireMapper::toDto)
                .collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     * Get all the typeBeneficiaires by typeStructureId.
     *
     * @param typeStructureId
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<TypeBeneficiaireDTO> findTypeBeneficiaireByTypeStructure(Long typeStructureId) {
        log.debug("Request to get Type Beneficiaire By TypeStructure : {}", typeStructureId);
        return typeBeneficiaireRepository.findBytypeStructureId(typeStructureId).stream()
                .map(typeBeneficiaireMapper::toDto)
                .collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     * Get all the typeBeneficiaires by typeSubventionId.
     *
     * @param typeSubventionId
     * @return the list of entities
     */
    /*
     * @Transactional(readOnly = true)
     * public List<TypeBeneficiaireDTO> findTypeBeneficiaireByTypeSubvention(Long
     * typeSubventionId) {
     * log.debug("Request to get Type Beneficiaire By TypeSubvention : {}",
     * typeSubventionId);
     * return
     * typeBeneficiaireRepository.findByTypeSubvention(typeSubventionId).stream()
     * .map(typeBeneficiaireMapper::toDto)
     * .collect(Collectors.toCollection(LinkedList::new));
     * }
     */

    /**
     * Get all the typeBeneficiaires by typeStructureId.
     *
     * @param typeStructureId the pagination information
     * @return the list of entities
     */
    /*
     * @Transactional(readOnly = true)
     * public Page<TypeBeneficiaireDTO> getAllTypeBeneficiairesByTypeStructure(Long
     * typeStructureId, Pageable pageable) {
     * log.debug("Request to get a page of TypeBeneficiaires By TypeStructure : {}",
     * typeStructureId);
     * return typeBeneficiaireRepository.getAllTypeBeneficiairesByTypeStructure(
     * typeStructureId, pageable)
     * .map(typeBeneficiaireMapper::toDto);
     * }
     */
    /**
     * Get one paquetSoins by structure and code.
     *
     * @param code the code of the paquetSoins.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<TypeBeneficiaireDTO> findByCode(Long structureId, String code) {
        log.debug("Request to get paquetSoins : {}-{}", code);
        return typeBeneficiaireRepository.findByCode(structureId, code)
                .map(typeBeneficiaireMapper::toDto);
    }

    /**
     * Get one paquetSoin by structure and libelle.
     *
     * @param libelle the libelle of the paquetSoin.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<TypeBeneficiaireDTO> findByLibelle(Long structureId, String libelle) {

        return typeBeneficiaireRepository.findByLibelle(structureId, libelle)
                .map(typeBeneficiaireMapper::toDto);
    }

    /**
     * Get all the typeBeneficiaires by typeStructureIds.
     *
     * @param typeStructureIds the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<TypeBeneficiaireDTO> getAllTypeBeneficiairesByTypeStructures(List<Long> typeStructureIds,
            Pageable pageable) {
        log.debug("Request to get a page of TypeBeneficiaires By TypeStructures : {}", typeStructureIds);
        return typeBeneficiaireRepository.getAllTypeBeneficiairesByTypeStructures(typeStructureIds, pageable)
                .map(typeBeneficiaireMapper::toDto);
    }

    /**
     * Get the typeBeneficiaire by code and typeStructureId.
     *
     * @param code,typeStructureId
     * @return entity
     */
    @Transactional(readOnly = true)
    public List<TypeBeneficiaireDTO> verifCodeByTypeStructureOnCreate(String code, Long typeStructureId) {
        log.debug("Request to get a  TypeBeneficiaire By Code and TypeStructure : {} - {}", code, typeStructureId);
        return typeBeneficiaireRepository.verifCodeByTypeStructureOnCreate(code, typeStructureId).stream()
                .map(typeBeneficiaireMapper::toDto)
                .collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     * Get one typeBeneficiaire by structure and code.
     *
     * @param structureId        the id of the structure.
     * @param typeBeneficiaireId the id of the paquetSoin.
     * @param code               the code of the paquetSoin.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<TypeBeneficiaireDTO> findByCodeBeforeUpdate(Long structureId, Long typeBeneficiaireId,
            String code) {
        log.debug("Request to get paquetSoins Before Update : {}-{}-{}", structureId, typeBeneficiaireId, code);
        return typeBeneficiaireRepository.findByCodeBeforeUpdate(structureId, typeBeneficiaireId, code)
                .map(typeBeneficiaireMapper::toDto);
    }

    /**
     * Get one paquetSoin by structure and libelle.
     *
     * @param structureId        the id of the structure.
     * @param typeBeneficiaireId the id of the paquetSoin.
     * @param libelle            the libelle of the paquetSoin.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<TypeBeneficiaireDTO> findByLibelleBeforeUpdate(Long structureId, Long typeBeneficiaireId,
            String libelle) {
        log.debug("Request to get paquetSoins Before Update : {}-{}-{}", structureId, typeBeneficiaireId, libelle);
        return typeBeneficiaireRepository.findByLibelleBeforeUpdate(structureId, typeBeneficiaireId, libelle)
                .map(typeBeneficiaireMapper::toDto);
    }

@Transactional(readOnly = true)
public Optional<TypeBeneficiaireDTO> findByCodee(String code) {
    return typeBeneficiaireRepository.getTypeBeneficiairesByStructureIdAndCode(code)
        .map(typeBeneficiaireMapper::toDto);
}

    /**
     * Get the typeBeneficiaire by Code and typeStructureId and typeBeneficiaireId.
     *
     * @param code,typeStructureId,typeBeneficiaireId
     * @return entity
     */
    @Transactional(readOnly = true)
    public List<TypeBeneficiaireDTO> verifCodeByTypeStructureOnUpdate(String code, Long typeStructureId,
            Long typeBeneficiaireId) {
        log.debug("Request to get a  TypeBeneficiaire By Code and TypeStructure and TypeBeneficiaire : {} - {} - {}",
                code, typeStructureId, typeBeneficiaireId);
        return typeBeneficiaireRepository.verifCodeByTypeStructureOnUpdate(code, typeStructureId, typeBeneficiaireId)
                .stream()
                .map(typeBeneficiaireMapper::toDto)
                .collect(Collectors.toCollection(LinkedList::new));
    }

    @Transactional(readOnly = true)
    public List<TypeBeneficiaireDTO> findByPaquetId(Long typeStructureId,
            Long paquetId) {

        return typeBeneficiaireRepository.findByPaquetId(typeStructureId, paquetId)
                .stream()
                .map(typeBeneficiaireMapper::toDto)
                .collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     * Get the typeBeneficiaire by libelle and typeStructureId.
     *
     * @param libelle,typeStructureId
     * @return entity
     */
    @Transactional(readOnly = true)
    public List<TypeBeneficiaireDTO> verifLibelleByTypeStructureOnCreate(String libelle, Long typeStructureId) {
        log.debug("Request to get a  TypeBeneficiaire By Libelle and TypeStructure : {} - {}", libelle,
                typeStructureId);
        return typeBeneficiaireRepository.verifLibelleByTypeStructureOnCreate(libelle, typeStructureId).stream()
                .map(typeBeneficiaireMapper::toDto)
                .collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     * Get the typeBeneficiaire by Libelle and typeStructureId and
     * typeBeneficiaireId.
     *
     * @param libelle,typeStructureId,typeBeneficiaireId
     * @return entity
     */
    @Transactional(readOnly = true)
    public List<TypeBeneficiaireDTO> verifLibelleByTypeStructureOnUpdate(String libelle, Long typeStructureId,
            Long typeBeneficiaireId) {
        log.debug("Request to get a  TypeBeneficiaire By Libelle and TypeStructure and TypeBeneficiaire : {} - {} - {}",
                libelle, typeStructureId, typeBeneficiaireId);
        return typeBeneficiaireRepository
                .verifLibelleByTypeStructureOnUpdate(libelle, typeStructureId, typeBeneficiaireId).stream()
                .map(typeBeneficiaireMapper::toDto)
                .collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     * Get all the typeBeneficiaires by typeStructureId.
     *
     * @param typeStructureId
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<TypeBeneficiaire> findInfosTypeBeneficiaireByTypeStructure(Long typeStructureId, String codeRegime) {
        log.debug("Request to get Type Beneficiaire By TypeStructure : {},{}", typeStructureId, codeRegime);
        if (codeRegime.equals("ROLE_ASSUREUR_UDAM")) {
            return typeBeneficiaireRepository.findInfosBytypeStructureIdGroupByCategorie(typeStructureId);
        } else {
            return typeBeneficiaireRepository.findInfosBytypeStructureId(typeStructureId);
        }
    }

    /**
     * Get all the typeBeneficiaires.
     *
     *
     * @param structureId the id of structure
     * @return the list of type beneficiaire for a specific structure
     */
    @Transactional(readOnly = true)
    public List<TypeBeneficiaireDTO> getTypeBeneficiairesByStructureId(Long structureId) {
        log.debug("Request to get all TypeBeneficiaires");
        return typeBeneficiaireRepository.getTypeBeneficiairesByStructureId(structureId).stream()
                .map(typeBeneficiaireMapper::toDto)
                .collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     * Get all the typeBeneficiaires.
     *
     *
     * @param structureId the id of structure
     * @return the list of type beneficiaire for a specific structure
     */
    @Transactional(readOnly = true)
    public List<TypeBeneficiaireDTO> getTypeBeneficiairesByCategorieTBId(Long categorieTBId) {
        log.debug("Request to get all TypeBeneficiaires");
        return typeBeneficiaireRepository.getTypeBeneficiairesByCategorieTBId(categorieTBId).stream()
                .map(typeBeneficiaireMapper::toDto)
                .collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     * Get all TB Classique.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */

    @Transactional(readOnly = true)
    public Long nbTBClassiqueFiltre(Long structureId, Instant dateDebut, Instant dateFin, Long categorieTBId) {
        log.debug("Request to get all Beneficiaires à jour");
        return typeBeneficiaireRepository.nbTBClassiqueFiltre(structureId, dateDebut, dateFin, categorieTBId);
    }

    /**
     * Get all TB CMU ELEVE.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */

    @Transactional(readOnly = true)
    public Long nbTBCmuEleveFiltre(Long structureId, Instant dateDebut, Instant dateFin, List<Long> tbIds) {
        log.debug("Request to get all Beneficiaires à jour");
        return typeBeneficiaireRepository.nbTBCmuEleveFiltre(structureId, dateDebut, dateFin, tbIds);
    }

    /**
     * Get all TB Autre.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */

    @Transactional(readOnly = true)
    public Long nbTBCmuDaaraFiltre(Long structureId, Instant dateDebut, Instant dateFin, List<Long> tbIdDas) {

        log.debug("Request to get all Beneficiaires à jour");
        return typeBeneficiaireRepository.nbTBCmuDaaraFiltre(structureId, dateDebut, dateFin, tbIdDas);
    }

    public Long nbTBAutreFiltre(Long structureId,Instant dateDebut,Instant dateFin,Long categorieTBClassicId,Long categorieTBBSFId,Long categorieTBCECId,List<Long> tbIds,List<Long> tbIdDas) {
        return typeBeneficiaireRepository.nbTBAutreFiltre(structureId,dateDebut,dateFin,categorieTBClassicId,categorieTBBSFId,categorieTBCECId,tbIds,tbIdDas);
    }


    // Service pour recuperer l'API optimisée
    @Transactional(readOnly = true)
    public Map<Long, Long> countByCategories(Long structureId, Instant dateDebut, Instant dateFin, List<Long> categorieIds) {
        List<Object[]> results = typeBeneficiaireRepository.countByCategories(structureId, dateDebut, dateFin, categorieIds);

        // Convertir la liste des résultats en un map {categorieId -> count}
        Map<Long, Long> categoryCounts = new HashMap<>();
        for (Object[] result : results) {
            categoryCounts.put((Long) result[0], (Long) result[1]);
        }
        return categoryCounts;
    }


    public Long nbreTB(Long structureId) {
        return typeBeneficiaireRepository.nbreTB(structureId);
    }



    @Transactional(readOnly = true)
    public Optional<TypeBeneficiaireDTO> findByIdSunu(Long structureId,Long id) {
        return typeBeneficiaireRepository.findByIdSunu(structureId,id)
            .map(typeBeneficiaireMapper::toDto);
    }

}
