package sn.cmu.udam.web.rest.util;

public class URLConfigs {

    public static final String ENTITY_NAME = "sitfacFactureGlobale";

    public static final String REST_URI_STRUCTURE = "http://localhost:8081/api/structures/";

    public static final String REST_URI_OPERATION_FINANCIERE = "http://localhost:6061/api/operation-financieres/";

    public static final String REST_URI_NATUREOPERATION = "http://localhost:6061/api/nature-operations/code/";

    public static final String REST_URI_CAISSE = "http://localhost:6061/api/caisses/structure/typeCaisse";

    public static final String AUTHORIZATION_HEADER = "Authorization";

    public static final String REST_URI_PERSONNE_PHYSIQUE = "http://localhost:9091/api/personne-physiques/";

    public static final String REST_URI_ADHESION_PERSONNE_PHYSIQUE_WITH_COTISATION =
        "http://localhost:9091/api/adhesions/personne-physique/with-cotisation";

    public static final String REST_URI_SERVICEOFFERT_PRESTATIONS = "http://localhost:8081/api/serviceoffert-prestations/serviceslibelle";

    public static final String REST_URI_SERVICEOFFERT_MEDICAMENTS = "http://localhost:8081/api/serviceoffert-medicaments/serviceslibelle";

    public static final String REST_URI_MONTANT_PRESTATION = "http://localhost:8081/api/prestations/produits/prestationMontant";

    public static final String REST_URI_TYPE_STRUCTURE_IPM = "http://localhost:8081/api/type-structures/IPM";
}
