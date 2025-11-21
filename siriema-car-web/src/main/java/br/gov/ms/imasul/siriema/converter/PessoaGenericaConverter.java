/**
 * 
 */
package br.gov.ms.imasul.siriema.converter;

import br.gov.ms.imasul.siriema.bo.IPessoaBO;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.sgi.crud.entity.IBaseEntity;
import br.gov.ms.sgi.crud.exception.SGIException;

import javax.ejb.EJB;
import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;
import javax.faces.convert.FacesConverter;
import java.io.Serializable;


@FacesConverter(value = "pessoaGenericaConverter")
public class PessoaGenericaConverter implements Converter, Serializable {
	
	private static final long serialVersionUID = 1L;

	@EJB
	public IPessoaBO pessoaBO;

	public Pessoa model;

	@Override
	public Object getAsObject(FacesContext cont, UIComponent arg1, String value) {
		if ("".equals(value))
			return "";
		else if(value == null) {
			return null;
		}
		try {
			model = pessoaBO.findById(Pessoa.class, Integer.valueOf(value));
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

	public Pessoa getModel() {
		return model;
	}

	public void setModel(Pessoa model) {
		this.model = model;
	}
}
