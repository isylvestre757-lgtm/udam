package sn.cmu.udam.config;

import java.time.Duration;
import org.ehcache.config.builders.*;
import org.ehcache.jsr107.Eh107Configuration;
import org.hibernate.cache.jcache.ConfigSettings;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.cache.JCacheManagerCustomizer;
import org.springframework.boot.autoconfigure.orm.jpa.HibernatePropertiesCustomizer;
import org.springframework.boot.info.BuildProperties;
import org.springframework.boot.info.GitProperties;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.interceptor.KeyGenerator;
import org.springframework.context.annotation.*;
import tech.jhipster.config.JHipsterProperties;
import tech.jhipster.config.cache.PrefixedKeyGenerator;

@Configuration
@EnableCaching
public class CacheConfiguration {

    private GitProperties gitProperties;
    private BuildProperties buildProperties;
    private final javax.cache.configuration.Configuration<Object, Object> jcacheConfiguration;

    public CacheConfiguration(JHipsterProperties jHipsterProperties) {
        JHipsterProperties.Cache.Ehcache ehcache = jHipsterProperties.getCache().getEhcache();

        jcacheConfiguration =
            Eh107Configuration.fromEhcacheCacheConfiguration(
                CacheConfigurationBuilder
                    .newCacheConfigurationBuilder(Object.class, Object.class, ResourcePoolsBuilder.heap(ehcache.getMaxEntries()))
                    .withExpiry(ExpiryPolicyBuilder.timeToLiveExpiration(Duration.ofSeconds(ehcache.getTimeToLiveSeconds())))
                    .build()
            );
    }

    @Bean
    public HibernatePropertiesCustomizer hibernatePropertiesCustomizer(javax.cache.CacheManager cacheManager) {
        return hibernateProperties -> hibernateProperties.put(ConfigSettings.CACHE_MANAGER, cacheManager);
    }

    @Bean
    public JCacheManagerCustomizer cacheManagerCustomizer() {
        return cm -> {
            createCache(cm, sn.cmu.udam.domain.Beneficiaire.class.getName());
            createCache(cm, sn.cmu.udam.domain.Adhesion.class.getName());
            createCache(cm, sn.cmu.udam.domain.Relation.class.getName());
            createCache(cm, sn.cmu.udam.domain.Groupe.class.getName());
            createCache(cm, sn.cmu.udam.domain.TypeGroupe.class.getName());
          /*  createCache(cm, sn.cmu.udam.domain.Transfert.class.getName());
            createCache(cm, sn.cmu.udam.domain.CouponGarantie.class.getName());
            createCache(cm, sn.cmu.udam.domain.Carte.class.getName());*/
            createCache(cm, sn.cmu.udam.domain.ProfilPrestataire.class.getName());
            createCache(cm, sn.cmu.udam.domain.PrestataireSoin.class.getName());
           /* createCache(cm, sn.cmu.udam.domain.Ordonnance.class.getName());
            createCache(cm, sn.cmu.udam.domain.DetailOrdonnance.class.getName());*/
            createCache(cm, sn.cmu.udam.domain.Pharmacie.class.getName());
           // createCache(cm, sn.cmu.udam.domain.BonPharmacie.class.getName());
            createCache(cm, sn.cmu.udam.domain.Cotisation.class.getName());
            createCache(cm, sn.cmu.udam.domain.TypeCotisation.class.getName());
            createCache(cm, sn.cmu.udam.domain.Intervalle.class.getName());
            createCache(cm, sn.cmu.udam.domain.Option.class.getName());
            createCache(cm, sn.cmu.udam.domain.Convention.class.getName());
            createCache(cm, sn.cmu.udam.domain.DetailConvention.class.getName());
            createCache(cm, sn.cmu.udam.domain.TypeBeneficiaire.class.getName());
            createCache(cm, sn.cmu.udam.domain.Visite.class.getName());
            createCache(cm, sn.cmu.udam.domain.DetailVisite.class.getName());
            createCache(cm, sn.cmu.udam.domain.Traitement.class.getName());
            createCache(cm, sn.cmu.udam.domain.TypeTraitement.class.getName());
            createCache(cm, sn.cmu.udam.domain.PaquetSoin.class.getName());
            createCache(cm, sn.cmu.udam.domain.TarificationForfaitaire.class.getName());
           // createCache(cm, sn.cmu.udam.domain.TraitementOrdonnance.class.getName());
            createCache(cm, sn.cmu.udam.domain.TypePiece.class.getName());
            // jhipster-needle-ehcache-add-entry
        };
    }

    private void createCache(javax.cache.CacheManager cm, String cacheName) {
        javax.cache.Cache<Object, Object> cache = cm.getCache(cacheName);
        if (cache != null) {
            cache.clear();
        } else {
            cm.createCache(cacheName, jcacheConfiguration);
        }
    }

    @Autowired(required = false)
    public void setGitProperties(GitProperties gitProperties) {
        this.gitProperties = gitProperties;
    }

    @Autowired(required = false)
    public void setBuildProperties(BuildProperties buildProperties) {
        this.buildProperties = buildProperties;
    }

    @Bean
    public KeyGenerator keyGenerator() {
        return new PrefixedKeyGenerator(this.gitProperties, this.buildProperties);
    }
}
