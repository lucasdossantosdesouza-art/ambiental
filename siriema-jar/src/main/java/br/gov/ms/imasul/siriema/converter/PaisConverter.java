package br.gov.ms.imasul.siriema.converter;

import javax.faces.convert.FacesConverter;

import br.gov.ms.imasul.siriema.entity.Pais;
import br.gov.ms.sgi.crud.view.converter.BaseConverter;

@FacesConverter(value="paisConverter")
public class PaisConverter extends BaseConverter<Pais> {

	private static final long serialVersionUID = 1L;
}
