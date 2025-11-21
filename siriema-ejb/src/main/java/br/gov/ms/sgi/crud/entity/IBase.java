package br.gov.ms.sgi.crud.entity;

import java.io.Serializable;

public interface IBase extends Serializable {

    public Integer getId();

    public void setId(Integer id);

    public String hashMD5();

}
