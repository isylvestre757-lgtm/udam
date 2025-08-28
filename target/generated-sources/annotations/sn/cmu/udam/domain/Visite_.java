package sn.cmu.udam.domain;

import java.time.Instant;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(Visite.class)
public abstract class Visite_ {

	public static volatile SingularAttribute<Visite, Long> userUpdateId;
	public static volatile SingularAttribute<Visite, Instant> dateInsert;
	public static volatile SingularAttribute<Visite, Instant> dateUpdate;
	public static volatile SingularAttribute<Visite, Long> structureId;
	public static volatile SingularAttribute<Visite, Long> userInsertId;
	public static volatile SingularAttribute<Visite, Long> id;

	public static final String USER_UPDATE_ID = "userUpdateId";
	public static final String DATE_INSERT = "dateInsert";
	public static final String DATE_UPDATE = "dateUpdate";
	public static final String STRUCTURE_ID = "structureId";
	public static final String USER_INSERT_ID = "userInsertId";
	public static final String ID = "id";

}

