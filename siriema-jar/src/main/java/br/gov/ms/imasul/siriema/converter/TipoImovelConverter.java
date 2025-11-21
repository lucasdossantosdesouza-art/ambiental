
package br.gov.ms.imasul.siriema.converter;

import javax.faces.convert.FacesConverter;

import br.gov.ms.imasul.siriema.domain.TipoImovel;
import br.gov.ms.sgi.crud.view.converter.BaseEnumConverter;

/**
 *
 */
@FacesConverter(value="tipoImovelConverter")
public class TipoImovelConverter extends BaseEnumConverter<TipoImovel> {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
}