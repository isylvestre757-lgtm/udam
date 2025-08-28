package sn.cmu.udam.domain;

import java.time.Instant;
import java.time.LocalDate;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(PrestationConvention.class)
public abstract class PrestationConvention_ {

	public static volatile SingularAttribute<PrestationConvention, Convention> convention;
	public static volatile SingularAttribute<PrestationConvention, LocalDate> dateCreation;
	public static volatile SingularAttribute<PrestationConvention, Long> userDeleteId;
	public static volatile SingularAttribute<PrestationConvention, Long> userInsertId;
	public static volatile SingularAttribute<PrestationConvention, Long> id;
	public static volatile SingularAttribute<PrestationConvention, Instant> dateSuppression;
	public static volatile SingularAttribute<PrestationConvention, Boolean> etat;
	public static volatile SingularAttribute<PrestationConvention, Long> forfaitPrestationId;

	public static final String CONVENTION = "convention";
	public static final String DATE_CREATION = "dateCreation";
	public static final String USER_DELETE_ID = "userDeleteId";
	public static final String USER_INSERT_ID = "userInsertId";
	public static final String ID = "id";
	public static final String DATE_SUPPRESSION = "dateSuppression";
	public static final String ETAT = "etat";
	public static final String FORFAIT_PRESTATION_ID = "forfaitPrestationId";

}

