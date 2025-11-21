/**
 * 
 */
package br.gov.ms.imasul.siriema.converter;

import javax.faces.convert.FacesConverter;

import br.gov.ms.imasul.siriema.domain.CaptacaoBarramento;
import br.gov.ms.sgi.crud.view.converter.BaseEnumConverter;

/**
 * @author Helton M. Leite
 *
 */
@FacesConverter(forClass=CaptacaoBarramento.class)
public class CaptacaoBarramentoConverter extends BaseEnumConverter<CaptacaoBarramento> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

}
