/**
 * 
 */
package br.gov.ms.imasul.siriema.converter;

import javax.faces.convert.FacesConverter;

import br.gov.ms.imasul.siriema.domain.MesesAno;
import br.gov.ms.sgi.crud.view.converter.BaseEnumConverter;

/**
 * @author Helton M. Leite
 * @since 29/03/2012
 * @version 1.0
 */
@FacesConverter(value="mesesAnoConverter")
public class MesesAnoConverter extends BaseEnumConverter<MesesAno> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
}
