
package br.gov.ms.imasul.siriema.converter;

import javax.faces.convert.FacesConverter;

import br.gov.ms.imasul.siriema.domain.TipoPlanta;
import br.gov.ms.sgi.crud.view.converter.BaseEnumConverter;

/**
 * 
 */
@FacesConverter(forClass = TipoPlanta.class)
public class TipoPlantaConverter extends BaseEnumConverter<TipoPlanta> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
}
		