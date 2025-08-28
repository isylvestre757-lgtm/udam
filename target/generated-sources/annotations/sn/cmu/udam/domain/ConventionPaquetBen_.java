package sn.cmu.udam.domain;

import java.time.Instant;
import java.time.LocalDate;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(ConventionPaquetBen.class)
public abstract class ConventionPaquetBen_ {

	public static volatile SingularAttribute<ConventionPaquetBen, Convention> convention;
	public static volatile SingularAttribute<ConventionPaquetBen, LocalDate> dateCreation;
	public static volatile SingularAttribute<ConventionPaquetBen, Long> idTB;
	public static volatile SingularAttribute<ConventionPaquetBen, Long> idUserInsert;
	public static volatile SingularAttribute<ConventionPaquetBen, Long> idUserDelete;
	public static volatile SingularAttribute<ConventionPaquetBen, Long> id;
	public static volatile SingularAttribute<ConventionPaquetBen, Long> paquetBenId;
	public static volatile SingularAttribute<ConventionPaquetBen, Instant> dateSuppression;
	public static volatile SingularAttribute<ConventionPaquetBen, Boolean> etat;

	public static final String CONVENTION = "convention";
	public static final String DATE_CREATION = "dateCreation";
	public static final String ID_TB = "idTB";
	public static final String ID_USER_INSERT = "idUserInsert";
	public static final String ID_USER_DELETE = "idUserDelete";
	public static final String ID = "id";
	public static final String PAQUET_BEN_ID = "paquetBenId";
	public static final String DATE_SUPPRESSION = "dateSuppression";
	public static final String ETAT = "etat";

}

