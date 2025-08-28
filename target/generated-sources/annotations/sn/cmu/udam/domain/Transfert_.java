package sn.cmu.udam.domain;

import java.time.Instant;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(Transfert.class)
public abstract class Transfert_ {

	public static volatile SingularAttribute<Transfert, Long> userUpdateId;
	public static volatile SingularAttribute<Transfert, Instant> dateTransfert;
	public static volatile SingularAttribute<Transfert, Instant> dateInsert;
	public static volatile SingularAttribute<Transfert, Instant> dateUpdate;
	public static volatile SingularAttribute<Transfert, Long> userInsertId;
	public static volatile SingularAttribute<Transfert, Long> id;
	public static volatile SingularAttribute<Transfert, String> motif;
	public static volatile SingularAttribute<Transfert, Beneficiaire> beneficiaire;
	public static volatile SingularAttribute<Transfert, Groupe> groupe;
	public static volatile SingularAttribute<Transfert, String> statut;

	public static final String USER_UPDATE_ID = "userUpdateId";
	public static final String DATE_TRANSFERT = "dateTransfert";
	public static final String DATE_INSERT = "dateInsert";
	public static final String DATE_UPDATE = "dateUpdate";
	public static final String USER_INSERT_ID = "userInsertId";
	public static final String ID = "id";
	public static final String MOTIF = "motif";
	public static final String BENEFICIAIRE = "beneficiaire";
	public static final String GROUPE = "groupe";
	public static final String STATUT = "statut";

}

