
package br.gov.ms.imasul.siriema.converter;

import javax.faces.convert.FacesConverter;

import br.gov.ms.imasul.siriema.domain.TipoAproveitamento;
import br.gov.ms.sgi.crud.view.converter.BaseEnumConverter;

/**
 * 
 */
@FacesConverter(forClass = TipoAproveitamento.class)
public class TipoAproveitamentoConverter extends BaseEnumConverter<TipoAproveitamento> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
}
		