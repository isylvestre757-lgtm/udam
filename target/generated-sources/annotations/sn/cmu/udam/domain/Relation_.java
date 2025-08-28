package sn.cmu.udam.domain;

import java.time.Instant;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(Relation.class)
public abstract class Relation_ {

	public static volatile SingularAttribute<Relation, Long> userUpdateId;
	public static volatile SingularAttribute<Relation, String> code;
	public static volatile SingularAttribute<Relation, Instant> dateInsert;
	public static volatile SingularAttribute<Relation, Instant> dateUpdate;
	public static volatile SingularAttribute<Relation, String> libelle;
	public static volatile SingularAttribute<Relation, Long> userInsertId;
	public static volatile SingularAttribute<Relation, Long> id;

	public static final String USER_UPDATE_ID = "userUpdateId";
	public static final String CODE = "code";
	public static final String DATE_INSERT = "dateInsert";
	public static final String DATE_UPDATE = "dateUpdate";
	public static final String LIBELLE = "libelle";
	public static final String USER_INSERT_ID = "userInsertId";
	public static final String ID = "id";

}

