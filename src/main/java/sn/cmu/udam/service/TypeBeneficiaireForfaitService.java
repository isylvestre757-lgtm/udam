package sn.cmu.udam.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.cmu.udam.domain.Forfait;
import sn.cmu.udam.domain.TypeBeneficiaireForfait;
import sn.cmu.udam.repository.TypeBeneficiaireForfaitRepository;
import sn.cmu.udam.repository.TypeBeneficiaireForfaitRepository;
import sn.cmu.udam.service.dto.ServicesDuTypeBeneficiaireDTO;
import sn.cmu.udam.service.dto.TypeBeneficiaireForfaitDTO;
import sn.cmu.udam.service.mapper.TypeBeneficiaireForfaitMapper;
import sn.cmu.udam.service.mapper.TypeBeneficiaireForfaitMapper;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service Implementation for managing {@link Forfait}.
 */
@Service
@Transactional
public class TypeBeneficiaireForfaitService {

    private final Logger log = LoggerFactory.getLogger(TypeBeneficiaireForfaitService.class);

    private final TypeBeneficiaireForfaitRepository typeBeneficiaireForfaitRepository;

    private final TypeBeneficiaireForfaitMapper typeBeneficiaireForfaitMapper;

    public TypeBeneficiaireForfaitService(
       TypeBeneficiaireForfaitRepository typeBeneficiaireForfaitRepository,
       TypeBeneficiaireForfaitMapper typeBeneficiaireForfaitMapper) {
        this.typeBeneficiaireForfaitRepository = typeBeneficiaireForfaitRepository;
        this.typeBeneficiaireForfaitMapper = typeBeneficiaireForfaitMapper;
    }

    /**
     * Save a typeBeneficiaireForfait.
     *
     * @param typeBeneficiaireForfaitDTO the entity to save.
     * @return the persisted entity.
     */
    public TypeBeneficiaireForfaitDTO save(TypeBeneficiaireForfaitDTO typeBeneficiaireForfaitDTO) {
        log.debug("Request to save typeBeneficiaireForfait : {}", typeBeneficiaireForfaitDTO);
        TypeBeneficiaireForfait typeBeneficiaireForfait = typeBeneficiaireForfaitMapper.toEntity(typeBeneficiaireForfaitDTO);
        typeBeneficiaireForfait = typeBeneficiaireForfaitRepository.save(typeBeneficiaireForfait);
        return typeBeneficiaireForfaitMapper.toDto(typeBeneficiaireForfait);
    }


    /**
     * Get all the Forfait by TypeBeneficiaire.
     *
     * @param typeBeneficiaireId the id of the TypeBeneficiaire
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<TypeBeneficiaireForfaitDTO> getForfaitByTypeBeneficiaireDetails(Long typeBeneficiaireId, Pageable pageable) {
        log.debug("Request to get Page of ServiceOffert by Forfait : {}", typeBeneficiaireId);
        return typeBeneficiaireForfaitRepository
            .getForfaittByTypeBeneficiaireDetails(typeBeneficiaireId, pageable).
            map(typeBeneficiaireForfaitMapper::toDto);
    }

    /**
     * Partially update a typeBeneficiaireForfait.
     *
     * @param typeBeneficiaireForfaitDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<TypeBeneficiaireForfaitDTO> partialUpdate(TypeBeneficiaireForfaitDTO typeBeneficiaireForfaitDTO) {
        log.debug("Request to partially update typeBeneficiaireForfait : {}", typeBeneficiaireForfaitDTO);

        return typeBeneficiaireForfaitRepository
            .findById(typeBeneficiaireForfaitDTO.getId())
            .map(
                existingTypeBeneficiaireForfait -> {
                    typeBeneficiaireForfaitMapper.partialUpdate(existingTypeBeneficiaireForfait, typeBeneficiaireForfaitDTO);
                    return existingTypeBeneficiaireForfait;
                }
            )
            .map(typeBeneficiaireForfaitRepository::save)
            .map(typeBeneficiaireForfaitMapper::toDto);
    }

    /**
     * Get all the typeBeneficiaireForfaits.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<TypeBeneficiaireForfaitDTO> findAll(Pageable pageable) {
        log.debug("Request to get all typeBeneficiaireForfaits");
        return typeBeneficiaireForfaitRepository.findAll(pageable).map(typeBeneficiaireForfaitMapper::toDto);
    }


    /**
     * Get one typeBeneficiaireForfait by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<TypeBeneficiaireForfaitDTO> findOne(Long id) {
        log.debug("Request to get typeBeneficiaireForfait : {}", id);
        return typeBeneficiaireForfaitRepository.findById(id).map(typeBeneficiaireForfaitMapper::toDto);
    }

    /**
     * Delete the typeBeneficiaireForfait by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        log.debug("Request to delete typeBeneficiaireForfait : {}", id);
        typeBeneficiaireForfaitRepository.deleteById(id);
    }


    /**
     * Get all the  Forfait  by typeBeneficiaire.
     *
     * @param typeBeneficiaireId the id of the Forfait
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<TypeBeneficiaireForfaitDTO> getForfaitsupByTypeBeneficiaire(Long typeBeneficiaireId) {
        log.debug("Request to get List of  Forfait  by typeBeneficiaire : {}", typeBeneficiaireId);
        return typeBeneficiaireForfaitRepository
            .getForfaitsupByTypeBeneficiaire(typeBeneficiaireId)
            .stream()
            .map(typeBeneficiaireForfaitMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     * Get all the  Forfait  by typeBeneficiaire.
     *
     * @param typeBeneficiaireId the id of the Forfait
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<TypeBeneficiaireForfaitDTO> getForfaitByTypeBeneficiaire(Long typeBeneficiaireId) {
        log.debug("Request to get List of  Forfait  by typeBeneficiaire : {}", typeBeneficiaireId);
        return typeBeneficiaireForfaitRepository
            .getForfaitByTypeBeneficiaire(typeBeneficiaireId)
            .stream()
            .map(typeBeneficiaireForfaitMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }



    /**
     * Get all the Forfait by Forfait.
     *
     * @param ForfaitId the id of the Forfait
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<TypeBeneficiaireForfaitDTO> getForfaitByForfaitDetails(Long ForfaitId, Pageable pageable) {
        log.debug("Request to get Page of Forfait by Forfait : {}", ForfaitId);
        return typeBeneficiaireForfaitRepository
            .getForfaittByTypeBeneficiaireDetails(ForfaitId, pageable).map(typeBeneficiaireForfaitMapper::toDto);
    }


    /**
     * Get all the serviceOffertConventions by ForfaitId.
     *
     * @param ForfaitId the id of the Forfait
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<TypeBeneficiaireForfaitDTO> getTypeBeneficiaireForfaitByForfait(Long ForfaitId ) {
        log.debug("Request to get List of ServiceOffert by Forfait : {}", ForfaitId);
        return typeBeneficiaireForfaitRepository.getTypeBeneficiaireForfaitByForfait(ForfaitId).stream()
            .map(typeBeneficiaireForfaitMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }


    /**
     * Get all the Forfait by Forfait.
     *
     * @param prestataireID the id of the Prestataire
     * @param structureID the id of the Structure
     * @return the list of entities
     */
   /* @Transactional(readOnly = true)
    public List<TypeBeneficiaireForfaitDTO> getServiceIDForfait(Long prestataireID, Long structureID) {
        log.debug("Request to get List of Forfait by prestataire and structure : {} {}", prestataireID, structureID);
        return typeBeneficiaireForfaitRepository
            .getServiceIDForfait(prestataireID, structureID)
            .stream()
            .map(typeBeneficiaireForfaitMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }*/

    /**
     * Get all the Forfait by Structure.
     *
     * @param structureId the id of the structure
     * @return the list of entities
     */
  /*  @Transactional(readOnly = true)
    public Page<typeBeneficiaireForfaitDTO> getForfaitByStructure(Long structureId, Pageable pageable) {
        log.debug("Request to get List of Forfait by structure : {}", structureId);
        return typeBeneficiaireForfaitRepository
            .getForfaitByStructure(structureId, pageable)
            .map(typeBeneficiaireForfaitMapper::toDto);
    }*/

    // abalde
    /**
     * Get all the ServicesByTypeBeneficiaires By TypeBeneficiaire.
     *
     * @param typeBeneficiaireId
     * @return the list of entities
     */
     @Transactional(readOnly = true)
    public List<ServicesDuTypeBeneficiaireDTO> getServicesDuTypeBeneficiaire(Long typeBeneficiaireId) {
        log.debug("Request to get All of ServicesDuTypeBeneficiaires By TypeBeneficiaire : {}", typeBeneficiaireId);
        return typeBeneficiaireForfaitRepository.getServicesDuTypeBeneficiaireDTO(typeBeneficiaireId);
    } 
}
