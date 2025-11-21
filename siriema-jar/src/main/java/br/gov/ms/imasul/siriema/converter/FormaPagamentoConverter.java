
package br.gov.ms.imasul.siriema.converter;

import javax.faces.convert.FacesConverter;

import br.gov.ms.imasul.siriema.domain.FormaPagamento;
import br.gov.ms.sgi.crud.view.converter.BaseEnumConverter;

/**
 * 
 */
@FacesConverter(value = "formaPagamentoConverter")
public class FormaPagamentoConverter extends BaseEnumConverter<FormaPagamento> {

	private static final long serialVersionUID = 1L;

}
				