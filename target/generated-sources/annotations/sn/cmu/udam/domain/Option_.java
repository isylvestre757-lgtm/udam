package sn.cmu.udam.domain;

import java.time.Instant;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(Option.class)
public abstract class Option_ {

	public static volatile SingularAttribute<Option, Long> userUpdateId;
	public static volatile SingularAttribute<Option, Instant> dateInsert;
	public static volatile SingularAttribute<Option, Instant> dateUpdate;
	public static volatile SingularAttribute<Option, String> libelle;
	public static volatile SingularAttribute<Option, Long> structureId;
	public static volatile SingularAttribute<Option, Integer> delaiObservation;
	public static volatile SingularAttribute<Option, Long> userInsertId;
	public static volatile SingularAttribute<Option, Long> id;

	public static final String USER_UPDATE_ID = "userUpdateId";
	public static final String DATE_INSERT = "dateInsert";
	public static final String DATE_UPDATE = "dateUpdate";
	public static final String LIBELLE = "libelle";
	public static final String STRUCTURE_ID = "structureId";
	public static final String DELAI_OBSERVATION = "delaiObservation";
	public static final String USER_INSERT_ID = "userInsertId";
	public static final String ID = "id";

}

