package br.gov.ms.imasul.siriema.converter;

import javax.faces.convert.FacesConverter;

import br.gov.ms.imasul.siriema.domain.TipoAmostra;
import br.gov.ms.sgi.crud.view.converter.BaseEnumConverter;

/**
 * 
 */
@FacesConverter(forClass = TipoAmostra.class)
public class TipoAmostraConverter extends BaseEnumConverter<TipoAmostra> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

}
				