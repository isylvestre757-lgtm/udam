package sn.cmu.udam.domain;

import java.time.Instant;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(ProfilPrestataire.class)
public abstract class ProfilPrestataire_ {

	public static volatile SingularAttribute<ProfilPrestataire, Long> userUpdateId;
	public static volatile SingularAttribute<ProfilPrestataire, Instant> dateInsert;
	public static volatile SingularAttribute<ProfilPrestataire, Instant> dateUpdate;
	public static volatile SingularAttribute<ProfilPrestataire, String> libelle;
	public static volatile SingularAttribute<ProfilPrestataire, Long> structureId;
	public static volatile SingularAttribute<ProfilPrestataire, Long> userInsertId;
	public static volatile SingularAttribute<ProfilPrestataire, Long> id;

	public static final String USER_UPDATE_ID = "userUpdateId";
	public static final String DATE_INSERT = "dateInsert";
	public static final String DATE_UPDATE = "dateUpdate";
	public static final String LIBELLE = "libelle";
	public static final String STRUCTURE_ID = "structureId";
	public static final String USER_INSERT_ID = "userInsertId";
	public static final String ID = "id";

}

