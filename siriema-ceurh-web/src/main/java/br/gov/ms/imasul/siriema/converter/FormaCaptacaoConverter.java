/**
 * 
 */
package br.gov.ms.imasul.siriema.converter;

import javax.faces.convert.FacesConverter;

import br.gov.ms.imasul.siriema.domain.FormaCaptacao;
import br.gov.ms.sgi.crud.view.converter.BaseEnumConverter;

/**
 * @author Helton M. Leite
 *
 */
@FacesConverter(value="formaCaptacaoConverter")
public class FormaCaptacaoConverter extends BaseEnumConverter<FormaCaptacao> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

}
