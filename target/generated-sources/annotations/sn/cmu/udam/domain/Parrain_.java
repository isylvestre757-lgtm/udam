package sn.cmu.udam.domain;

import java.time.Instant;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(Parrain.class)
public abstract class Parrain_ {

	public static volatile SingularAttribute<Parrain, String> code;
	public static volatile SingularAttribute<Parrain, String> formeJuridique;
	public static volatile SingularAttribute<Parrain, Instant> dateInscription;
	public static volatile SingularAttribute<Parrain, String> adresse;
	public static volatile SingularAttribute<Parrain, String> telephone;
	public static volatile SingularAttribute<Parrain, Long> id;
	public static volatile SingularAttribute<Parrain, String> typePersonne;
	public static volatile SingularAttribute<Parrain, String> secteurActivite;
	public static volatile SingularAttribute<Parrain, String> prenom;
	public static volatile SingularAttribute<Parrain, String> nom;
	public static volatile SingularAttribute<Parrain, String> email;

	public static final String CODE = "code";
	public static final String FORME_JURIDIQUE = "formeJuridique";
	public static final String DATE_INSCRIPTION = "dateInscription";
	public static final String ADRESSE = "adresse";
	public static final String TELEPHONE = "telephone";
	public static final String ID = "id";
	public static final String TYPE_PERSONNE = "typePersonne";
	public static final String SECTEUR_ACTIVITE = "secteurActivite";
	public static final String PRENOM = "prenom";
	public static final String NOM = "nom";
	public static final String EMAIL = "email";

}

