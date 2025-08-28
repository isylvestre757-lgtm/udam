package sn.cmu.udam.service.dto;
import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonInclude;





/**
 * A DTO for the BeneficiaireSunu entity.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class BeneficiaireSAMADTO implements Serializable {

    private String username;

    private String password;

    private String firstname;

    private String lastname;

    private String email;

    private String birthday;

    private String department_id;

    private String region_id;

    private String commune_id;

    private String cni_nin;

    private String cni_expiration_date;

    private String mobile_phone;

    private String gender;

    private String address;

    private String home_phone;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String message;

    private String insurer_code;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getBirthday() {
        return birthday;
    }

    public void setBirthday(String birthday) {
        this.birthday = birthday;
    }



    public String getCni_nin() {
        return cni_nin;
    }

    public void setCni_nin(String cni_nin) {
        this.cni_nin = cni_nin;
    }

    public String getCni_expiration_date() {
        return cni_expiration_date;
    }

    public void setCni_expiration_date(String cni_expiration_date) {
        this.cni_expiration_date = cni_expiration_date;
    }

    public String getMobile_phone() {
        return mobile_phone;
    }

    public void setMobile_phone(String mobile_phone) {
        this.mobile_phone = mobile_phone;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getHome_phone() {
        return home_phone;
    }

    public void setHome_phone(String home_phone) {
        this.home_phone = home_phone;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getDepartment_id() {
        return department_id;
    }

    public void setDepartment_id(String department_id) {
        this.department_id = department_id;
    }

    public String getRegion_id() {
        return region_id;
    }

    public void setRegion_id(String region_id) {
        this.region_id = region_id;
    }

    public String getCommune_id() {
        return commune_id;
    }

    public void setCommune_id(String commune_id) {
        this.commune_id = commune_id;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getInsurer_code() {
        return insurer_code;
    }

    public void setInsurer_code(String insurer_code) {
        this.insurer_code = insurer_code;
    }

    @Override
    public String toString() {
        return "BeneficiaireSAMADTO [address=" + address + ", birthday=" + birthday + ", cni_expiration_date="
                + cni_expiration_date + ", cni_nin=" + cni_nin + ", commune_id=" + commune_id + ", department_id="
                + department_id + ", email=" + email + ", firstname=" + firstname + ", gender=" + gender + ", insurer_code="
                + insurer_code + ", home_phone=" + home_phone + ", lastname=" + lastname + ", message=" + message + ", mobile_phone="
                + mobile_phone + ", password=" + password + ", region_id=" + region_id + ", username=" + username + "]";
    }




}
