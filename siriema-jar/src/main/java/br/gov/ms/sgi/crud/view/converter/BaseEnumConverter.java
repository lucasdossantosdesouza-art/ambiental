/**
 * 
 */
package br.gov.ms.sgi.crud.view.converter;

import java.io.Serializable;
import java.lang.reflect.ParameterizedType;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.EnumConverter;

/**
 * @author Helton M. Leite
 *
 */
public class BaseEnumConverter<E extends Enum<E>> extends EnumConverter implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private Class<E> model;

	public BaseEnumConverter() {
		this.model = getModelClass();
	}

	@Override
	public Object getAsObject(FacesContext arg0, UIComponent arg1, String value) {
		if (value == "") return "";
		try {
			return Enum.valueOf(model, value.trim().toUpperCase());
		} catch (IllegalArgumentException e) {
			e.printStackTrace();
		} catch (SecurityException e) {
			e.printStackTrace();
		}
		return null;
	}
	

	/* (non-Javadoc)
	 * @see javax.faces.convert.EnumConverter#getAsString(javax.faces.context.FacesContext, javax.faces.component.UIComponent, java.lang.Object)
	 */
	@Override
	public String getAsString(FacesContext arg0, UIComponent arg1, Object arg2) {
		return arg2.toString(); 
	}

	@SuppressWarnings("unchecked")
	public Class<E> getModelClass() {
		if (getClass().getGenericSuperclass() instanceof ParameterizedType) {
			Class<E> clazz = (Class<E>) ((ParameterizedType) getClass().getGenericSuperclass()).getActualTypeArguments()[0];
			return clazz;
		}
		return null;		
	}
}
