package sn.cmu.udam.domain;

import java.time.Instant;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(PaquetSoinUnitePrestation.class)
public abstract class PaquetSoinUnitePrestation_ {

	public static volatile SingularAttribute<PaquetSoinUnitePrestation, Long> uniteId;
	public static volatile SingularAttribute<PaquetSoinUnitePrestation, Instant> dateCreation;
	public static volatile SingularAttribute<PaquetSoinUnitePrestation, Long> tauxCouverture;
	public static volatile SingularAttribute<PaquetSoinUnitePrestation, Integer> plafondParPeriode;
	public static volatile SingularAttribute<PaquetSoinUnitePrestation, PaquetSoin> paquetSoin;
	public static volatile SingularAttribute<PaquetSoinUnitePrestation, Double> dureePlafond;
	public static volatile SingularAttribute<PaquetSoinUnitePrestation, Long> idUserInsert;
	public static volatile SingularAttribute<PaquetSoinUnitePrestation, Long> idUserDelete;
	public static volatile SingularAttribute<PaquetSoinUnitePrestation, Long> id;
	public static volatile SingularAttribute<PaquetSoinUnitePrestation, Instant> dateSuppression;
	public static volatile SingularAttribute<PaquetSoinUnitePrestation, Boolean> etat;
	public static volatile SingularAttribute<PaquetSoinUnitePrestation, Double> plafondActe;

	public static final String UNITE_ID = "uniteId";
	public static final String DATE_CREATION = "dateCreation";
	public static final String TAUX_COUVERTURE = "tauxCouverture";
	public static final String PLAFOND_PAR_PERIODE = "plafondParPeriode";
	public static final String PAQUET_SOIN = "paquetSoin";
	public static final String DUREE_PLAFOND = "dureePlafond";
	public static final String ID_USER_INSERT = "idUserInsert";
	public static final String ID_USER_DELETE = "idUserDelete";
	public static final String ID = "id";
	public static final String DATE_SUPPRESSION = "dateSuppression";
	public static final String ETAT = "etat";
	public static final String PLAFOND_ACTE = "plafondActe";

}

