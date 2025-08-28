package sn.cmu.udam.service.dto;

import java.io.Serializable;


/**
 * A DTO representing a user, with his authorities.
 */
public class UserInfosDTO implements Serializable{

    private Long id;

    private String login;

    private String firstName;

    private String lastName;

    private String email;

    private Long idStructure;

    private String codeStructure;

    private String libelletructure;

    private Long idTypeStructure;

    private String codeTypeStructure;

    private String libelleTypeStructure;

    private String codeRole;

    private Long idRoleMetier;

    private String codeRoleMetier;

    private String libelleRoleMetier;

    private Long personneId;

    private String application;

    private Long affectationId;


    public UserInfosDTO() {
        // Empty constructor needed for Jackson.
    }
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

	/**
	 * @return the codeStructure
	 */
	public String getCodeStructure() {
		return codeStructure;
	}


	/**
	 * @param codeStructure the codeStructure to set
	 */
	public void setCodeStructure(String codeStructure) {
		this.codeStructure = codeStructure;
	}


	/**
	 * @return the codeRole
	 */
	public String getCodeRole() {
		return codeRole;
	}


	/**
	 * @param codeRole the codeRole to set
	 */
	public void setCodeRole(String codeRole) {
		this.codeRole = codeRole;
	}

    /**
     * @return the personneId
     */
    public Long getPersonneId() {
        return personneId;
    }

    /**
     * @param personneId the personneId to set
     */
    public void setPersonneId(Long personneId) {
        this.personneId = personneId;
    }

/**
	 * @return the codeRoleMetier
	 */
	public String getCodeRoleMetier() {
		return codeRoleMetier;
	}


	/**
	 * @param codeRoleMetier the codeRoleMetier to set
	 */
	public void setCodeRoleMetier(String codeRoleMetier) {
		this.codeRoleMetier = codeRoleMetier;
    }


    /**
     * @return the application
     */
    public String getApplication() {
        return application;
    }

    /**
     * @param application the application to set
     */
    public void setApplication(String application) {
        this.application = application;
    }

    /**
     * @return the affectationId
     */
    public Long getAffectationId() {
        return affectationId;
    }

    /**
     * @param affectationId the affectationId to set
     */
    public void setAffectationId(Long affectationId) {
        this.affectationId = affectationId;
    }

    /**
     * @return the libelletructure
     */
    public String getLibelletructure() {
        return libelletructure;
    }

    /**
     * @param libelletructure the libelletructure to set
     */
    public void setLibelletructure(String libelletructure) {
        this.libelletructure = libelletructure;
    }

    /**
     * @return the libelleRoleMetier
     */
    public String getLibelleRoleMetier() {
        return libelleRoleMetier;
    }

    /**
     * @param libelleRoleMetier the libelleRoleMetier to set
     */
    public void setLibelleRoleMetier(String libelleRoleMetier) {
        this.libelleRoleMetier = libelleRoleMetier;
    }

    /**
     * @return the idStructure
     */
    public Long getIdStructure() {
        return idStructure;
    }

    /**
     * @param idStructure the idStructure to set
     */
    public void setIdStructure(Long idStructure) {
        this.idStructure = idStructure;
    }

    /**
     * @return the idTypeStructure
     */
    public Long getIdTypeStructure() {
        return idTypeStructure;
    }

    /**
     * @param idTypeStructure the idTypeStructure to set
     */
    public void setIdTypeStructure(Long idTypeStructure) {
        this.idTypeStructure = idTypeStructure;
    }

    /**
     * @return the codeTypeStructure
     */
    public String getCodeTypeStructure() {
        return codeTypeStructure;
    }

    /**
     * @param codeTypeStructure the codeTypeStructure to set
     */
    public void setCodeTypeStructure(String codeTypeStructure) {
        this.codeTypeStructure = codeTypeStructure;
    }

    /**
     * @return the libelleTypeStructure
     */
    public String getLibelleTypeStructure() {
        return libelleTypeStructure;
    }

    /**
     * @param libelleTypeStructure the libelleTypeStructure to set
     */
    public void setLibelleTypeStructure(String libelleTypeStructure) {
        this.libelleTypeStructure = libelleTypeStructure;
    }

    public Long getIdRoleMetier() {
        return idRoleMetier;
    }

    public void setIdRoleMetier(Long idRoleMetier) {
        this.idRoleMetier = idRoleMetier;
    }





}
