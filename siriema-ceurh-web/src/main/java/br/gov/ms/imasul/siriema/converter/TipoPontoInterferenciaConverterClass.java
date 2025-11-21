package br.gov.ms.imasul.siriema.converter;

import javax.faces.convert.FacesConverter;

import br.gov.ms.imasul.siriema.domain.TipoPontoInterferencia;
import br.gov.ms.sgi.crud.view.converter.BaseEnumConverter;

/**
 * 
 */
@FacesConverter(forClass = TipoPontoInterferencia.class)
public class TipoPontoInterferenciaConverterClass extends
		BaseEnumConverter<TipoPontoInterferencia> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
}
