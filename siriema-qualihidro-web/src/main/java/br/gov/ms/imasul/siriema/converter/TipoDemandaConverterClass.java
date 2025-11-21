
package br.gov.ms.imasul.siriema.converter;

import javax.faces.convert.FacesConverter;

import br.gov.ms.imasul.siriema.domain.TipoDemanda;
import br.gov.ms.sgi.crud.view.converter.BaseEnumConverter;

/**
 * 
 */
@FacesConverter(forClass = TipoDemanda.class)
public class TipoDemandaConverterClass extends BaseEnumConverter<TipoDemanda> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

}
				