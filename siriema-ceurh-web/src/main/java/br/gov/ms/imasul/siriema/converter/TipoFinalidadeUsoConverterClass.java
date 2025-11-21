package br.gov.ms.imasul.siriema.converter;

import javax.faces.convert.FacesConverter;

import br.gov.ms.imasul.siriema.domain.TipoFinalidadeUso;
import br.gov.ms.sgi.crud.view.converter.BaseEnumConverter;

/**
 * 
 */
@FacesConverter(forClass = TipoFinalidadeUso.class)
public class TipoFinalidadeUsoConverterClass extends
		BaseEnumConverter<TipoFinalidadeUso> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
}
