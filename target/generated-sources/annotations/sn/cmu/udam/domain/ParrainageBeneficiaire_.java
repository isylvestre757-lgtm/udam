package sn.cmu.udam.domain;

import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;
import sn.cmu.udam.domain.enumeration.EtatParrainageBeneficiaire;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(ParrainageBeneficiaire.class)
public abstract class ParrainageBeneficiaire_ {

	public static volatile SingularAttribute<ParrainageBeneficiaire, BeneficiaireSunu> beneficiaireSunu;
	public static volatile SingularAttribute<ParrainageBeneficiaire, Parrainage> parrainage;
	public static volatile SingularAttribute<ParrainageBeneficiaire, EtatParrainageBeneficiaire> etatParrainageBeneficiaire;
	public static volatile SingularAttribute<ParrainageBeneficiaire, Long> id;

	public static final String BENEFICIAIRE_SUNU = "beneficiaireSunu";
	public static final String PARRAINAGE = "parrainage";
	public static final String ETAT_PARRAINAGE_BENEFICIAIRE = "etatParrainageBeneficiaire";
	public static final String ID = "id";

}

