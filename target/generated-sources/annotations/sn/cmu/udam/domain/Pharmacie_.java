package sn.cmu.udam.domain;

import java.time.Instant;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(Pharmacie.class)
public abstract class Pharmacie_ {

	public static volatile SingularAttribute<Pharmacie, Long> userUpdateId;
	public static volatile SingularAttribute<Pharmacie, Instant> dateInsert;
	public static volatile SingularAttribute<Pharmacie, Instant> dateUpdate;
	public static volatile SingularAttribute<Pharmacie, String> adresse;
	public static volatile SingularAttribute<Pharmacie, String> telephone;
	public static volatile SingularAttribute<Pharmacie, Long> userInsertId;
	public static volatile SingularAttribute<Pharmacie, Long> id;
	public static volatile SingularAttribute<Pharmacie, String> denomination;

	public static final String USER_UPDATE_ID = "userUpdateId";
	public static final String DATE_INSERT = "dateInsert";
	public static final String DATE_UPDATE = "dateUpdate";
	public static final String ADRESSE = "adresse";
	public static final String TELEPHONE = "telephone";
	public static final String USER_INSERT_ID = "userInsertId";
	public static final String ID = "id";
	public static final String DENOMINATION = "denomination";

}

