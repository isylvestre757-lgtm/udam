package sn.cmu.udam.service;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import sn.cmu.udam.domain.*;
import sn.cmu.udam.domain.enumeration.EtatParrainage;
import sn.cmu.udam.domain.enumeration.EtatParrainageBeneficiaire;
import sn.cmu.udam.repository.BeneficiaireSunuRepository;
import sn.cmu.udam.repository.ParrainRepository;
import sn.cmu.udam.repository.ParrainageBeneficiaireRepository;
import sn.cmu.udam.repository.ParrainageRepository;
import sn.cmu.udam.service.dto.*;
import sn.cmu.udam.service.mapper.BeneficiaireSunuMapper;
import sn.cmu.udam.service.mapper.ParrainMapper;
import sn.cmu.udam.service.mapper.ParrainageBeneficiaireMapper;
import sn.cmu.udam.service.mapper.ParrainageMapper;

/**
 * Service Implementation for managing Parrainage.
 */
@Service
@Transactional
public class ParrainageService {

    private final Logger log = LoggerFactory.getLogger(ParrainageService.class);

    private final ParrainageRepository parrainageRepository;

    private final ParrainageMapper parrainageMapper;

    private final ParrainRepository parrainRepository;

    private final ParrainMapper parrainMapper;

    private final BeneficiaireSunuRepository beneficiaireSunuRepository;

    private final BeneficiaireSunuMapper beneficiaireSunuMapper;

    private final ParrainageBeneficiaireRepository parrainageBeneficiaireRepository;

    private final ParrainageBeneficiaireMapper parrainageBeneficiaireMapper;
    private final BeneficiaireService beneficiaireService;









	public ParrainageService(ParrainageRepository parrainageRepository, ParrainageMapper parrainageMapper,
                             ParrainRepository parrainRepository, ParrainMapper parrainMapper,
                             BeneficiaireSunuRepository beneficiaireSunuRepository, BeneficiaireSunuMapper beneficiaireSunuMapper,
                             ParrainageBeneficiaireRepository parrainageBeneficiaireRepository,
                             ParrainageBeneficiaireMapper parrainageBeneficiaireMapper, BeneficiaireService beneficiaireService) {
		super();
		this.parrainageRepository = parrainageRepository;
		this.parrainageMapper = parrainageMapper;
		this.parrainRepository = parrainRepository;
		this.parrainMapper = parrainMapper;
		this.beneficiaireSunuRepository = beneficiaireSunuRepository;
		this.beneficiaireSunuMapper = beneficiaireSunuMapper;
		this.parrainageBeneficiaireRepository = parrainageBeneficiaireRepository;
		this.parrainageBeneficiaireMapper = parrainageBeneficiaireMapper;
        this.beneficiaireService = beneficiaireService;
    }

	/**
     * Save a parrainage.
     *
     * @param parrainageDTO the entity to save
     * @return the persisted entity
     */
    public ParrainageDTO save(ParrainageDTO parrainageDTO) {
        log.debug("Request to save Parrainage : {}", parrainageDTO);
        Parrainage parrainage = parrainageMapper.toEntity(parrainageDTO);
        parrainage = parrainageRepository.save(parrainage);
        return parrainageMapper.toDto(parrainage);
    }

    /**
     * Get all the parrainages.
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<ParrainageDTO> findAll(Pageable pageable) {
        log.debug("Request to get all Parrainages");
        return parrainageRepository.findAll(pageable)
            .map(parrainageMapper::toDto);
    }


    /**
     * Get all the parrainages.
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<ParrainageDTO> findAllByEtat(EtatParrainage etatParrainage,Pageable pageable) {
        log.debug("Request to get all Parrainages");
        return parrainageRepository.findAllByEtat(etatParrainage,pageable)
            .map(parrainageMapper::toDto);
    }


    /**
     * Get all the parrainages.
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<ParrainageDTO> findAllByEtatByCodeStructure(EtatParrainage etatParrainage,String codeMutuelle,Pageable pageable) {
        log.debug("Request to get all Parrainages");
        return parrainageRepository.findAllByEtatByCodeStructure(etatParrainage,codeMutuelle,pageable)
            .map(parrainageMapper::toDto);
    }


    /**
     * Get one parrainage by id.
     *
     * @param id the id of the entity
     * @return the entity
     */
    @Transactional(readOnly = true)
    public Optional<ParrainageDTO> findOne(Long id) {
        log.debug("Request to get Parrainage : {}", id);
        return parrainageRepository.findById(id)
            .map(parrainageMapper::toDto);
    }

    /**
     * Delete the parrainage by id.
     *
     * @param id the id of the entity
     */
    public void delete(Long id) {
        log.debug("Request to delete Parrainage : {}", id);        parrainageRepository.deleteById(id);
    }


    /**
     * Get all the parrainages.
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<ParrainageDTO> findAllByParams(EtatParrainage etatParrainage,String nomPrenomParrain,Instant fromDate, Instant toDate,Pageable pageable) {
        log.debug("Request to get all Parrainages");
        return parrainageRepository.findAllByParams(etatParrainage,nomPrenomParrain,fromDate, toDate,pageable)
            .map(parrainageMapper::toDto);
    }

       /**
     * Get all the parrainages.
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<ParrainageDTO> findAllByParamsByStructure(EtatParrainage etatParrainage,String nomPrenomParrain,Instant fromDate, Instant toDate,String codeMutuelle,Pageable pageable) {
        log.debug("Request to get all Parrainages");
        return parrainageRepository.findAllByParamsByStructure(etatParrainage,nomPrenomParrain,fromDate, toDate,codeMutuelle,pageable)
            .map(parrainageMapper::toDto);
    }

    /**
     * Save a parrainage.
     *
     * @param parrainageDTO the entity to save
     * @return the persisted entity
     */
    public ParrainageDTO saveParrainage(ParrainDTO parrainDTO, String codeMutuelle,ParrainageDTO parrainageDTO ,List<BeneficiaireSunuDTO> beneficiaireSunus) {
        log.debug("Request to save parrain : {}", parrainDTO);
        log.debug("Request to save Parrainage : {}", parrainageDTO);
        log.debug("Request to save ParrainageBeneficiaire : {}", beneficiaireSunus);

        Parrain parrain = parrainMapper.toEntity(parrainDTO);
        parrain.setDateInscription(Instant.now());
        parrain = parrainRepository.save(parrain);

        Parrainage parrainage = parrainageMapper.toEntity(parrainageDTO);
        parrainage.setDateParrainage(Instant.now());
        parrainage.setCodeMutuelle(codeMutuelle);
        parrainage.setParrain(parrain);
        parrainage.setEtatParrainage(EtatParrainage.ENREGISTRE);
        parrainage = parrainageRepository.save(parrainage);
        if(beneficiaireSunus!=null)
        {
            for (BeneficiaireSunuDTO beneficiaireSunuDTO : beneficiaireSunus) {
                BeneficiaireSunu beneficiaireSunu = beneficiaireSunuMapper.toEntity(beneficiaireSunuDTO);
                beneficiaireSunu = beneficiaireSunuRepository.save(beneficiaireSunu);

                   ParrainageBeneficiaireDTO parrainageBeneficiaireDTO=new ParrainageBeneficiaireDTO();
                   parrainageBeneficiaireDTO.setBeneficiaireSunu(beneficiaireSunuMapper.toDto(beneficiaireSunu));
                   parrainageBeneficiaireDTO.setParrainage(parrainageMapper.toDto(parrainage));
                ParrainageBeneficiaire parrainageBeneficiaire = parrainageBeneficiaireMapper.toEntity(parrainageBeneficiaireDTO);
                parrainageBeneficiaire = parrainageBeneficiaireRepository.save(parrainageBeneficiaire);
          }
        }

        return parrainageMapper.toDto(parrainage);
    }

    protected String generateCode(Adhesion adhesionDTO){

        List<BeneficiaireDTO> beneficiaires = beneficiaireService.listNbreAdherent(adhesionDTO.getStructureId());
        log.debug("taillle des adherents : {}", beneficiaires.size());

        // Lister le nombre de population dans la structure
        List<BeneficiaireDTO> beneficiairesP = beneficiaireService.listPopulation(adhesionDTO.getStructureId());
        log.debug("taillle Population : {}", beneficiairesP.size());
        return null;
    }



    /**
     * Save a parrainage.
     *
     * @param parrainageDTO the entity to save
     * @return the persisted entity
     */
    public ParrainageDTO validation(ParrainageDTO parrainageDTO) {
        log.debug("Request to save Parrainage : {}", parrainageDTO);
        Parrainage parrainage = parrainageMapper.toEntity(parrainageDTO);

      /*  for(BeneficiaireSunuDTO benef: parrainageDTO.getBeneficiaireSunus())
        {

            BeneficiaireSunu beneficiaireSunu= beneficiaireSunuMapper.toEntity(benef);
        	beneficiaireSunu=beneficiaireSunuRepository.save(beneficiaireSunu);
        	BeneficiaireSunuDTO beneficiaireSunuDTO= beneficiaireSunuMapper.toDto(beneficiaireSunu);

            ParrainageBeneficiaireDTO parrainageBeneficiaireDTO=new ParrainageBeneficiaireDTO();

            Optional<ParrainageBeneficiaire> optParrainageBeneficiaire =this.parrainageBeneficiaireRepository.findParrainageByBeneficiaireAndStructure(parrainageDTO.getCodeMutuelle(), beneficiaireSunuDTO.getId());
            if(optParrainageBeneficiaire.isPresent())
            parrainageBeneficiaireDTO=parrainageBeneficiaireMapper.toDto(optParrainageBeneficiaire.get());

            parrainageBeneficiaireDTO.setEtatParrainageBeneficiaire(EtatParrainageBeneficiaire.TRAITE);
            parrainageBeneficiaireDTO.setParrainage(parrainageDTO);
        	parrainageBeneficiaireDTO.setBeneficiaireSunu(beneficiaireSunuDTO);
        	ParrainageBeneficiaire parrainageBeneficiaire = parrainageBeneficiaireMapper.toEntity(parrainageBeneficiaireDTO);
            parrainageBeneficiaire = parrainageBeneficiaireRepository.save(parrainageBeneficiaire);

            Integer nbrBeneficiaireSunu=parrainageBeneficiaireRepository.countBeneficiaireSunuByParrainage(parrainageDTO.getId());

            if(nbrBeneficiaireSunu == parrainageDTO.getNombreBeneficiaire())
            {
                parrainage.setEtatParrainage(EtatParrainage.TRAITE);
                parrainage = parrainageRepository.save(parrainage);
            }


        }
        */
        
        parrainage.setEtatParrainage(EtatParrainage.TRAITE);
        parrainage = parrainageRepository.save(parrainage);

        return parrainageMapper.toDto(parrainage);
    }





}
