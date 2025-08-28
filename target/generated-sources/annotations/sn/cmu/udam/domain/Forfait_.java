package sn.cmu.udam.domain;

import java.time.Instant;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(Forfait.class)
public abstract class Forfait_ {

	public static volatile SingularAttribute<Forfait, Long> userUpdateId;
	public static volatile SingularAttribute<Forfait, String> code;
	public static volatile SingularAttribute<Forfait, Double> taux;
	public static volatile SingularAttribute<Forfait, String> libelle;
	public static volatile SingularAttribute<Forfait, Long> structureId;
	public static volatile SingularAttribute<Forfait, Double> montant;
	public static volatile SingularAttribute<Forfait, Boolean> etat;
	public static volatile SingularAttribute<Forfait, Long> typeStructureId;
	public static volatile SingularAttribute<Forfait, Double> tiersPayant;
	public static volatile SingularAttribute<Forfait, Instant> dateInsert;
	public static volatile SingularAttribute<Forfait, Instant> dateUpdate;
	public static volatile SingularAttribute<Forfait, Double> ticketModerateur;
	public static volatile SingularAttribute<Forfait, Long> userInsertId;
	public static volatile SingularAttribute<Forfait, Long> id;
	public static volatile SingularAttribute<Forfait, Boolean> statut;

	public static final String USER_UPDATE_ID = "userUpdateId";
	public static final String CODE = "code";
	public static final String TAUX = "taux";
	public static final String LIBELLE = "libelle";
	public static final String STRUCTURE_ID = "structureId";
	public static final String MONTANT = "montant";
	public static final String ETAT = "etat";
	public static final String TYPE_STRUCTURE_ID = "typeStructureId";
	public static final String TIERS_PAYANT = "tiersPayant";
	public static final String DATE_INSERT = "dateInsert";
	public static final String DATE_UPDATE = "dateUpdate";
	public static final String TICKET_MODERATEUR = "ticketModerateur";
	public static final String USER_INSERT_ID = "userInsertId";
	public static final String ID = "id";
	public static final String STATUT = "statut";

}

