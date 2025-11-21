
package br.gov.ms.imasul.siriema.converter;

import javax.faces.convert.FacesConverter;

import br.gov.ms.imasul.siriema.domain.TipoImposto;
import br.gov.ms.sgi.crud.view.converter.BaseEnumConverter;

/**
 * 
 */
@FacesConverter(forClass = TipoImposto.class)
public class TipoImpostoConverter extends BaseEnumConverter<TipoImposto> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
}
		