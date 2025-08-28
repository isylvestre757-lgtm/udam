package sn.cmu.udam.domain;

import java.time.Instant;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(PaquetSoin.class)
public abstract class PaquetSoin_ {

	public static volatile SingularAttribute<PaquetSoin, Long> userUpdateId;
	public static volatile SingularAttribute<PaquetSoin, String> code;
	public static volatile SingularAttribute<PaquetSoin, Instant> dateInsert;
	public static volatile SingularAttribute<PaquetSoin, Instant> dateUpdate;
	public static volatile SingularAttribute<PaquetSoin, Long> taux;
	public static volatile SingularAttribute<PaquetSoin, String> libelle;
	public static volatile SingularAttribute<PaquetSoin, Long> structureId;
	public static volatile SingularAttribute<PaquetSoin, Long> userInsertId;
	public static volatile SingularAttribute<PaquetSoin, Long> id;
	public static volatile SingularAttribute<PaquetSoin, Boolean> etat;
	public static volatile SingularAttribute<PaquetSoin, Long> typeStructureId;

	public static final String USER_UPDATE_ID = "userUpdateId";
	public static final String CODE = "code";
	public static final String DATE_INSERT = "dateInsert";
	public static final String DATE_UPDATE = "dateUpdate";
	public static final String TAUX = "taux";
	public static final String LIBELLE = "libelle";
	public static final String STRUCTURE_ID = "structureId";
	public static final String USER_INSERT_ID = "userInsertId";
	public static final String ID = "id";
	public static final String ETAT = "etat";
	public static final String TYPE_STRUCTURE_ID = "typeStructureId";

}

