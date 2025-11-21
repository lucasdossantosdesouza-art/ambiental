
package br.gov.ms.imasul.siriema.converter;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.FacesConverter;

import br.gov.ms.imasul.siriema.entity.ZonaEcologicaEconomica;
import br.gov.ms.sgi.crud.view.converter.BaseConverter;

@FacesConverter(value = "zonaEcologicaEconomicaPickConverter")
public class ZonaEcologicaEconomicaPickConverter extends BaseConverter<ZonaEcologicaEconomica> {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	/**
	 *
	 */
	@Override
	public Object getAsObject(FacesContext context, UIComponent component, String value) {
		return super.getAsObject(context, component, value);
	}

	/**
	 *
	 */
	@Override
	public String getAsString(FacesContext context, UIComponent component, Object value) {
		return super.getAsString(context, component, value);
	}

}
		