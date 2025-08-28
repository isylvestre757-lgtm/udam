package sn.cmu.udam.domain;

import java.time.Instant;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(ForfaitMedicament.class)
public abstract class ForfaitMedicament_ {

	public static volatile SingularAttribute<ForfaitMedicament, Instant> dateCreation;
	public static volatile SingularAttribute<ForfaitMedicament, Forfait> forfait;
	public static volatile SingularAttribute<ForfaitMedicament, Long> medicamentId;
	public static volatile SingularAttribute<ForfaitMedicament, Long> idUserInsert;
	public static volatile SingularAttribute<ForfaitMedicament, Long> idUserDelete;
	public static volatile SingularAttribute<ForfaitMedicament, Long> id;
	public static volatile SingularAttribute<ForfaitMedicament, Instant> dateSuppression;
	public static volatile SingularAttribute<ForfaitMedicament, Boolean> etat;

	public static final String DATE_CREATION = "dateCreation";
	public static final String FORFAIT = "forfait";
	public static final String MEDICAMENT_ID = "medicamentId";
	public static final String ID_USER_INSERT = "idUserInsert";
	public static final String ID_USER_DELETE = "idUserDelete";
	public static final String ID = "id";
	public static final String DATE_SUPPRESSION = "dateSuppression";
	public static final String ETAT = "etat";

}

