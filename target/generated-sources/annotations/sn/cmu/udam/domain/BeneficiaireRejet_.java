package sn.cmu.udam.domain;

import java.time.Instant;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(BeneficiaireRejet.class)
public abstract class BeneficiaireRejet_ {

	public static volatile SingularAttribute<BeneficiaireRejet, Instant> dateRejet;
	public static volatile SingularAttribute<BeneficiaireRejet, MotifRejetBenef> motifRejetBenef;
	public static volatile SingularAttribute<BeneficiaireRejet, Long> id;
	public static volatile SingularAttribute<BeneficiaireRejet, Beneficiaire> beneficiaire;
	public static volatile SingularAttribute<BeneficiaireRejet, String> commentaire;

	public static final String DATE_REJET = "dateRejet";
	public static final String MOTIF_REJET_BENEF = "motifRejetBenef";
	public static final String ID = "id";
	public static final String BENEFICIAIRE = "beneficiaire";
	public static final String COMMENTAIRE = "commentaire";

}

