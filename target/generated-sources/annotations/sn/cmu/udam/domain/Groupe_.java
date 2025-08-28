package sn.cmu.udam.domain;

import java.time.Instant;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(Groupe.class)
public abstract class Groupe_ {

	public static volatile SingularAttribute<Groupe, Long> userUpdateId;
	public static volatile SingularAttribute<Groupe, Double> montantAdhesion;
	public static volatile SingularAttribute<Groupe, String> description;
	public static volatile SingularAttribute<Groupe, Long> structureId;
	public static volatile SingularAttribute<Groupe, Boolean> etat;
	public static volatile SingularAttribute<Groupe, Double> montantAcompte;
	public static volatile SingularAttribute<Groupe, String> denomination;
	public static volatile SingularAttribute<Groupe, TypeBeneficiaire> typeBeneficiaire;
	public static volatile SingularAttribute<Groupe, Integer> nbrMembre;
	public static volatile SingularAttribute<Groupe, Instant> dateInsert;
	public static volatile SingularAttribute<Groupe, Instant> dateUpdate;
	public static volatile SingularAttribute<Groupe, Long> userInsertId;
	public static volatile SingularAttribute<Groupe, Long> id;
	public static volatile SingularAttribute<Groupe, TypeGroupe> typeGroupe;

	public static final String USER_UPDATE_ID = "userUpdateId";
	public static final String MONTANT_ADHESION = "montantAdhesion";
	public static final String DESCRIPTION = "description";
	public static final String STRUCTURE_ID = "structureId";
	public static final String ETAT = "etat";
	public static final String MONTANT_ACOMPTE = "montantAcompte";
	public static final String DENOMINATION = "denomination";
	public static final String TYPE_BENEFICIAIRE = "typeBeneficiaire";
	public static final String NBR_MEMBRE = "nbrMembre";
	public static final String DATE_INSERT = "dateInsert";
	public static final String DATE_UPDATE = "dateUpdate";
	public static final String USER_INSERT_ID = "userInsertId";
	public static final String ID = "id";
	public static final String TYPE_GROUPE = "typeGroupe";

}

