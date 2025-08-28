package sn.cmu.udam.domain;

import java.time.Instant;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(TypeBeneficiairePaquetSoin.class)
public abstract class TypeBeneficiairePaquetSoin_ {

	public static volatile SingularAttribute<TypeBeneficiairePaquetSoin, TypeBeneficiaire> typeBeneficiaire;
	public static volatile SingularAttribute<TypeBeneficiairePaquetSoin, Instant> dateCreation;
	public static volatile SingularAttribute<TypeBeneficiairePaquetSoin, Long> userDeleteId;
	public static volatile SingularAttribute<TypeBeneficiairePaquetSoin, Long> userInsertId;
	public static volatile SingularAttribute<TypeBeneficiairePaquetSoin, Long> id;
	public static volatile SingularAttribute<TypeBeneficiairePaquetSoin, Long> paquetId;
	public static volatile SingularAttribute<TypeBeneficiairePaquetSoin, Instant> dateSuppression;
	public static volatile SingularAttribute<TypeBeneficiairePaquetSoin, Boolean> etat;

	public static final String TYPE_BENEFICIAIRE = "typeBeneficiaire";
	public static final String DATE_CREATION = "dateCreation";
	public static final String USER_DELETE_ID = "userDeleteId";
	public static final String USER_INSERT_ID = "userInsertId";
	public static final String ID = "id";
	public static final String PAQUET_ID = "paquetId";
	public static final String DATE_SUPPRESSION = "dateSuppression";
	public static final String ETAT = "etat";

}

