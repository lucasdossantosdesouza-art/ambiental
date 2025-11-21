
package br.gov.ms.imasul.siriema.converter;

import javax.faces.convert.FacesConverter;

import br.gov.ms.imasul.siriema.domain.SituacaoOutorga;
import br.gov.ms.sgi.crud.view.converter.BaseEnumConverter;


@FacesConverter(value = "situacaoOutorgaPickConverter")
public class SituacaoOutorgaPickConverter extends BaseEnumConverter<SituacaoOutorga> {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

}
		