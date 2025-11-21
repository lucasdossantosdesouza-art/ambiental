/**
 * 
 */
package br.gov.ms.imasul.siriema.converter;

import javax.faces.convert.FacesConverter;

import br.gov.ms.imasul.siriema.entity.PessoaEmpreendimento;
import br.gov.ms.sgi.crud.view.converter.BaseConverter;

/**
 * @author Helton M. Leite
 *
 */
@FacesConverter(value="pessoaEmpreendimentoConverter")
public class PessoaEmpreendimentoConverter extends BaseConverter<PessoaEmpreendimento> {

	private static final long serialVersionUID = 1L;

}
