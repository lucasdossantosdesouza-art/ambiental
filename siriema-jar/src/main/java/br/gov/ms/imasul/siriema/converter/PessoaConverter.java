/**
 * 
 */
package br.gov.ms.imasul.siriema.converter;

import javax.faces.convert.FacesConverter;

import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.sgi.crud.view.converter.BaseConverter;

/**
 * @author Helton M. Leite
 *
 */
@FacesConverter(value="pessoaConverter")
public class PessoaConverter extends BaseConverter<Pessoa>{
	
	private static final long serialVersionUID = 1L;
}
