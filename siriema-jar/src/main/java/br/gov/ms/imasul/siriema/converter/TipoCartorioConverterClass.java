
package br.gov.ms.imasul.siriema.converter;

import javax.faces.convert.FacesConverter;

import br.gov.ms.imasul.siriema.domain.TipoCartorio;
import br.gov.ms.sgi.crud.view.converter.BaseEnumConverter;

/**
 * 
 */
@FacesConverter(forClass = TipoCartorio.class)
public class TipoCartorioConverterClass extends BaseEnumConverter<TipoCartorio> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

}
				