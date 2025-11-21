
package br.gov.ms.imasul.siriema.converter;

import javax.faces.convert.FacesConverter;

import br.gov.ms.imasul.siriema.domain.TipoTurbina;
import br.gov.ms.sgi.crud.view.converter.BaseEnumConverter;

/**
 * 
 */
@FacesConverter(forClass = TipoTurbina.class)
public class TipoTurbinaConverter extends BaseEnumConverter<TipoTurbina> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
}
		