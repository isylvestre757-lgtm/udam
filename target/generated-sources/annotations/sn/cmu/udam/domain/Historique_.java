package sn.cmu.udam.domain;

import java.time.Instant;
import java.time.LocalDate;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(Historique.class)
public abstract class Historique_ {

	public static volatile SingularAttribute<Historique, String> groupeAdhesion;
	public static volatile SingularAttribute<Historique, LocalDate> dateDebutC;
	public static volatile SingularAttribute<Historique, LocalDate> dateFinC;
	public static volatile SingularAttribute<Historique, Instant> dateAjout;
	public static volatile SingularAttribute<Historique, Long> structureId;
	public static volatile SingularAttribute<Historique, Long> id;
	public static volatile SingularAttribute<Historique, String> beneficiaire;
	public static volatile SingularAttribute<Historique, Long> beneficiaireId;
	public static volatile SingularAttribute<Historique, String> statut;

	public static final String GROUPE_ADHESION = "groupeAdhesion";
	public static final String DATE_DEBUT_C = "dateDebutC";
	public static final String DATE_FIN_C = "dateFinC";
	public static final String DATE_AJOUT = "dateAjout";
	public static final String STRUCTURE_ID = "structureId";
	public static final String ID = "id";
	public static final String BENEFICIAIRE = "beneficiaire";
	public static final String BENEFICIAIRE_ID = "beneficiaireId";
	public static final String STATUT = "statut";

}

