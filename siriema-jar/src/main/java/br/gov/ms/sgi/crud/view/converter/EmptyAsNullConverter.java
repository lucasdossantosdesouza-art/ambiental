package br.gov.ms.sgi.crud.view.converter;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;
import javax.faces.convert.FacesConverter;

import org.apache.commons.lang.StringUtils;

/**
 * Converter para setar null a valores Empty 
 */
@FacesConverter("emptyAsNull")
public class EmptyAsNullConverter implements Converter {
	
	public Object getAsObject(FacesContext context, UIComponent component, String value) {
		return StringUtils.trimToNull(value); 
	}

	@Override
	public String getAsString(FacesContext context, UIComponent component, Object value) {
		if (value == null){ 
			return null;
		} else {
			return value.toString(); 
		}
	}		

}
