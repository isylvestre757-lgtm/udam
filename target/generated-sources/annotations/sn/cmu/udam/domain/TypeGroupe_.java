package sn.cmu.udam.domain;

import java.time.Instant;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(TypeGroupe.class)
public abstract class TypeGroupe_ {

	public static volatile SingularAttribute<TypeGroupe, Long> userUpdateId;
	public static volatile SingularAttribute<TypeGroupe, String> code;
	public static volatile SingularAttribute<TypeGroupe, Instant> dateInsert;
	public static volatile SingularAttribute<TypeGroupe, Instant> dateUpdate;
	public static volatile SingularAttribute<TypeGroupe, String> libelle;
	public static volatile SingularAttribute<TypeGroupe, Long> structureId;
	public static volatile SingularAttribute<TypeGroupe, Long> userInsertId;
	public static volatile SingularAttribute<TypeGroupe, Long> id;
	public static volatile SingularAttribute<TypeGroupe, Double> droitAdhesion;

	public static final String USER_UPDATE_ID = "userUpdateId";
	public static final String CODE = "code";
	public static final String DATE_INSERT = "dateInsert";
	public static final String DATE_UPDATE = "dateUpdate";
	public static final String LIBELLE = "libelle";
	public static final String STRUCTURE_ID = "structureId";
	public static final String USER_INSERT_ID = "userInsertId";
	public static final String ID = "id";
	public static final String DROIT_ADHESION = "droitAdhesion";

}

