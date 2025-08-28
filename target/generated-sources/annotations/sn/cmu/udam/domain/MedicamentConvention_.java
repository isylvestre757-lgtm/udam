package sn.cmu.udam.domain;

import java.time.Instant;
import java.time.LocalDate;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(MedicamentConvention.class)
public abstract class MedicamentConvention_ {

	public static volatile SingularAttribute<MedicamentConvention, Convention> convention;
	public static volatile SingularAttribute<MedicamentConvention, LocalDate> dateCreation;
	public static volatile SingularAttribute<MedicamentConvention, Long> forfaitMedicamentId;
	public static volatile SingularAttribute<MedicamentConvention, Long> userDeleteId;
	public static volatile SingularAttribute<MedicamentConvention, Long> userInsertId;
	public static volatile SingularAttribute<MedicamentConvention, Long> id;
	public static volatile SingularAttribute<MedicamentConvention, Instant> dateSuppression;
	public static volatile SingularAttribute<MedicamentConvention, Boolean> etat;

	public static final String CONVENTION = "convention";
	public static final String DATE_CREATION = "dateCreation";
	public static final String FORFAIT_MEDICAMENT_ID = "forfaitMedicamentId";
	public static final String USER_DELETE_ID = "userDeleteId";
	public static final String USER_INSERT_ID = "userInsertId";
	public static final String ID = "id";
	public static final String DATE_SUPPRESSION = "dateSuppression";
	public static final String ETAT = "etat";

}

