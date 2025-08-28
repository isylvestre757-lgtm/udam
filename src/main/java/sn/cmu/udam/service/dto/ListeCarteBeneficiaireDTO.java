package sn.cmu.udam.service.dto;
import java.util.List;

import java.io.Serializable;

public class   ListeCarteBeneficiaireDTO   {


private Integer page;
private List<CarteBeneficiaireDTO> carteList;


public ListeCarteBeneficiaireDTO(Integer page, List<CarteBeneficiaireDTO> carteList) {
    this.carteList = carteList;
    this.page = (int) Math.ceil(carteList.size() / 4.0);
}

public Integer getPage() {
    return page;
}

public void setPage(Integer page) {
    this.page = page;
}

public List<CarteBeneficiaireDTO> getCarteList() {
    return carteList;
}

public void setCarteList(List<CarteBeneficiaireDTO> carteList) {
    this.carteList = carteList;
    this.page = (int) Math.ceil(carteList.size() / 4.0);
}
}
