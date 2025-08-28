package sn.cmu.udam.service;

import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.cmu.udam.domain.TypePiece;
import sn.cmu.udam.repository.TypePieceRepository;
import sn.cmu.udam.service.dto.TypePieceDTO;
import sn.cmu.udam.service.mapper.TypePieceMapper;

/**
 * Service Implementation for managing {@link TypePiece}.
 */
@Service
@Transactional
public class TypePieceService {

    private final Logger log = LoggerFactory.getLogger(TypePieceService.class);

    private final TypePieceRepository typePieceRepository;

    private final TypePieceMapper typePieceMapper;

    public TypePieceService(TypePieceRepository typePieceRepository, TypePieceMapper typePieceMapper) {
        this.typePieceRepository = typePieceRepository;
        this.typePieceMapper = typePieceMapper;
    }

    /**
     * Save a typePiece.
     *
     * @param typePieceDTO the entity to save.
     * @return the persisted entity.
     */
    public TypePieceDTO save(TypePieceDTO typePieceDTO) {
        log.debug("Request to save TypePiece : {}", typePieceDTO);
        TypePiece typePiece = typePieceMapper.toEntity(typePieceDTO);
        typePiece = typePieceRepository.save(typePiece);
        return typePieceMapper.toDto(typePiece);
    }

    /**
     * Partially update a typePiece.
     *
     * @param typePieceDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<TypePieceDTO> partialUpdate(TypePieceDTO typePieceDTO) {
        log.debug("Request to partially update TypePiece : {}", typePieceDTO);

        return typePieceRepository
            .findById(typePieceDTO.getId())
            .map(
                existingTypePiece -> {
                    typePieceMapper.partialUpdate(existingTypePiece, typePieceDTO);
                    return existingTypePiece;
                }
            )
            .map(typePieceRepository::save)
            .map(typePieceMapper::toDto);
    }

    /**
     * Get all the typePieces.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<TypePieceDTO> findAll(Pageable pageable) {
        log.debug("Request to get all TypePieces");
        return typePieceRepository.findAll(pageable).map(typePieceMapper::toDto);
    }

    /**
     * Get one typePiece by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<TypePieceDTO> findOne(Long id) {
        log.debug("Request to get TypePiece : {}", id);
        return typePieceRepository.findById(id).map(typePieceMapper::toDto);
    }

    /**
     * Delete the typePiece by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        log.debug("Request to delete TypePiece : {}", id);
        typePieceRepository.deleteById(id);
    }
}
