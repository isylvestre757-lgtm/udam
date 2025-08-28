package sn.cmu.udam.domain;

import java.time.Instant;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(ForfaitPrestation.class)
public abstract class ForfaitPrestation_ {

	public static volatile SingularAttribute<ForfaitPrestation, Instant> dateCreation;
	public static volatile SingularAttribute<ForfaitPrestation, Forfait> forfait;
	public static volatile SingularAttribute<ForfaitPrestation, Long> prestationId;
	public static volatile SingularAttribute<ForfaitPrestation, Long> idUserInsert;
	public static volatile SingularAttribute<ForfaitPrestation, Long> idUserDelete;
	public static volatile SingularAttribute<ForfaitPrestation, Long> id;
	public static volatile SingularAttribute<ForfaitPrestation, Instant> dateSuppression;
	public static volatile SingularAttribute<ForfaitPrestation, Boolean> etat;

	public static final String DATE_CREATION = "dateCreation";
	public static final String FORFAIT = "forfait";
	public static final String PRESTATION_ID = "prestationId";
	public static final String ID_USER_INSERT = "idUserInsert";
	public static final String ID_USER_DELETE = "idUserDelete";
	public static final String ID = "id";
	public static final String DATE_SUPPRESSION = "dateSuppression";
	public static final String ETAT = "etat";

}

