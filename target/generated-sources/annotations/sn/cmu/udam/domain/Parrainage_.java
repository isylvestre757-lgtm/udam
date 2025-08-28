package sn.cmu.udam.domain;

import java.time.Instant;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;
import sn.cmu.udam.domain.enumeration.EtatParrainage;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(Parrainage.class)
public abstract class Parrainage_ {

	public static volatile SingularAttribute<Parrainage, String> typeAdhesionId;
	public static volatile SingularAttribute<Parrainage, Integer> nombreBeneficiaire;
	public static volatile SingularAttribute<Parrainage, String> adresseContact;
	public static volatile SingularAttribute<Parrainage, String> codeMutuelle;
	public static volatile SingularAttribute<Parrainage, String> prenomContact;
	public static volatile SingularAttribute<Parrainage, Boolean> paimentAdhesion;
	public static volatile SingularAttribute<Parrainage, Double> montantAdhesion;
	public static volatile SingularAttribute<Parrainage, Instant> dateParrainage;
	public static volatile SingularAttribute<Parrainage, Long> structureId;
	public static volatile SingularAttribute<Parrainage, Long> idDepartement;
	public static volatile SingularAttribute<Parrainage, Parrain> parrain;
	public static volatile SingularAttribute<Parrainage, String> telephoneContact;
	public static volatile SingularAttribute<Parrainage, String> reference;
	public static volatile SingularAttribute<Parrainage, EtatParrainage> etatParrainage;
	public static volatile SingularAttribute<Parrainage, String> moyenPaiement;
	public static volatile SingularAttribute<Parrainage, Long> idRegion;
	public static volatile SingularAttribute<Parrainage, Double> montantCotisation;
	public static volatile SingularAttribute<Parrainage, Long> id;
	public static volatile SingularAttribute<Parrainage, String> numeroTransaction;
	public static volatile SingularAttribute<Parrainage, String> typeBeneficiaireId;
	public static volatile SingularAttribute<Parrainage, String> nomContact;

	public static final String TYPE_ADHESION_ID = "typeAdhesionId";
	public static final String NOMBRE_BENEFICIAIRE = "nombreBeneficiaire";
	public static final String ADRESSE_CONTACT = "adresseContact";
	public static final String CODE_MUTUELLE = "codeMutuelle";
	public static final String PRENOM_CONTACT = "prenomContact";
	public static final String PAIMENT_ADHESION = "paimentAdhesion";
	public static final String MONTANT_ADHESION = "montantAdhesion";
	public static final String DATE_PARRAINAGE = "dateParrainage";
	public static final String STRUCTURE_ID = "structureId";
	public static final String ID_DEPARTEMENT = "idDepartement";
	public static final String PARRAIN = "parrain";
	public static final String TELEPHONE_CONTACT = "telephoneContact";
	public static final String REFERENCE = "reference";
	public static final String ETAT_PARRAINAGE = "etatParrainage";
	public static final String MOYEN_PAIEMENT = "moyenPaiement";
	public static final String ID_REGION = "idRegion";
	public static final String MONTANT_COTISATION = "montantCotisation";
	public static final String ID = "id";
	public static final String NUMERO_TRANSACTION = "numeroTransaction";
	public static final String TYPE_BENEFICIAIRE_ID = "typeBeneficiaireId";
	public static final String NOM_CONTACT = "nomContact";

}

