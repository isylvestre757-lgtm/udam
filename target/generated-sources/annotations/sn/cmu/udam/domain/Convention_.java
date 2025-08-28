package sn.cmu.udam.domain;

import java.time.Instant;
import java.time.LocalDate;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;
import sn.cmu.udam.domain.enumeration.TypeFacturation;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(Convention.class)
public abstract class Convention_ {

	public static volatile SingularAttribute<Convention, Long> userUpdateId;
	public static volatile SingularAttribute<Convention, Long> structureAssureurId;
	public static volatile SingularAttribute<Convention, TypeFacturation> typeFacturation;
	public static volatile SingularAttribute<Convention, LocalDate> dateFinPeriode;
	public static volatile SingularAttribute<Convention, Boolean> etat;
	public static volatile SingularAttribute<Convention, String> denomination;
	public static volatile SingularAttribute<Convention, LocalDate> dateInsert;
	public static volatile SingularAttribute<Convention, Instant> dateUpdate;
	public static volatile SingularAttribute<Convention, Long> userInsertId;
	public static volatile SingularAttribute<Convention, Long> id;
	public static volatile SingularAttribute<Convention, LocalDate> dateDebutPeriode;
	public static volatile SingularAttribute<Convention, Double> caution;
	public static volatile SingularAttribute<Convention, Long> structurePrestataireId;

	public static final String USER_UPDATE_ID = "userUpdateId";
	public static final String STRUCTURE_ASSUREUR_ID = "structureAssureurId";
	public static final String TYPE_FACTURATION = "typeFacturation";
	public static final String DATE_FIN_PERIODE = "dateFinPeriode";
	public static final String ETAT = "etat";
	public static final String DENOMINATION = "denomination";
	public static final String DATE_INSERT = "dateInsert";
	public static final String DATE_UPDATE = "dateUpdate";
	public static final String USER_INSERT_ID = "userInsertId";
	public static final String ID = "id";
	public static final String DATE_DEBUT_PERIODE = "dateDebutPeriode";
	public static final String CAUTION = "caution";
	public static final String STRUCTURE_PRESTATAIRE_ID = "structurePrestataireId";

}

