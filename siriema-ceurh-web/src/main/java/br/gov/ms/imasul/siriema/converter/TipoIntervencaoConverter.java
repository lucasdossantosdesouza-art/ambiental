
package br.gov.ms.imasul.siriema.converter;

import javax.faces.convert.FacesConverter;

import br.gov.ms.imasul.siriema.domain.TipoIntervencao;
import br.gov.ms.sgi.crud.view.converter.BaseEnumConverter;

/**
 * 
 */
@FacesConverter(forClass = TipoIntervencao.class)
public class TipoIntervencaoConverter extends BaseEnumConverter<TipoIntervencao> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
}
		