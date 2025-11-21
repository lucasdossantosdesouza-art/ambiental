package br.gov.ms.imasul.siriema.converter;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.FacesConverter;

import br.gov.ms.imasul.siriema.entity.ColetaParametroMonitoramento;
import br.gov.ms.sgi.crud.view.converter.BaseConverter;

@FacesConverter(value = "coletaParametroMonitoramentoPickConverter")
public class ColetaParametroMonitoramentoPickConverter extends BaseConverter<ColetaParametroMonitoramento> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/* (non-Javadoc)
	 * @see br.gov.ms.sgi.crud.view.converter.BaseConverter#getAsObject(javax.faces.context.FacesContext, javax.faces.component.UIComponent, java.lang.String)
	 */
	@Override
	public Object getAsObject(FacesContext cont, UIComponent arg1, String value) {
		return super.getAsObject(cont, arg1, value);
	}

	/* (non-Javadoc)
	 * @see br.gov.ms.sgi.crud.view.converter.BaseConverter#getAsString(javax.faces.context.FacesContext, javax.faces.component.UIComponent, java.lang.Object)
	 */
	@Override
	public String getAsString(FacesContext arg0, UIComponent arg1, Object value) {
		return super.getAsString(arg0, arg1, value);
	}
}
