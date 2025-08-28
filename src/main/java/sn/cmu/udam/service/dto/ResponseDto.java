package sn.cmu.udam.service.dto;
import java.io.Serializable;

/**
 * A DTO for the ResponseDto.
 */
public class ResponseDto<T> implements Serializable {

    private String msg;

    private boolean status;

    private T data;

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }


}
