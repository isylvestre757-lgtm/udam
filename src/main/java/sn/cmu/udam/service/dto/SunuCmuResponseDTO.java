package sn.cmu.udam.service.dto;

import java.io.Serializable;



/**
 * A DTO representing a user, with his authorities.
 */
public class SunuCmuResponseDTO implements Serializable{

    private Integer returnCode ;

    private String returnMsgSystem ;

    private String returnMsgUser ;


    public SunuCmuResponseDTO() {
    }





    public Integer getReturnCode() {
		return returnCode;
	}



	public void setReturnCode(Integer returnCode) {
		this.returnCode = returnCode;
	}



	public String getReturnMsgSystem() {
        return returnMsgSystem;
    }

    public void setReturnMsgSystem(String returnMsgSystem) {
        this.returnMsgSystem = returnMsgSystem;
    }

    public String getReturnMsgUser() {
        return returnMsgUser;
    }

    public void setReturnMsgUser(String returnMsgUser) {
        this.returnMsgUser = returnMsgUser;
    }

    public SunuCmuResponseDTO(Integer returnCode, String returnMsgSystem, String returnMsgUser) {
        this.returnCode = returnCode;
        this.returnMsgSystem = returnMsgSystem;
        this.returnMsgUser = returnMsgUser;
    }





}
