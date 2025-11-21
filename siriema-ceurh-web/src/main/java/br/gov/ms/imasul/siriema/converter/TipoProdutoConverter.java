
package br.gov.ms.imasul.siriema.converter;

import javax.faces.convert.FacesConverter;

import br.gov.ms.imasul.siriema.domain.TipoProduto;
import br.gov.ms.sgi.crud.view.converter.BaseEnumConverter;

/**
 * 
 */
@FacesConverter(forClass = TipoProduto.class)
public class TipoProdutoConverter extends BaseEnumConverter<TipoProduto> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
}
		