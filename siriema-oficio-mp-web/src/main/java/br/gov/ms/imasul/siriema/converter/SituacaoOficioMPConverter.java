package br.gov.ms.imasul.siriema.converter;

import javax.faces.convert.FacesConverter;

import br.gov.ms.imasul.siriema.domain.SituacaoOficioMinisterioPublico;
import br.gov.ms.sgi.crud.view.converter.BaseEnumConverter;

@FacesConverter(value = "situacaoOficioMPConverter")
public class SituacaoOficioMPConverter extends BaseEnumConverter<SituacaoOficioMinisterioPublico> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

}
