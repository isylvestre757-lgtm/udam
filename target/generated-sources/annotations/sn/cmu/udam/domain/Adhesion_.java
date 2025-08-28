package sn.cmu.udam.domain;

import java.time.Instant;
import java.time.LocalDate;
import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(Adhesion.class)
public abstract class Adhesion_ {

	public static volatile SingularAttribute<Adhesion, Integer> nbrAdherent;
	public static volatile SingularAttribute<Adhesion, LocalDate> dateNaissance;
	public static volatile SingularAttribute<Adhesion, String> typePiece;
	public static volatile SingularAttribute<Adhesion, String> sexe;
	public static volatile SingularAttribute<Adhesion, String> codeRegion;
	public static volatile SingularAttribute<Adhesion, Long> idOffLine;
	public static volatile SingularAttribute<Adhesion, String> nom;
	public static volatile SingularAttribute<Adhesion, Double> montantAcompte;
	public static volatile SingularAttribute<Adhesion, Integer> nbrMembreInsert;
	public static volatile SingularAttribute<Adhesion, String> denomination;
	public static volatile SingularAttribute<Adhesion, Date> dateAdhesion;
	public static volatile SingularAttribute<Adhesion, Relation> relation;
	public static volatile SingularAttribute<Adhesion, String> lieuNaissance;
	public static volatile SingularAttribute<Adhesion, String> reference;
	public static volatile SingularAttribute<Adhesion, String> numeroRNU;
	public static volatile SingularAttribute<Adhesion, LocalDate> dateDebutc;
	public static volatile SingularAttribute<Adhesion, LocalDate> dateFinc;
	public static volatile SingularAttribute<Adhesion, Instant> dateInsert;
	public static volatile SingularAttribute<Adhesion, Long> idRegion;
	public static volatile SingularAttribute<Adhesion, Long> userInsertId;
	public static volatile SingularAttribute<Adhesion, Long> id;
	public static volatile SingularAttribute<Adhesion, String> prenom;
	public static volatile SingularAttribute<Adhesion, String> email;
	public static volatile SingularAttribute<Adhesion, String> adhesionType;
	public static volatile SingularAttribute<Adhesion, Long> userUpdateId;
	public static volatile SingularAttribute<Adhesion, Long> structureId;
	public static volatile SingularAttribute<Adhesion, String> numeroPiece;
	public static volatile SingularAttribute<Adhesion, String> telephone;
	public static volatile SingularAttribute<Adhesion, Boolean> ecritureComptable;
	public static volatile SingularAttribute<Adhesion, Long> idDepartement;
	public static volatile SingularAttribute<Adhesion, TypeBeneficiaire> typeBeneficiaire;
	public static volatile SingularAttribute<Adhesion, Integer> nbrMembre;
	public static volatile SingularAttribute<Adhesion, Instant> dateUpdate;
	public static volatile SingularAttribute<Adhesion, String> adresse;
	public static volatile SingularAttribute<Adhesion, Boolean> estPaye;
	public static volatile SingularAttribute<Adhesion, Groupe> groupe;
	public static volatile SingularAttribute<Adhesion, TypeGroupe> typeGroupe;
	public static volatile SingularAttribute<Adhesion, String> typeAdhesion;

	public static final String NBR_ADHERENT = "nbrAdherent";
	public static final String DATE_NAISSANCE = "dateNaissance";
	public static final String TYPE_PIECE = "typePiece";
	public static final String SEXE = "sexe";
	public static final String CODE_REGION = "codeRegion";
	public static final String ID_OFF_LINE = "idOffLine";
	public static final String NOM = "nom";
	public static final String MONTANT_ACOMPTE = "montantAcompte";
	public static final String NBR_MEMBRE_INSERT = "nbrMembreInsert";
	public static final String DENOMINATION = "denomination";
	public static final String DATE_ADHESION = "dateAdhesion";
	public static final String RELATION = "relation";
	public static final String LIEU_NAISSANCE = "lieuNaissance";
	public static final String REFERENCE = "reference";
	public static final String NUMERO_RN_U = "numeroRNU";
	public static final String DATE_DEBUTC = "dateDebutc";
	public static final String DATE_FINC = "dateFinc";
	public static final String DATE_INSERT = "dateInsert";
	public static final String ID_REGION = "idRegion";
	public static final String USER_INSERT_ID = "userInsertId";
	public static final String ID = "id";
	public static final String PRENOM = "prenom";
	public static final String EMAIL = "email";
	public static final String ADHESION_TYPE = "adhesionType";
	public static final String USER_UPDATE_ID = "userUpdateId";
	public static final String STRUCTURE_ID = "structureId";
	public static final String NUMERO_PIECE = "numeroPiece";
	public static final String TELEPHONE = "telephone";
	public static final String ECRITURE_COMPTABLE = "ecritureComptable";
	public static final String ID_DEPARTEMENT = "idDepartement";
	public static final String TYPE_BENEFICIAIRE = "typeBeneficiaire";
	public static final String NBR_MEMBRE = "nbrMembre";
	public static final String DATE_UPDATE = "dateUpdate";
	public static final String ADRESSE = "adresse";
	public static final String EST_PAYE = "estPaye";
	public static final String GROUPE = "groupe";
	public static final String TYPE_GROUPE = "typeGroupe";
	public static final String TYPE_ADHESION = "typeAdhesion";

}

