package br.gov.ms.imasul.siriema.converter;

import br.gov.ms.imasul.siriema.domain.MetodoIrrigacao;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.EnumConverter;
import javax.faces.convert.FacesConverter;

/**
 * @author lcmaia
 * TODO: refatorar método genérico para Enuns
 */
@FacesConverter(forClass = MetodoIrrigacao.class)
public class MetodoIrrigacaoConverterClass extends EnumConverter {

	@Override
	public Object getAsObject(FacesContext arg0, UIComponent arg1, String value) {
		if (value == "") return "";
		MetodoIrrigacao tipo = MetodoIrrigacao.valueOf(value);
		return tipo;
	}

	public MetodoIrrigacaoConverterClass() {
		super(MetodoIrrigacao.class);
	}

}
