package sn.cmu.udam.domain;

import java.time.Instant;
import java.time.LocalDate;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(ConventionForfait.class)
public abstract class ConventionForfait_ {

	public static volatile SingularAttribute<ConventionForfait, Convention> convention;
	public static volatile SingularAttribute<ConventionForfait, LocalDate> dateCreation;
	public static volatile SingularAttribute<ConventionForfait, Long> forfaitId;
	public static volatile SingularAttribute<ConventionForfait, Long> idUserInsert;
	public static volatile SingularAttribute<ConventionForfait, Long> idUserDelete;
	public static volatile SingularAttribute<ConventionForfait, Long> id;
	public static volatile SingularAttribute<ConventionForfait, Instant> dateSuppression;
	public static volatile SingularAttribute<ConventionForfait, Boolean> etat;

	public static final String CONVENTION = "convention";
	public static final String DATE_CREATION = "dateCreation";
	public static final String FORFAIT_ID = "forfaitId";
	public static final String ID_USER_INSERT = "idUserInsert";
	public static final String ID_USER_DELETE = "idUserDelete";
	public static final String ID = "id";
	public static final String DATE_SUPPRESSION = "dateSuppression";
	public static final String ETAT = "etat";

}

