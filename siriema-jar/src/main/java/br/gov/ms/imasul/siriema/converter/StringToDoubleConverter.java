package br.gov.ms.imasul.siriema.converter;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;
import javax.faces.convert.FacesConverter;
import javax.inject.Inject;

import br.gov.ms.sgi.crud.view.util.FacesUtil;

@FacesConverter(value="stringToDouble")
public class StringToDoubleConverter implements Converter {

	@Inject
	protected FacesUtil facesUtil;
	
	@Override
	public Object getAsObject(FacesContext context, UIComponent component, String value) {
		if (!value.isEmpty()){
			try{
				value = value.replaceAll(",", ".");
				return Double.parseDouble(value);
			}catch (NumberFormatException e){
				this.facesUtil.addErrorMessage(null, "Erro durante a conversão do campo.");
				return null;
			}
		}else
			return null;
	}

	@Override
	public String getAsString(FacesContext context, UIComponent component, Object value) {
		return value.toString();
	}
	
}