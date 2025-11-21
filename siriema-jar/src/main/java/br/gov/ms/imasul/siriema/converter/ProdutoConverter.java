
package br.gov.ms.imasul.siriema.converter;

import javax.faces.convert.FacesConverter;

import br.gov.ms.imasul.siriema.entity.Produto;
import br.gov.ms.sgi.crud.view.converter.BaseConverter;

/**
 * 
 */
@FacesConverter(forClass=Produto.class,value="produtoConverter")
public class ProdutoConverter extends BaseConverter<Produto> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

}
		