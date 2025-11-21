package br.gov.ms.imasul.siriema.domain.wrapper;

import java.io.Serializable;

public class CarWrapper implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer id;

    public CarWrapper(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }
}
