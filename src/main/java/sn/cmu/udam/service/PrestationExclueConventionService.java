package sn.cmu.udam.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.cmu.udam.domain.PrestationExclueConvention;
import sn.cmu.udam.domain.Relation;
import sn.cmu.udam.repository.PrestationExclueConventionRepository;
import sn.cmu.udam.service.dto.PrestationExclueConventionDTO;
import sn.cmu.udam.service.dto.RelationDTO;
import sn.cmu.udam.service.mapper.PrestationExclueConventionMapper;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class PrestationExclueConventionService {

    private final Logger log = LoggerFactory.getLogger(PrestationExclueConventionService.class);

    private final PrestationExclueConventionRepository prestationExclueConventionRepository;

    private final PrestationExclueConventionMapper prestationExclueConventionMapper;

    public PrestationExclueConventionService(PrestationExclueConventionRepository prestationExclueConventionRepository, PrestationExclueConventionMapper prestationExclueConventionMapper) {
        this.prestationExclueConventionRepository = prestationExclueConventionRepository;
        this.prestationExclueConventionMapper = prestationExclueConventionMapper;
    }

    public PrestationExclueConventionDTO save(PrestationExclueConventionDTO prestationExclueConventionDTO) {
        log.debug("Request to save Relation : {}", prestationExclueConventionDTO);
        PrestationExclueConvention prestationExclueConvention = prestationExclueConventionMapper.toEntity(prestationExclueConventionDTO);
        prestationExclueConvention = prestationExclueConventionRepository.save(prestationExclueConvention);
        return prestationExclueConventionMapper.toDto(prestationExclueConvention);
    }

    public Page<PrestationExclueConventionDTO> findAll(Pageable pageable) {
        log.debug("Request to get all Relations");
        return prestationExclueConventionRepository.findAll(pageable).map(prestationExclueConventionMapper::toDto);
    }

    public List<PrestationExclueConventionDTO> findByConventionId(Long conventionId) {
        log.debug("Request to get all Relations");
        return prestationExclueConventionRepository.getPrestationExclueConventionByConventionId(conventionId).stream().map(prestationExclueConventionMapper::toDto).collect(Collectors.toCollection(LinkedList::new));
    }

    public List<PrestationExclueConventionDTO> findByPaquetId(Long paquetId) {
        log.debug("Request to get all Relations");
        return prestationExclueConventionRepository.getPrestationExclueConventionByPaquetId(paquetId).stream().map(prestationExclueConventionMapper::toDto).collect(Collectors.toCollection(LinkedList::new));
    }
    public List<PrestationExclueConventionDTO> findByPrestationId(Long prestationId) {
        log.debug("Request to get all Relations");
        return prestationExclueConventionRepository.getPrestationExclueConventionByPrestationId(prestationId).stream().map(prestationExclueConventionMapper::toDto).collect(Collectors.toCollection(LinkedList::new));
    }

    @Transactional(readOnly = true)
    public Optional<PrestationExclueConventionDTO> findOne(Long id) {
        log.debug("Request to get Relation : {}", id);
        return prestationExclueConventionRepository.findById(id).map(prestationExclueConventionMapper::toDto);
    }

    public void delete(Long id) {
        log.debug("Request to delete Relation : {}", id);
        prestationExclueConventionRepository.deleteById(id);
    }
}
