package br.gov.ms.imasul.siriema.validator;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;
import javax.faces.convert.FacesConverter;

@FacesConverter(value = "grausNegativosConverter")
public class GrausNegativosConverter implements Converter {

	@Override
	public Object getAsObject(FacesContext context, UIComponent component, String value) {
		if (value != null && !value.isEmpty()) {
			Integer grau = new Integer(value);

			if (grau > 0) {
				return (-1) * grau;
			}
		}

		return value;
	}

	@Override
	public String getAsString(FacesContext context, UIComponent component, Object value) {
		if (value != null) {
			Integer grau = new Integer((Integer) value);

			if (grau < 0) {
				return String.valueOf((-1) * grau);
			}
		}

		return value.toString();
	}

}