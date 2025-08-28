package sn.cmu.udam.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.cmu.udam.domain.PaquetSoin;
import sn.cmu.udam.domain.TypeBeneficiairePaquetSoin;
import sn.cmu.udam.repository.TypeBeneficiairePaquetSoinRepository;
import sn.cmu.udam.service.dto.TypeBeneficiairePaquetSoinsDTO;
import sn.cmu.udam.service.mapper.TypeBeneficiairePaquetSoinMapper;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service Implementation for managing {@link PaquetSoin}.
 */
@Service
@Transactional
public class TypeBeneficiairePaquetSoinService {

    private final Logger log = LoggerFactory.getLogger(TypeBeneficiairePaquetSoinService.class);

    private final TypeBeneficiairePaquetSoinRepository typeBeneficiairePaquetSoinRepository;

    private final TypeBeneficiairePaquetSoinMapper typeBeneficiairePaquetSoinMapper;

    public TypeBeneficiairePaquetSoinService(
       TypeBeneficiairePaquetSoinRepository typeBeneficiairePaquetSoinRepository,
       TypeBeneficiairePaquetSoinMapper typeBeneficiairePaquetSoinMapper) {
        this.typeBeneficiairePaquetSoinRepository = typeBeneficiairePaquetSoinRepository;
        this.typeBeneficiairePaquetSoinMapper = typeBeneficiairePaquetSoinMapper;
    }

    /**
     * Save a typeBeneficiairePaquetSoin.
     *
     * @param typeBeneficiairePaquetSoinDTO the entity to save.
     * @return the persisted entity.
     */
    public TypeBeneficiairePaquetSoinsDTO save(TypeBeneficiairePaquetSoinsDTO typeBeneficiairePaquetSoinDTO) {
        log.debug("Request to save typeBeneficiairePaquetSoin : {}", typeBeneficiairePaquetSoinDTO);
        TypeBeneficiairePaquetSoin typeBeneficiairePaquetSoin = typeBeneficiairePaquetSoinMapper.toEntity(typeBeneficiairePaquetSoinDTO);
        typeBeneficiairePaquetSoin = typeBeneficiairePaquetSoinRepository.save(typeBeneficiairePaquetSoin);
        return typeBeneficiairePaquetSoinMapper.toDto(typeBeneficiairePaquetSoin);
    }


    /**
     * Get all the PaquetSoin by TypeBeneficiaire.
     *
     * @param typeBeneficiaireId the id of the TypeBeneficiaire
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<TypeBeneficiairePaquetSoinsDTO> getPaquetSointByTypeBeneficiaireDetails(Long typeBeneficiaireId, Pageable pageable) {
        log.debug("Request to get Page of ServiceOffert by PaquetSoin : {}", typeBeneficiaireId);
        return typeBeneficiairePaquetSoinRepository
            .getPaquetSointByTypeBeneficiaireDetails(typeBeneficiaireId, pageable).
            map(typeBeneficiairePaquetSoinMapper::toDto);
    }

    /**
     * Partially update a typeBeneficiairepaquetSoin.
     *
     * @param typeBeneficiairePaquetSoinDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<TypeBeneficiairePaquetSoinsDTO> partialUpdate(TypeBeneficiairePaquetSoinsDTO typeBeneficiairePaquetSoinDTO) {
        log.debug("Request to partially update typeBeneficiairePaquetSoin : {}", typeBeneficiairePaquetSoinDTO);

        return typeBeneficiairePaquetSoinRepository
            .findById(typeBeneficiairePaquetSoinDTO.getId())
            .map(
                existingTypeBeneficiairePaquetSoin -> {
                    typeBeneficiairePaquetSoinMapper.partialUpdate(existingTypeBeneficiairePaquetSoin, typeBeneficiairePaquetSoinDTO);
                    return existingTypeBeneficiairePaquetSoin;
                }
            )
            .map(typeBeneficiairePaquetSoinRepository::save)
            .map(typeBeneficiairePaquetSoinMapper::toDto);
    }

    /**
     * Get all the typeBeneficiairePaquetSoins.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<TypeBeneficiairePaquetSoinsDTO> findAll(Pageable pageable) {
        log.debug("Request to get all typeBeneficiairePaquetSoins");
        return typeBeneficiairePaquetSoinRepository.findAll(pageable).map(typeBeneficiairePaquetSoinMapper::toDto);
    }


    /**
     * Get one typeBeneficiairePaquetSoin by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<TypeBeneficiairePaquetSoinsDTO> findOne(Long id) {
        log.debug("Request to get typeBeneficiairePaquetSoin : {}", id);
        return typeBeneficiairePaquetSoinRepository.findById(id).map(typeBeneficiairePaquetSoinMapper::toDto);
    }

    /**
     * Delete the typeBeneficiairePaquetSoin by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        log.debug("Request to delete typeBeneficiairePaquetSoin : {}", id);
        typeBeneficiairePaquetSoinRepository.deleteById(id);
    }


    /**
     * Get all the  PaquetSoin  by typeBeneficiaire.
     *
     * @param typeBeneficiaireId the id of the PaquetSoin
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<TypeBeneficiairePaquetSoinsDTO> getPaquetSoinsupByTypeBeneficiaire(Long typeBeneficiaireId) {
        log.debug("Request to get List of  PaquetSoin  by typeBeneficiaire : {}", typeBeneficiaireId);
        return typeBeneficiairePaquetSoinRepository
            .getPaquetSoinsupByTypeBeneficiaire(typeBeneficiaireId)
            .stream()
            .map(typeBeneficiairePaquetSoinMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     * Get all the  PaquetSoin  by typeBeneficiaire.
     *
     * @param typeBeneficiaireId the id of the PaquetSoin
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<TypeBeneficiairePaquetSoinsDTO> getPaquetSoinByTypeBeneficiaire(Long typeBeneficiaireId) {
        log.debug("Request to get List of  PaquetSoin  by typeBeneficiaire : {}", typeBeneficiaireId);
        return typeBeneficiairePaquetSoinRepository
            .getPaquetSoinByTypeBeneficiaire(typeBeneficiaireId)
            .stream()
            .map(typeBeneficiairePaquetSoinMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }



    /**
     * Get all the PaquetSoin by PaquetSoin.
     *
     * @param paquetSoinId the id of the PaquetSoin
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<TypeBeneficiairePaquetSoinsDTO> getPaquetSoinByPaquetSoinDetails(Long paquetSoinId, Pageable pageable) {
        log.debug("Request to get Page of PaquetSoin by PaquetSoin : {}", paquetSoinId);
        return typeBeneficiairePaquetSoinRepository
            .getPaquetSointByTypeBeneficiaireDetails(paquetSoinId, pageable).map(typeBeneficiairePaquetSoinMapper::toDto);
    }


    /**
     * Get all the serviceOffertConventions by paquetSoinId.
     *
     * @param paquetSoinId the id of the PaquetSoin
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<TypeBeneficiairePaquetSoinsDTO> getTypeBeneficiairePaquetSoinByPaquet(Long paquetSoinId ) {
        log.debug("Request to get List of ServiceOffert by PaquetSoin : {}", paquetSoinId);
        return typeBeneficiairePaquetSoinRepository.getTypeBeneficiairePaquetSoinByPaquet(paquetSoinId).stream()
            .map(typeBeneficiairePaquetSoinMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }


    /**
     * Get all the PaquetSoin by PaquetSoin.
     *
     * @param prestataireID the id of the Prestataire
     * @param structureID the id of the Structure
     * @return the list of entities
     */
   /* @Transactional(readOnly = true)
    public List<TypeBeneficiairePaquetSoinDTO> getServiceIDPaquetSoin(Long prestataireID, Long structureID) {
        log.debug("Request to get List of PaquetSoin by prestataire and structure : {} {}", prestataireID, structureID);
        return typeBeneficiairePaquetSoinRepository
            .getServiceIDPaquetSoin(prestataireID, structureID)
            .stream()
            .map(typeBeneficiairePaquetSoinMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }*/

    /**
     * Get all the PaquetSoin by Structure.
     *
     * @param structureId the id of the structure
     * @return the list of entities
     */
  /*  @Transactional(readOnly = true)
    public Page<typeBeneficiairePaquetSoinDTO> getPaquetSoinByStructure(Long structureId, Pageable pageable) {
        log.debug("Request to get List of PaquetSoin by structure : {}", structureId);
        return typeBeneficiairePaquetSoinRepository
            .getPaquetSoinByStructure(structureId, pageable)
            .map(typeBeneficiairePaquetSoinMapper::toDto);
    }*/

    // abalde
    /**
     * Get all the ServicesByTypeBeneficiaires By TypeBeneficiaire.
     *
     * @param typeBeneficiaireId
     * @return the list of entities
     */
  /*   @Transactional(readOnly = true)
    public List<ServicesByTypeBeneficiaireDto> getServicesByTypeBeneficiaire(Long typeBeneficiaireId) {
        log.debug("Request to get All of ServicesByTypeBeneficiaires By TypeBeneficiaire : {}", typeBeneficiaireId);
        return typeBeneficiairePaquetSoinRepository.getServicesByTypeBeneficiaire(typeBeneficiaireId);
    } */
}
