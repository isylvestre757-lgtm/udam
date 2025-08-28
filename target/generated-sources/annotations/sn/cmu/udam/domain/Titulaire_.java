package sn.cmu.udam.domain;

import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(Titulaire.class)
public abstract class Titulaire_ {

	public static volatile SingularAttribute<Titulaire, String> code;
	public static volatile SingularAttribute<Titulaire, String> adresse;
	public static volatile SingularAttribute<Titulaire, String> telephone;
	public static volatile SingularAttribute<Titulaire, Long> id;
	public static volatile SingularAttribute<Titulaire, String> nom;
	public static volatile SingularAttribute<Titulaire, String> prenom;

	public static final String CODE = "code";
	public static final String ADRESSE = "adresse";
	public static final String TELEPHONE = "telephone";
	public static final String ID = "id";
	public static final String NOM = "nom";
	public static final String PRENOM = "prenom";

}

