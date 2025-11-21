package br.gov.ms.imasul.siriema.converter;

import javax.faces.convert.FacesConverter;

import br.gov.ms.imasul.siriema.entity.Municipio;
import br.gov.ms.sgi.crud.view.converter.BaseConverter;

/**
 * 
 */
@FacesConverter(forClass = Municipio.class)
public class MunicipioConverterClass extends BaseConverter<Municipio> {

	private static final long serialVersionUID = 1L;
}
