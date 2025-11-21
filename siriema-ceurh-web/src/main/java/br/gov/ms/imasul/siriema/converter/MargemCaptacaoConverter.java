/**
 * 
 */
package br.gov.ms.imasul.siriema.converter;

import javax.faces.convert.FacesConverter;

import br.gov.ms.imasul.siriema.domain.MargemCaptacao;
import br.gov.ms.sgi.crud.view.converter.BaseEnumConverter;

/**
 * @author Helton M. Leite
 *
 */
@FacesConverter(forClass=MargemCaptacao.class)
public class MargemCaptacaoConverter extends BaseEnumConverter<MargemCaptacao> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

}
