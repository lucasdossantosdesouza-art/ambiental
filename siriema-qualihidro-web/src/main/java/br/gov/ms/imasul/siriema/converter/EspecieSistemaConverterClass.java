package br.gov.ms.imasul.siriema.converter;

import javax.faces.convert.FacesConverter;

import br.gov.ms.imasul.siriema.domain.EspecieSistema;
import br.gov.ms.sgi.crud.view.converter.BaseEnumConverter;

/**
 *
 */
@FacesConverter(forClass = EspecieSistema.class)
public class EspecieSistemaConverterClass extends BaseEnumConverter<EspecieSistema> {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

}
