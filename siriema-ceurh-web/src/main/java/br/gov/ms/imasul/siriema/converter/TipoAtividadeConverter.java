
package br.gov.ms.imasul.siriema.converter;

import javax.faces.convert.FacesConverter;

import br.gov.ms.imasul.siriema.domain.TipoAtividade;
import br.gov.ms.sgi.crud.view.converter.BaseEnumConverter;

/**
 * 
 */
@FacesConverter(forClass = TipoAtividade.class)
public class TipoAtividadeConverter extends BaseEnumConverter<TipoAtividade> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
}
		