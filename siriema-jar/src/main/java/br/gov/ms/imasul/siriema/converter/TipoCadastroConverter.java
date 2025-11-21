
package br.gov.ms.imasul.siriema.converter;

import javax.faces.convert.FacesConverter;

import br.gov.ms.imasul.siriema.domain.TipoCadastro;
import br.gov.ms.sgi.crud.view.converter.BaseEnumConverter;

/**
 * 
 */
@FacesConverter(forClass = TipoCadastro.class)
public class TipoCadastroConverter extends BaseEnumConverter<TipoCadastro> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
}
		