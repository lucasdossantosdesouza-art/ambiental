package br.gov.ms.imasul.siriema.converter;

import javax.faces.convert.FacesConverter;

import br.gov.ms.imasul.siriema.domain.SituacaoAmostra;
import br.gov.ms.sgi.crud.view.converter.BaseEnumConverter;

/**
 * 
 */
@FacesConverter(forClass = SituacaoAmostra.class)
public class SituacaoAmostraConverterClass extends BaseEnumConverter<SituacaoAmostra> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

}
