package sn.cmu.udam.repository;

import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;
import sn.cmu.udam.domain.TypePiece;

/**
 * Spring Data SQL repository for the TypePiece entity.
 */
@SuppressWarnings("unused")
@Repository
public interface TypePieceRepository extends JpaRepository<TypePiece, Long> {}
