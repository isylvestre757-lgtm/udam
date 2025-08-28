package sn.cmu.udam.domain;

import java.time.Instant;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(Intervalle.class)
public abstract class Intervalle_ {

	public static volatile SingularAttribute<Intervalle, Long> userUpdateId;
	public static volatile SingularAttribute<Intervalle, Instant> dateInsert;
	public static volatile SingularAttribute<Intervalle, Instant> dateUpdate;
	public static volatile SingularAttribute<Intervalle, String> libelle;
	public static volatile SingularAttribute<Intervalle, Long> structureId;
	public static volatile SingularAttribute<Intervalle, Long> userInsertId;
	public static volatile SingularAttribute<Intervalle, Long> id;
	public static volatile SingularAttribute<Intervalle, TypeCotisation> typeCotisation;
	public static volatile SingularAttribute<Intervalle, Integer> nbrMembreMin;
	public static volatile SingularAttribute<Intervalle, Integer> nbrMembreMax;
	public static volatile SingularAttribute<Intervalle, Double> prixUnitraire;

	public static final String USER_UPDATE_ID = "userUpdateId";
	public static final String DATE_INSERT = "dateInsert";
	public static final String DATE_UPDATE = "dateUpdate";
	public static final String LIBELLE = "libelle";
	public static final String STRUCTURE_ID = "structureId";
	public static final String USER_INSERT_ID = "userInsertId";
	public static final String ID = "id";
	public static final String TYPE_COTISATION = "typeCotisation";
	public static final String NBR_MEMBRE_MIN = "nbrMembreMin";
	public static final String NBR_MEMBRE_MAX = "nbrMembreMax";
	public static final String PRIX_UNITRAIRE = "prixUnitraire";

}

