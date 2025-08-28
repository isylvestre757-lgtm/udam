package sn.cmu.udam.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Properties specific to Udam.
 * <p>
 * Properties are configured in the {@code application.yml} file.
 * See {@link tech.jhipster.config.JHipsterProperties} for a good example.
 */
@ConfigurationProperties(prefix = "application", ignoreUnknownFields = false)
public class ApplicationProperties {

    private String restUrlAdmin;
    private String restUrlFinance;
    private String restUrlSitfac;
    private String restUrlGestudam;

    public String getRestUrlAdmin() {
        return restUrlAdmin;
    }

    public void setRestUrlAdmin(String restUrlAdmin) {
        this.restUrlAdmin = restUrlAdmin;
    }

    public String getRestUrlFinance() {
        return restUrlFinance;
    }

    public void setRestUrlFinance(String restUrlFinance) {
        this.restUrlFinance = restUrlFinance;
    }

    public String getRestUrlGestudam() {
        return restUrlGestudam;
    }

    public void setRestUrlGestudam(String restUrlGestudam) {
        this.restUrlGestudam = restUrlGestudam;
    }

    public String getRestUrlSitfac() {
        return restUrlSitfac;
    }

    public void setRestUrlSitfac(String restUrlSitfac) {
        this.restUrlSitfac = restUrlSitfac;
    }


}

