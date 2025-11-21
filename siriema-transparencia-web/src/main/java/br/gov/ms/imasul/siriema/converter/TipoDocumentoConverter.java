package br.gov.ms.imasul.siriema.converter;

import javax.faces.convert.FacesConverter;

import br.gov.ms.imasul.siriema.domain.TipoDocumento;
import br.gov.ms.sgi.crud.view.converter.BaseEnumConverter;

@FacesConverter(value = "tipoDocumentoConverter")
public class TipoDocumentoConverter extends BaseEnumConverter<TipoDocumento>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
}
