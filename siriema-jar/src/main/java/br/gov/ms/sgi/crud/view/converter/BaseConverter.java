package br.gov.ms.sgi.crud.view.converter;

import java.io.Serializable;
import java.lang.reflect.ParameterizedType;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;
import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;

import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.entity.IBaseEntity;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 * @author lcmaia
 *
 * @param <E>
 */
public abstract class BaseConverter<E extends IBaseEntity> implements
		Converter, Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public static final String BASEBO_JNDI_PATH = "java:app/siriema-ejb/BaseBO!br.gov.ms.sgi.crud.bo.IBaseBO";

	protected IBaseBO<E> baseBO;

	protected E model;

	/**
	 * @return the baseBO
	 */
	public IBaseBO<E> getBaseBO() {
		return baseBO;
	}

	/**
	 * @param baseBO
	 *            the baseBO to set
	 */
	public void setBaseBO(BaseBO<E> baseBO) {
		this.baseBO = baseBO;
	}

	@SuppressWarnings("unchecked")
	public BaseConverter() {
		if (getClass().getGenericSuperclass() instanceof ParameterizedType) {
			Class<E> clazz = (Class<E>) ((ParameterizedType) getClass()
					.getGenericSuperclass()).getActualTypeArguments()[0];
			try {
				Context ctx = new InitialContext();
				baseBO = (IBaseBO<E>) ctx.lookup(BASEBO_JNDI_PATH);
				model = clazz.newInstance();
			} catch (InstantiationException e) {
				e.printStackTrace();
			} catch (IllegalAccessException e) {
				e.printStackTrace();
			} catch (NamingException e) {
				e.printStackTrace();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}

	}

	@SuppressWarnings("unchecked")
	@Override
	public Object getAsObject(FacesContext cont, UIComponent arg1, String value) {
		if ("".equals(value))
			return "";
		else if(value == null) {
			return null;
		}
		try {
			model = baseBO.findById((Class<E>) model.getClass(), Integer.valueOf(value));
		} catch (NumberFormatException e) {
			e.printStackTrace();
		} catch (SGIException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return model;
	}

	@Override
	public String getAsString(FacesContext arg0, UIComponent arg1, Object value) {
		if ("".equals(value))
			return "";
		Integer id = ((IBaseEntity) value).getId();
		if (id == null) {
			return "";
		} else {
			return id.toString();
		}
	}

	/**
	 * @return the Model
	 */
	public E getModel() {
		return model;
	}

	/**
	 * @param model
	 *            the model to set
	 */
	public void setModel(E model) {
		this.model = model;
	}

}
