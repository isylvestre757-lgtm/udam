package sn.cmu.udam.domain;

import java.time.ZonedDateTime;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(AccountCotisation.class)
public abstract class AccountCotisation_ {

	public static volatile SingularAttribute<AccountCotisation, Long> exerciceId;
	public static volatile SingularAttribute<AccountCotisation, TypeAccountCotisation> typeAccountCotisation;
	public static volatile SingularAttribute<AccountCotisation, Double> montant;
	public static volatile SingularAttribute<AccountCotisation, Long> id;
	public static volatile SingularAttribute<AccountCotisation, Adhesion> adhesion;
	public static volatile SingularAttribute<AccountCotisation, String> etat;
	public static volatile SingularAttribute<AccountCotisation, ZonedDateTime> dateEnregistrement;

	public static final String EXERCICE_ID = "exerciceId";
	public static final String TYPE_ACCOUNT_COTISATION = "typeAccountCotisation";
	public static final String MONTANT = "montant";
	public static final String ID = "id";
	public static final String ADHESION = "adhesion";
	public static final String ETAT = "etat";
	public static final String DATE_ENREGISTREMENT = "dateEnregistrement";

}

