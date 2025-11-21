package br.gov.ms.sgi.crud.entity;

import java.io.Serializable;

public interface IBaseEntity extends IBase, Serializable {

	public Integer getId();

	public void setId(Integer id);

	public boolean isPersistent();
	
	public boolean equalsIgnoreId(IBaseEntity obj);

	public String hashMD5();

}
