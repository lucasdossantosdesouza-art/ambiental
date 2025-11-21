package br.gov.ms.sgi.crud.view.mb;

import java.util.List;

import javax.ejb.EJB;

import org.primefaces.event.SelectEvent;

import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.entity.IBaseEntity;

public abstract class BaseAutocomplete<E extends IBaseEntity> implements IBaseAutocomplete<E> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private E selected;
	private String paramName;
	
	@EJB protected IBaseBO<E> bo;

	/**
	 * @return the selected
	 */
	@Override
	public E getSelected() {
		return selected;
	}
	
	/**
	 * @param selected the selected to set
	 */
	@Override
	public void setSelected(E selected) {
		this.selected = selected;
	}
	
	/**
	 * @return the paramName
	 */
	@Override
	public String getParamName() {
		return paramName;
	}
	
	/**
	 * @param paramName the paramName to set
	 */
	@Override
	public void setParamName(String paramName) {
		this.paramName = paramName;
	}
	
	/**
	 * 
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void handleSelect(SelectEvent event) {
		setSelected((E) event.getObject());
	}
	
	/**
	 * Deve ser implementado para retornar lista de objetos a partir do texto de parâmetro 
	 */
	@Override
	public List<E> complete(String value) {
		return null;
	}

}
