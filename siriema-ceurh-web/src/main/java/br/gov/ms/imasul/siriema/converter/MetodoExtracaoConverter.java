
package br.gov.ms.imasul.siriema.converter;

import javax.faces.convert.FacesConverter;

import br.gov.ms.imasul.siriema.domain.MetodoExtracao;
import br.gov.ms.sgi.crud.view.converter.BaseEnumConverter;

/**
 * 
 */
@FacesConverter(forClass = MetodoExtracao.class)
public class MetodoExtracaoConverter extends BaseEnumConverter<MetodoExtracao> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
}
		