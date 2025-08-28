package sn.cmu.udam.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.cmu.udam.domain.DocumentAdministratif;
import sn.cmu.udam.repository.DocumentAdministratifRepository;
import sn.cmu.udam.service.dto.DocumentAdministratifDTO;
import sn.cmu.udam.service.mapper.DocumentAdministratifMapper;


import java.util.Optional;

/**
 * Service Implementation for managing {@link DocumentAdministratif}.
 */
@Service
@Transactional
public class DocumentAdministratifService  {

    private final Logger log = LoggerFactory.getLogger(DocumentAdministratifService.class);

    private final DocumentAdministratifRepository documentAdministratifRepository;

    private final DocumentAdministratifMapper documentAdministratifMapper;

    public DocumentAdministratifService(
        DocumentAdministratifRepository documentAdministratifRepository,
        DocumentAdministratifMapper documentAdministratifMapper
    ) {
        this.documentAdministratifRepository = documentAdministratifRepository;
        this.documentAdministratifMapper = documentAdministratifMapper;
    }


    public DocumentAdministratifDTO save(DocumentAdministratifDTO documentAdministratifDTO) {
        log.debug("Request to save DocumentAdministratif : {}", documentAdministratifDTO);
        DocumentAdministratif documentAdministratif = documentAdministratifMapper.toEntity(documentAdministratifDTO);
        documentAdministratif = documentAdministratifRepository.save(documentAdministratif);
        return documentAdministratifMapper.toDto(documentAdministratif);
    }


    public Optional<DocumentAdministratifDTO> partialUpdate(DocumentAdministratifDTO documentAdministratifDTO) {
        log.debug("Request to partially update DocumentAdministratif : {}", documentAdministratifDTO);

        return documentAdministratifRepository
            .findById(documentAdministratifDTO.getId())
            .map(
                existingDocumentAdministratif -> {
                    documentAdministratifMapper.partialUpdate(existingDocumentAdministratif, documentAdministratifDTO);
                    return existingDocumentAdministratif;
                }
            )
            .map(documentAdministratifRepository::save)
            .map(documentAdministratifMapper::toDto);
    }


    @Transactional(readOnly = true)
    public Page<DocumentAdministratifDTO> findAll(Pageable pageable) {
        log.debug("Request to get all DocumentAdministratifs");
        return documentAdministratifRepository.findAll(pageable).map(documentAdministratifMapper::toDto);
    }


    @Transactional(readOnly = true)
    public Optional<DocumentAdministratifDTO> findOne(Long id) {
        log.debug("Request to get DocumentAdministratif : {}", id);
        return documentAdministratifRepository.findById(id).map(documentAdministratifMapper::toDto);
    }


    public void delete(Long id) {
        log.debug("Request to delete DocumentAdministratif : {}", id);
        documentAdministratifRepository.deleteById(id);
    }


    @Transactional(readOnly = true)
    public Page<DocumentAdministratifDTO> findByProprietaireId(Long proprietaireId, String typeEntite, Pageable pageable) {
        log.debug("Request to get list DocumentAdministratifs By Proprietaire");

        return documentAdministratifRepository.findByProprietaireId(proprietaireId, typeEntite, pageable).map(documentAdministratifMapper::toDto);
    }
}
