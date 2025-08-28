package sn.cmu.udam.domain;

import java.time.Instant;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(PrestationExclueConvention.class)
public abstract class PrestationExclueConvention_ {

	public static volatile SingularAttribute<PrestationExclueConvention, Long> userUpdateId;
	public static volatile SingularAttribute<PrestationExclueConvention, Long> conventionId;
	public static volatile SingularAttribute<PrestationExclueConvention, Long> prestationId;
	public static volatile SingularAttribute<PrestationExclueConvention, Instant> dateInsert;
	public static volatile SingularAttribute<PrestationExclueConvention, Instant> dateUpdate;
	public static volatile SingularAttribute<PrestationExclueConvention, Long> userInsertId;
	public static volatile SingularAttribute<PrestationExclueConvention, Long> id;
	public static volatile SingularAttribute<PrestationExclueConvention, Long> paquetId;

	public static final String USER_UPDATE_ID = "userUpdateId";
	public static final String CONVENTION_ID = "conventionId";
	public static final String PRESTATION_ID = "prestationId";
	public static final String DATE_INSERT = "dateInsert";
	public static final String DATE_UPDATE = "dateUpdate";
	public static final String USER_INSERT_ID = "userInsertId";
	public static final String ID = "id";
	public static final String PAQUET_ID = "paquetId";

}

