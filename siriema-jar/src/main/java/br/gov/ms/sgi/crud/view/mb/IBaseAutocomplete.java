package br.gov.ms.sgi.crud.view.mb;

import java.io.Serializable;
import java.util.List;

import org.primefaces.event.SelectEvent;

import br.gov.ms.sgi.crud.entity.IBaseEntity;

public interface IBaseAutocomplete<E extends IBaseEntity> extends Serializable {

	public E getSelected();

	public void setSelected(E selected);

	public String getParamName();

	public void setParamName(String paramName);

	public List<E> complete(String value);

	public void handleSelect(SelectEvent event);

}