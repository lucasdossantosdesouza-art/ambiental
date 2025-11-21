
package br.gov.ms.imasul.siriema.converter;

import javax.faces.convert.FacesConverter;

import br.gov.ms.imasul.siriema.domain.TipoSistema;
import br.gov.ms.sgi.crud.view.converter.BaseEnumConverter;

/**
 *
 */
@FacesConverter(value="tipoSistemaConverter")
public class TipoSistemaConverter extends BaseEnumConverter<TipoSistema> {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

}
