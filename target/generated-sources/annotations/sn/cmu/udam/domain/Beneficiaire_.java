package sn.cmu.udam.domain;

import java.time.Instant;
import java.time.LocalDate;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;
import sn.cmu.udam.domain.enumeration.Sexe;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(Beneficiaire.class)
public abstract class Beneficiaire_ {

	public static volatile SingularAttribute<Beneficiaire, Boolean> createwhithadhesion;
	public static volatile SingularAttribute<Beneficiaire, String> code;
	public static volatile SingularAttribute<Beneficiaire, LocalDate> dateNaissance;
	public static volatile SingularAttribute<Beneficiaire, String> activitePrincipal;
	public static volatile SingularAttribute<Beneficiaire, String> commune;
	public static volatile SingularAttribute<Beneficiaire, String> typePiece;
	public static volatile SingularAttribute<Beneficiaire, Sexe> sexe;
	public static volatile SingularAttribute<Beneficiaire, String> numRNU;
	public static volatile SingularAttribute<Beneficiaire, Long> idOffLine;
	public static volatile SingularAttribute<Beneficiaire, Long> departementId;
	public static volatile SingularAttribute<Beneficiaire, Boolean> aligner;
	public static volatile SingularAttribute<Beneficiaire, String> nom;
	public static volatile SingularAttribute<Beneficiaire, String> etat;
	public static volatile SingularAttribute<Beneficiaire, Relation> relation;
	public static volatile SingularAttribute<Beneficiaire, String> lieuNaissance;
	public static volatile SingularAttribute<Beneficiaire, String> reference;
	public static volatile SingularAttribute<Beneficiaire, LocalDate> dateDebutc;
	public static volatile SingularAttribute<Beneficiaire, LocalDate> dateFinc;
	public static volatile SingularAttribute<Beneficiaire, Boolean> enceinte;
	public static volatile SingularAttribute<Beneficiaire, Instant> dateInsert;
	public static volatile SingularAttribute<Beneficiaire, Long> userInsertId;
	public static volatile SingularAttribute<Beneficiaire, Long> id;
	public static volatile SingularAttribute<Beneficiaire, String> prenom;
	public static volatile SingularAttribute<Beneficiaire, String> email;
	public static volatile SingularAttribute<Beneficiaire, Long> userUpdateId;
	public static volatile SingularAttribute<Beneficiaire, String> numeroCsu;
	public static volatile SingularAttribute<Beneficiaire, Boolean> adherent;
	public static volatile SingularAttribute<Beneficiaire, Titulaire> titulaire;
	public static volatile SingularAttribute<Beneficiaire, byte[]> photo;
	public static volatile SingularAttribute<Beneficiaire, Long> structureId;
	public static volatile SingularAttribute<Beneficiaire, String> telephone;
	public static volatile SingularAttribute<Beneficiaire, String> numeroPiece;
	public static volatile SingularAttribute<Beneficiaire, Adhesion> adhesion;
	public static volatile SingularAttribute<Beneficiaire, TypeBeneficiaire> typeBeneficiaire;
	public static volatile SingularAttribute<Beneficiaire, String> trancheAge;
	public static volatile SingularAttribute<Beneficiaire, Long> regionId;
	public static volatile SingularAttribute<Beneficiaire, String> autreRelation;
	public static volatile SingularAttribute<Beneficiaire, Instant> dateUpdate;
	public static volatile SingularAttribute<Beneficiaire, String> adresse;
	public static volatile SingularAttribute<Beneficiaire, String> photoContentType;
	public static volatile SingularAttribute<Beneficiaire, String> statut;

	public static final String CREATEWHITHADHESION = "createwhithadhesion";
	public static final String CODE = "code";
	public static final String DATE_NAISSANCE = "dateNaissance";
	public static final String ACTIVITE_PRINCIPAL = "activitePrincipal";
	public static final String COMMUNE = "commune";
	public static final String TYPE_PIECE = "typePiece";
	public static final String SEXE = "sexe";
	public static final String NUM_RN_U = "numRNU";
	public static final String ID_OFF_LINE = "idOffLine";
	public static final String DEPARTEMENT_ID = "departementId";
	public static final String ALIGNER = "aligner";
	public static final String NOM = "nom";
	public static final String ETAT = "etat";
	public static final String RELATION = "relation";
	public static final String LIEU_NAISSANCE = "lieuNaissance";
	public static final String REFERENCE = "reference";
	public static final String DATE_DEBUTC = "dateDebutc";
	public static final String DATE_FINC = "dateFinc";
	public static final String ENCEINTE = "enceinte";
	public static final String DATE_INSERT = "dateInsert";
	public static final String USER_INSERT_ID = "userInsertId";
	public static final String ID = "id";
	public static final String PRENOM = "prenom";
	public static final String EMAIL = "email";
	public static final String USER_UPDATE_ID = "userUpdateId";
	public static final String NUMERO_CSU = "numeroCsu";
	public static final String ADHERENT = "adherent";
	public static final String TITULAIRE = "titulaire";
	public static final String PHOTO = "photo";
	public static final String STRUCTURE_ID = "structureId";
	public static final String TELEPHONE = "telephone";
	public static final String NUMERO_PIECE = "numeroPiece";
	public static final String ADHESION = "adhesion";
	public static final String TYPE_BENEFICIAIRE = "typeBeneficiaire";
	public static final String TRANCHE_AGE = "trancheAge";
	public static final String REGION_ID = "regionId";
	public static final String AUTRE_RELATION = "autreRelation";
	public static final String DATE_UPDATE = "dateUpdate";
	public static final String ADRESSE = "adresse";
	public static final String PHOTO_CONTENT_TYPE = "photoContentType";
	public static final String STATUT = "statut";

}

