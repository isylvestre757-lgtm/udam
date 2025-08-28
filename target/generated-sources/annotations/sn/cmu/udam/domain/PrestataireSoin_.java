package sn.cmu.udam.domain;

import java.time.Instant;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(PrestataireSoin.class)
public abstract class PrestataireSoin_ {

	public static volatile SingularAttribute<PrestataireSoin, Long> userUpdateId;
	public static volatile SingularAttribute<PrestataireSoin, Instant> dateInsert;
	public static volatile SingularAttribute<PrestataireSoin, Instant> dateUpdate;
	public static volatile SingularAttribute<PrestataireSoin, String> adresse;
	public static volatile SingularAttribute<PrestataireSoin, Long> structureId;
	public static volatile SingularAttribute<PrestataireSoin, String> telephone;
	public static volatile SingularAttribute<PrestataireSoin, Long> userInsertId;
	public static volatile SingularAttribute<PrestataireSoin, Long> id;
	public static volatile SingularAttribute<PrestataireSoin, ProfilPrestataire> profilPrestatire;
	public static volatile SingularAttribute<PrestataireSoin, String> nom;
	public static volatile SingularAttribute<PrestataireSoin, String> prenom;
	public static volatile SingularAttribute<PrestataireSoin, String> email;

	public static final String USER_UPDATE_ID = "userUpdateId";
	public static final String DATE_INSERT = "dateInsert";
	public static final String DATE_UPDATE = "dateUpdate";
	public static final String ADRESSE = "adresse";
	public static final String STRUCTURE_ID = "structureId";
	public static final String TELEPHONE = "telephone";
	public static final String USER_INSERT_ID = "userInsertId";
	public static final String ID = "id";
	public static final String PROFIL_PRESTATIRE = "profilPrestatire";
	public static final String NOM = "nom";
	public static final String PRENOM = "prenom";
	public static final String EMAIL = "email";

}

