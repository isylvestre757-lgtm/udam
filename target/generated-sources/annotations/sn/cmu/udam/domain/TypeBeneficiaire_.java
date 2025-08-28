package sn.cmu.udam.domain;

import java.time.Instant;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;
import sn.cmu.udam.domain.enumeration.Sexe;
import sn.cmu.udam.service.dto.CategorieTBDTO;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(TypeBeneficiaire.class)
public abstract class TypeBeneficiaire_ {

	public static volatile SingularAttribute<TypeBeneficiaire, Boolean> estFe;
	public static volatile SingularAttribute<TypeBeneficiaire, Long> userUpdateId;
	public static volatile SingularAttribute<TypeBeneficiaire, String> code;
	public static volatile SingularAttribute<TypeBeneficiaire, CategorieTBDTO> categorieTB;
	public static volatile SingularAttribute<TypeBeneficiaire, Integer> periodeObservation;
	public static volatile SingularAttribute<TypeBeneficiaire, String> libelle;
	public static volatile SingularAttribute<TypeBeneficiaire, Long> structureId;
	public static volatile SingularAttribute<TypeBeneficiaire, byte[]> photo;
	public static volatile SingularAttribute<TypeBeneficiaire, Long> categorieTBId;
	public static volatile SingularAttribute<TypeBeneficiaire, Double> montantDroitAdhesion;
	public static volatile SingularAttribute<TypeBeneficiaire, Boolean> estGratuit;
	public static volatile SingularAttribute<TypeBeneficiaire, Boolean> etat;
	public static volatile SingularAttribute<TypeBeneficiaire, Long> typeStructureId;
	public static volatile SingularAttribute<TypeBeneficiaire, PaquetSoin> paquetSoin;
	public static volatile SingularAttribute<TypeBeneficiaire, Instant> dateInsert;
	public static volatile SingularAttribute<TypeBeneficiaire, Instant> dateUpdate;
	public static volatile SingularAttribute<TypeBeneficiaire, Sexe> genre;
	public static volatile SingularAttribute<TypeBeneficiaire, Double> montantCotisation;
	public static volatile SingularAttribute<TypeBeneficiaire, Long> userInsertId;
	public static volatile SingularAttribute<TypeBeneficiaire, Long> id;
	public static volatile SingularAttribute<TypeBeneficiaire, String> photoContentType;

	public static final String EST_FE = "estFe";
	public static final String USER_UPDATE_ID = "userUpdateId";
	public static final String CODE = "code";
	public static final String CATEGORIE_TB = "categorieTB";
	public static final String PERIODE_OBSERVATION = "periodeObservation";
	public static final String LIBELLE = "libelle";
	public static final String STRUCTURE_ID = "structureId";
	public static final String PHOTO = "photo";
	public static final String CATEGORIE_TB_ID = "categorieTBId";
	public static final String MONTANT_DROIT_ADHESION = "montantDroitAdhesion";
	public static final String EST_GRATUIT = "estGratuit";
	public static final String ETAT = "etat";
	public static final String TYPE_STRUCTURE_ID = "typeStructureId";
	public static final String PAQUET_SOIN = "paquetSoin";
	public static final String DATE_INSERT = "dateInsert";
	public static final String DATE_UPDATE = "dateUpdate";
	public static final String GENRE = "genre";
	public static final String MONTANT_COTISATION = "montantCotisation";
	public static final String USER_INSERT_ID = "userInsertId";
	public static final String ID = "id";
	public static final String PHOTO_CONTENT_TYPE = "photoContentType";

}

