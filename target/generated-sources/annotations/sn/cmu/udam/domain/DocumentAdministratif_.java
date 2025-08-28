package sn.cmu.udam.domain;

import java.time.Instant;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(DocumentAdministratif.class)
public abstract class DocumentAdministratif_ {

	public static volatile SingularAttribute<DocumentAdministratif, String> nomDocument;
	public static volatile SingularAttribute<DocumentAdministratif, String> fichierContentType;
	public static volatile SingularAttribute<DocumentAdministratif, Instant> dateCreation;
	public static volatile SingularAttribute<DocumentAdministratif, String> typeEntite;
	public static volatile SingularAttribute<DocumentAdministratif, byte[]> fichier;
	public static volatile SingularAttribute<DocumentAdministratif, Long> proprietaireId;
	public static volatile SingularAttribute<DocumentAdministratif, Boolean> etatDocument;
	public static volatile SingularAttribute<DocumentAdministratif, Long> idUserDeleteDocument;
	public static volatile SingularAttribute<DocumentAdministratif, String> typeDocument;
	public static volatile SingularAttribute<DocumentAdministratif, Long> idUserInsertDocument;
	public static volatile SingularAttribute<DocumentAdministratif, Long> id;
	public static volatile SingularAttribute<DocumentAdministratif, Instant> dateSuppression;

	public static final String NOM_DOCUMENT = "nomDocument";
	public static final String FICHIER_CONTENT_TYPE = "fichierContentType";
	public static final String DATE_CREATION = "dateCreation";
	public static final String TYPE_ENTITE = "typeEntite";
	public static final String FICHIER = "fichier";
	public static final String PROPRIETAIRE_ID = "proprietaireId";
	public static final String ETAT_DOCUMENT = "etatDocument";
	public static final String ID_USER_DELETE_DOCUMENT = "idUserDeleteDocument";
	public static final String TYPE_DOCUMENT = "typeDocument";
	public static final String ID_USER_INSERT_DOCUMENT = "idUserInsertDocument";
	public static final String ID = "id";
	public static final String DATE_SUPPRESSION = "dateSuppression";

}

