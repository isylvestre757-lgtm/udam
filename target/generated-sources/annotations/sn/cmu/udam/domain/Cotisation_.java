package sn.cmu.udam.domain;

import java.time.LocalDate;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(Cotisation.class)
public abstract class Cotisation_ {

	public static volatile SingularAttribute<Cotisation, Long> userUpdateId;
	public static volatile SingularAttribute<Cotisation, Boolean> renouvellement;
	public static volatile SingularAttribute<Cotisation, Long> structureId;
	public static volatile SingularAttribute<Cotisation, Double> montant;
	public static volatile SingularAttribute<Cotisation, Boolean> ecritureComptable;
	public static volatile SingularAttribute<Cotisation, Integer> delaiObservation;
	public static volatile SingularAttribute<Cotisation, Integer> nbreJours;
	public static volatile SingularAttribute<Cotisation, Beneficiaire> beneficiaire;
	public static volatile SingularAttribute<Cotisation, Adhesion> adhesion;
	public static volatile SingularAttribute<Cotisation, TypeBeneficiaire> typeBeneficiaire;
	public static volatile SingularAttribute<Cotisation, LocalDate> dateDebut;
	public static volatile SingularAttribute<Cotisation, LocalDate> dateCotisation;
	public static volatile SingularAttribute<Cotisation, LocalDate> dateInsert;
	public static volatile SingularAttribute<Cotisation, LocalDate> dateUpdate;
	public static volatile SingularAttribute<Cotisation, Boolean> estPaye;
	public static volatile SingularAttribute<Cotisation, Long> userInsertId;
	public static volatile SingularAttribute<Cotisation, Long> id;
	public static volatile SingularAttribute<Cotisation, LocalDate> dateFin;
	public static volatile SingularAttribute<Cotisation, TypeCotisation> typeCotisation;
	public static volatile SingularAttribute<Cotisation, String> statut;

	public static final String USER_UPDATE_ID = "userUpdateId";
	public static final String RENOUVELLEMENT = "renouvellement";
	public static final String STRUCTURE_ID = "structureId";
	public static final String MONTANT = "montant";
	public static final String ECRITURE_COMPTABLE = "ecritureComptable";
	public static final String DELAI_OBSERVATION = "delaiObservation";
	public static final String NBRE_JOURS = "nbreJours";
	public static final String BENEFICIAIRE = "beneficiaire";
	public static final String ADHESION = "adhesion";
	public static final String TYPE_BENEFICIAIRE = "typeBeneficiaire";
	public static final String DATE_DEBUT = "dateDebut";
	public static final String DATE_COTISATION = "dateCotisation";
	public static final String DATE_INSERT = "dateInsert";
	public static final String DATE_UPDATE = "dateUpdate";
	public static final String EST_PAYE = "estPaye";
	public static final String USER_INSERT_ID = "userInsertId";
	public static final String ID = "id";
	public static final String DATE_FIN = "dateFin";
	public static final String TYPE_COTISATION = "typeCotisation";
	public static final String STATUT = "statut";

}

