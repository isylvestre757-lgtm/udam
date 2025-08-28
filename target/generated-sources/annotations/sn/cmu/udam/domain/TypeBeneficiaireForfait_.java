package sn.cmu.udam.domain;

import java.time.Instant;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(TypeBeneficiaireForfait.class)
public abstract class TypeBeneficiaireForfait_ {

	public static volatile SingularAttribute<TypeBeneficiaireForfait, TypeBeneficiaire> typeBeneficiaire;
	public static volatile SingularAttribute<TypeBeneficiaireForfait, Instant> dateCreation;
	public static volatile SingularAttribute<TypeBeneficiaireForfait, Long> forfaitId;
	public static volatile SingularAttribute<TypeBeneficiaireForfait, Long> idUserInsert;
	public static volatile SingularAttribute<TypeBeneficiaireForfait, Long> idUserDelete;
	public static volatile SingularAttribute<TypeBeneficiaireForfait, Long> id;
	public static volatile SingularAttribute<TypeBeneficiaireForfait, Instant> dateSuppression;
	public static volatile SingularAttribute<TypeBeneficiaireForfait, Boolean> etat;

	public static final String TYPE_BENEFICIAIRE = "typeBeneficiaire";
	public static final String DATE_CREATION = "dateCreation";
	public static final String FORFAIT_ID = "forfaitId";
	public static final String ID_USER_INSERT = "idUserInsert";
	public static final String ID_USER_DELETE = "idUserDelete";
	public static final String ID = "id";
	public static final String DATE_SUPPRESSION = "dateSuppression";
	public static final String ETAT = "etat";

}

