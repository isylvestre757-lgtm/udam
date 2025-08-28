package sn.cmu.udam.domain;

import java.time.Instant;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(TypeCotisation.class)
public abstract class TypeCotisation_ {

	public static volatile SingularAttribute<TypeCotisation, Long> userUpdateId;
	public static volatile SingularAttribute<TypeCotisation, String> code;
	public static volatile SingularAttribute<TypeCotisation, Instant> dateInsert;
	public static volatile SingularAttribute<TypeCotisation, Instant> dateUpdate;
	public static volatile SingularAttribute<TypeCotisation, Intervalle> intervalle;
	public static volatile SingularAttribute<TypeCotisation, Long> structureId;
	public static volatile SingularAttribute<TypeCotisation, Integer> delaiObservation;
	public static volatile SingularAttribute<TypeCotisation, Long> userInsertId;
	public static volatile SingularAttribute<TypeCotisation, Long> id;
	public static volatile SingularAttribute<TypeCotisation, Integer> nbreJours;
	public static volatile SingularAttribute<TypeCotisation, Option> option;

	public static final String USER_UPDATE_ID = "userUpdateId";
	public static final String CODE = "code";
	public static final String DATE_INSERT = "dateInsert";
	public static final String DATE_UPDATE = "dateUpdate";
	public static final String INTERVALLE = "intervalle";
	public static final String STRUCTURE_ID = "structureId";
	public static final String DELAI_OBSERVATION = "delaiObservation";
	public static final String USER_INSERT_ID = "userInsertId";
	public static final String ID = "id";
	public static final String NBRE_JOURS = "nbreJours";
	public static final String OPTION = "option";

}

