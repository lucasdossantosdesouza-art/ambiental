package br.gov.ms.imasul.siriema.converter;

import javax.faces.convert.FacesConverter;

import br.gov.ms.imasul.siriema.domain.SituacaoColeta;
import br.gov.ms.sgi.crud.view.converter.BaseEnumConverter;

/**
 * 
 */
@FacesConverter(forClass = SituacaoColeta.class)
public class SituacaoColetaConverterClass extends BaseEnumConverter<SituacaoColeta> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

}
