/**
 * 
 */
package br.gov.ms.imasul.siriema.converter;

import javax.faces.convert.FacesConverter;

import br.gov.ms.imasul.siriema.entity.PessoaJuridica;
import br.gov.ms.sgi.crud.view.converter.BaseConverter;

/**
 * @author lcmaia
 *
 */
@FacesConverter(value="pessoaJuridicaConverter")
public class PessoaJuridicaConverter extends BaseConverter<PessoaJuridica>{
	
	private static final long serialVersionUID = 1L;
}
