
package br.gov.ms.imasul.siriema.converter;

import javax.faces.convert.FacesConverter;

import br.gov.ms.imasul.siriema.domain.TipoSistema;
import br.gov.ms.sgi.crud.view.converter.BaseEnumConverter;

/**
 *
 */
@FacesConverter(forClass = TipoSistema.class)
public class TipoSistemaConverterClass extends BaseEnumConverter<TipoSistema> {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

}
