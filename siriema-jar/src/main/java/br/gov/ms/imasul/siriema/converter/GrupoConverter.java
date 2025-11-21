package br.gov.ms.imasul.siriema.converter;

import javax.faces.convert.FacesConverter;

import br.gov.ms.imasul.siriema.entity.Grupo;
import br.gov.ms.sgi.crud.view.converter.BaseConverter;

@FacesConverter(value="grupoConverter")
public class GrupoConverter extends BaseConverter<Grupo> {

	private static final long serialVersionUID = 1L;
}
