package sn.cmu.udam.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import sn.cmu.udam.domain.PrestationExclueConvention;

import java.util.List;

public interface PrestationExclueConventionRepository extends JpaRepository<PrestationExclueConvention, Long> {


    @Query("SELECT p FROM PrestationExclueConvention p WHERE p.conventionId= ?1 ")
    public List<PrestationExclueConvention> getPrestationExclueConventionByConventionId(Long conventionId);

    @Query("SELECT p FROM PrestationExclueConvention p WHERE p.paquetId= ?1 ")
    public List<PrestationExclueConvention> getPrestationExclueConventionByPaquetId(Long paquetId);

    @Query("SELECT p FROM PrestationExclueConvention p WHERE p.prestationId= ?1 ")
    public List<PrestationExclueConvention> getPrestationExclueConventionByPrestationId(Long prestationId);
}
